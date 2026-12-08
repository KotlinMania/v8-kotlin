// port-lint: source function.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.convert.num.tryFrom
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.handle.SealedLocal
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.scope.CallbackScope
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.scope.callbackScope
import io.github.kotlinmania.v8.scope.scope
import io.github.kotlinmania.v8.script.ScriptOrigin
import io.github.kotlinmania.v8.scriptcompiler.BufferPolicy
import io.github.kotlinmania.v8.scriptcompiler.CachedData
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.UniqueRef
import io.github.kotlinmania.v8.support.mapFnTo

public fun interface FnCallback {
    public operator fun invoke(arg0: ConstPtr)
}

public expect fun v8FunctionNew(context: ConstPtr, callback: FunctionCallback, dataOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType): ConstPtr

public expect fun v8FunctionCall(thisRef: ConstPtr, context: ConstPtr, recv: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr

public expect fun v8FunctionNewInstance(thisRef: ConstPtr, context: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr

public expect fun v8FunctionGetName(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionSetName(thisRef: ConstPtr, name: ConstPtr)

public expect fun v8FunctionGetScriptColumnNumber(thisRef: ConstPtr): Int

public expect fun v8FunctionGetScriptLineNumber(thisRef: ConstPtr): Int

public expect fun v8FunctionScriptId(thisRef: ConstPtr): Int

public expect fun v8FunctionGetScriptOrigin(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionCreateCodeCache(script: ConstPtr): MutPtr

public expect fun v8FunctionCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr

public expect fun v8FunctionCallbackInfoData(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionCallbackInfoThis(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionCallbackInfoNewTarget(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionCallbackInfoIsConstructCall(thisRef: ConstPtr): Boolean

public expect fun v8FunctionCallbackInfoGet(thisRef: ConstPtr, index: Int): ConstPtr

public expect fun v8FunctionCallbackInfoLength(thisRef: ConstPtr): Int

public expect fun v8FunctionCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong

public expect fun v8PropertyCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr

public expect fun v8PropertyCallbackInfoData(thisRef: ConstPtr): ConstPtr

public expect fun v8PropertyCallbackInfoHolder(thisRef: ConstPtr): ConstPtr

public expect fun v8PropertyCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong

public expect fun v8PropertyCallbackInfoShouldThrowOnError(thisRef: ConstPtr): Boolean

public expect fun v8ReturnValueValueSet(thisRef: MutPtr, value: ConstPtr)

public expect fun v8ReturnValueValueSetBool(thisRef: MutPtr, value: Boolean)

public expect fun v8ReturnValueValueSetInt32(thisRef: MutPtr, value: Int)

public expect fun v8ReturnValueValueSetUint32(thisRef: MutPtr, value: UInt)

public expect fun v8ReturnValueValueSetDouble(thisRef: MutPtr, value: Double)

public expect fun v8ReturnValueValueSetNull(thisRef: MutPtr)

public expect fun v8ReturnValueValueSetUndefined(thisRef: MutPtr)

public expect fun v8ReturnValueValueSetEmptyString(thisRef: MutPtr)

public expect fun v8ReturnValueValueGet(thisRef: ConstPtr): ConstPtr

// Ad-libbed - V8 does not document ConstructorBehavior.

/**
 * ConstructorBehavior.Allow creates a regular API function.
 *
 * ConstructorBehavior.Throw creates a "concise" API function, a function
 * without a ".prototype" property, that is somewhat faster to create and has
 * a smaller footprint. Functionally equivalent to ConstructorBehavior.Allow
 * followed by a call to FunctionTemplate.RemovePrototype().
 */
public sealed class ConstructorBehavior {
    public data object Throw : ConstructorBehavior()
    public data object Allow : ConstructorBehavior()

    private fun kmDiscriminant(): Int =
        when (this) {
        Throw -> 0
        Allow -> 1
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

/**
 * Options for marking whether callbacks may trigger JS-observable side
 * effects. Side-effect-free callbacks are allowlisted during debug evaluation
 * with throwOnSideEffect. It applies when calling a Function,
 * FunctionTemplate, or an Accessor callback. For Interceptors, please see
 * PropertyHandlerFlags's kHasNoSideEffect.
 * Callbacks that only cause side effects to the receiver are allowlisted if
 * invoked on receiver objects that are created within the same debug-evaluate
 * call, as these objects are temporary and the side effect does not escape.
 */
public sealed class SideEffectType {
    public data object HasSideEffect : SideEffectType()
    public data object HasNoSideEffect : SideEffectType()
    public data object HasSideEffectToReceiver : SideEffectType()

    private fun kmDiscriminant(): Int =
        when (this) {
        HasSideEffect -> 0
        HasNoSideEffect -> 1
        HasSideEffectToReceiver -> 2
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

public open class RawReturnValue(
    public var value: Int,
) {
    public var field0: Int
        get() = value
        set(v) {
            value = v
        }

    public companion object {
        public fun typeLayout(): TypeLayout<RawReturnValue> =
            object : TypeLayout<RawReturnValue> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 4L
                override fun readNative(addr: Long): RawReturnValue =
                    RawReturnValue(
                        (PrimitiveLayouts.USIZE32).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: RawReturnValue) {
                    (PrimitiveLayouts.USIZE32).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): RawReturnValue =
                    RawReturnValue(
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: RawReturnValue) {
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset, value.value)
                }
            }
    }
}

// Note: the cb scope is required because the ReturnValue object must not
// outlive the FunctionCallbackInfo/PropertyCallbackInfo object from which it
// is derived.
public open class ReturnValue<T>(
    public var field0: RawReturnValue,
    public var field1: Unit,
) {
    public open fun set(value: Local<T>) {
        v8ReturnValueValueSet(this.field0, value.into())
    }

    public open fun setBool(value: Boolean) {
        v8ReturnValueValueSetBool(this.field0, value)
    }

    public open fun setInt32(value: Int) {
        v8ReturnValueValueSetInt32(this.field0, value)
    }

    public open fun setUint32(value: UInt) {
        v8ReturnValueValueSetUint32(this.field0, value)
    }

    public open fun setDouble(value: Double) {
        v8ReturnValueValueSetDouble(this.field0, value)
    }

    public open fun setNull() {
        v8ReturnValueValueSetNull(this.field0)
    }

    public open fun setUndefined() {
        v8ReturnValueValueSetUndefined(this.field0)
    }

    public open fun setEmptyString() {
        v8ReturnValueValueSetEmptyString(this.field0)
    }

    /**
     * Getter. Creates a new Local<> so it comes with a certain performance
     * hit. If the ReturnValue was not yet set, this will return the undefined
     * value.
     */
    public open fun get(scope: PinScope): Local<Value> = scope.castLocal({ v8ReturnValueValueGet(this.field0) }).unwrap()

    public companion object {
        public fun <T> fromPropertyCallbackInfo(info: PropertyCallbackInfo<T>): ReturnValue<T> = ReturnValue(RawReturnValue(v8PropertyCallbackInfoGetReturnValue(info.field0)), Unit)
    }
}

public fun ReturnValue.Companion.fromFunctionCallbackInfo(info: FunctionCallbackInfo): ReturnValue<Value> = ReturnValue(RawReturnValue(v8FunctionCallbackInfoGetReturnValue(info)), Unit)

public fun ReturnValue<Unit>.setBool(value: Boolean) {
    v8ReturnValueValueSetBool(this.field0, value)
}

/**
 * The argument information given to function call callbacks.  This
 * class provides access to information about the context of the call,
 * including the receiver, the number and values of arguments, and
 * the holder of the function.
 */
public open class FunctionCallbackInfo internal constructor(
    valueCtorArg: MutPtr,
) {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    public open fun getIsolatePtr(): MutPtr = v8FunctionCallbackInfoGetIsolate(this)

    public open fun newTarget(): Local<Value> =
        run {
            val ptr = v8FunctionCallbackInfoNewTarget(this)
            val nn = NonNull.newUnchecked(MutPtr(ptr.rawAddress, ptr.rawMeta))
            Local.fromNonNull(nn)
        }

    public open fun thisRef(): Local<Object> =
        run {
            val ptr = v8FunctionCallbackInfoThis(this)
            val nn = NonNull.newUnchecked(MutPtr(ptr.rawAddress, ptr.rawMeta))
            Local.fromNonNull(nn)
        }

    public open fun isConstructCall(): Boolean = v8FunctionCallbackInfoIsConstructCall(this)

    public open fun data(): Local<Value> =
        run {
            val ptr = v8FunctionCallbackInfoData(this)
            val nn = NonNull.newUnchecked(MutPtr(ptr.rawAddress, ptr.rawMeta))
            Local.fromNonNull(nn)
        }

    public open fun length(): Int = v8FunctionCallbackInfoLength(this)

    public open fun get(index: Int): Local<Value> =
        run {
            val ptr = v8FunctionCallbackInfoGet(this, index)
            val nn = NonNull.newUnchecked(MutPtr(ptr.rawAddress, ptr.rawMeta))
            Local.fromNonNull(nn)
        }

    public companion object {
        public fun typeLayout(): TypeLayout<FunctionCallbackInfo> =
            object : TypeLayout<FunctionCallbackInfo> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): FunctionCallbackInfo =
                    FunctionCallbackInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: FunctionCallbackInfo) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): FunctionCallbackInfo =
                    FunctionCallbackInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: FunctionCallbackInfo) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: MutPtr,
        ): FunctionCallbackInfo = FunctionCallbackInfo(
            valueCtorArg = value,
        )
    }
}

public open class RawPropertyCallbackInfo internal constructor(
    valueCtorArg: MutPtr,
) {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    public companion object {
        public fun typeLayout(): TypeLayout<RawPropertyCallbackInfo> =
            object : TypeLayout<RawPropertyCallbackInfo> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): RawPropertyCallbackInfo =
                    RawPropertyCallbackInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: RawPropertyCallbackInfo) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): RawPropertyCallbackInfo =
                    RawPropertyCallbackInfo(
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: RawPropertyCallbackInfo) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: MutPtr,
        ): RawPropertyCallbackInfo = RawPropertyCallbackInfo(
            valueCtorArg = value,
        )
    }
}

