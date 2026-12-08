// port-lint: source fast_api.rs
package io.github.kotlinmania.v8.fastapi

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate

public open class CFunction internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<V8Cfunction> = UnresolvedTypeLayout(),
) {
    public var field0: V8Cfunction
        get() = value
        set(v) {
            value = v
        }

    public var value: V8Cfunction
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: V8Cfunction, fieldLayout: TypeLayout<V8Cfunction> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<CFunction> = TransparentTypeLayout(fieldLayout, { ptr, layout -> CFunction(ptr, layout) }, { it.value })

    public open fun clone(): CFunction = CFunction(value, fieldLayout)

    public open fun address(): ConstPtr = this.value.address

    public open fun typeInfo(): CFunctionInfo {
        // SAFETY: We initialize this field with a reference. and
        // the layout of CFunctionInfo is identical to v8CfunctionInfo.
        return (UnresolvedTypeLayout<CFunctionInfo>()).readNative(((constPtrFromRustCast(this.value.typeInfo))).rawAddress)
    }

    public companion object {
        public operator fun invoke(value: V8Cfunction, fieldLayout: TypeLayout<V8Cfunction> = UnresolvedTypeLayout()): CFunction = CFunction(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<V8Cfunction> = UnresolvedTypeLayout()): CFunction = CFunction(fieldStorage, fieldLayout)

        public fun new(address: ConstPtr, typeInfo: CFunctionInfo, fieldLayout: TypeLayout<V8Cfunction> = UnresolvedTypeLayout()): CFunction = CFunction(V8Cfunction(address = address, typeInfo = typeInfo.value), fieldLayout = fieldLayout)
    }
}

public open class CFunctionInfo internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<V8CfunctionInfo> = UnresolvedTypeLayout(),
) {
    public var field0: V8CfunctionInfo
        get() = value
        set(v) {
            value = v
        }

    public var value: V8CfunctionInfo
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: V8CfunctionInfo, fieldLayout: TypeLayout<V8CfunctionInfo> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<CFunctionInfo> = TransparentTypeLayout(fieldLayout, { ptr, layout -> CFunctionInfo(ptr, layout) }, { it.value })

    public companion object {
        public operator fun invoke(value: V8CfunctionInfo, fieldLayout: TypeLayout<V8CfunctionInfo> = UnresolvedTypeLayout()): CFunctionInfo = CFunctionInfo(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<V8CfunctionInfo> = UnresolvedTypeLayout()): CFunctionInfo = CFunctionInfo(fieldStorage, fieldLayout)

        /**
         * Construct a struct to hold a CFunction's type information.
         * |returnInfo| describes the function's return type.
         * |argInfo| is an array of |argCount| CTypeInfos describing the
         *   arguments. Only the last argument may be of the special type
         *   CTypeInfo.kCallbackOptionsType.
         */
        public fun new(returnInfo: CTypeInfo, argInfo: List<CTypeInfo>, repr: Int64Representation, fieldLayout: TypeLayout<V8CfunctionInfo> = UnresolvedTypeLayout()): CFunctionInfo = CFunctionInfo(V8CfunctionInfo(argCount = argInfo.size, argInfo = argInfo.asPtr(), repr = ((repr as Any?) as Int64Representation), returnInfo = returnInfo.value), fieldLayout = fieldLayout)
    }
}

public sealed class Int64Representation(
    public val value: UByte,
) {
    /**
     * Use numbers to represent 64 bit integers.
     */
    public data object Number : Int64Representation(v8CfunctionInfoInt64RepresentationKNumber)
    /**
     * Use BigInts to represent 64 bit integers.
     */
    public data object BigInt : Int64Representation(v8CfunctionInfoInt64RepresentationKBigInt)

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()
}

