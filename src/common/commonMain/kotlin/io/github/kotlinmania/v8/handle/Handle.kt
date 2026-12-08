// port-lint: source handle.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.handle

import io.github.kotlinmania.rustlang.core.borrow.Borrow
import io.github.kotlinmania.rustlang.core.cell.Cell
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.error.Error
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.forget
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asMut
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.Data
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.isolate.IsolateHandle
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.Opaque

public fun interface V8GlobalNewWeakCallbackCallback {
    public operator fun invoke(arg0: ConstPtr)
}

public typealias Input<T> = Local<T>

public expect fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr

public expect fun v8GlobalNew(isolate: MutPtr, data: ConstPtr): ConstPtr

public expect fun v8GlobalNewWeak(isolate: MutPtr, data: ConstPtr, parameter: ConstPtr, callback: V8GlobalNewWeakCallbackCallback): ConstPtr

public expect fun v8GlobalReset(data: ConstPtr)

public expect fun v8WeakCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr

public expect fun v8WeakCallbackInfoGetParameter(thisRef: ConstPtr): MutPtr

public expect fun v8WeakCallbackInfoSetSecondPassCallback(thisRef: ConstPtr, callback: V8GlobalNewWeakCallbackCallback)

public expect fun v8TracedReferenceConstruct(thisRef: MutPtr)

public expect fun v8TracedReferenceDestruct(thisRef: MutPtr)

public expect fun v8TracedReferenceReset(thisRef: MutPtr, isolate: MutPtr, data: MutPtr)

public expect fun v8TracedReferenceGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr

public expect fun v8EternalConstruct(thisRef: MutPtr)

public expect fun v8EternalDestruct(thisRef: MutPtr)

public expect fun v8EternalClear(thisRef: MutPtr)

public expect fun v8EternalGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr

public expect fun v8EternalSet(thisRef: MutPtr, isolate: MutPtr, data: MutPtr)

public expect fun v8EternalIsEmpty(thisRef: ConstPtr): Boolean

/**
 * An object reference managed by the v8 garbage collector.
 *
 * All objects returned from v8 have to be tracked by the garbage
 * collector so that it knows that the objects are still alive.  Also,
 * because the garbage collector may move objects, it is unchecked to
 * point directly to an object.  Instead, all objects are stored in
 * handles which are known by the garbage collector and updated
 * whenever an object moves.  Handles should always be passed by value
 * (except in cases like out-parameters) and they should never be
 * allocated on the heap.
 *
 * There are two types of handles: local and persistent handles.
 *
 * Local handles are light-weight and transient and typically used in
 * local operations.  They are managed by HandleScopes. That means that a
 * HandleScope must exist on the stack when they are created and that they are
 * only valid inside of the `HandleScope` active during their creation.
 * For passing a local handle to an outer `HandleScope`, an
 * `EscapableHandleScope` and its `Escape()` method must be used.
 *
 * Persistent handles can be used when storing objects across several
 * independent operations and have to be explicitly deallocated when they're no
 * longer used.
 *
 * It is safe to extract the object stored in the handle by
 * dereferencing the handle (for instance, to extract the `* Object` from
 * a `Local<Object>`); the value will still be governed by a handle
 * behind the scenes and the same rules apply to these values as to
 * their handles.
 *
 * Note: Local handles in Rusty V8 differ from the V8 C++ API in that they are
 * never empty. In situations where empty handles are needed, use
 * `Option<Local>`.
 */
