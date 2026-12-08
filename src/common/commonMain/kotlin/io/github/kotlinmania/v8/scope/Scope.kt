// port-lint: source scope.rs
package io.github.kotlinmania.v8.scope

import io.github.kotlinmania.rustlang.core.cell.Cell
import io.github.kotlinmania.rustlang.core.marker.PhantomPinned
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.pin.Pin
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.castMut
import io.github.kotlinmania.rustlang.core.ptr.constptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asMut
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.replace
import io.github.kotlinmania.rustlang.core.ptr.mutptr.write
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Data
import io.github.kotlinmania.v8.DataError
import io.github.kotlinmania.v8.Function
import io.github.kotlinmania.v8.FunctionCallbackInfo
import io.github.kotlinmania.v8.Message
import io.github.kotlinmania.v8.PropertyCallbackInfo
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.fastapi.FastApiCallbackOptions
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.handle.SealedLocal
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.isolate.OwnedIsolate
import io.github.kotlinmania.v8.promise.PromiseRejectMessage
import io.github.kotlinmania.v8.scope.raw.EscapeSlot
import io.github.kotlinmania.v8.scope.raw.v8AllowJavascriptExecutionScopeDestruct
import io.github.kotlinmania.v8.scope.raw.v8ContextGetContinuationPreservedEmbedderData
import io.github.kotlinmania.v8.scope.raw.v8ContextGetDataFromSnapshotOnce
import io.github.kotlinmania.v8.scope.raw.v8ContextSetContinuationPreservedEmbedderData
import io.github.kotlinmania.v8.scope.raw.v8ContextSetPromiseHooks
import io.github.kotlinmania.v8.scope.raw.v8DisallowJavascriptExecutionScopeDestruct
import io.github.kotlinmania.v8.scope.raw.v8HandleScopeDestruct
import io.github.kotlinmania.v8.scope.raw.v8IsolateGetCurrent
import io.github.kotlinmania.v8.scope.raw.v8IsolateGetCurrentContext
import io.github.kotlinmania.v8.scope.raw.v8IsolateGetCurrentHostDefinedOptions
import io.github.kotlinmania.v8.scope.raw.v8IsolateGetDataFromSnapshotOnce
import io.github.kotlinmania.v8.scope.raw.v8IsolateGetEnteredOrMicrotaskContext
import io.github.kotlinmania.v8.scope.raw.v8IsolateThrowException
import io.github.kotlinmania.v8.scope.raw.v8TryCatchCanContinue
import io.github.kotlinmania.v8.scope.raw.v8TryCatchDestruct
import io.github.kotlinmania.v8.scope.raw.v8TryCatchException
import io.github.kotlinmania.v8.scope.raw.v8TryCatchHasCaught
import io.github.kotlinmania.v8.scope.raw.v8TryCatchHasTerminated
import io.github.kotlinmania.v8.scope.raw.v8TryCatchIsVerbose
import io.github.kotlinmania.v8.scope.raw.v8TryCatchMessage
import io.github.kotlinmania.v8.scope.raw.v8TryCatchReThrow
import io.github.kotlinmania.v8.scope.raw.v8TryCatchReset
import io.github.kotlinmania.v8.scope.raw.v8TryCatchSetCaptureMessage
import io.github.kotlinmania.v8.scope.raw.v8TryCatchSetVerbose
import io.github.kotlinmania.v8.scope.raw.v8TryCatchStackTrace

// This module contains the rust wrappers for V8's scope types.
//
// There are two main types of scopes, with the other types being derived from them:
// - `HandleScope` - a scope to create and access `Local` handles
// - `TryCatch` - a scope to catch exceptions thrown from javascript
//
// There are a few important properties that make v8 scopes challenging to model in rust.
// - `HandleScope`s can (and almost certainly will be) nested, but handles are only
//   bound to the innermost `HandleScope`
//   - Importantly, this means that the Handle scopes are determined by the innermost `HandleScope`
// - Both `HandleScope` and `TryCatch`  cannot be moved, because V8 holds direct pointers to them
// - The C++ API relies heavily on inheritance, which is a bit awkward to model in rust
//
// # Example
//
// ```kotlin
// import v8.Context
// import v8.ContextScope
// import v8.HandleScope
// import v8.Isolate
// import v8.Local
// import v8.Object
//
// V8.initialize()
// val scope = HandleScope.new(isolate)
// val scope1 = pin(scope)
// var scope2 = scope1.init()
// val context = Context.new(scope2, Unit)
// val contextScope = ContextScope.new(scope2, context)
// val obj = Object.new(contextScope)
// ```
//
// ## Explanation
// The first thing you'll notice is that creating a `HandleScope` requires a few different steps. You'll see this pattern
// across all scope types that are address-sensitive (all except for `ContextScope`):
//
// 1. Allocate the storage for the scope. At this point, the scope is not yet address-sensitive, and so it can be safely moved.
// 2. Pin the storage to the stack. This is necessary because once we initialize the scope, it must not be moved.
// 3. Initialize the scope. This is where the scope is actually initialized, and our `Pin` ensures that the scope cannot be moved.
//
// This is a bit verbose, so you can collapse it into two lines,
// ```kotlin
// val scope = pin(HandleScope.new(isolate))
// var scope1 = scope.init()
// ```
//
// or use the provided macros:
// ```kotlin
// // note that this expands into statements, introducing a new variable `scope` into the current
// // block. Using it as an expression (`val scope = v8.scope(val scope, isolate);`) will not work
// scope(scope, isolate)
// ```
//
// # Scopes as function args
// In a function that takes a scope, you'll typically want to take a `PinScope`, like
// ```kotlin
// import v8.PinScope
//
// fun foo(scope: PinScope) {
//     val local = Number.new(scope, 42)
// }
// ```
//
// `PinScope` is just a shorthand for `PinnedRef<HandleScope<>>`, which you can use if you really prefer.
//
// The scopes can sometimes be elided, but if you are taking or returning a `Local`, you'll need to specify at least the first one.
// ```kotlin
// import v8.Local
// import v8.Number
// import v8.PinScope
//
// fun foo(scope: PinScope, arg: Local<Number>): Local<Number> {
//     Number.new(scope, arg.value() + 42.0)
// }
// ```
//
// # Deref/DerefMut
//
// Scopes implement `Deref` and `DerefMut` to allow for sort of "inheritance" of behavior. This is useful because
// it allows most methods (as mentioned above) to just take a `PinScope`, and other scopes will deref to `PinScope`.
//
// That lets you seamlessly pass, for instance, a `ContextScope` to a function that takes a `PinScope`.
// Note that pinned scopes do not implement `Deref` or `DerefMut`, themselves, rather `PinnedRef` does.
//
// The deref implementations are:
//
// PinnedRef<_, HandleScope<_, ()>> -> Isolate
// PinnedRef<_, HandleScope<_>> -> PinnedRef<_, HandleScope<_, ()>>
// PinnedRef<_, ContextScope<_, _>> -> PinnedRef<_, HandleScope<_>>
// PinnedRef<_, CallbackScope<_, _>> -> PinnedRef<_, HandleScope<_, ()>>
//
// # Internals
//
// The initialization process uses the typestate pattern. The storage for the scope is a `ScopeStorage` struct, which is
// then transititions to a `Pin<ScopeStorage<T >>`, and then `init` transitions to a `PinnedRef<T>`.
//
// The `ScopeStorage` struct tracks initialization state, and is responsible for calling the destructor when the storage is dropped
// (iff the scope was initialized).
//
// The `PinnedRef` type, returned from `init`, is a transparent wrapper around a `Pin<T>`. The reason it is a newtype is so
// that it can have specialized Deref/DerefMut implementations for the different scope types. `Pin` has a blanket implementation
// that doesn't have the behavior we want.
//
// ## Scopes
//
// The trickiest part of the scopes here are the scopes. In general, the scopes exist for a few reasons:
// - ensure that a scope can't outlive the thing it's made from (e.g. an isolate, or another scope)
// - ensure that a scope higher up the stack can't be used until the scope below it has dropped
// - ensure that the `Handle`s bound to the scope do not outlive the scope
//
// These scopes do not need to be exact, and in some cases I'm sure they are shorter than they could be,
// as long as everything lives long enough. In other words, the scopes just need to be a safe approximation.
//
// ### HandleScope
// `HandleScope` itself has only one scope, `i` which is the scope of the thing that the scope was created from
// (e.g. an isolate).
//
// The scope for handles bound to the scope is really the scope of the `HandleScope` itself. In our case,
// since we've pinned it to the stack, that is the scope of the pinned reference. So in
// `PinnedRef<HandleScope<>>`, `s` is the scope of the pinned reference, and therefore
// the handles, and i is the scope of the isolate.
//
// ### ContextScope
// ContextScope is really just a wrapper around another scope, with a `Context` added to it.
// It wraps a scope, and so it is not actually address-sensitive, and can be moved around freely.
//
// ContextScope has two scopes, `b` and `s`. `b` is the scope of the borrow of the scope
// it's wrapping, and `s` is the scope of the scope.
//
// Effectively you have `PinnedRef<T>`.
//
// The scope for handles bound to the scope is the scope of the scope that it was created from.
// So in `ContextScope<>`, `b` is the scope of the borrow of the inner scope, and `s` is the scope of the inner scope (and therefore the handles).