public open class CTypeInfo internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<V8CtypeInfo> = UnresolvedTypeLayout(),
) {
    public var field0: V8CtypeInfo
        get() = value
        set(v) {
            value = v
        }

    public var value: V8CtypeInfo
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: V8CtypeInfo, fieldLayout: TypeLayout<V8CtypeInfo> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<CTypeInfo> = TransparentTypeLayout(fieldLayout, { ptr, layout -> CTypeInfo(ptr, layout) }, { it.value })

    public open fun clone(): CTypeInfo = CTypeInfo(value, fieldLayout)

    public companion object {
        public operator fun invoke(value: V8CtypeInfo, fieldLayout: TypeLayout<V8CtypeInfo> = UnresolvedTypeLayout()): CTypeInfo = CTypeInfo(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<V8CtypeInfo> = UnresolvedTypeLayout()): CTypeInfo = CTypeInfo(fieldStorage, fieldLayout)

        public fun new(type: Type, flags: Flags, fieldLayout: TypeLayout<V8CtypeInfo> = UnresolvedTypeLayout()): CTypeInfo = CTypeInfo(V8CtypeInfo(type = ((type as Any?) as Type), flags = flags.bits()), fieldLayout = fieldLayout)

        public fun from(t: Type, fieldLayout: TypeLayout<V8CtypeInfo> = UnresolvedTypeLayout()): CTypeInfo = CTypeInfo.new(t, Flags.empty(), fieldLayout = fieldLayout)
    }
}

public sealed class Type(
    public val value: UByte,
) {
    public data object Void : Type(v8CtypeInfoTypeKVoid)
    public data object Bool : Type(v8CtypeInfoTypeKBool)
    public data object Uint8 : Type(v8CtypeInfoTypeKUint8)
    public data object Int32 : Type(v8CtypeInfoTypeKInt32)
    public data object Uint32 : Type(v8CtypeInfoTypeKUint32)
    public data object Int64 : Type(v8CtypeInfoTypeKInt64)
    public data object Uint64 : Type(v8CtypeInfoTypeKUint64)
    public data object Float32 : Type(v8CtypeInfoTypeKFloat32)
    public data object Float64 : Type(v8CtypeInfoTypeKFloat64)
    public data object Pointer : Type(v8CtypeInfoTypeKPointer)
    public data object V8Value : Type(v8CtypeInfoTypeKV8Value)
    public data object SeqOneByteString : Type(v8CtypeInfoTypeKSeqOneByteString)
    public data object ApiObject : Type(v8CtypeInfoTypeKApiObject)
    public data object Any : Type(v8CtypeInfoTypeKAny)
    public data object CallbackOptions : Type(255u.toUByte())

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value.toInt()

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    // const fn since From<T> is not const
    public open fun asInfo(): CTypeInfo = CTypeInfo.new(this, Flags.empty(), fieldLayout = UnresolvedTypeLayout<V8CtypeInfo>())
}

/**
 * A struct which may be passed to a fast call callback, like so
 * ```c
 * void FastMethodWithOptions(int param, FastApiCallbackOptions& options);
 * ```
 */
public open class FastApiCallbackOptions internal constructor(
    isolateCtorArg: MutPtr,
    dataCtorArg: Local<Value>,
) {
    public var isolate: MutPtr = isolateCtorArg
        internal set

    /**
     * The `data` passed to the FunctionTemplate constructor, or `undefined`.
     */
    public var data: Local<Value> = dataCtorArg
        internal set

    public open fun isolateUnchecked(): Isolate = Isolate.fromRawRef(transmuteWithLayouts<MutPtr, NonNull>(this.isolate, UnresolvedTypeLayout<MutPtr>(), UnresolvedTypeLayout<NonNull>()))

    public open fun isolateUncheckedMut(): Isolate = Isolate.fromRawRefMut(transmuteWithLayouts<RustMutableReference<MutPtr>, NonNull>(this.isolate, UnresolvedTypeLayout<RustMutableReference<MutPtr>>(), UnresolvedTypeLayout<NonNull>()))

    public companion object {
        public operator fun invoke(
            isolate: MutPtr,
            data: Local<Value>,
        ): FastApiCallbackOptions = FastApiCallbackOptions(
            isolateCtorArg = isolate,
            dataCtorArg = data,
        )
    }
}

public typealias FastApiOneByteString = V8FastOneByteString

public fun FastApiOneByteString.asBytes(): List<UByte> {
    // Ensure that we never create a null-ptr slice (even a zero-length null-ptr slice
    // is invalid because of Rust's niche packing).
    if (this.data.isNull()) {
        return listOf()
    }
    // SAFETY: The data is guaranteed to be valid for the length of the string.
    return linearSliceView(this.data, this.length.toInt(), PrimitiveLayouts.U8)
}
