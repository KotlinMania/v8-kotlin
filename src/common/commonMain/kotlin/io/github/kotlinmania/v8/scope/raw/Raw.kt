// port-lint: source scope/raw.rs
package io.github.kotlinmania.v8.scope.raw

import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignOf
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.num.nonzero.NonZeroUsize
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.write
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.OnFailure

public open class Address internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<NonZeroUsize> = UnresolvedTypeLayout(),
) {
    public var field0: NonZeroUsize
        get() = value
        set(v) {
            value = v
        }

    public var value: NonZeroUsize
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: NonZeroUsize, fieldLayout: TypeLayout<NonZeroUsize> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<Address> = TransparentTypeLayout(fieldLayout, { ptr, layout -> Address(ptr, layout) }, { it.value })

    public open fun clone(): Address = Address(value, fieldLayout)

    public companion object {
        public operator fun invoke(value: NonZeroUsize, fieldLayout: TypeLayout<NonZeroUsize> = UnresolvedTypeLayout()): Address = Address(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<NonZeroUsize> = UnresolvedTypeLayout()): Address = Address(fieldStorage, fieldLayout)
    }
}

public open class ContextScope internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout(),
) {
    public var enteredContext: NonNull
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        internal set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(enteredContext: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()) : this(allocateNativeCell(enteredContext, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<ContextScope> = TransparentTypeLayout(fieldLayout, { ptr, layout -> ContextScope(ptr, layout) }, { it.enteredContext })

    public open fun drop() {
        v8ContextExit((this.enteredContext.asPtr()).asConstPtr())
    }

    public companion object {
        public operator fun invoke(enteredContext: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): ContextScope = ContextScope(enteredContext, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): ContextScope = ContextScope(fieldStorage, fieldLayout)

        public fun new(context: Local<Context>, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): ContextScope {
            v8ContextEnter(context)
            return ContextScope(enteredContext = context.asNonNull(), fieldLayout = fieldLayout)
        }
    }
}

public val HANDLE_SCOPE_SIZE: Int = 4

public val HANDLE_SCOPE_SIZE1: Int = 3

public open class HandleScope internal constructor(
    valueCtorArg: List<MaybeUninit<Int>>,
) : AutoCloseable {
    public var value: List<MaybeUninit<Int>> = valueCtorArg
        internal set

    public var field0: List<MaybeUninit<Int>>
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    /**
     * This function is marked unchecked because `init()` must be called exactly
     * once, no more and no less, after creating a `HandleScope` value with
     * `HandleScope.uninit()`.
     */
    public open fun init(isolate: NonNull) {
        val buf = NonNull.from(this).asPtr().cast()
        run {
            v8HandleScopeConstruct(buf, isolate.asPtr())
        }
    }

    public open fun drop() {
        v8HandleScopeDestruct(this)
    }

    public companion object {
        public operator fun invoke(
            value: List<MaybeUninit<Int>>,
        ): HandleScope = HandleScope(
            valueCtorArg = value,
        )

        /**
         * Creates an uninitialized `HandleScope`.
         *
         * This function is marked unchecked because the caller must ensure that the
         * returned value isn't dropped before `init()` has been called.
         */
        public fun uninit(): HandleScope = MaybeUninit.uninit(UnresolvedTypeLayout<HandleScope>()).assumeInit()
    }
}

public open class EscapeSlot internal constructor(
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
        internal set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<EscapeSlot> = TransparentTypeLayout(fieldLayout, { ptr, layout -> EscapeSlot(ptr, layout) }, { it.value })

    public open fun <T> escape(value: Local<T>): Local<T> {
        run {
            check(sizeOf<EscapeSlot>(typeLayoutT = TransparentTypeLayout(this.fieldLayout, { ptr, layout -> EscapeSlot(ptr, layout) }, { it.value })) == sizeOf<Local<T>>(typeLayoutT = UnresolvedTypeLayout<Local<T>>()))
            check(alignOf<EscapeSlot>(typeLayoutT = TransparentTypeLayout(this.fieldLayout, { ptr, layout -> EscapeSlot(ptr, layout) }, { it.value })) == alignOf<Local<T>>(typeLayoutT = UnresolvedTypeLayout<Local<T>>()))
        }
        return run {
            val undefined = Local.fromNonNull(this.value.cast())
            check(undefined.isUndefined())
            val valueAddress = (UnresolvedTypeLayout<Address>()).readNative((((constPtrFromRustCast(value)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)
            write(this.value.asPtr(), valueAddress)
            Local.fromNonNull(this.value.cast())
        }
    }

    public companion object {
        public operator fun invoke(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): EscapeSlot = EscapeSlot(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): EscapeSlot = EscapeSlot(fieldStorage, fieldLayout)

        public fun new(isolate: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): EscapeSlot =
            run {
                val undefined = v8Undefined(isolate.asPtr())
                val local = v8LocalNew(isolate.asPtr(), undefined)
                val slotAddressPtr = (ConstPtr(local.rawAddress, local.rawMeta)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
                val slotAddressNn = NonNull.newUnchecked(slotAddressPtr)
                EscapeSlot(slotAddressNn, fieldLayout = fieldLayout)
            }
    }
}

public open class TryCatch internal constructor(
    valueCtorArg: List<MaybeUninit<Int>>,
) : AutoCloseable {
    public var value: List<MaybeUninit<Int>> = valueCtorArg
        internal set

    public var field0: List<MaybeUninit<Int>>
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    /**
     * This function is marked unchecked because `init()` must be called exactly
     * once, no more and no less, after creating a `TryCatch` value with
     * `TryCatch.uninit()`.
     */
    public open fun init(isolate: NonNull) {
        val buf = NonNull.from(this).cast()
        run {
            v8TryCatchConstruct(buf.asPtr(), isolate.asPtr())
        }
    }

    public open fun drop() {
        v8TryCatchDestruct(this)
    }

    public companion object {
        public operator fun invoke(
            value: List<MaybeUninit<Int>>,
        ): TryCatch = TryCatch(
            valueCtorArg = value,
        )

        /**
         * Creates an uninitialized `TryCatch`.
         *
         * This function is marked unchecked because the caller must ensure that the
         * returned value isn't dropped before `init()` has been called.
         */
        public fun uninit(): TryCatch {
            // SAFETY: All bit patterns are valid, since the struct is made up of MaybeUninit.
            return TryCatch(MaybeUninit.uninit(UnresolvedTypeLayout<TryCatch>()).assumeInit())
        }
    }
}

public open class DisallowJavascriptExecutionScope internal constructor(
    valueCtorArg: List<MaybeUninit<Int>>,
) : AutoCloseable {
    public var value: List<MaybeUninit<Int>> = valueCtorArg
        internal set

    public var field0: List<MaybeUninit<Int>>
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    /**
     * This function is marked unchecked because `init()` must be called exactly
     * once, no more and no less, after creating a
     * `DisallowJavascriptExecutionScope` value with
     * `DisallowJavascriptExecutionScope.uninit()`.
     */
    public open fun init(isolate: NonNull, onFailure: OnFailure) {
        val buf = NonNull.from(this).cast()
        run {
            v8DisallowJavascriptExecutionScopeConstruct(buf.asPtr(), isolate.asPtr(), onFailure)
        }
    }

    public open fun drop() {
        v8DisallowJavascriptExecutionScopeDestruct(this)
    }

    public companion object {
        public operator fun invoke(
            value: List<MaybeUninit<Int>>,
        ): DisallowJavascriptExecutionScope = DisallowJavascriptExecutionScope(
            valueCtorArg = value,
        )

        /**
         * Creates an uninitialized `DisallowJavascriptExecutionScope`.
         *
         * This function is marked unchecked because the caller must ensure that the
         * returned value isn't dropped before `init()` has been called.
         */
        public fun uninit(): DisallowJavascriptExecutionScope {
            // SAFETY: All bit patterns are valid, since the struct is made up of MaybeUninit.
            return DisallowJavascriptExecutionScope(MaybeUninit.uninit(UnresolvedTypeLayout<DisallowJavascriptExecutionScope>()).assumeInit())
        }
    }
}

public open class AllowJavascriptExecutionScope internal constructor(
    valueCtorArg: List<MaybeUninit<Int>>,
) : AutoCloseable {
    public var value: List<MaybeUninit<Int>> = valueCtorArg
        internal set

    public var field0: List<MaybeUninit<Int>>
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    /**
     * This function is marked unchecked because `init()` must be called exactly
     * once, no more and no less, after creating an
     * `AllowJavascriptExecutionScope` value with
     * `AllowJavascriptExecutionScope.uninit()`.
     */
    public open fun init(isolate: NonNull) {
        run {
            val buf = NonNull.from(this).cast()
            v8AllowJavascriptExecutionScopeConstruct(buf.asPtr(), isolate.asPtr())
        }
    }

    public open fun drop() {
        v8AllowJavascriptExecutionScopeDestruct(this)
    }

    public companion object {
        public operator fun invoke(
            value: List<MaybeUninit<Int>>,
        ): AllowJavascriptExecutionScope = AllowJavascriptExecutionScope(
            valueCtorArg = value,
        )

        /**
         * Creates an uninitialized `AllowJavascriptExecutionScope`.
         *
         * This function is marked unchecked because the caller must ensure that the
         * returned value isn't dropped before `init()` has been called.
         */
        public fun uninit(): AllowJavascriptExecutionScope = AllowJavascriptExecutionScope(MaybeUninit.uninit(UnresolvedTypeLayout<AllowJavascriptExecutionScope>()).assumeInit())
    }
}

public expect fun v8IsolateGetCurrent(): MutPtr

public expect fun v8IsolateGetCurrentContext(isolate: MutPtr): ConstPtr

public expect fun v8IsolateGetEnteredOrMicrotaskContext(isolate: MutPtr): ConstPtr

public expect fun v8IsolateThrowException(isolate: MutPtr, exception: ConstPtr): ConstPtr

public expect fun v8IsolateGetDataFromSnapshotOnce(thisRef: MutPtr, index: ULong): ConstPtr

public expect fun v8IsolateGetCurrentHostDefinedOptions(thisRef: MutPtr): ConstPtr

public expect fun v8ContextEnter(thisRef: ConstPtr)

public expect fun v8ContextExit(thisRef: ConstPtr)

public expect fun v8ContextGetDataFromSnapshotOnce(thisRef: ConstPtr, index: ULong): ConstPtr

public expect fun v8ContextSetPromiseHooks(thisRef: ConstPtr, initHook: ConstPtr, beforeHook: ConstPtr, afterHook: ConstPtr, resolveHook: ConstPtr)

public expect fun v8ContextSetContinuationPreservedEmbedderData(thisRef: MutPtr, value: ConstPtr)

public expect fun v8ContextGetContinuationPreservedEmbedderData(thisRef: MutPtr): ConstPtr

public expect fun v8HandleScopeConstruct(buf: MutPtr, isolate: MutPtr)

public expect fun v8HandleScopeDestruct(thisRef: MutPtr)

public expect fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr

public expect fun v8Undefined(isolate: MutPtr): ConstPtr

public expect fun v8TryCatchConstruct(buf: MutPtr, isolate: MutPtr)

public expect fun v8TryCatchDestruct(thisRef: MutPtr)

public expect fun v8TryCatchHasCaught(thisRef: ConstPtr): Boolean

public expect fun v8TryCatchCanContinue(thisRef: ConstPtr): Boolean

public expect fun v8TryCatchHasTerminated(thisRef: ConstPtr): Boolean

public expect fun v8TryCatchIsVerbose(thisRef: ConstPtr): Boolean

public expect fun v8TryCatchSetVerbose(thisRef: MutPtr, value: Boolean)

public expect fun v8TryCatchSetCaptureMessage(thisRef: MutPtr, value: Boolean)

public expect fun v8TryCatchReset(thisRef: MutPtr)

public expect fun v8TryCatchException(thisRef: ConstPtr): ConstPtr

public expect fun v8TryCatchStackTrace(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8TryCatchMessage(thisRef: ConstPtr): ConstPtr

public expect fun v8TryCatchReThrow(thisRef: MutPtr): ConstPtr

public expect fun v8DisallowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr, onFailure: OnFailure)

public expect fun v8DisallowJavascriptExecutionScopeDestruct(thisRef: MutPtr)

public expect fun v8AllowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr)

public expect fun v8AllowJavascriptExecutionScopeDestruct(thisRef: MutPtr)