public typealias PinScope<C> = PinnedRef<HandleScope<C>>

public typealias PinCallbackScope<C> = PinnedRef<CallbackScope<C>>

/**
 * Storage for a scope.
 *
 * Tracks the initialization state of the scope, and holds the scope itself.
 */
public open class ScopeStorage<T : ScopeInit<T>>(
    public var inited: Boolean,
    public var scope: T,
    public var pinned: PhantomPinned,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun projected(): Pin<T> {
        // SAFETY: we are just projecting to a field, so the scope remains pinned
        return run {
            val selfMut = this.getUncheckedMut()
            Pin.newUnchecked(selfMut.scope)
        }
    }

    public open fun init(initStackTFn: (Pin<ScopeStorage<T>>) -> Pin<T>): PinnedRef<T> {
        if (this.inited) {
            // free old, going to reuse this storage
            run {
                val selfMut = this.asMut().getUncheckedMut()
                selfMut.dropInner()
                selfMut.inited = false
            }
        }
        // hold onto a pointer so we can set this after initialization. we can't use a normal
        // mutable reference because the borrow checker will see overlapping borrows. this is
        // safe, however, because we lose our mutable reference to the storage in `initStack`
        // as it gets projected to the inner type
        val initedPtr = addrOfMut(this.asMut().getUncheckedMut().inited)
        val ret = initStackTFn(this)
        initedPtr.write(true)
        return PinnedRef(ret, fieldLayout = UnresolvedTypeLayout<Pin<T>>())
    }

    /**
     * SAFEFTY: `self.inited` must be true, and therefore must be pinned
     */
    public open fun dropInner(deinitTFn: (T) -> Unit) {
        run {
            deinitTFn(this.scope)
        }
        this.inited = false
    }

    public open fun drop() {
        if (this.inited) {
            run {
                this.dropInner()
            }
        }
    }

    public companion object {
        public fun <T : ScopeInit<T>> new(scope: T): ScopeStorage<T> = ScopeStorage(inited = false, scope = scope, pinned = PhantomPinned)
    }
}

public interface Scope<T> : ScopeInit<T>

public interface ScopeInit<T> {
    public fun initStack(storage: Pin<ScopeStorage<T>>): Pin<T>

    public fun deinit(me: T)
}

/**
 * A stack-allocated class that governs a number of local handles.
 * After a handle scope has been created, all local handles will be
 * allocated within that handle scope until either the handle scope is
 * deleted or another handle scope is created.  If there is already a
 * handle scope and a new one is created, all allocations will take
 * place in the new handle scope until it is deleted.  After that,
 * new handles will again be allocated in the original handle scope.
 *
 * After the handle scope of a local handle has been deleted the
 * garbage collector will no longer track the object stored in the
 * handle and may deallocate it.  The behavior of accessing a handle
 * for which the handle scope has been deleted is undefined.
 */
public open class HandleScope<C> internal constructor(
    public var rawHandleScope: io.github.kotlinmania.v8.scope.raw.HandleScope,
    isolateCtorArg: NonNull,
    contextCtorArg: Cell<NonNull?>,
    public var phantom: Unit,
    public var pinned: PhantomPinned,
) : ScopeInit<HandleScope<C>>, Sealed, Scope<HandleScope<C>>, ClearCachedContext {
    public var isolate: NonNull = isolateCtorArg
        internal set

    public var context: Cell<NonNull?> = contextCtorArg
        internal set

    public override fun clearCachedContext() {
        this.context.set(null)
    }

    public companion object {
        public operator fun <C> invoke(
            rawHandleScope: io.github.kotlinmania.v8.scope.raw.HandleScope,
            isolate: NonNull,
            context: Cell<NonNull?>,
            phantom: Unit,
            pinned: PhantomPinned,
        ): HandleScope<C> = HandleScope<C>(
            rawHandleScope = rawHandleScope,
            isolateCtorArg = isolate,
            contextCtorArg = context,
            phantom = phantom,
            pinned = pinned,
        )

        public fun <C> initStack(storage: Pin<ScopeStorage<HandleScope<C>>>): Pin<HandleScope<C>> {
            // SAFETY: no moving the scope from this point on
            val storageMut = storage.getUncheckedMut()
            run {
                val isolate = storageMut.scope.isolate
                io.github.kotlinmania.v8.scope.raw.HandleScope.init(storageMut.scope.rawHandleScope, isolate)
            }
            val projected = storageMut.scope
            // SAFETY: scope is still pinned
            return Pin.newUnchecked(projected)
        }

        public fun <C> deinit(me: HandleScope<C>) {
            v8HandleScopeDestruct(me.rawHandleScope)
        }
    }
}

public interface GetIsolate {
    public fun getIsolatePtr(): MutPtr
}

public fun Isolate.getIsolatePtr(): MutPtr = this.asRealPtr()

public fun OwnedIsolate.getIsolatePtr(): MutPtr = this.asRealPtr()

public fun FunctionCallbackInfo.getIsolatePtrGetIsolate(): MutPtr = this.getIsolatePtr()

public fun <T> PropertyCallbackInfo<T>.getIsolatePtrGetIsolate(): MutPtr = this.getIsolatePtr()

public fun FastApiCallbackOptions.getIsolatePtr(): MutPtr = this.isolate

public fun Local<Context>.getIsolatePtr(): MutPtr = v8IsolateGetCurrent()

public fun PromiseRejectMessage.getIsolatePtr(): MutPtr = v8IsolateGetCurrent()

public fun <C> HandleScope<C>.getIsolatePtr(): MutPtr = this.isolate.asPtr()

public fun <P> ContextScope<P>.getIsolatePtr(): MutPtr where P : GetIsolate, P : ClearCachedContext = (this.scope).read().getIsolatePtr()

public fun <P : GetIsolate> TryCatch<P>.getIsolatePtr(): MutPtr = (this.scope).read().getIsolatePtr()

public fun <C> CallbackScope<C>.getIsolatePtr(): MutPtr = this.isolate.asPtr()