/**
 * The information passed to a property callback about the context
 * of the property access.
 */
public open class PropertyCallbackInfo<T>(
    public var field0: RawPropertyCallbackInfo,
    public var field1: Unit,
) {
    public open fun getIsolatePtr(): MutPtr = v8PropertyCallbackInfoGetIsolate(this.field0)

    public companion object
}

public open class FunctionCallbackArguments(
    public var value: FunctionCallbackInfo,
) {
    public var field0: FunctionCallbackInfo
        get() = value
        set(v) {
            value = v
        }

    /**
     * SAFETY: caller must guarantee that no other references to the isolate are
     * accessible. Specifically, if an open CallbackScope or HandleScope exists
     * in the current function, `FunctionCallbackArguments.getIsolate()` should
     * not be called.
     */
    public open fun getIsolate(): Isolate = RustMutableReference(MutPtr((((this.value.getIsolatePtr()).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress), UnresolvedTypeLayout<Isolate>())

    /**
     * For construct calls, this returns the "new.target" value.
     */
    public open fun newTarget(): Local<Value> = this.value.newTarget()

    /**
     * Returns true if this is a construct call, i.e., if the function was
     * called with the `new` operator.
     */
    public open fun isConstructCall(): Boolean = this.value.isConstructCall()

    /**
     * Returns the receiver. This corresponds to the "this" value.
     */
    public open fun thisRef(): Local<Object> = this.value.thisRef()

    /**
     * Returns the data argument specified when creating the callback.
     */
    public open fun data(): Local<Value> = this.value.data()

    /**
     * The number of available arguments.
     */
    public open fun length(): Int = this.value.length()

    /**
     * Accessor for the available arguments. Returns `undefined` if the index is
     * out of bounds.
     */
    public open fun get(i: Int): Local<Value> = this.value.get(i)

    public companion object {
        public fun fromFunctionCallbackInfo(info: FunctionCallbackInfo): FunctionCallbackArguments = FunctionCallbackArguments(info)
    }
}

public open class PropertyCallbackArguments(
    public var value: RawPropertyCallbackInfo,
) {
    public var field0: RawPropertyCallbackInfo
        get() = value
        set(v) {
            value = v
        }

    /**
     * Returns the object in the prototype chain of the receiver that has the
     * interceptor. Suppose you have `x` and its prototype is `y`, and `y`
     * has an interceptor. Then `info.This()` is `x` and `info.Holder()` is `y`.
     * In case the property is installed on the global object the Holder()
     * would return the global proxy.
     */
    public open fun holder(): Local<Object> = Local.fromRaw(v8PropertyCallbackInfoHolder(this.value)).unwrapUnchecked()

    /**
     * Returns the data set in the configuration, i.e., in
     * `NamedPropertyHandlerConfiguration` or
     * `IndexedPropertyHandlerConfiguration.`
     */
    public open fun data(): Local<Value> = Local.fromRaw(v8PropertyCallbackInfoData(this.value)).unwrapUnchecked()

    /**
     * Returns `true` if the intercepted function should throw if an error
     * occurs. Usually, `true` corresponds to `use strict'`.
     *
     * Always `false` when intercepting `Reflect.set()` independent of the
     * language mode.
     */
    public open fun shouldThrowOnError(): Boolean = v8PropertyCallbackInfoShouldThrowOnError(this.value)

    public companion object {
        public fun <T> fromPropertyCallbackInfo(info: PropertyCallbackInfo<T>): PropertyCallbackArguments = PropertyCallbackArguments(info.field0)
    }
}

public fun interface FunctionCallback {
    public operator fun invoke(arg0: ConstPtr)
}

public fun mapFnFromMappingFunctionCallback(): FunctionCallback {
    val f =
        { info: ConstPtr ->
            val info1 = info
            val scope = pin(CallbackScope.new(info1))
            var scope1 = scope.init()
            val args = FunctionCallbackArguments.fromFunctionCallbackInfo(info1)
            val rv = ReturnValue.fromFunctionCallbackInfo(info1)
            (F.get())(scope1, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedGetterCallbackForAccessor {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: ConstPtr)
}

public fun mapFnFromMappingNamedGetterCallbackForAccessor(): NamedGetterCallbackForAccessor {
    val f =
        { key: SealedLocal<Name>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedGetterCallback {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: ConstPtr): Intercepted
}

public fun mapFnFromMappingNamedGetterCallback(): NamedGetterCallback {
    val f =
        { key: SealedLocal<Name>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedQueryCallback {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: ConstPtr): Intercepted
}

public fun mapFnFromMappingNamedQueryCallback(): NamedQueryCallback {
    val f =
        { key: SealedLocal<Name>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedSetterCallbackForAccessor {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: SealedLocal<Value>, arg2: ConstPtr)
}

public fun mapFnFromMappingNamedSetterCallbackForAccessor(): NamedSetterCallbackForAccessor {
    val f =
        { key: SealedLocal<Name>, value: SealedLocal<Value>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val value1 = scope.unseal(value)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, value1, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedSetterCallback {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: SealedLocal<Value>, arg2: ConstPtr): Intercepted
}

public fun mapFnFromMappingNamedSetterCallback(): NamedSetterCallback {
    val f =
        { key: SealedLocal<Name>, value: SealedLocal<Value>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val value1 = scope.unseal(value)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, value1, args, rv)
        }
    return f.toCFn()
}

// Should return an Array in Return Value
public fun interface PropertyEnumeratorCallback {
    public operator fun invoke(arg0: ConstPtr)
}

public fun mapFnFromMappingPropertyEnumeratorCallback(): PropertyEnumeratorCallback {
    val f =
        { info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedDefinerCallback {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: ConstPtr, arg2: ConstPtr): Intercepted
}

public fun mapFnFromMappingNamedDefinerCallback(): NamedDefinerCallback {
    val f =
        { key: SealedLocal<Name>, desc: ConstPtr, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val desc1 = desc
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, desc1, args, rv)
        }
    return f.toCFn()
}

public fun interface NamedDeleterCallback {
    public operator fun invoke(arg0: SealedLocal<Name>, arg1: ConstPtr): Intercepted
}

public fun mapFnFromMappingNamedDeleterCallback(): NamedDeleterCallback {
    val f =
        { key: SealedLocal<Name>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val key1 = scope.unseal(key)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key1, args, rv)
        }
    return f.toCFn()
}

public fun interface IndexedGetterCallback {
    public operator fun invoke(arg0: UInt, arg1: ConstPtr): Intercepted
}

public fun mapFnFromMappingIndexedGetterCallback(): IndexedGetterCallback {
    val f =
        { index: UInt, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, index, args, rv)
        }
    return f.toCFn()
}

public fun interface IndexedQueryCallback {
    public operator fun invoke(arg0: UInt, arg1: ConstPtr): Intercepted
}

public fun mapFnFromMappingIndexedQueryCallback(): IndexedQueryCallback {
    val f =
        { key: UInt, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, key, args, rv)
        }
    return f.toCFn()
}

public fun interface IndexedSetterCallback {
    public operator fun invoke(arg0: UInt, arg1: SealedLocal<Value>, arg2: ConstPtr): Intercepted
}

public fun mapFnFromMappingIndexedSetterCallback(): IndexedSetterCallback {
    val f =
        { index: UInt, value: SealedLocal<Value>, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val value1 = scope.unseal(value)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, index, value1, args, rv)
        }
    return f.toCFn()
}

public fun interface IndexedDefinerCallback {
    public operator fun invoke(arg0: UInt, arg1: ConstPtr, arg2: ConstPtr): Intercepted
}

public fun mapFnFromMappingIndexedDefinerCallback(): IndexedDefinerCallback {
    val f =
        { index: UInt, desc: ConstPtr, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            val desc1 = desc
            (F.get())(scope, index, desc1, args, rv)
        }
    return f.toCFn()
}

public fun interface IndexedDeleterCallback {
    public operator fun invoke(arg0: UInt, arg1: ConstPtr): Intercepted
}

public fun mapFnFromMappingIndexedDeleterCallback(): IndexedDeleterCallback {
    val f =
        { index: UInt, info: ConstPtr ->
            val info1 = info
            callbackScope(scope, info1)
            val args = PropertyCallbackArguments.fromPropertyCallbackInfo(info1)
            val rv = ReturnValue.fromPropertyCallbackInfo(info1)
            (F.get())(scope, index, args, rv)
        }
    return f.toCFn()
}

/**
 * A builder to construct the properties of a Function or FunctionTemplate.
 */
public open class FunctionBuilder<T> internal constructor(
    public var callback: FunctionCallback,
    dataCtorArg: Local<Value>?,
    signatureCtorArg: Local<Signature>?,
    public var length: Int,
    public var constructorBehavior: ConstructorBehavior,
    public var sideEffectType: SideEffectType,
    public var phantom: Unit,
) {
    public var data: Local<Value>? = dataCtorArg
        internal set

    public var signature: Local<Signature>? = signatureCtorArg
        internal set

    /**
     * Set the associated data. The default is no associated data.
     */
    public open fun data(data: Local<Value>): FunctionBuilder<T> {
        this.data = data
        return this
    }

    /**
     * Set the function length. The default is 0.
     */
    public open fun length(length: Int): FunctionBuilder<T> {
        this.length = length
        return this
    }

    /**
     * Set the constructor behavior. The default is ConstructorBehavior.Allow.
     */
    public open fun constructorBehavior(constructorBehavior: ConstructorBehavior): FunctionBuilder<T> {
        this.constructorBehavior = constructorBehavior
        return this
    }

    /**
     * Set the side effect type. The default is SideEffectType.HasSideEffect.
     */
    public open fun sideEffectType(sideEffectType: SideEffectType): FunctionBuilder<T> {
        this.sideEffectType = sideEffectType
        return this
    }

    public companion object {
        public operator fun <T> invoke(
            callback: FunctionCallback,
            data: Local<Value>?,
            signature: Local<Signature>?,
            length: Int,
            constructorBehavior: ConstructorBehavior,
            sideEffectType: SideEffectType,
            phantom: Unit,
        ): FunctionBuilder<T> = FunctionBuilder<T>(
            callback = callback,
            dataCtorArg = data,
            signatureCtorArg = signature,
            length = length,
            constructorBehavior = constructorBehavior,
            sideEffectType = sideEffectType,
            phantom = phantom,
        )

        /**
         * Create a new FunctionBuilder.
         */
        public fun <T> new(callback: MapFnTo<FunctionCallback, DefaultTag>): FunctionBuilder<T> = FunctionBuilder.newRaw(callback.mapFnTo())

        public fun <T> newRaw(callback: FunctionCallback): FunctionBuilder<T> = FunctionBuilder(callback = callback, data = null, signature = null, length = 0, constructorBehavior = ConstructorBehavior.Allow, sideEffectType = SideEffectType.HasSideEffect, phantom = Unit)
    }
}

/**
 * Create the function in the current execution context.
 */
public fun FunctionBuilder<Function>.build(scope: PinScope): Local<Function>? =
    scope.castLocal({ sd ->
        v8FunctionNew(sd.getCurrentContext(), this.callback, (this.data?.let({ p -> p }) ?: nullVal()), this.length, this.constructorBehavior, this.sideEffectType)
    })

/**
 * Create a FunctionBuilder to configure a Function.
 * This is the same as FunctionBuilder::<Function>::new().
 */
public fun Function.Companion.builder(callback: MapFnTo<FunctionCallback, DefaultTag>): FunctionBuilder<Function> = FunctionBuilder.new(callback)

public fun Function.Companion.builderRaw(callback: FunctionCallback): FunctionBuilder<Function> = FunctionBuilder.newRaw(callback)

/**
 * Create a function in the current execution context
 * for a given FunctionCallback.
 */
public fun Function.Companion.new(scope: PinScope, callback: MapFnTo<FunctionCallback, DefaultTag>): Local<Function>? = Function.builder(callback).build(scope)

public fun Function.Companion.newRaw(scope: PinScope, callback: FunctionCallback): Local<Function>? = Function.builderRaw(callback).build(scope)

/**
 * Call a function in a context scope.
 */
public fun Function.call(scope: PinScope, recv: Local<Value>, args: List<Local<Value>>): Local<Value>? {
    val args1 = Local.sliceIntoRaw(args)
    val argc = Int.tryFrom(args1.len()).unwrap()
    val argv = args1.asPtr()
    return scope.castLocal({ sd ->
        v8FunctionCall(this, sd.getCurrentContext(), recv, argc, argv)
    })
}

/**
 * Call a function in a given context.
 */
public fun Function.callWithContext(scope: PinScope<Unit>, context: Local<Context>, recv: Local<Value>, args: List<Local<Value>>): Local<Value>? {
    val args1 = Local.sliceIntoRaw(args)
    val argc = Int.tryFrom(args1.len()).unwrap()
    val argv = args1.asPtr()
    return run {
        val ret = v8FunctionCall(this, context.asNonNull().asPtr(), recv, argc, argv)
        if (ret.isNull()) {
            null
        } else {
            scope.castLocal({ ret })
        }
    }
}

public fun Function.newInstance(scope: PinScope, args: List<Local<Value>>): Local<Object>? {
    val args1 = Local.sliceIntoRaw(args)
    val argc = Int.tryFrom(args1.len()).unwrap()
    val argv = args1.asPtr()
    return scope.castLocal({ sd ->
        v8FunctionNewInstance(this, sd.getCurrentContext(), argc, argv)
    })
}

public fun Function.getName(scope: PinScope): Local<String> = scope.castLocal({ v8FunctionGetName(this) }).unwrap()

public fun Function.setName(name: Local<String>) {
    v8FunctionSetName(this, name)
}

/**
 * Get the (zero-indexed) column number of the function's definition, if available.
 */
public fun Function.getScriptColumnNumber(): UInt? {
    val ret = v8FunctionGetScriptColumnNumber(this)
    return (ret >= 0).thenSome(ret.toUInt())
}

/**
 * Get the (zero-indexed) line number of the function's definition, if available.
 */
public fun Function.getScriptLineNumber(): UInt? {
    val ret = v8FunctionGetScriptLineNumber(this)
    return (ret >= 0).thenSome(ret.toUInt())
}

public fun Function.getScriptOrigin(): ScriptOrigin =
    run {
        val ptr = v8FunctionGetScriptOrigin(this)
        (UnresolvedTypeLayout<ScriptOrigin>()).readNative((ptr).rawAddress)
    }

/**
 * Returns scriptId.
 */
public fun Function.scriptId(): Int = v8FunctionScriptId(this)

/**
 * Creates and returns code cache for the specified unboundScript.
 * This will return nullptr if the script cannot be serialized. The
 * CachedData returned by this function should be owned by the caller.
 */
public fun Function.createCodeCache(): UniqueRef<CachedData>? {
    val codeCache = UniqueRef.tryFromRaw(v8FunctionCreateCodeCache(this))
    if (codeCache != null) {
        val codeCache1 = codeCache
        check(codeCache1.bufferPolicy() == BufferPolicy.BufferOwned)
    }
    return codeCache
}