public open class Local<T>(
    public var field0: NonNull,
    public var field1: Unit,
) : Sealed, ExtendLifetime<T, Local<T>, Local<T>>, Handle<T>, Borrow<T> {
    /**
     * Extend the scope of a `Local` handle to a longer scope.
     *
     * # Safety
     *
     * The caller is responsible for ensuring that the `Local` handle is valid
     * for the longer scope. Incorrect usage can lead to the usage of invalid
     * handles
     *
     * # Example
     *
     * ```ignore
     * let isolate = unchecked { Isolate.fromRawIsolatePtr(isolatePtr) };
     * callbackScope(unchecked scope, isolate);
     * // the scope of the local handle will be tied to the scope of `isolate`,
     * // which, because we've created it from a raw pointer, is only as long as the current function.
     * // the real scope at runtime is
     * // actually the scope of the parent scope. if we can guarantee that the parent scope lives at least as long as
     * // `'o`, it is valid to extend the scope of the local handle to `'o` by using `extendLifetimeUnchecked`.
     * let context = Local.new(scope, contextGlobalHandle);
     *
     * let localLongerLifetime = unchecked { local.extendLifetimeUnchecked::<Local<o, T>>() };
     * ```
     */
    public open fun <O> extendLifetimeUnchecked(extendLifetimeUncheckedFromOFn: (Local<T>) -> O): O where O : ExtendLifetime<T, O, Local<T>> = extendLifetimeUncheckedFromOFn(this)

    public open fun asNonNull(): NonNull = this.field0

    public open fun clone(): Local<T> = Local(this.field0, this.field1)

    public open fun deref(): T = this.field0.asRef()

    /**
     * Attempts to cast the contained type to another,
     * returning an error if the conversion fails.
     *
     * # Examples
     *
     * ```ignore
     * let value: Local<_, Value> = getV8Value();
     *
     * if let Ok(func) = value.tryCast::<Function> {
     *   //
     * }
     * ```
     */
    public open fun <A> tryCast(): Result<Local<A>, Error> = this.tryInto()

    /**
     * Attempts to cast the contained type to another,
     * panicking if the conversion fails.
     *
     * # Example
     *
     * ```ignore
     * let value: Local<_, Value> = getV8Value();
     *
     * let func = value.cast::<Function>();
     * ```
     */
    public open fun <A> cast(): Local<A> = this.tryInto().unwrap()

    public override fun getHandleInfo(): HandleInfo<T> = HandleInfo.new(this.asNonNull(), HandleHost.Scope)

    public open fun borrow(): T = this

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this).hashCode()
        return state
    }

    public companion object {
        public fun <T> extendLifetimeUncheckedFrom(value: Local<T>): Local<T> = Local.fromNonNull(value.asNonNull())

        /**
         * Construct a new Local from an existing Handle.
         */
        public fun <T> new(scope: PinScope<Unit>, handle: Handle<T>): Local<T> {
            val structVal = handle.getHandleInfo()
            val data = structVal.data
            val host = structVal.host
            host.assertMatchIsolate(scope)
            return scope.castLocal({ sd ->
                (v8LocalNew(sd.getIsolatePtr(), (data.cast().asPtr()).asConstPtr())).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
            }).unwrap()
        }

        /**
         * Create a local handle by downcasting from one of its super types.
         * This function is unchecked because the cast is unchecked.
         */
        public fun <T, A> castUnchecked(other: Local<A>): Local<T> = transmuteWithLayouts<Local<A>, Local<T>>(other, UnresolvedTypeLayout<Local<A>>(), UnresolvedTypeLayout<Local<T>>())

        public fun <T> fromRaw(ptr: ConstPtr): Local<T>? = NonNull.new(MutPtr(ptr.rawAddress, ptr.rawMeta))?.let({ nn -> Local.fromNonNull(nn) })

        public fun <T> fromRawUnchecked(ptr: ConstPtr): Local<T> = Local(NonNull.newUnchecked(MutPtr(ptr.rawAddress, ptr.rawMeta)), Unit)

        public fun <T> fromNonNull(nn: NonNull): Local<T> = Local(nn, Unit)

        public fun <T> sliceIntoRaw(slice: List<Local<T>>, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): List<ConstPtr> = (UnresolvedTypeLayout<List<ConstPtr>>()).readNative((((constPtrFromRustCast(slice)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)
    }
}

// this trait exists to allow you to specify the output scope for `Local.extendLifetimeUnchecked`.
// so you can do something like `unchecked ( Local.extendLifetimeUnchecked<Local<T >>(local) )`.
// if it were just a scope parameter, it would be "late bound" and you could not explicitly specify the output scope.
public interface ExtendLifetime<T, SelfType, Input> {
    public fun extendLifetimeUncheckedFrom(value: Input): SelfType
}

/**
 * An object reference that is independent of any handle scope. Where
 * a Local handle only lives as long as the HandleScope in which it was
 * allocated, a global handle remains valid until it is dropped.
 *
 * A global handle contains a reference to a storage cell within
 * the V8 engine which holds an object value and which is updated by
 * the garbage collector whenever the object is moved.
 *
 * You can create a `v8.Local` out of `v8.Global` using
 * `v8.Local.new(scope, globalHandle)`.
 */
public open class Global<T>(
    public var data: NonNull,
    public var isolateHandle: IsolateHandle,
) : Handle<T>, Borrow<T>, AutoCloseable {
    override fun close() {
        this.drop()
    }

    /**
     * Consume this `Global` and return the underlying raw pointer.
     *
     * The returned raw pointer must be converted back into a `Global` by using
     * [Global.fromRaw], otherwise the V8 value referenced by this global
     * handle will be pinned on the V8 heap permanently and never get garbage
     * collected.
     */
    public open fun intoRaw(): NonNull {
        val data = this.data
        forget(this)
        return data
    }

    public override fun open(scope: Isolate): T = this.open(scope)

    public open fun clone(): Global<T> {
        val data = this.data
        val host = this.host
        val isolate = Isolate.fromNonNull(host.getIsolate())
        return Global.newRaw(isolate.asMut(), data)
    }

    public open fun drop() {
        if (this.isolateHandle.getIsolatePtr().isNull()) {
            // This `Global` handle is associated with an `Isolate` that has already
            // been disposed.
        } else {
            // Destroy the storage cell that contains the contents of this Global.
            v8GlobalReset((this.data.cast().asPtr()).asConstPtr())
        }
    }

    public override fun getHandleInfo(): HandleInfo<T> = HandleInfo.new(this.data, (this.isolateHandle).into())

    public open fun borrow(): T {
        val structVal = this.getHandleInfo()
        val data = structVal.data
        val host = structVal.host
        if (host == HandleHost.DisposedIsolate) {
            error("attempt to access Handle hosted by disposed Isolate")
        }
        return data.asPtr()
    }

    public override fun hashCode(): Int {
        var state = 0
        run {
            if (this.isolateHandle.getIsolatePtr().isNull()) {
                error("can't hash Global after its host Isolate has been disposed")
            }
            state = 31 * state + (this.data.asRef()).hashCode()
        }
        return state
    }

    public companion object {
        /**
         * Construct a new Global from an existing Handle.
         */
        public fun <T> new(isolate: Isolate, handle: Handle<T>): Global<T> {
            val structVal = handle.getHandleInfo()
            val data = structVal.data
            val host = structVal.host
            host.assertMatchIsolate(isolate)
            return Global.newRaw((constPtrFromRustCast(isolate)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, data)
        }

        /**
         * Implementation helper function that contains the code that can be shared
         * between `Global.new()` and `Global.clone()`.
         */
        public fun <T> newRaw(isolate: MutPtr, data: NonNull): Global<T> {
            val data1 = data.cast().asPtr()
            return run {
                val data2 = (v8GlobalNew((UnresolvedTypeLayout<Isolate>()).readNative((isolate).rawAddress).asRealPtr(), (data1).asConstPtr())).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
                val data3 = NonNull.newUnchecked(MutPtr(data2.rawAddress, data2.rawMeta))
                val isolateHandle = (UnresolvedTypeLayout<Isolate>()).readNative((isolate).rawAddress).threadSafeHandle()
                Global(data = data3, isolateHandle = isolateHandle)
            }
        }

        /**
         * Converts a raw pointer created with [Global.intoRaw] back to its
         * original `Global`.
         */
        public fun <T> fromRaw(isolate: Isolate, data: NonNull): Global<T> {
            val isolateHandle = isolate.threadSafeHandle()
            return Global(data = data, isolateHandle = isolateHandle)
        }
    }
}

/**
 * An implementation of [Handle] that can be constructed unsafely from a
 * reference.
 */
public open class UnsafeRefHandle<T>(
    public var reference: T,
    public var isolateHandle: IsolateHandle,
) : Handle<T> {
    public override fun getHandleInfo(): HandleInfo<T> = HandleInfo.new(NonNull.from(this.reference), (this.isolateHandle).into())

    public companion object {
        /**
         * Constructs an `UnsafeRefHandle`.
         *
         * # Safety
         *
         * `reference` must be derived from a [Local] or [Global] handle, and its
         * scope must not outlive that handle. Furthermore, `isolate` must be the
         * isolate associated with the handle (for [Local], the current isolate;
         * for [Global], the isolate you would pass to the [Global.open]
         * method).
         */
        public fun <T> new(reference: T, isolate: Isolate): UnsafeRefHandle<T> = UnsafeRefHandle(reference = reference, isolateHandle = isolate.threadSafeHandle())
    }
}

public interface Handle<Data> {
    public fun getHandleInfo(): HandleInfo<Data>

    /**
     * Returns a reference to the V8 heap object that this handle represents.
     * The handle does not get cloned, nor is it converted to a `Local` handle.
     *
     * # Panics
     *
     * This function panics in the following situations:
     * - The handle is not hosted by the specified Isolate.
     * - The Isolate that hosts this handle has been disposed.
     */
    public fun open(isolate: Isolate): Data {
        val structVal = this.getHandleInfo()
        val data = structVal.data
        val host = structVal.host
        host.assertMatchIsolate(isolate)
        return data.asPtr()
    }

    /**
     * Reads the inner value contained in this handle, _without_ verifying that
     * the this handle is hosted by the currently active `Isolate`.
     *
     * # Safety
     *
     * Using a V8 heap object with another `Isolate` than the `Isolate` that
     * hosts it is not permitted under any circumstance. Doing so leads to
     * undefined behavior, likely a crash.
     *
     * # Panics
     *
     * This function panics if the `Isolate` that hosts the handle has been
     * disposed.
     */
    public fun getUnchecked(): Data {
        val structVal = this.getHandleInfo()
        val data = structVal.data
        val host = structVal.host
        if (host == HandleHost.DisposedIsolate) {
            error("attempt to access Handle hosted by disposed Isolate")
        }
        return data.asPtr()
    }
}

public fun <Data, T, Rhs : Handle<Data>> Local<T>.eq(other: Rhs): Boolean {
    val i1 = this.getHandleInfo()
    val i2 = other.getHandleInfo()
    return i1.host.matchHost(i2.host, null) && i1.data.asRef() == i2.data.asRef()
}

public fun <Data, T, Rhs : Handle<Data>> Global<T>.eq(other: Rhs): Boolean {
    val i1 = this.getHandleInfo()
    val i2 = other.getHandleInfo()
    return i1.host.matchHost(i2.host, null) && i1.data.asRef() == i2.data.asRef()
}

public open class HandleInfo<T>(
    public var data: NonNull,
    public var host: HandleHost,
) {
    public open fun clone(): HandleInfo<T> = HandleInfo(data, host)

    public companion object {
        public fun <T> new(data: NonNull, host: HandleHost): HandleInfo<T> = HandleInfo(data = data, host = host)
    }
}

public sealed class HandleHost {
    // Note: the `HandleHost.Scope` variant does not indicate that the handle
    // it applies to is not associated with an `Isolate`. It only means that
    // the handle is a `Local` handle that was unable to provide a pointer to
    // the `Isolate` that hosts it (the handle) and the currently entered
    // scope.
    public data object Scope : HandleHost()
    public class Isolate internal constructor(valueCtorArg: NonNull) : HandleHost() {
        public var value: NonNull = valueCtorArg
            internal set

        public operator fun component1(): NonNull = this.value

        public fun copy(value: NonNull = this.value): Isolate = Isolate(valueCtorArg = value)

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Isolate) return false
            if (this.value != other.value) return false
            return true
        }

        override fun hashCode(): Int = this.value.hashCode()

        public companion object {
            public operator fun invoke(
                value: NonNull,
            ): Isolate = Isolate(
                valueCtorArg = value,
            )
        }
    }
    public data object DisposedIsolate : HandleHost()

    /**
     * Compares two `HandleHost` values, returning `true` if they refer to the
     * same `Isolate`, or `false` if they refer to different isolates.
     *
     * If the caller knows which `Isolate` the currently entered scope (if any)
     * belongs to, it should pass on this information via the second argument
     * (`scopeIsolateOpt`).
     *
     * # Panics
     *
     * This function panics if one of the `HandleHost` values refers to an
     * `Isolate` that has been disposed.
     *
     * # Safety / Bugs
     *
     * The current implementation is a bit too forgiving. If it cannot decide
     * whether two hosts refer to the same `Isolate`, it just returns `true`.
     * Note that this can only happen when the caller does _not_ provide a value
     * for the `scopeIsolateOpt` argument.
     */
    public open fun matchHost(other: HandleHost, scopeIsolateOpt: io.github.kotlinmania.v8.isolate.Isolate?): Boolean {
        val scopeIsolateOptNn = scopeIsolateOpt?.let({ isolate -> NonNull.newUnchecked(isolate.asRealPtr()) })
        return run {
            val matchVal = Triple(this, other, scopeIsolateOptNn)
            when {
                matchVal.first == HandleHost.Scope && matchVal.second == HandleHost.Scope -> true
                matchVal.first is Isolate && matchVal.second is Isolate -> {
                    val (ile1) = matchVal.first as Isolate
                    val (ile2) = matchVal.second as Isolate
                    ile1 == ile2
                }
                matchVal.first == HandleHost.Scope && matchVal.second is Isolate && matchVal.third != null -> {
                    val (ile11) = matchVal.second as Isolate
                    val ile21 = matchVal.third
                    ile11 == ile21
                }
                matchVal.first is Isolate && matchVal.second == HandleHost.Scope && matchVal.third != null -> {
                    val (ile12) = matchVal.first as Isolate
                    val ile22 = matchVal.third
                    ile12 == ile22
                }
                // Note(pisciaureus): If the caller didn't provide a `scopeIsolateOpt`
                // value that works, we can't do a meaningful check. So all we do for now
                // is pretend the Isolates match and hope for the best. This eventually
                // needs to be tightened up.
                matchVal.first == HandleHost.Scope && matchVal.second is Isolate -> true
                matchVal.first is Isolate && matchVal.second == HandleHost.Scope -> true
                // Handles hosted in an Isolate that has been disposed aren't good for
                // anything, even if a pair of handles used to to be hosted in the same
                // now-disposed solate.
                matchVal.first == HandleHost.DisposedIsolate -> {
                    error("attempt to access Handle hosted by disposed Isolate")
                }
                else -> {
                    error("attempt to access Handle hosted by disposed Isolate")
                }
            }
        }
    }

    public open fun assertMatchHost(other: HandleHost, scopeOpt: io.github.kotlinmania.v8.isolate.Isolate?) {
        check(this.matchHost(other, scopeOpt)) { "attempt to use Handle in an Isolate that is not its host" }
    }

    public open fun matchIsolate(isolate: io.github.kotlinmania.v8.isolate.Isolate): Boolean = this.matchHost(isolate.into(), isolate)

    public open fun assertMatchIsolate(isolate: io.github.kotlinmania.v8.isolate.Isolate) {
        this.assertMatchHost(isolate.into(), isolate)
    }

    public open fun getIsolate(): NonNull =
        when (this) {
            HandleHost.Scope -> error("host Isolate for Handle not available")
            is Isolate -> {
                val (ile) = this as Isolate
                ile
            }
            HandleHost.DisposedIsolate -> error("attempt to access disposed Isolate")
        }

    public open fun getIsolateHandle(): IsolateHandle {
        val isolate = Isolate.fromNonNull(this.getIsolate())
        return isolate.threadSafeHandle()
    }

    public companion object {
        public fun from(isolate: io.github.kotlinmania.v8.isolate.Isolate): HandleHost = HandleHost.Isolate(NonNull.newUnchecked(isolate.asRealPtr()))

        public fun from(isolateHandle: IsolateHandle): HandleHost = (NonNull.new(isolateHandle.getIsolatePtr())?.let({ HandleHost.Isolate(it) }) ?: HandleHost.DisposedIsolate)
    }
}

/**
 * An object reference that does not prevent garbage collection for the object,
 * and which allows installing finalization callbacks which will be called
 * after the object has been GC'd.
 *
 * Note that finalization callbacks are tied to the scope of a `Weak<T>`,
 * and will not be called after the `Weak<T>` is dropped.
 *
 * # `Clone`
 *
 * Since finalization callbacks are specific to a `Weak<T>` instance, cloning
 * will create a new object reference without a finalizer, as if created by
 * [Self.new]. You can use [Self.cloneWithFinalizer] to attach a
 * finalization callback to the clone.
 */
public open class Weak<T>(
    public var data: WeakData<T>?,
    public var isolateHandle: IsolateHandle,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    /**
     * Clones this handle and installs a finalizer callback on the clone, as if
     * by calling [Self.withFinalizer].
     *
     * Note that if this handle is empty (its value has already been GC'd), the
     * finalization callback will never run.
     */
    public open fun cloneWithFinalizer(finalizer: (Isolate) -> Unit): Weak<T> = this.cloneRaw(FinalizerCallback.Regular(finalizer))

    /**
     * Clones this handle and installs a guaranteed finalizer callback on the
     * clone, as if by calling [Self.withGuaranteedFinalizer].
     *
     * Note that if this handle is empty (its value has already been GC'd), the
     * finalization callback will never run.
     */
    public open fun cloneWithGuaranteedFinalizer(finalizer: () -> Unit): Weak<T> = this.cloneRaw(FinalizerCallback.Guaranteed(finalizer))

    public open fun cloneRaw(finalizer: FinalizerCallback?): Weak<T> =
        when (val matchVal = this.getPointer()) {
            null -> {
                Weak(data = null, isolateHandle = this.isolateHandle.clone())
            }
            else -> {
                val data = matchVal
                // SAFETY: We're in the isolate's thread, because Weak<T> isn't Send or
                // Sync.
                val isolatePtr = this.isolateHandle.getIsolatePtr()
                if (isolatePtr.isNull()) {
                    error("Isolate was dropped but weak handle wasn't reset.")
                }
                val localStorageL801C6 = AddressableLocal(Isolate.fromRawPtr(isolatePtr), UnresolvedTypeLayout<Isolate>())
                val isolate by localStorageL801C6
                val finalizerId = finalizer?.let({ finalizer1 -> isolate.getFinalizerMapMut().add(finalizer1) })
                Weak.newRaw(RustMutableReference(localStorageL801C6.asMutPtr(), localStorageL801C6.layout), data, finalizerId)
            }
        }

    /**
     * Consume this `Weak` handle and return the underlying raw pointer, or
     * `None` if the value has been GC'd.
     *
     * The return value can be converted back into a `Weak` by using
     * [Weak.fromRaw]. Note that `Weak` allocates some memory, and if this
     * method returns `Some`, the pointer must be converted back into a `Weak`
     * for it to be freed.
     *
     * Note that this method might return `Some` even after the V8 value has been
     * GC'd.
     */
    public open fun intoRaw(): NonNull? =
        when (val matchVal = this.data.also { this.data = null }) {
            null -> {
                null
            }
            else -> {
                val data = matchVal
                val hasFinalizer =
                    when (val matchVal1 = data.finalizerId) {
                        null -> {
                            false
                        }
                        else -> {
                            val finalizerId = matchVal1
                            // SAFETY: We're in the isolate's thread because Weak isn't Send or Sync
                            val isolatePtr = this.isolateHandle.getIsolatePtr()
                            if (isolatePtr.isNull()) {
                                // Disposed isolates have no finalizers.
                                false
                            } else {
                                val isolate = Isolate.fromRawPtr(isolatePtr)
                                isolate.getFinalizerMap().map.containsKey(finalizerId)
                            }
                        }
                    }
                if (data.pointer.get() == null && !hasFinalizer) {
                    // If the pointer is None and we're not waiting for the second pass,
                    // drop the box and return None.
                    null
                } else {
                    check(!data.weakDropped.get())
                    NonNull.newUnchecked(Box.intoRaw(data))
                }
            }
        }

    public open fun getPointer(): NonNull? =
        when (val matchVal = this.data) {
            null -> {
                null
            }
            else -> {
                val data = matchVal
                // It seems like when the isolate is dropped, even the first pass callback
                // might not be called.
                if ((this.isolateHandle.getIsolatePtr()).isNull()) {
                    null
                } else {
                    data.pointer.get()
                }
            }
        }

    public open fun isEmpty(): Boolean = this.getPointer() == null

    public open fun toGlobal(isolate: Isolate): Global<T>? =
        when (val matchVal = this.getPointer()) {
            null -> {
                null
            }
            else -> {
                val data = matchVal
                val handleHost: HandleHost = (this.isolateHandle).into()
                handleHost.assertMatchIsolate(isolate)
                Global.newRaw(isolate, data)
            }
        }

    public open fun toLocal(scope: PinScope<Unit>): Local<T>? =
        when (val matchVal = this.getPointer()) {
            null -> {
                null
            }
            else -> {
                val data = matchVal
                val handleHost: HandleHost = (this.isolateHandle).into()
                handleHost.assertMatchIsolate(scope)
                val local =
                    scope.castLocal({ sd ->
                        (v8LocalNew(sd.getIsolatePtr(), data.cast().asPtr())).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
                    })
                local.unwrap()
            }
        }

    public open fun clone(): Weak<T> = this.cloneRaw(null)

    public open fun drop() {
        // Returns whether the finalizer existed.
        val removeFinalizer =
            closure@{ finalizerId: FinalizerId? ->
                if (finalizerId != null) {
                    val finalizerId1 = finalizerId
                    // SAFETY: We're in the isolate's thread because `Weak` isn't Send or Sync.
                    val isolatePtr = this.isolateHandle.getIsolatePtr()
                    if (!isolatePtr.isNull()) {
                        val isolate = Isolate.fromRawPtr(isolatePtr)
                        val finalizer = isolate.getFinalizerMapMut().map.remove(finalizerId1)
                        return@closure finalizer != null
                    }
                }
                false
            }
        when (val matchVal1 = this.getPointer()) {
            null -> {
                when (val matchVal = this.data.also { this.data = null }) {
                    null -> {}
                    else -> {
                        val weakData = matchVal
                        // The second pass callback removes the finalizer, so if there is one,
                        // the second pass hasn't yet run, and WeakData will have to be alive.
                        // In that case we leak the WeakData but remove the finalizer.
                        if (removeFinalizer(weakData.finalizerId)) {
                            weakData.weakDropped.set(true)
                            Box.leak(weakData)
                        }
                    }
                }
            }
            else -> {
                val data = matchVal1
                // If the pointer is not None, the first pass callback hasn't been
                // called yet, and resetting will prevent it from being called.
                v8GlobalReset(data.cast().asPtr())
                removeFinalizer(this.data!!.finalizerId)
            }
        }
    }

    public companion object {
        public fun <T> new(isolate: Isolate, handle: Handle<T>): Weak<T> {
            val structVal = handle.getHandleInfo()
            val data = structVal.data
            val host = structVal.host
            host.assertMatchIsolate(isolate)
            return Weak.newRaw(isolate, data, null)
        }

        /**
         * Create a weak handle with a finalization callback installed.
         *
         * There is no guarantee as to *when* or even *if* the finalization callback
         * will be invoked. The invocation is performed solely on a best effort
         * basis. GC-based finalization should *not* be relied upon for any critical
         * form of resource management! Consider using
         * [Self.withGuaranteedFinalizer] instead.
         *
         * The callback does not have access to the inner value, because it has
         * already been collected by the time it runs.
         */
        public fun <T> withFinalizer(isolate: Isolate, handle: Handle<T>, finalizer: (Isolate) -> Unit): Weak<T> {
            val structVal = handle.getHandleInfo()
            val data = structVal.data
            val host = structVal.host
            host.assertMatchIsolate(isolate)
            val finalizerId = isolate.getFinalizerMapMut().add(FinalizerCallback.Regular(finalizer))
            return Weak.newRaw(isolate, data, finalizerId)
        }

        /**
         * Create a weak handle with a finalization callback installed, which is
         * guaranteed to run at some point.
         *
         * Unlike [Self.withFinalizer], whose finalization callbacks are not
         * guaranteed to run, this method is guaranteed to be called before the
         * isolate is destroyed. It can therefore be used for critical resource
         * management. Note that other than that, there is still no guarantee as to
         * *when* the callback will be called.
         *
         * Unlike regular finalizers, guaranteed finalizers aren't passed a mutable
         * [Isolate] reference, since they might be called when the isolate is
         * being destroyed, at which point it might be no longer valid to use.
         * Accessing the isolate (with unchecked code) from the finalizer callback is
         * therefore unsound, unless you prove the isolate is not being destroyed.
         */
        public fun <T> withGuaranteedFinalizer(isolate: Isolate, handle: Handle<T>, finalizer: () -> Unit): Weak<T> {
            val structVal = handle.getHandleInfo()
            val data = structVal.data
            val host = structVal.host
            host.assertMatchIsolate(isolate)
            val finalizerId = isolate.getFinalizerMapMut().add(FinalizerCallback.Guaranteed(finalizer))
            return Weak.newRaw(isolate, data, finalizerId)
        }

        public fun <T> newRaw(isolate: MutPtr, data: NonNull, finalizerId: FinalizerId?): Weak<T> {
            val weakData = WeakData(pointer = Cell.default(), finalizerId = finalizerId, weakDropped = Cell.new(false))
            val data1 = data.cast().asPtr()
            val data2 = v8GlobalNewWeak((UnresolvedTypeLayout<Isolate>()).readNative((isolate).rawAddress).asRealPtr(), (data1).asConstPtr(), (constPtrFromRustCast(weakData.deref())).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, Weak::firstPassCallback)
            weakData.pointer.set(NonNull.newUnchecked(MutPtr(data2.rawAddress, data2.rawMeta)))
            return Weak(data = weakData, isolateHandle = (UnresolvedTypeLayout<Isolate>()).readNative((isolate).rawAddress).threadSafeHandle())
        }

        /**
         * Creates a new empty handle, identical to one for an object that has
         * already been GC'd.
         */
        public fun <T> empty(isolate: Isolate): Weak<T> = Weak(data = null, isolateHandle = isolate.threadSafeHandle())

        /**
         * Converts an optional raw pointer created with [Weak.intoRaw] back to
         * its original `Weak`.
         *
         * This method is called with `Some`, the pointer is invalidated and it
         * cannot be used with this method again. Additionally, it is unsound to call
         * this method with an isolate other than that in which the original `Weak`
         * was created.
         */
        public fun <T> fromRaw(isolate: Isolate, data: NonNull?): Weak<T> = Weak(data = data?.let({ raw -> Box.fromRaw(raw.cast().asPtr()) }), isolateHandle = isolate.threadSafeHandle())

        // Finalization callbacks.
        public fun <T> firstPassCallback(wci: ConstPtr, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()) {
            // SAFETY: If this callback is called, then the weak handle hasn't been
            // reset, which means the `Weak` instance which owns the pinned box that the
            // parameter points to hasn't been dropped.
            val weakData =
                run {
                    val ptr = v8WeakCallbackInfoGetParameter(wci)
                    (UnresolvedTypeLayout<WeakData<T>>()).readNative(((MutPtr(ptr.rawAddress, ptr.rawMeta))).rawAddress)
                }
            val data = weakData.pointer.take()!!
            run {
                v8GlobalReset(data.cast().asPtr())
            }
            // Only set the second pass callback if there could be a finalizer.
            if (weakData.finalizerId != null) {
                run {
                    v8WeakCallbackInfoSetSecondPassCallback(wci, Weak::secondPassCallback)
                }
            }
        }

        public fun <T> secondPassCallback(wci: ConstPtr, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()) {
            // SAFETY: This callback is guaranteed by V8 to be called in the isolate's
            // thread before the isolate is disposed.
            val isolate = v8WeakCallbackInfoGetIsolate(wci)
            // SAFETY: This callback might be called well after the first pass callback,
            // which means the corresponding Weak might have been dropped. In Weak's
            // Drop impl we make sure that if the second pass callback hasn't yet run, the
            // Holder<WeakData<T>> is leaked, so it will still be alive by the time this
            // callback is called.
            val weakData =
                run {
                    val ptr = v8WeakCallbackInfoGetParameter(wci)
                    (UnresolvedTypeLayout<WeakData<T>>()).readNative(((MutPtr(ptr.rawAddress, ptr.rawMeta))).rawAddress)
                }
            val isolate1 = Isolate.fromRawPtr(isolate)
            val finalizer: FinalizerCallback? = run {
                val finalizerId = weakData.finalizerId!!
                isolate1.getFinalizerMapMut().map.remove(finalizerId)
            }
            if (weakData.weakDropped.get()) {
                // SAFETY: If weakDropped is true, the corresponding Weak has been dropped,
                // so it's safe to take ownership of the Holder<WeakData<T>> and drop it.
                Box.fromRaw((constPtrFromRustCast(weakData)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
            }
            when (finalizer) {
                is FinalizerCallback.Regular -> {
                    val (finalizer1) = finalizer as FinalizerCallback.Regular
                    finalizer1(isolate1)
                }
                is FinalizerCallback.Guaranteed -> {
                    val (finalizer2) = finalizer as FinalizerCallback.Guaranteed
                    finalizer2()
                }
                null -> {}
            }
        }
    }
}

public fun <Data, T, Rhs : Handle<Data>> Weak<T>.eq(other: Rhs): Boolean {
    val structVal = other.getHandleInfo()
    val otherData = structVal.data
    val otherHost = structVal.host
    val selfHost: HandleHost = (this.isolateHandle).into()
    return if (!selfHost.matchHost(otherHost, null)) {
        false
    } else when (val matchVal = this.getPointer()) {
        null -> {
            false
        }
        else -> {
            val selfData = matchVal
            selfData.asRef() == otherData.asRef()
        }
    }
}

public fun <T, T2> Weak<T>.eq(other: Weak<T2>): Boolean {
    val selfHost: HandleHost = (this.isolateHandle).into()
    val otherHost: HandleHost = (other.isolateHandle).into()
    if (!selfHost.matchHost(otherHost, null)) {
        return false
    }
    return run {
        val matchVal = Pair(this.getPointer(), other.getPointer())
        when {
            matchVal.first != null && matchVal.second != null -> {
                val selfData = matchVal.first
                val otherData = matchVal.second
                selfData.asRef() == otherData.asRef()
            }
            matchVal.first == null && matchVal.second == null -> true
            else -> false
        }
    }
}

/**
 * The inner mechanism behind [Weak] and finalizations.
 *
 * This struct is heap-allocated and will not move until it's dropped, so it
 * can be accessed by the finalization callbacks by creating a shared reference
 * from a pointer. The fields are wrapped in [Cell] so they are modifiable by
 * both the [Weak] and the finalization callbacks.
 */
public open class WeakData<T> internal constructor(
    pointerCtorArg: Cell<NonNull?>,
    public var finalizerId: FinalizerId?,
    weakDroppedCtorArg: Cell<Boolean>,
) {
    public var pointer: Cell<NonNull?> = pointerCtorArg
        internal set

    public var weakDropped: Cell<Boolean> = weakDroppedCtorArg
        internal set

    public open fun fmt(f: StringBuilder) {
        DebugStruct(f, "WeakData").field("pointer", this.pointer).finishNonExhaustive()
    }

    public companion object {
        public operator fun <T> invoke(
            pointer: Cell<NonNull?>,
            finalizerId: FinalizerId?,
            weakDropped: Cell<Boolean>,
        ): WeakData<T> = WeakData<T>(
            pointerCtorArg = pointer,
            finalizerId = finalizerId,
            weakDroppedCtorArg = weakDropped,
        )
    }
}

public open class WeakCallbackInfo(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

public typealias FinalizerId = Int

public sealed class FinalizerCallback {
    public data class Regular(public var value: (Isolate) -> Unit) : FinalizerCallback()
    public data class Guaranteed(public var value: () -> Unit) : FinalizerCallback()
}

public open class FinalizerMap(
    public var map: MutableMap<FinalizerId, FinalizerCallback>,
    public var nextId: FinalizerId,
) {
    public open fun add(finalizer: FinalizerCallback): FinalizerId {
        val id = this.nextId
        // Note: Overflow.
        this.nextId += 1
        this.map.put(id, finalizer)
        return id
    }

    public open fun drain(): Any = this.map.drain().map({ (_, finalizer) -> finalizer })

    public companion object
}

/**
 * A traced handle without destructor that clears the handle. The embedder needs
 * to ensure that the handle is not accessed once the V8 object has been
 * reclaimed. For more details see BasicTracedReference.
 */
public open class TracedReference<T>(
    public var data: UByteArray,
    public var phantom: Unit,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun get(scope: PinScope<Unit>): Local<T>? =
        scope.castLocal({ sd ->
            (v8TracedReferenceGet((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, sd.getIsolatePtr())).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        })

    /**
     * Always resets the reference. Creates a new reference from `other` if it is
     * non-empty.
     */
    public open fun reset(scope: PinScope<Unit>, data: Local<T>?) {
        run {
            v8TracedReferenceReset((mutPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, scope.getIsolatePtr(), run { val optRecv1 = data; val optDefault1 = MutPtr(0L); if (optRecv1 != null) optRecv1.let({ h -> h.asNonNull().asPtr() }) else optDefault1 }.cast())
        }
    }

    public open fun drop() {
        run {
            v8TracedReferenceDestruct((mutPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        }
    }

    public companion object {
        /**
         * An empty TracedReference without storage cell.
         */
        public fun <T> empty(): TracedReference<T> {
            val thisRef = MaybeUninit.uninit(PrimitiveLayouts.U8)
            return run {
                v8TracedReferenceConstruct(mutPtrFromRustCast(thisRef.asMutPtr()))
                thisRef.assumeInit()
            }
        }

        /**
         * Construct a TracedReference from a Local.
         *
         * A new storage cell is created pointing to the same object.
         */
        public fun <T> new(scope: PinScope<Unit>, data: Local<T>): TracedReference<T> {
            val thisRef = TracedReference.empty()
            thisRef.reset(scope, data)
            return thisRef
        }
    }
}

/**
 * Eternal handles are set-once handles that live for the scope of the isolate.
 */
public open class Eternal<T>(
    public var data: UByteArray,
    public var phantom: Unit,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun clear() {
        run {
            v8EternalClear((constPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        }
    }

    public open fun set(scope: PinScope<Unit>, data: Local<T>) {
        run {
            v8EternalSet((constPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, scope.getIsolatePtr(), data.asNonNull().asPtr().cast())
        }
    }

    public open fun get(scope: PinScope<Unit>): Local<T>? =
        scope.castLocal({ sd ->
            (v8EternalGet((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, sd.getIsolatePtr())).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        })

    public open fun isEmpty(): Boolean = v8EternalIsEmpty((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })

    public open fun drop() {
        run {
            v8EternalDestruct((mutPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        }
    }

    public companion object {
        public fun <T> empty(): Eternal<T> {
            val thisRef = MaybeUninit.uninit(PrimitiveLayouts.U8)
            return run {
                v8EternalConstruct(mutPtrFromRustCast(thisRef.asMutPtr()))
                thisRef.assumeInit()
            }
        }
    }
}

/**
 * A Local<T> passed from V8 without an inherent scope.
 * The value must be "unsealed" with Scope.unseal to bind
 * it to a scope.
 */
public open class SealedLocal<T> internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout(),
) {
    public var field0: NonNull
        get() = value
        set(v) {
            value = v
        }

    public var value: NonNull
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<SealedLocal<T>> = TransparentTypeLayout(fieldLayout, { ptr, layout -> SealedLocal<T>(ptr, layout) }, { it.value })

    public companion object {
        public operator fun <T> invoke(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): SealedLocal<T> = SealedLocal<T>(value, fieldLayout)

        public fun <T> fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): SealedLocal<T> = SealedLocal<T>(fieldStorage, fieldLayout)
    }
}