public fun <C> EscapableHandleScope<C>.getIsolatePtr(): MutPtr = this.isolate.asPtr()

public fun <P : GetIsolate> AllowJavascriptExecutionScope<P>.getIsolatePtr(): MutPtr = (this.scope).read().getIsolatePtr()

public fun <P : GetIsolate> DisallowJavascriptExecutionScope<P>.getIsolatePtr(): MutPtr = (this.scope).read().getIsolatePtr()

public interface NewHandleScope<T, out NewScope> {
    public fun makeNewScope(me: T): NewScope
}

public fun <C> newHandleScopeMakeNewScopePinnedRefHandleScopeC(me: RustMutableReference<PinnedRef<HandleScope<C>>>): HandleScope<C> = HandleScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = (me).read().value.isolate, context = Cell.new((me).read().value.context.get()), phantom = Unit, pinned = PhantomPinned)

public fun newHandleScopeMakeNewScopeIsolate(me: Isolate): HandleScope<Unit> = HandleScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = NonNull.newUnchecked(me.asRealPtr()), context = Cell.new(null), phantom = Unit, pinned = PhantomPinned)

public fun newHandleScopeMakeNewScopeOwnedIsolate(me: OwnedIsolate): HandleScope<Unit> = HandleScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = NonNull.newUnchecked(me.getIsolatePtr()), context = Cell.new(null), phantom = Unit, pinned = PhantomPinned)

public fun <C> newHandleScopeMakeNewScopePinnedRefCallbackScopeC(me: RustMutableReference<PinnedRef<CallbackScope<C>>>): HandleScope<C> = HandleScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = (me).read().value.isolate, context = Cell.new((me).read().value.context.get()), phantom = Unit, pinned = PhantomPinned)

public fun newHandleScopeMakeNewScopeContextScopeHandleScope(me: ContextScope<HandleScope<Context>>): HandleScope<Context> = HandleScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = NonNull.newUnchecked((me.scope).read().getIsolatePtr()), context = Cell.new(me.rawHandleScope.enteredContext), phantom = Unit, pinned = PhantomPinned)

public open class ScopeData internal constructor(
    isolateCtorArg: NonNull,
    contextCtorArg: Cell<NonNull?>,
) {
    public var isolate: NonNull = isolateCtorArg
        internal set

    public var context: Cell<NonNull?> = contextCtorArg
        internal set

    public open fun getIsolatePtr(): MutPtr = this.isolate.asPtr()

    public open fun getCurrentContext(): MutPtr =
        when (val matchVal = this.context.get()) {
            null -> {
                val isolate = this.getIsolatePtr()
                val context = (v8IsolateGetCurrentContext(isolate)).castMut()
                this.context.set(NonNull.newUnchecked(context))
                context
            }
            else -> {
                val context1 = matchVal
                context1.asPtr()
            }
        }

    public companion object {
        public operator fun invoke(
            isolate: NonNull,
            context: Cell<NonNull?>,
        ): ScopeData = ScopeData(
            isolateCtorArg = isolate,
            contextCtorArg = context,
        )
    }
}

public fun <NewScope, P : NewHandleScope<P, NewScope>> HandleScope.Companion.new(scope: P, makeNewScopePFn: (P) -> NewScope): ScopeStorage<NewScope> = ScopeStorage.new(makeNewScopePFn(scope))

/**
 * Returns the context of the currently running JavaScript, or the context
 * on the top of the stack if no JavaScript is running
 */
public fun PinnedRef<HandleScope<Context>>.getCurrentContext(): Local<Context> =
    when (val matchVal = this.value.context.get()) {
        null -> {
            val isolate = this.value.isolate
            val context = (v8IsolateGetCurrentContext(isolate.asPtr())).castMut()
            run {
                this.value.context.set(NonNull.newUnchecked(context))
                Local.fromRawUnchecked(context)
            }
        }
        else -> {
            val context1 = matchVal
            Local.fromNonNull(context1)
        }
    }

/**
 * Returns either the last context entered through V8's C++ API, or the
 * context of the currently running microtask while processing microtasks.
 * If a context is entered while executing a microtask, that context is
 * returned.
 */
public fun PinnedRef<HandleScope<Context>>.getEnteredOrMicrotaskContext(): Local<Context> {
    val contextPtr = v8IsolateGetEnteredOrMicrotaskContext(this.value.isolate.asPtr())
    return Local.fromRawUnchecked(contextPtr)
}

/**
 * Return data that was previously attached to the isolate snapshot via
 * SnapshotCreator, and removes the reference to it. If called again with
 * same `index` argument, this function returns `DataError.NoData`.
 *
 * The value that was stored in the snapshot must either match or be
 * convertible to type parameter `T`, otherwise `DataError.BadType` is
 * returned.
 */
public fun <T> PinnedRef<HandleScope<Context>>.getIsolateDataFromSnapshotOnce(index: Int): Result<Local<T>, DataError> {
    return run {
        val res = this.castLocal({ sd ->
            v8IsolateGetDataFromSnapshotOnce(sd.getIsolatePtr(), index)
        }) ?: return Result.Err<Local<T>, DataError>(DataError.noData<T>())
        run {
            val matchVal = res.tryInto()
            when (matchVal) { is Result.Ok<*, *> -> {
                val x = matchVal.okValue()
                Result.Ok<Local<T>, DataError>(x)
            }; is Result.Err<*, *> -> {
                val e = matchVal.errValue()
                Result.Err<Local<T>, DataError>(e.toDataError())
            } }
        }
    }
}

/**
 * Return data that was previously attached to the context snapshot via
 * SnapshotCreator, and removes the reference to it. If called again with
 * same `index` argument, this function returns `DataError.NoData`.
 *
 * The value that was stored in the snapshot must either match or be
 * convertible to type parameter `T`, otherwise `DataError.BadType` is
 * returned.
 */
public fun <T> PinnedRef<HandleScope<Context>>.getContextDataFromSnapshotOnce(index: Int): Result<Local<T>, DataError> {
    return run {
        val res = this.castLocal({ sd ->
            v8ContextGetDataFromSnapshotOnce(sd.getCurrentContext(), index)
        }) ?: return Result.Err<Local<T>, DataError>(DataError.noData<T>())
        run {
            val matchVal = res.tryInto()
            when (matchVal) { is Result.Ok<*, *> -> {
                val x = matchVal.okValue()
                Result.Ok<Local<T>, DataError>(x)
            }; is Result.Err<*, *> -> {
                val e = matchVal.errValue()
                Result.Err<Local<T>, DataError>(e.toDataError())
            } }
        }
    }
}

public fun PinnedRef<HandleScope<Context>>.setPromiseHooks(initHook: Local<Function>?, beforeHook: Local<Function>?, afterHook: Local<Function>?, resolveHook: Local<Function>?) {
    run {
        val context = this.getCurrentContext()
        v8ContextSetPromiseHooks(context.asNonNull().asPtr(), (initHook?.let({ v -> v }) ?: nullVal()), (beforeHook?.let({ v -> v }) ?: nullVal()), (afterHook?.let({ v -> v }) ?: nullVal()), (resolveHook?.let({ v -> v }) ?: nullVal()))
    }
}

public fun PinnedRef<HandleScope<Context>>.setContinuationPreservedEmbedderData(data: Local<Value>) {
    run {
        val isolate = this.value.isolate
        v8ContextSetContinuationPreservedEmbedderData(isolate.asPtr(), data)
    }
}

public fun PinnedRef<HandleScope<Context>>.getContinuationPreservedEmbedderData(): Local<Value> =
    this.castLocal({ sd ->
        v8ContextGetContinuationPreservedEmbedderData(sd.getIsolatePtr())
    })!!

/**
 * Returns the host defined options set for currently running script or
 * module, if available.
 */
public fun PinnedRef<HandleScope<Context>>.getCurrentHostDefinedOptions(): Local<Data>? {
    val isolatePtr = this.value.isolate.asPtr()
    return Local.fromRaw(v8IsolateGetCurrentHostDefinedOptions(isolatePtr))
}

public interface ToDataError {
    public fun toDataError(): DataError
}

public fun DataError.toDataError(): DataError = this

public fun Nothing.toDataError(): DataError {
    error("unreachable")
}

public fun <T> PinnedRef<HandleScope<Unit>>.castLocal(f: (ScopeData) -> ConstPtr): Local<T>? {
    val data: ScopeData = ScopeData(context = Cell.new(this.value.context.get()), isolate = this.value.isolate)
    val ptr = f(data)
    return Local.fromRaw(ptr)
}

/**
 * Schedules an exception to be thrown when returning to JavaScript. When
 * an exception has been scheduled it is illegal to invoke any
 * JavaScript operation; the caller must return immediately and only
 * after the exception has been handled does it become legal to invoke
 * JavaScript operations.
 *
 * This function always returns the `undefined` value.
 */
public fun PinnedRef<HandleScope<Unit>>.throwException(exception: Local<Value>): Local<Value> =
    (this.castLocal({ sd ->
        v8IsolateThrowException(sd.getIsolatePtr(), exception)
    }))!!

/**
 * Open a handle passed from V8 in the current scope.
 *
 * # Safety
 *
 * The handle must be rooted in this scope.
 */
public fun <T> PinnedRef<HandleScope<Unit>>.unseal(v: SealedLocal<T>): Local<T> = Local.fromNonNull(v.value)

public fun <C> Pin<HandleScope<C>>.getIsolatePtr(): MutPtr = this.isolate.asPtr()

/**
 * Stack-allocated class which sets the execution context for all operations
 * executed within a local scope. After entering a context, all code compiled
 * and run is compiled and run in this context.
 */
public open class ContextScope<P : ClearCachedContext> internal constructor(
    public var rawHandleScope: io.github.kotlinmania.v8.scope.raw.ContextScope,
    scopeCtorArg: RustMutableReference<PinnedRef<P>>,
) : ScopeInit<ContextScope<P>>, Sealed, Scope<ContextScope<P>>, NewContextScope<ContextScope<P>, ContextScope<P>>, ClearCachedContext, NewDisallowJavascriptExecutionScope<ContextScope<P>, NewScope>, AutoCloseable {
    public var scope: RustMutableReference<PinnedRef<P>> = scopeCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun deref(): PinnedRef<P> = this.scope

    public open fun derefMut(): PinnedRef<P> = this.scope

    public open fun drop() {
        (this.scope).read().first.clearCachedContext()
    }

    public override fun clearCachedContext() {
        (this.scope).read().first.clearCachedContext()
    }

    public companion object {
        public operator fun <P : ClearCachedContext> invoke(
            rawHandleScope: io.github.kotlinmania.v8.scope.raw.ContextScope,
            scope: RustMutableReference<PinnedRef<P>>,
        ): ContextScope<P> = ContextScope<P>(
            rawHandleScope = rawHandleScope,
            scopeCtorArg = scope,
        )

        public fun <P : ClearCachedContext> initStack(storage: Pin<ScopeStorage<ContextScope<P>>>): Pin<ContextScope<P>> = storage.projected()

        public fun <P : ClearCachedContext> deinit(me: ContextScope<P>) {}

        public fun <P : ClearCachedContext> makeNewScope(me: ContextScope<P>, context: Local<Context>): ContextScope<P> where P : ClearCachedContext = ContextScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.ContextScope.new(context), scope = me.scope)

        public fun <NewScope, P : ClearCachedContext> new(param: P, context: Local<Context>, makeNewScopePFn: (P, Local<Context>) -> ContextScope<P>): NewScope {
            if (((param.getIsolatePtr()).rawAddress.toULong() != (v8IsolateGetCurrent()).rawAddress.toULong())) {
                error(("ContextScope").toString() + " and Context do not belong to the same Isolate")
            }
            param.clearCachedContext()
            return makeNewScopePFn(param, context)
        }

        public fun <NewScope, P : ClearCachedContext> makeNewScope(me: ContextScope<P>, onFailure: OnFailure): NewScope where P : ClearCachedContext = PinnedRef.makeNewScope(me.scope, onFailure)
    }
}

public interface NewContextScope<T, out NewScope> : GetIsolate {
    public fun makeNewScope(me: T, context: Local<Context>): NewScope
}

public interface ClearCachedContext {
    public fun clearCachedContext()
}

public fun <P : ClearCachedContext> PinnedRef<P>.clearCachedContext() {
    this.value.clearCachedContext()
}

public fun <C> newContextScopeMakeNewScopePinnedRefHandleScopeC(me: RustMutableReference<PinnedRef<HandleScope<C>>>, context: Local<Context>): ContextScope<HandleScope<Context>> {
    (me).read().value.context.set(null)
    return ContextScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.ContextScope.new(context), scope = castPinnedRefMut<HandleScope<C>, HandleScope<Context>>(me))
}

public fun <C> newContextScopeMakeNewScopePinnedRefCallbackScopeC(me: RustMutableReference<PinnedRef<CallbackScope<C>>>, context: Local<Context>): ContextScope<HandleScope<Context>> = ContextScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.ContextScope.new(context), scope = castPinnedRefMut<CallbackScope<C>, HandleScope<Context>>(me))

// these scopes are crazy. basically we have
// - borrow: the borrow of the scope
// - scope: the scope of the scope. this must be longer than borrow. this is the scope of the handles created from the scope.
// - i: the scope of the inner the `EscapableHandleScope` is made from
// - esc: the scope of the slot that the `EscapableHandleScope` will eventually escape to. this must be longer than i
// - ct: the scope of the context (this is _not_ the same as scope, it can be longer or shorter)
public fun <C> newContextScopeMakeNewScopePinnedRefEscapableHandleScopeC(me: RustMutableReference<PinnedRef<EscapableHandleScope<C>>>, context: Local<Context>): ContextScope<EscapableHandleScope<Context>> = ContextScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.ContextScope.new(context), scope = transmuteWithLayouts<RustMutableReference<PinnedRef<EscapableHandleScope<C>>>, RustMutableReference<PinnedRef<EscapableHandleScope<Context>>>>(me, UnresolvedTypeLayout<RustMutableReference<PinnedRef<EscapableHandleScope<C>>>>(), UnresolvedTypeLayout<RustMutableReference<PinnedRef<EscapableHandleScope<Context>>>>()))

/**
 * A `CallbackScope` can be used to bootstrap a `HandleScope` and
 * `ContextScope` inside a callback function that gets called by V8.
 * Bootstrapping a scope inside a callback is the only valid use case of this
 * type; using it in other places leads to undefined behavior, which is also
 * the reason `CallbackScope.new()` is marked as being an unchecked function.
 *
 * For some callback types, rustyV8 internally creates a scope and passes it
 * as an argument to to embedder callback. Eventually we intend to wrap all
 * callbacks in this fashion, so the embedder would never needs to construct
 * a CallbackScope.
 *
 * A `CallbackScope<Unit>`, without context, can be created from:
 *   - `Isolate`
 *   - `OwnedIsolate`
 *
 * A `CallbackScope`, with context, can be created from:
 *   - `Local<Context>`
 *   - `Local<Message>`
 *   - `Local<Object>`
 *   - `Local<Promise>`
 *   - `Local<SharedArrayBuffer>`
 *   - `FunctionCallbackInfo`
 *   - `PropertyCallbackInfo`
 *   - `PromiseRejectMessage`
 *   - `FastApiCallbackOptions`
 */
public open class CallbackScope<C> internal constructor(
    public var rawHandleScope: io.github.kotlinmania.v8.scope.raw.HandleScope,
    isolateCtorArg: NonNull,
    contextCtorArg: Cell<NonNull?>,
    public var phantom: Unit,
    public var pinned: PhantomPinned,
    public var needsScope: Boolean,
) : ClearCachedContext, AsRef<Isolate>, ScopeInit<CallbackScope<C>>, Sealed, Scope<CallbackScope<C>> {
    public var isolate: NonNull = isolateCtorArg
        internal set

    public var context: Cell<NonNull?> = contextCtorArg
        internal set

    public override fun clearCachedContext() {}

    public open fun asRef(): Isolate = Isolate.fromRawRef(this.isolate)

    public companion object {
        public operator fun <C> invoke(
            rawHandleScope: io.github.kotlinmania.v8.scope.raw.HandleScope,
            isolate: NonNull,
            context: Cell<NonNull?>,
            phantom: Unit,
            pinned: PhantomPinned,
            needsScope: Boolean,
        ): CallbackScope<C> = CallbackScope<C>(
            rawHandleScope = rawHandleScope,
            isolateCtorArg = isolate,
            contextCtorArg = context,
            phantom = phantom,
            pinned = pinned,
            needsScope = needsScope,
        )

        public fun <C> initStack(storage: Pin<ScopeStorage<CallbackScope<C>>>): Pin<CallbackScope<C>> {
            val storageMut = storage.getUncheckedMut()
            val isolate = storageMut.scope.isolate
            if (storageMut.scope.needsScope) {
                run {
                    io.github.kotlinmania.v8.scope.raw.HandleScope.init(storageMut.scope.rawHandleScope, isolate)
                }
            }
            val projected = storageMut.scope
            return Pin.newUnchecked(projected)
        }

        public fun <C> deinit(me: CallbackScope<C>) {
            if (me.needsScope) {
                v8HandleScopeDestruct(me.rawHandleScope)
            }
        }
    }
}

public fun <NewScope, P : NewCallbackScope<P, NewScope>> CallbackScope.Companion.new(param: P, makeNewScopePFn: (P) -> NewScope): ScopeStorage<NewScope> = ScopeStorage.new(makeNewScopePFn(param))

public interface NewCallbackScope<T, out NewScope> : GetIsolate {
    public val NEEDS_SCOPE: Boolean
        get() = false

    public fun getContext(): Local<Context>? = null

    public fun makeNewScope(me: T): NewScope
}

public fun <C> makeNewCallbackScope(isolate: GetIsolate, context: NonNull?): CallbackScope<C> = CallbackScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = NonNull.newUnchecked(isolate.getIsolatePtr()), context = Cell.new(context), phantom = Unit, pinned = PhantomPinned, needsScope = false)

public fun newCallbackScopeMakeNewScopeIsolate(me: Isolate): CallbackScope<Unit> = makeNewCallbackScope(me, null)

public fun newCallbackScopeMakeNewScopeOwnedIsolate(me: OwnedIsolate): CallbackScope<Unit> = makeNewCallbackScope(me, null)

public fun newCallbackScopeMakeNewScopeFunctionCallbackInfo(me: FunctionCallbackInfo): CallbackScope<Context> = makeNewCallbackScope(me, null)

public fun <T> newCallbackScopeMakeNewScopePropertyCallbackInfoT(me: PropertyCallbackInfo<T>): CallbackScope<Context> = makeNewCallbackScope(me, null)

public val NEEDS_SCOPE: Boolean = true

public fun newCallbackScopeMakeNewScopeFastApiCallbackOptions(me: FastApiCallbackOptions): CallbackScope<Context> {
    val isolate = me.getIsolatePtr()
    return CallbackScope(rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit(), isolate = NonNull.newUnchecked(isolate), context = Cell.new(me.getContext().map({ c -> c.asNonNull() })), phantom = Unit, pinned = PhantomPinned, needsScope = FastApiCallbackOptions.NEEDS_SCOPE)
}

public fun Local<Context>.getContext(): Local<Context>? = this

public fun newCallbackScopeMakeNewScopeLocalContext(me: Local<Context>): CallbackScope<Context> = makeNewCallbackScope(me, me.asNonNull())

public fun newCallbackScopeMakeNewScopeLocalMessage(me: Local<Message>): CallbackScope<Context> = makeNewCallbackScope(me, null)

public fun <T : GetIsolate> newCallbackScopeMakeNewScopeT(me: T): CallbackScope<Context> = makeNewCallbackScope(me, null)

public fun newCallbackScopeMakeNewScopePromiseRejectMessage(me: PromiseRejectMessage): CallbackScope<Context> = makeNewCallbackScope(me, null)

public fun CallbackScope<Unit>.asRef(): Pin<HandleScope<Unit>> = transmuteWithLayouts<CallbackScope<Unit>, Pin<HandleScope<Unit>>>(this, UnresolvedTypeLayout<CallbackScope<Unit>>(), UnresolvedTypeLayout<Pin<HandleScope<Unit>>>())

/**
 * An external exception handler.
 */
public open class TryCatch<P> internal constructor(
    public var rawTryCatch: io.github.kotlinmania.v8.scope.raw.TryCatch,
    scopeCtorArg: RustMutableReference<PinnedRef<P>>,
    public var pinned: PhantomPinned,
) : Sealed {
    public var scope: RustMutableReference<PinnedRef<P>> = scopeCtorArg
        internal set

    public companion object {
        public operator fun <P> invoke(
            rawTryCatch: io.github.kotlinmania.v8.scope.raw.TryCatch,
            scope: RustMutableReference<PinnedRef<P>>,
            pinned: PhantomPinned,
        ): TryCatch<P> = TryCatch<P>(
            rawTryCatch = rawTryCatch,
            scopeCtorArg = scope,
            pinned = pinned,
        )

        public fun <NewScope, P> new(param: P, makeNewScopePFn: (P) -> NewScope): ScopeStorage<NewScope> = ScopeStorage.new(makeNewScopePFn(param))
    }
}

public fun <P : GetIsolate> scopeInitInitStackTryCatchP(storage: Pin<ScopeStorage<TryCatch<P>>>): Pin<TryCatch<P>> {
    val storageMut = storage.getUncheckedMut()
    val isolate = NonNull.newUnchecked(storageMut.scope.scope.getIsolatePtr())
    run {
        io.github.kotlinmania.v8.scope.raw.TryCatch.init(storageMut.scope.rawTryCatch, isolate)
    }
    val projected = storageMut.scope
    return Pin.newUnchecked(projected)
}

public fun <P : GetIsolate> scopeInitDeinitTryCatchP(me: TryCatch<P>) {
    v8TryCatchDestruct(me.rawTryCatch)
}

/**
 * Returns true if an exception has been caught by this try/catch block.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.hasCaught(): Boolean = v8TryCatchHasCaught(this.getRaw())

/**
 * For certain types of exceptions, it makes no sense to continue execution.
 *
 * If CanContinue returns false, the correct action is to perform any C++
 * cleanup needed and then return. If CanContinue returns false and
 * HasTerminated returns true, it is possible to call
 * CancelTerminateExecution in order to continue calling into the engine.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.canContinue(): Boolean = v8TryCatchCanContinue(this.getRaw())

/**
 * Returns true if an exception has been caught due to script execution
 * being terminated.
 *
 * There is no JavaScript representation of an execution termination
 * exception. Such exceptions are thrown when the TerminateExecution
 * methods are called to terminate a long-running script.
 *
 * If such an exception has been thrown, HasTerminated will return true,
 * indicating that it is possible to call CancelTerminateExecution in order
 * to continue calling into the engine.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.hasTerminated(): Boolean = v8TryCatchHasTerminated(this.getRaw())

/**
 * Returns true if verbosity is enabled.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.isVerbose(): Boolean = v8TryCatchIsVerbose(this.getRaw())

/**
 * Set verbosity of the external exception handler.
 *
 * By default, exceptions that are caught by an external exception
 * handler are not reported. Call SetVerbose with true on an
 * external exception handler to have exceptions caught by the
 * handler reported as if they were not caught.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.setVerbose(value: Boolean) {
    v8TryCatchSetVerbose(this.getRawMut(), value)
}

/**
 * Set whether or not this TryCatch should capture a Message object
 * which holds source information about where the exception
 * occurred. True by default.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.setCaptureMessage(value: Boolean) {
    v8TryCatchSetCaptureMessage(this.getRawMut(), value)
}

/**
 * Clears any exceptions that may have been caught by this try/catch block.
 * After this method has been called, HasCaught() will return false. Cancels
 * the scheduled exception if it is caught and ReThrow() is not called
 * before.
 *
 * It is not necessary to clear a try/catch block before using it again; if
 * another exception is thrown the previously caught exception will just be
 * overwritten. However, it is often a good idea since it makes it easier
 * to determine which operation threw a given exception.
 */
public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.reset() {
    v8TryCatchReset(this.getRawMut())
}

public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.getRaw(): io.github.kotlinmania.v8.scope.raw.TryCatch = this.value.rawTryCatch

public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.getRawMut(): io.github.kotlinmania.v8.scope.raw.TryCatch = this.value.asMut().getUncheckedMut().rawTryCatch

public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.exception(): Local<Value>? = this.value.scope.asRef().castLocal({ data -> v8TryCatchException(this.getRaw()) })

public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.message(): Local<Message>? = this.value.scope.asRef().castLocal({ data -> v8TryCatchMessage(this.getRaw()) })

public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.rethrow(): Local<Value>? {
    val rawMut = mutPtrFromRustCast(this.getRawMut())
    return this.value.scope.asRef().castLocal({ data -> v8TryCatchReThrow(rawMut) })
}

public fun <P : GetIsolate> PinnedRef<TryCatch<P>>.stackTrace(): Local<Value>? =
    this.value.scope.asRef().castLocal({ data ->
        v8TryCatchStackTrace(this.getRaw(), data.getCurrentContext())
    })

public interface NewTryCatch<T, out NewScope> : GetIsolate {
    public fun makeNewScope(me: T): NewScope
}

public fun <C> newTryCatchMakeNewScopePinnedRefHandleScopeC(me: RustMutableReference<PinnedRef<HandleScope<C>>>): TryCatch<HandleScope<C>> = TryCatch(scope = me, rawTryCatch = io.github.kotlinmania.v8.scope.raw.TryCatch.uninit(), pinned = PhantomPinned)

// the scopes here are:
// - borrow: the scope of the borrow of the scope
// - scope: the scope of the escapable handle scope
// - obj: the scope of the handles created from the escapable handle scope
// - esc: the scope of the slot that the escapable handle scope will eventually escape to. this must be longer than obj
public fun <C> newTryCatchMakeNewScopePinnedRefEscapableHandleScopeC(me: RustMutableReference<PinnedRef<EscapableHandleScope<C>>>): TryCatch<EscapableHandleScope<C>> = TryCatch(scope = me, rawTryCatch = io.github.kotlinmania.v8.scope.raw.TryCatch.uninit(), pinned = PhantomPinned)

public fun <T> newTryCatchMakeNewScopeContextScopeT(me: ContextScope<T>): TryCatch<T> where T : GetIsolate, T : Scope<T>, T : ClearCachedContext = TryCatch(scope = me, rawTryCatch = io.github.kotlinmania.v8.scope.raw.TryCatch.uninit(), pinned = PhantomPinned)

public fun <C> newTryCatchMakeNewScopePinnedRefCallbackScopeC(me: RustMutableReference<PinnedRef<CallbackScope<C>>>): TryCatch<HandleScope<C>> = TryCatch(scope = transmuteWithLayouts<RustMutableReference<PinnedRef<CallbackScope<C>>>, RustMutableReference<PinnedRef<HandleScope<C>>>>(me, UnresolvedTypeLayout<RustMutableReference<PinnedRef<CallbackScope<C>>>>(), UnresolvedTypeLayout<RustMutableReference<PinnedRef<HandleScope<C>>>>()), rawTryCatch = io.github.kotlinmania.v8.scope.raw.TryCatch.uninit(), pinned = PhantomPinned)

public fun <C> newTryCatchMakeNewScopePinnedRefTryCatchHandleScopeC(me: RustMutableReference<PinnedRef<TryCatch<HandleScope<C>>>>): TryCatch<HandleScope<C>> = TryCatch(scope = (me).read().asMutRef().first.getUncheckedMut().scope, rawTryCatch = io.github.kotlinmania.v8.scope.raw.TryCatch.uninit(), pinned = PhantomPinned)

/**
 * A HandleScope which first allocates a handle in the current scope
 * which will be later filled with the escape value.
 */
public open class EscapableHandleScope<C> internal constructor(
    public var rawHandleScope: io.github.kotlinmania.v8.scope.raw.HandleScope,
    isolateCtorArg: NonNull,
    contextCtorArg: Cell<NonNull?>,
    public var phantom: Unit,
    public var pinned: PhantomPinned,
    public var rawEscapeSlot: EscapeSlot?,
) : ClearCachedContext, ScopeInit<EscapableHandleScope<C>>, Sealed, Scope<EscapableHandleScope<C>> {
    public var isolate: NonNull = isolateCtorArg
        internal set

    public var context: Cell<NonNull?> = contextCtorArg
        internal set

    public override fun clearCachedContext() {
        this.context.set(null)
    }

    public companion object {
        public operator fun <C> invoke(
            rawHandleScope: io.github.kotlinmania.v8.scope.raw.HandleScope,
            isolate: NonNull,
            context: Cell<NonNull?>,
            phantom: Unit,
            pinned: PhantomPinned,
            rawEscapeSlot: EscapeSlot?,
        ): EscapableHandleScope<C> = EscapableHandleScope<C>(
            rawHandleScope = rawHandleScope,
            isolateCtorArg = isolate,
            contextCtorArg = context,
            phantom = phantom,
            pinned = pinned,
            rawEscapeSlot = rawEscapeSlot,
        )

        public fun <C> initStack(storage: Pin<ScopeStorage<EscapableHandleScope<C>>>): Pin<EscapableHandleScope<C>> {
            val storageMut = storage.getUncheckedMut()
            run {
                val isolate = storageMut.scope.isolate
                io.github.kotlinmania.v8.scope.raw.HandleScope.init(storageMut.scope.rawHandleScope, isolate)
            }
            val projected = storageMut.scope
            return Pin.newUnchecked(projected)
        }

        public fun <C> deinit(me: EscapableHandleScope<C>) {
            v8HandleScopeDestruct(addrOfMut(me.rawHandleScope))
        }
    }
}

public fun <NewScope, P : NewEscapableHandleScope<P, NewScope>> EscapableHandleScope.Companion.new(scope: P, makeNewScopePFn: (P) -> NewScope): ScopeStorage<NewScope> = ScopeStorage.new(makeNewScopePFn(scope))

/**
 * Pushes the value into the previous scope and returns a handle to it.
 * Cannot be called twice.
 */
public fun <C, T> PinnedRef<EscapableHandleScope<C>>.escape(value: Local<T>): Local<T> {
    val escapeSlot = (this.value.asMut().getUncheckedMut().rawEscapeSlot.take() ?: error("EscapableHandleScope::escape() called twice"))
    return escapeSlot.escape(value)
}

public fun <C> PinnedRef<EscapableHandleScope<C>>.deref(): PinnedRef<HandleScope<C>> = transmuteWithLayouts<PinnedRef<EscapableHandleScope<C>>, PinnedRef<HandleScope<C>>>(this, UnresolvedTypeLayout<PinnedRef<EscapableHandleScope<C>>>(), TransparentTypeLayout(this.fieldLayout, { ptr, layout -> PinnedRef<HandleScope<C>>(ptr, layout) }, { it.value }))

public fun <C> PinnedRef<EscapableHandleScope<C>>.derefMut(): PinnedRef<HandleScope<C>> = transmuteWithLayouts<PinnedRef<EscapableHandleScope<C>>, PinnedRef<HandleScope<C>>>(this, UnresolvedTypeLayout<PinnedRef<EscapableHandleScope<C>>>(), UnresolvedTypeLayout<PinnedRef<HandleScope<C>>>())

public interface NewEscapableHandleScope<T, out NewScope> {
    public fun makeNewScope(me: T): NewScope
}

public fun <C> newEscapableHandleScopeMakeNewScopePinnedRefHandleScopeC(me: RustMutableReference<PinnedRef<HandleScope<C>>>): EscapableHandleScope<C> {
    // Note: the `rawEscapeSlot` field must be initialized _before_ the
    // `rawHandleScope` field, otherwise the escaped local handle ends up
    // inside the `EscapableHandleScope` that's being constructed here,
    // rather than escaping from it.
    val isolate = (me).read().value.isolate
    val rawEscapeSlot = EscapeSlot.new(isolate)
    val rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit()
    return EscapableHandleScope(isolate = isolate, context = Cell.new((me).read().value.context.get()), rawEscapeSlot = rawEscapeSlot, rawHandleScope = rawHandleScope, phantom = Unit, pinned = PhantomPinned)
}

public fun <C> newEscapableHandleScopeMakeNewScopeContextScopeHandleScopeC(me: ContextScope<HandleScope<C>>): EscapableHandleScope<C> = NewEscapableHandleScope.makeNewScope(me.scope)

public fun <C> newEscapableHandleScopeMakeNewScopePinnedRefEscapableHandleScopeC(me: RustMutableReference<PinnedRef<EscapableHandleScope<C>>>): EscapableHandleScope<C> {
    // Note: the `rawEscapeSlot` field must be initialized _before_ the
    // `rawHandleScope` field, otherwise the escaped local handle ends up
    // inside the `EscapableHandleScope` that's being constructed here,
    // rather than escaping from it.
    val isolate = (me).read().value.isolate
    val rawEscapeSlot = EscapeSlot.new(isolate)
    val rawHandleScope = io.github.kotlinmania.v8.scope.raw.HandleScope.uninit()
    return EscapableHandleScope(isolate = isolate, context = Cell.new((me).read().value.context.get()), rawEscapeSlot = rawEscapeSlot, rawHandleScope = rawHandleScope, phantom = Unit, pinned = PhantomPinned)
}

public sealed class OnFailure {
    public data object CrashOnFailure : OnFailure()
    public data object ThrowOnFailure : OnFailure()
    public data object DumpOnFailure : OnFailure()

    public fun rustEquals(other: OnFailure): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        CrashOnFailure -> 0
        ThrowOnFailure -> 1
        DumpOnFailure -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

public open class DisallowJavascriptExecutionScope<P> internal constructor(
    public var raw: io.github.kotlinmania.v8.scope.raw.DisallowJavascriptExecutionScope,
    scopeCtorArg: RustMutableReference<PinnedRef<P>>,
    public var onFailure: OnFailure,
    public var pinned: PhantomPinned,
) {
    public var scope: RustMutableReference<PinnedRef<P>> = scopeCtorArg
        internal set

    public companion object {
        public operator fun <P> invoke(
            raw: io.github.kotlinmania.v8.scope.raw.DisallowJavascriptExecutionScope,
            scope: RustMutableReference<PinnedRef<P>>,
            onFailure: OnFailure,
            pinned: PhantomPinned,
        ): DisallowJavascriptExecutionScope<P> = DisallowJavascriptExecutionScope<P>(
            raw = raw,
            scopeCtorArg = scope,
            onFailure = onFailure,
            pinned = pinned,
        )

        public fun <NewScope, P> new(param: P, onFailure: OnFailure, makeNewScopePFn: (P, OnFailure) -> NewScope): ScopeStorage<NewScope> = ScopeStorage.new(makeNewScopePFn(param, onFailure))
    }
}

public fun <P : GetIsolate> scopeInitInitStackDisallowJavascriptExecutionScopeP(storage: Pin<ScopeStorage<DisallowJavascriptExecutionScope<P>>>): Pin<DisallowJavascriptExecutionScope<P>> {
    // SAFETY: we aren't going to move the raw scope out
    val storageMut = storage.getUncheckedMut()
    val isolate = storageMut.scope.scope.getIsolatePtr()
    val onFailure = storageMut.scope.onFailure
    // SAFETY: calling the raw function, isolate is valid, and the raw scope won't be moved
    return run {
        io.github.kotlinmania.v8.scope.raw.DisallowJavascriptExecutionScope.init(storageMut.scope.raw, NonNull.newUnchecked(isolate), onFailure)
        Pin.newUnchecked(storageMut.scope)
    }
}

public fun <P : GetIsolate> scopeInitDeinitDisallowJavascriptExecutionScopeP(me: DisallowJavascriptExecutionScope<P>) {
    v8DisallowJavascriptExecutionScopeDestruct(me.raw)
}

public interface NewDisallowJavascriptExecutionScope<T, out NewScope> {
    public fun makeNewScope(me: T, onFailure: OnFailure): NewScope
}

public fun <P> newDisallowJavascriptExecutionScopeMakeNewScopePinnedRefP(me: RustMutableReference<PinnedRef<P>>, onFailure: OnFailure): DisallowJavascriptExecutionScope<P> where P : Scope<P>, P : GetIsolate = DisallowJavascriptExecutionScope(raw = io.github.kotlinmania.v8.scope.raw.DisallowJavascriptExecutionScope.uninit(), scope = me, onFailure = onFailure, pinned = PhantomPinned)

public open class AllowJavascriptExecutionScope<P> internal constructor(
    public var raw: io.github.kotlinmania.v8.scope.raw.AllowJavascriptExecutionScope,
    scopeCtorArg: RustMutableReference<PinnedRef<P>>,
    public var pinned: PhantomPinned,
) {
    public var scope: RustMutableReference<PinnedRef<P>> = scopeCtorArg
        internal set

    public companion object {
        public operator fun <P> invoke(
            raw: io.github.kotlinmania.v8.scope.raw.AllowJavascriptExecutionScope,
            scope: RustMutableReference<PinnedRef<P>>,
            pinned: PhantomPinned,
        ): AllowJavascriptExecutionScope<P> = AllowJavascriptExecutionScope<P>(
            raw = raw,
            scopeCtorArg = scope,
            pinned = pinned,
        )

        public fun <NewScope, P> new(param: P, makeNewScopePFn: (P) -> NewScope): ScopeStorage<NewScope> = ScopeStorage.new(makeNewScopePFn(param))
    }
}

public fun <P : GetIsolate> scopeInitInitStackAllowJavascriptExecutionScopeP(storage: Pin<ScopeStorage<AllowJavascriptExecutionScope<P>>>): Pin<AllowJavascriptExecutionScope<P>> {
    val storageMut = storage.getUncheckedMut()
    val isolate = NonNull.newUnchecked(storageMut.scope.scope.getIsolatePtr())
    run {
        io.github.kotlinmania.v8.scope.raw.AllowJavascriptExecutionScope.init(storageMut.scope.raw, isolate)
    }
    val projected = storageMut.scope
    return Pin.newUnchecked(projected)
}

public fun <P : GetIsolate> scopeInitDeinitAllowJavascriptExecutionScopeP(me: AllowJavascriptExecutionScope<P>) {
    v8AllowJavascriptExecutionScopeDestruct(me.raw)
}

public interface NewAllowJavascriptExecutionScope<T, out NewScope> {
    public fun makeNewScope(me: T): NewScope
}

public fun <P> newAllowJavascriptExecutionScopeMakeNewScopePinnedRefP(me: RustMutableReference<PinnedRef<P>>): AllowJavascriptExecutionScope<P> where P : Scope<P>, P : GetIsolate = AllowJavascriptExecutionScope(raw = io.github.kotlinmania.v8.scope.raw.AllowJavascriptExecutionScope.uninit(), scope = me, pinned = PhantomPinned)

public open class PinnedRef<T> internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<Pin<T>> = UnresolvedTypeLayout(),
) {
    public var field0: Pin<T>
        get() = value
        set(v) {
            value = v
        }

    public var value: Pin<T>
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: Pin<T>, fieldLayout: TypeLayout<Pin<T>> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<PinnedRef<T>> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PinnedRef<T>(ptr, layout) }, { it.value })

    public open fun asMutRef(): PinnedRef<T> = PinnedRef(this.value.asMut(), fieldLayout = this.fieldLayout)

    public companion object {
        public operator fun <T> invoke(value: Pin<T>, fieldLayout: TypeLayout<Pin<T>> = UnresolvedTypeLayout()): PinnedRef<T> = PinnedRef<T>(value, fieldLayout)

        public fun <T> fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<Pin<T>> = UnresolvedTypeLayout()): PinnedRef<T> = PinnedRef<T>(fieldStorage, fieldLayout)

        public fun <T> from(value: Pin<T>, fieldLayout: TypeLayout<Pin<T>> = UnresolvedTypeLayout()): PinnedRef<T> = PinnedRef(value, fieldLayout = fieldLayout)
    }
}

public fun <I, O> castPinnedRef(pinned: PinnedRef<I>): PinnedRef<O> = transmuteWithLayouts<PinnedRef<I>, PinnedRef<O>>(pinned, UnresolvedTypeLayout<PinnedRef<I>>(), UnresolvedTypeLayout<PinnedRef<O>>())

public fun <I, O> castPinnedRefMut(pinned: RustMutableReference<PinnedRef<I>>): RustMutableReference<PinnedRef<O>> = transmuteWithLayouts<RustMutableReference<PinnedRef<I>>, RustMutableReference<PinnedRef<O>>>(pinned, UnresolvedTypeLayout<RustMutableReference<PinnedRef<I>>>(), UnresolvedTypeLayout<RustMutableReference<PinnedRef<O>>>())

public fun <P> PinnedRef<P>.getIsolatePtr(): MutPtr where P : GetIsolate = this.value.getIsolatePtr()

public fun <C> PinnedRef<HandleScope<C>>.asRef(): Isolate = Isolate.fromRawRef(this.value.isolate)

public fun <C> PinnedRef<HandleScope<C>>.asMut(): Isolate = Isolate.fromRawRefMut(this.value.asMut().getUncheckedMut().isolate)

public fun <C> PinnedRef<CallbackScope<C>>.asRefIsolate(): Isolate = Isolate.fromRawRef(this.value.isolate)

public fun <C> PinnedRef<CallbackScope<C>>.asMutIsolate(): Isolate = Isolate.fromRawRefMut(this.value.asMut().getUncheckedMut().isolate)

public fun <C> ContextScope<HandleScope<C>>.asRef(): Isolate = Isolate.fromRawRef((this.scope).read().first.isolate)

public fun <C> ContextScope<CallbackScope<C>>.asRefIsolate(): Isolate = Isolate.fromRawRef((this.scope).read().first.isolate)

public fun <C> PinnedRef<EscapableHandleScope<C>>.asRefPinnedRefHandleScopeC(): PinnedRef<HandleScope<C>> = castPinnedRef<EscapableHandleScope<C>, HandleScope<C>>(this)

private const val CALLBACK_SCOPE_TEMPLATE: String = "val var \$scope = { val param = \$param; unsafe { CallbackScope.new(param) } }; val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope;"

private const val SCOPE_TEMPLATE: String = "val var \$scope = HandleScope.new(\$param); val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope;"

private const val SCOPE_WITH_CONTEXT_TEMPLATE: String = "val var \$scope = HandleScope.new(\$param); val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope; val context = v8.Local.new(\$scope, \$context); val \$scope = ContextScope.new(\$scope, context);"

private const val TC_SCOPE_TEMPLATE: String = "val var \$scope = TryCatch.new(\$param); val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope;"

private const val DISALLOW_JAVASCRIPT_EXECUTION_SCOPE_TEMPLATE: String = "val var \$scope = DisallowJavascriptExecutionScope.new(\$param, \$onFailure); val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope;"

private const val ALLOW_JAVASCRIPT_EXECUTION_SCOPE_TEMPLATE: String = "val var \$scope = AllowJavascriptExecutionScope.new(\$param); val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope;"

private const val ESCAPABLE_HANDLE_SCOPE_TEMPLATE: String = "val var \$scope = EscapableHandleScope.new(\$param); val var \$scope = { val scopePinned = unsafe { std.pin.Pin.newUnchecked(\$scope) }; scopePinned.init() }; val \$scope = \$scope;"

public fun callbackScope(scope: String = "", param: String = "", clause: String = ""): String =
    when {
        clause == "unsafe" && scope.isNotEmpty() && param.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param).fold(CALLBACK_SCOPE_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }

/**
 * Creates a pinned `HandleScope` and binds `PinScope` to `$ scope`.
 *
 * ```kotlin
 * scope(scope, isolate)
 * ```
 */

public fun scope(scope: String = "", param: String = ""): String =
    when {
        scope.isNotEmpty() && param.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param).fold(SCOPE_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }

public fun scopeWithContext(scope: String = "", param: String = "", context: String = ""): String =
    when {
        scope.isNotEmpty() && param.isNotEmpty() && context.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param, "\$context" to context).fold(SCOPE_WITH_CONTEXT_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }

public fun tcScope(scope: String = "", param: String = ""): String =
    when {
        scope.isNotEmpty() && param.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param).fold(TC_SCOPE_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }

public fun disallowJavascriptExecutionScope(scope: String = "", param: String = "", onFailure: String = ""): String =
    when {
        scope.isNotEmpty() && param.isNotEmpty() && onFailure.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param, "\$onFailure" to onFailure).fold(DISALLOW_JAVASCRIPT_EXECUTION_SCOPE_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }

public fun allowJavascriptExecutionScope(scope: String = "", param: String = ""): String =
    when {
        scope.isNotEmpty() && param.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param).fold(ALLOW_JAVASCRIPT_EXECUTION_SCOPE_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }

public fun escapableHandleScope(scope: String = "", param: String = ""): String =
    when {
        scope.isNotEmpty() && param.isNotEmpty() -> arrayOf("\$scope" to scope, "\$param" to param).fold(ESCAPABLE_HANDLE_SCOPE_TEMPLATE) { acc0, (k0, v0) -> acc0.replace(k0, v0) }
        else -> ""
    }
