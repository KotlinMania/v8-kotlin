// port-lint: source string.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.string

import io.github.kotlinmania.rustlang.core.alloc.layout.Layout
import io.github.kotlinmania.rustlang.core.char.methods.isAscii
import io.github.kotlinmania.rustlang.core.cmp.min
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.linearMutSliceView
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.sliceFromRawPartsMut
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.String
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.SizeT
import io.github.kotlinmania.v8.v8StringKMaxLength

public fun interface V8StringNewExternalOneByteFreeCallback {
    public operator fun invoke(arg0: MutPtr, arg1: SizeT)
}

public fun interface NewExternalOnebyteRawDestructorCallback {
    public operator fun invoke(arg0: MutPtr, arg1: ULong)
}

public expect fun v8StringEmpty(isolate: MutPtr): ConstPtr

public expect fun v8StringNewFromUtf8(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr

public expect fun v8StringNewFromOneByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr

public expect fun v8StringNewFromTwoByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr

public expect fun v8StringLength(thisRef: ConstPtr): Int

public expect fun v8StringUtf8Length(thisRef: ConstPtr, isolate: MutPtr): Int

public expect fun v8StringWriteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int)

public expect fun v8StringWriteOneByteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int)

public expect fun v8StringWriteUtf8V2(thisRef: ConstPtr, isolate: MutPtr, buffer: MutPtr, capacity: SizeT, flags: Int, processedCharactersReturn: MutPtr): Int

public expect fun v8StringGetExternalStringResource(thisRef: ConstPtr): MutPtr

public expect fun v8StringGetExternalStringResourceBase(thisRef: ConstPtr, encoding: MutPtr): MutPtr

public expect fun v8StringNewExternalOneByteConst(isolate: MutPtr, onebyteConst: ConstPtr): ConstPtr

public expect fun v8StringNewExternalOneByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr

public expect fun v8StringNewExternalOneByte(isolate: MutPtr, buffer: MutPtr, length: SizeT, free: V8StringNewExternalOneByteFreeCallback): ConstPtr

public expect fun v8StringNewExternalTwoByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr

public expect fun v8StringIsExternal(thisRef: ConstPtr): Boolean

public expect fun v8StringIsExternalOneByte(thisRef: ConstPtr): Boolean

public expect fun v8StringIsExternalTwoByte(thisRef: ConstPtr): Boolean

public expect fun v8StringIsOneByte(thisRef: ConstPtr): Boolean

public expect fun v8StringContainsOnlyOneByte(thisRef: ConstPtr): Boolean

public expect fun v8ExternalOneByteStringResourceData(thisRef: ConstPtr): ConstPtr

public expect fun v8ExternalOneByteStringResourceLength(thisRef: ConstPtr): SizeT

public expect fun v8StringValueViewConstruct(buf: MutPtr, isolate: MutPtr, string: ConstPtr)

public expect fun v8StringValueViewDestruct(thisRef: MutPtr)

public expect fun v8StringValueViewIsOneByte(thisRef: ConstPtr): Boolean

public expect fun v8StringValueViewData(thisRef: ConstPtr): ConstPtr

public expect fun v8StringValueViewLength(thisRef: ConstPtr): Int

public sealed class Encoding(
    public val value: Int,
) {
    public data object Unknown : Encoding(0x1)
    public data object TwoByte : Encoding(0x2)
    public data object OneByte : Encoding(0x8)

    public fun rustEquals(other: Encoding): Boolean = this == other

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()
}

public open class ExternalStringResource(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

public open class ExternalStringResourceBase(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

/**
 * An external, one-byte string resource.
 * This corresponds with `v8.String.ExternalOneByteStringResource`.
 *
 * Note: The data contained in a one-byte string resource is guaranteed to be
 * Latin-1 data. It is not safe to assume that it is valid UTF-8, as Latin-1
 * only has commonality with UTF-8 in the ASCII range and differs beyond that.
 */
public open class ExternalOneByteStringResource(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    /**
     * Returns a pointer to the data owned by this resource.
     * This pointer is valid as long as the resource is alive.
     * The data is guaranteed to be Latin-1.
     */
    public open fun data(): ConstPtr = v8ExternalOneByteStringResourceData(this)

    /**
     * Returns the length of the data owned by this resource.
     */
    public open fun length(): Int = (v8ExternalOneByteStringResourceLength(this)).toInt()

    /**
     * Returns the data owned by this resource as a string slice.
     * The data is guaranteed to be Latin-1.
     */
    public open fun asBytes(): List<UByte> {
        val len = this.length()
        return if (len == 0) {
            listOf()
        } else {
            // SAFETY: We know this is Latin-1
            linearSliceView(this.data().cast(), len.toInt(), PrimitiveLayouts.U8)
        }
    }

    public companion object
}

/**
 * A static ASCII string resource for usage in V8, created at build time.
 */
public open class OneByteConst internal constructor(
    vtableCtorArg: ConstPtr,
    cachedDataCtorArg: ConstPtr,
    public var length: Int,
) : AsRef<String> {
    public var vtable: ConstPtr = vtableCtorArg
        internal set

    public var cachedData: ConstPtr = cachedDataCtorArg
        internal set

    public open fun clone(): OneByteConst = OneByteConst(vtable, cachedData, length)

    /**
     * `const` function that returns this string as a string reference.
     */
    public open fun asStr(): String =
        if (this.length == 0) {
            ""
        } else {
            // SAFETY: We know this is ASCII and length > 0
            String.fromUtf8Unchecked(linearSliceView(this.cachedData, this.length.toInt(), PrimitiveLayouts.U8))
        }

    public open fun asRef(): String = this.asStr()

    public open fun asRefUByteSlice(): List<UByte> = this.asStr().encodeToByteArray().map { it.toUByte() }

    public open fun deref(): String = this.asRef()

    // SAFETY: The vtable for OneByteConst is an immutable static and all
    // of the included functions are thread-safe, the cachedData pointer
    // is never changed and points to a static ASCII string, and the
    // length is likewise never changed. Thus, it is safe to share the
    // OneByteConst across threads. This means that multiple isolates
    // can use the same OneByteConst statics simultaneously.

    public companion object {
        public fun typeLayout(): TypeLayout<OneByteConst> =
            object : TypeLayout<OneByteConst> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 24L
                override fun readNative(addr: Long): OneByteConst =
                    OneByteConst(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 16L),
                    )
                override fun writeNative(addr: Long, value: OneByteConst) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.vtable)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.cachedData)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 16L, value.length)
                }
                override fun readBytes(buf: ByteArray, offset: Int): OneByteConst =
                    OneByteConst(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset + 8),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 16),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: OneByteConst) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.vtable)
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset + 8, value.cachedData)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 16, value.length)
                }
            }

        public operator fun invoke(
            vtable: ConstPtr,
            cachedData: ConstPtr,
            length: Int,
        ): OneByteConst = OneByteConst(
            vtableCtorArg = vtable,
            cachedDataCtorArg = cachedData,
            length = length,
        )
    }
}

public fun oneByteConstNoOp(thisRef: ConstPtr) {}

public fun oneByteConstIsCacheable(thisRef: ConstPtr): Boolean = true

public fun oneByteConstData(thisRef: ConstPtr): ConstPtr {
    // SAFETY: Only called from C++ with a valid OneByteConst pointer.
    return (OneByteConst.typeLayout()).readNative((thisRef).rawAddress).cachedData
}

public fun oneByteConstLength(thisRef: ConstPtr): Int {
    // SAFETY: Only called from C++ with a valid OneByteConst pointer.
    return (OneByteConst.typeLayout()).readNative((thisRef).rawAddress).length
}

public fun oneByteConstUnaccount(thisRef: ConstPtr, isolate: MutPtr) {}

public fun oneByteConstEstimateMemoryUsage(thisRef: ConstPtr): SizeT {
    return Int.MAX_VALUE.toULong()
    // ExternalStringResource.kDefaultMemoryEstimate
}

public fun oneByteConstEstimateSharedMemoryUsage(thisRef: ConstPtr, recorder: MutPtr) {}

public fun interface OneByteConstNoOp {
    public operator fun invoke(arg0: ConstPtr)
}

public fun interface OneByteConstIsCacheable {
    public operator fun invoke(arg0: ConstPtr): Boolean
}

public fun interface OneByteConstData {
    public operator fun invoke(arg0: ConstPtr): ConstPtr
}

public fun interface OneByteConstLength {
    public operator fun invoke(arg0: ConstPtr): ULong
}

public fun interface OneByteConstUnaccount {
    public operator fun invoke(arg0: ConstPtr, arg1: MutPtr)
}

public fun interface OneByteConstEstimateMemoryUsage {
    public operator fun invoke(arg0: ConstPtr): SizeT
}

public fun interface OneByteConstEstimateSharedMemoryUsage {
    public operator fun invoke(arg0: ConstPtr, arg1: MutPtr)
}

public open class OneByteConstVtable internal constructor(
    // In SysV / Itanium ABI -0x10 offset of the vtable
    // tells how many bytes the vtable pointer pointing to
    // this vtable is offset from the base class. For
    // single inheritance this is always 0.
    public var offsetToTop: Int,
    typeinfoCtorArg: ConstPtr,
    // After the metadata fields come the virtual function
    // pointers. The vtable pointer in a class instance points
    // to the first virtual function pointer, making this
    // the 0x00 offset of the table.
    // The order of the virtual function pointers is determined
    // by their order of declaration in the classes.
    public var delete1: OneByteConstNoOp,
    // In SysV / Itanium ABI, a class vtable includes the
    // deleting destructor and the compete object destructor.
    // In MSVC, it only includes the deleting destructor.
    public var delete2: OneByteConstNoOp,
    public var isCacheable: OneByteConstIsCacheable,
    public var unaccount: OneByteConstUnaccount,
    public var estimateMemoryUsage: OneByteConstEstimateMemoryUsage,
    public var estimateSharedMemoryUsage: OneByteConstEstimateSharedMemoryUsage,
    public var dispose: OneByteConstNoOp,
    public var lock: OneByteConstNoOp,
    public var unlock: OneByteConstNoOp,
    public var data: OneByteConstData,
    public var length: OneByteConstLength,
) {
    // In Itanium ABI the -0x08 offset contains the typeInfo
    // pointer, and in MSVC it contains the RTTI Complete Object
    // Locator pointer. V8 is normally compiled with `- fno - rtti`
    // meaning that this pointer is a nullptr on both
    // Itanium and MSVC.
    public var typeinfo: ConstPtr = typeinfoCtorArg
        internal set

    public companion object {
        public operator fun invoke(
            offsetToTop: Int,
            typeinfo: ConstPtr,
            delete1: OneByteConstNoOp,
            delete2: OneByteConstNoOp,
            isCacheable: OneByteConstIsCacheable,
            unaccount: OneByteConstUnaccount,
            estimateMemoryUsage: OneByteConstEstimateMemoryUsage,
            estimateSharedMemoryUsage: OneByteConstEstimateSharedMemoryUsage,
            dispose: OneByteConstNoOp,
            lock: OneByteConstNoOp,
            unlock: OneByteConstNoOp,
            data: OneByteConstData,
            length: OneByteConstLength,
        ): OneByteConstVtable = OneByteConstVtable(
            offsetToTop = offsetToTop,
            typeinfoCtorArg = typeinfo,
            delete1 = delete1,
            delete2 = delete2,
            isCacheable = isCacheable,
            unaccount = unaccount,
            estimateMemoryUsage = estimateMemoryUsage,
            estimateSharedMemoryUsage = estimateSharedMemoryUsage,
            dispose = dispose,
            lock = lock,
            unlock = unlock,
            data = data,
            length = length,
        )
    }
}

public val ONE_BYTE_CONST_VTABLE: OneByteConstVtable = OneByteConstVtable(offsetToTop = 0, typeinfo = ConstPtr(0L), delete1 = ::oneByteConstNoOp, delete2 = ::oneByteConstNoOp, isCacheable = ::oneByteConstIsCacheable, unaccount = ::oneByteConstUnaccount, estimateMemoryUsage = ::oneByteConstEstimateMemoryUsage, estimateSharedMemoryUsage = ::oneByteConstEstimateSharedMemoryUsage, dispose = ::oneByteConstNoOp, lock = ::oneByteConstNoOp, unlock = ::oneByteConstNoOp, data = ::oneByteConstData, length = ::oneByteConstLength)

public sealed class NewStringType {
    public data object Normal : NewStringType()
    public data object Internalized : NewStringType()

    private fun kmDiscriminant(): Int =
        when (this) {
        Normal -> 0
        Internalized -> 1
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
 * The maximum length (in bytes) of a buffer that a v8.String can be built
 * from. Attempting to create a v8.String from a larger buffer will result
 * in None being returned.
 */
public val MAX_LENGTH: Int = v8StringKMaxLength.toInt()

public fun String.Companion.empty(scope: PinScope<Unit>): Local<String> {
    // Note(bnoordhuis) v8StringEmpty() is infallible so there
    // is no need to box up the result, only to unwrap it again.
    return scope.castLocal({ sd -> v8StringEmpty(sd.getIsolatePtr()) }).unwrap()
}

/**
 * Allocates a new string from UTF-8 data. Only returns an empty value when
 * length > kMaxLength
 */
public fun String.Companion.newFromUtf8(scope: PinScope<Unit>, buffer: List<UByte>, newType: NewStringType): Local<String>? {
    if (buffer.isEmpty()) {
        return String.empty(scope)
    }
    val bufferLen = (buffer.size.tryInto().ok() ?: return null)
    return scope.castLocal({ sd ->
        v8StringNewFromUtf8(sd.getIsolatePtr(), (buffer.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, newType, bufferLen)
    })
}

/**
 * Allocates a new string from Latin-1 data.  Only returns an empty value when
 * length > kMaxLength.
 */
public fun String.Companion.newFromOneByte(scope: PinScope<Unit>, buffer: List<UByte>, newType: NewStringType): Local<String>? {
    val bufferLen = (buffer.size.tryInto().ok() ?: return null)
    return scope.castLocal({ sd ->
        v8StringNewFromOneByte(sd.getIsolatePtr(), buffer.asPtr(), newType, bufferLen)
    })
}

/**
 * Allocates a new string from UTF-16 data. Only returns an empty value when
 * length > kMaxLength.
 */
public fun String.Companion.newFromTwoByte(scope: PinScope<Unit>, buffer: List<UShort>, newType: NewStringType): Local<String>? {
    val bufferLen = (buffer.size.tryInto().ok() ?: return null)
    return scope.castLocal({ sd ->
        v8StringNewFromTwoByte(sd.getIsolatePtr(), buffer.asPtr(), newType, bufferLen)
    })
}

/**
 * Returns the number of characters (UTF-16 code units) in this string.
 */
public fun String.length(): Int = v8StringLength(this)

/**
 * Returns the number of bytes in the UTF-8 encoded representation of this
 * string.
 */
public fun String.utf8Length(scope: Isolate): Int = v8StringUtf8Length(this, scope.asRealPtr())

/**
 * Writes the contents of the string to an external buffer, as 16-bit
 * (UTF-16) character codes.
 */
public fun String.writeV2(scope: Isolate, offset: UInt, buffer: MutableList<UShort>, flags: WriteFlags) {
    v8StringWriteV2(this, scope.asRealPtr(), offset, this.length().min(buffer.size).toUInt(), buffer.asMutPtr(), flags.bits())
}

/**
 * Writes the contents of the string to an external buffer, as one-byte
 * (Latin-1) characters.
 */
public fun String.writeOneByteV2(scope: Isolate, offset: UInt, buffer: MutableList<UByte>, flags: WriteFlags) {
    v8StringWriteOneByteV2(this, scope.asRealPtr(), offset, this.length().min(buffer.size).toUInt(), buffer.asMutPtr(), flags.bits())
}

/**
 * Writes the contents of the string to an external [MaybeUninit] buffer, as one-byte
 * (Latin-1) characters.
 */
public fun String.writeOneByteUninitV2(scope: Isolate, offset: UInt, buffer: MutableList<MaybeUninit<UByte>>, flags: WriteFlags) {
    v8StringWriteOneByteV2(this, scope.asRealPtr(), offset, this.length().min(buffer.size).toUInt(), (buffer.asMutPtr()).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, flags.bits())
}

/**
 * Writes the contents of the string to an external buffer, as UTF-8.
 */
public fun String.writeUtf8V2(scope: Isolate, buffer: MutableList<UByte>, flags: WriteFlags, processedCharactersReturn: RustMutableReference<Int>?): Int =
    run {
        // SAFETY:
        // We assume that v8 will overwrite the buffer without de-initializing any byte in it.
        // So the type casting of the buffer is safe.
        val buffer1 = run {
            val len = buffer.size
            val data = buffer.asMutPtr()
            linearMutSliceView(data, len.toInt(), PrimitiveLayouts.U8)
        }
        this.writeUtf8UninitV2(scope, buffer1, flags, processedCharactersReturn)
    }

/**
 * Writes the contents of the string to an external [MaybeUninit] buffer, as UTF-8.
 */
public fun String.writeUtf8UninitV2(scope: Isolate, buffer: MutableList<MaybeUninit<UByte>>, flags: WriteFlags, processedCharactersReturn: RustMutableReference<Int>?): Int {
    val bytes = v8StringWriteUtf8V2(this, scope.asRealPtr(), (buffer.asMutPtr()).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, buffer.size.toULong(), flags.bits(), run { val optRecv0 = ((processedCharactersReturn).read())?.let({ p -> mutPtrFromRustCast(p) }); val optDefault0 = MutPtr(0L); optRecv0 ?: optDefault0 })
    return bytes
}

// Convenience function not present in the original V8 API.
public fun String.Companion.new(scope: PinScope<Unit>, value: String): Local<String>? = String.newFromUtf8(scope, value, NewStringType.Normal)

/**
 * Compile-time function to create an external string resource.
 * The buffer is checked to contain only ASCII characters.
 */
public fun String.Companion.createExternalOnebyteConst(buffer: List<UByte>): OneByteConst {
    // Assert that the buffer contains only ASCII, and that the
    // length is less or equal to (64-bit) v8.String.kMaxLength.
    check(buffer.isAscii() && buffer.size <= ((1 shl 29) - 24))
    return OneByteConst(vtable = ONE_BYTE_CONST_VTABLE.delete1, cachedData = (buffer.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, length = buffer.size)
}

/**
 * Compile-time function to create an external string resource which
 * skips the ASCII and length checks.
 *
 * ## Safety
 *
 * The passed in buffer must contain only ASCII data. Note that while V8
 * allows OneByte string resources to contain Latin-1 data, the OneByteConst
 * struct does not allow it.
 */
public fun String.Companion.createExternalOnebyteConstUnchecked(buffer: List<UByte>): OneByteConst = OneByteConst(vtable = ONE_BYTE_CONST_VTABLE.delete1, cachedData = (buffer.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, length = buffer.size)

/**
 * Creates a v8.String from a `OneByteConst`
 * which is guaranteed to be ASCII.
 *
 * Note that OneByteConst guarantees ASCII even though V8 would allow
 * OneByte string resources to contain Latin-1.
 */
public fun String.Companion.newFromOnebyteConst(scope: PinScope<Unit>, onebyteConst: OneByteConst): Local<String>? =
    scope.castLocal({ sd ->
        v8StringNewExternalOneByteConst(sd.getIsolatePtr(), onebyteConst)
    })

/**
 * Creates a v8.String from a `[UByte]`,
 * must be Latin-1 or ASCII, not UTF-8!
 */
public fun String.Companion.newExternalOnebyteStatic(scope: PinScope<Unit>, buffer: List<UByte>): Local<String>? {
    val bufferLen = (buffer.size.tryInto().ok() ?: return null)
    return scope.castLocal({ sd ->
        v8StringNewExternalOneByteStatic(sd.getIsolatePtr(), (buffer.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, bufferLen)
    })
}

/**
 * Creates a `v8.String` from owned bytes.
 * The bytes must be Latin-1 or ASCII.
 * V8 will take ownership of the buffer and free it when the string is garbage collected.
 */
public fun String.Companion.newExternalOnebyte(scope: PinScope<Unit>, buffer: List<UByte>): Local<String>? {
    val bufferLen = buffer.size
    return scope.castLocal({ sd ->
        v8StringNewExternalOneByte(sd.getIsolatePtr(), Box.intoRaw(buffer).cast(), bufferLen.toULong(), ::freeRustExternalOnebyte)
    })
}

/**
 * Creates a `v8.String` from owned bytes, length, and a custom destructor.
 * The bytes must be Latin-1 or ASCII.
 * V8 will take ownership of the buffer and free it when the string is garbage collected.
 *
 * SAFETY: `buffer` must be owned (valid for the scope of the string), and
 * `destructor` must be a valid function pointer that can free the buffer.
 * The destructor will be called with the buffer and length when the string is garbage collected.
 */
public fun String.Companion.newExternalOnebyteRaw(scope: PinScope<Unit>, buffer: MutPtr, bufferLen: Int, destructor: NewExternalOnebyteRawDestructorCallback): Local<String>? =
    scope.castLocal({ sd ->
        v8StringNewExternalOneByte(sd.getIsolatePtr(), buffer, bufferLen.toULong(), destructor)
    })

/**
 * Creates a v8.String from a `[UShort]`.
 */
public fun String.Companion.newExternalTwobyteStatic(scope: PinScope<Unit>, buffer: List<UShort>): Local<String>? {
    val bufferLen = (buffer.size.tryInto().ok() ?: return null)
    return scope.castLocal({ sd ->
        v8StringNewExternalTwoByteStatic(sd.getIsolatePtr(), buffer.asPtr(), bufferLen)
    })
}

/**
 * Get the ExternalStringResource for an external string.
 *
 * Returns None if isExternal() doesn't return true.
 */
public fun String.getExternalStringResource(): NonNull? = NonNull.new(v8StringGetExternalStringResource(this))

/**
 * Get the ExternalOneByteStringResource for an external one-byte string.
 *
 * Returns None if isExternalOnebyte() doesn't return true.
 */
public fun String.getExternalOnebyteStringResource(): NonNull? {
    val (base, encoding) = this.getExternalStringResourceBase()
    val base1 = (base ?: return null)
    if (encoding != Encoding.OneByte) {
        return null
    }
    return base1.cast()
}

/**
 * Get the ExternalStringResourceBase for an external string.
 * Note this is just the base class, and isn't very useful on its own.
 * You'll want to downcast to one of its subclasses, for instance
 * with `getExternalOnebyteStringResource`.
 */
public fun String.getExternalStringResourceBase(): Pair<NonNull?, Encoding> {
    val localStorageL764C4 = AddressableLocal(Encoding.Unknown, UnresolvedTypeLayout<Any?>())
    val encoding by localStorageL764C4
    return Pair(NonNull.new(v8StringGetExternalStringResourceBase(this, RustMutableReference(localStorageL764C4.asMutPtr(), localStorageL764C4.layout))), encoding)
}

/**
 * True if string is external
 */
public fun String.isExternal(): Boolean {
    // Note: re-enable on next v8-release
    // Right now it fallbacks to Value.IsExternal, which is incorrect
    // See: https://source.chromium.org/chromium/_/chromium/v8/v8.git/+/1dd8624b524d14076160c1743f7da0b20fbe68e0
    // unchecked ( v8StringIsExternal(self) )
    // Fallback for now (though functionally identical)
    return this.isExternalOnebyte() || this.isExternalTwobyte()
}

/**
 * True if string is external & one-byte
 * (e.g: created with newExternalOnebyteStatic)
 */
public fun String.isExternalOnebyte(): Boolean = v8StringIsExternalOneByte(this)

/**
 * True if string is external & two-byte
 * (e.g: created with newExternalTwobyteStatic)
 */
public fun String.isExternalTwobyte(): Boolean = v8StringIsExternalTwoByte(this)

/**
 * Will return true if and only if string is known for certain to contain only one-byte data,
 * ie: Latin-1, a.k.a. ISO-8859-1 code points. Doesn't read the string so can return false
 * negatives, and a return value of false does not mean this string is not one-byte data.
 *
 * For a method that will not return false negatives at the cost of
 * potentially reading the entire string, use [containsOnlyOnebyte].
 *
 * [containsOnlyOnebyte]: String.containsOnlyOnebyte
 */
public fun String.isOnebyte(): Boolean = v8StringIsOneByte(this)

/**
 * True if the string contains only one-byte data.
 * Will read the entire string in some cases.
 */
public fun String.containsOnlyOnebyte(): Boolean = v8StringContainsOnlyOneByte(this)

/**
 * Creates a copy of a [String] in a [std.string.String].
 * Convenience function not present in the original V8 API.
 */
public fun String.toRustStringLossy(scope: Isolate): String {
    val lenUtf16 = this.length()
    // No need to allocate or do any work for zero-length strings
    if (lenUtf16 == 0) {
        return ""
    }
    val lenUtf8 = this.utf8Length(scope)
    // If lenUtf8 == lenUtf16 and the string is one-byte, we can take the fast memcpy path. This is true iff the
    // string is 100% 7-bit ASCII.
    if (this.isOnebyte() && lenUtf8 == lenUtf16) {
        run {
            // Create an uninitialized buffer of `capacity` bytes. We need to be careful here to avoid
            // accidentally creating a slice of u8 which would be invalid.
            val layout = Layout.fromSizeAlign(lenUtf16, 1).unwrap()
            val data = mutPtrFromRustCast(alloc(layout))
            val buffer = sliceFromRawPartsMut(data, lenUtf16)
            // Write to this MaybeUninit buffer, assuming we're going to fill this entire buffer
            this.writeOneByteUninitV2(scope, 0, buffer, WriteFlags::kReplaceInvalidUtf8)
            // Return an owned string from this guaranteed now-initialized data
            val buffer1 = MutPtr(data.rawAddress, data.rawMeta)
            return String.String.fromRawParts(buffer1, lenUtf16, lenUtf16)
        }
    }
    // SAFETY: This allocates a buffer manually using the default allocator using the string's capacity.
    // We have a large number of invariants to uphold, so please check changes to this code carefully
    return run {
        // Create an uninitialized buffer of `capacity` bytes. We need to be careful here to avoid
        // accidentally creating a slice of u8 which would be invalid.
        val layout1 = Layout.fromSizeAlign(lenUtf8, 1).unwrap()
        val data1 = mutPtrFromRustCast(alloc(layout1))
        val buffer2 = sliceFromRawPartsMut(data1, lenUtf8)
        // Write to this MaybeUninit buffer, assuming we're going to fill this entire buffer
        val length = this.writeUtf8UninitV2(scope, buffer2, WriteFlags::kReplaceInvalidUtf8, null)
        check(length == lenUtf8)
        // Return an owned string from this guaranteed now-initialized data
        val buffer3 = MutPtr(data1.rawAddress, data1.rawMeta)
        String.String.fromRawParts(buffer3, length, lenUtf8)
    }
}

/**
 * Converts a [String] to either an owned [std.string.String], or a borrowed [str], depending on whether it fits into the
 * provided buffer.
 */
public fun String.toRustCowLossy(scope: Isolate, buffer: List<MaybeUninit<UByte>>, n: Int = 0): kotlin.String {
    val lenUtf16 = this.length()
    // No need to allocate or do any work for zero-length strings
    if (lenUtf16 == 0) {
        return "".into()
    }
    // Note(mmastrac): Ideally we should be able to access the string's internal representation
    val lenUtf8 = this.utf8Length(scope)
    // If lenUtf8 == lenUtf16 and the string is one-byte, we can take the fast memcpy path. This is true iff the
    // string is 100% 7-bit ASCII.
    if (this.isOnebyte() && lenUtf8 == lenUtf16) {
        if (lenUtf16 <= n) {
            this.writeOneByteUninitV2(scope, 0, buffer, WriteFlags.empty())
            run {
                // Get a slice of &[u8] of what we know is initialized now
                val buffer1 = ((buffer).subList(0, lenUtf16))
                val buffer2 = RustMutableReference(MutPtr((((mutPtrFromRustCast(buffer1)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress), UnresolvedTypeLayout<List<UByte>>())
                // We know it's valid UTF-8, so make a string
                return String.fromUtf8Unchecked(buffer2)
            }
        }
        run {
            // Create an uninitialized buffer of `capacity` bytes. We need to be careful here to avoid
            // accidentally creating a slice of u8 which would be invalid.
            val layout = Layout.fromSizeAlign(lenUtf16, 1).unwrap()
            val data = mutPtrFromRustCast(alloc(layout))
            val buffer3 = sliceFromRawPartsMut(data, lenUtf16)
            // Write to this MaybeUninit buffer, assuming we're going to fill this entire buffer
            this.writeOneByteUninitV2(scope, 0, buffer3, WriteFlags::kReplaceInvalidUtf8)
            // Return an owned string from this guaranteed now-initialized data
            val buffer4 = MutPtr(data.rawAddress, data.rawMeta)
            return String.String.fromRawParts(buffer4, lenUtf16, lenUtf16)
        }
    }
    if (lenUtf8 <= n) {
        // No malloc path
        val length = this.writeUtf8UninitV2(scope, buffer, WriteFlags::kReplaceInvalidUtf8, null)
        check(length == lenUtf8)
        // SAFETY: We know that we wrote `length` UTF-8 bytes. See `sliceAssumeInitMut` for additional guarantee information.
        run {
            // Get a slice of &[u8] of what we know is initialized now
            val buffer5 = ((buffer).subList(0, length))
            val buffer6 = RustMutableReference(MutPtr((((mutPtrFromRustCast(buffer5)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress), UnresolvedTypeLayout<List<UByte>>())
            // We know it's valid UTF-8, so make a string
            return String.fromUtf8Unchecked(buffer6)
        }
    }
    // SAFETY: This allocates a buffer manually using the default allocator using the string's capacity.
    // We have a large number of invariants to uphold, so please check changes to this code carefully
    return run {
        // Create an uninitialized buffer of `capacity` bytes. We need to be careful here to avoid
        // accidentally creating a slice of u8 which would be invalid.
        val layout1 = Layout.fromSizeAlign(lenUtf8, 1).unwrap()
        val data1 = mutPtrFromRustCast(alloc(layout1))
        val buffer7 = sliceFromRawPartsMut(data1, lenUtf8)
        // Write to this MaybeUninit buffer, assuming we're going to fill this entire buffer
        val length1 = this.writeUtf8UninitV2(scope, buffer7, WriteFlags::kReplaceInvalidUtf8, null)
        check(length1 == lenUtf8)
        // Return an owned string from this guaranteed now-initialized data
        val buffer8 = MutPtr(data1.rawAddress, data1.rawMeta)
        String.String.fromRawParts(buffer8, length1, lenUtf8)
    }
}

public fun freeRustExternalOnebyte(s: MutPtr, len: Int) {
    run {
        val slice = linearMutSliceView(s, len.toInt(), PrimitiveLayouts.CHAR)
        // Drop the slice
        (Box.fromRaw(slice)).let { }
    }
}

public sealed class ValueViewData {
    public data class OneByte(public var value: List<UByte>) : ValueViewData()
    public data class TwoByte(public var value: List<UShort>) : ValueViewData()

    public fun rustEquals(other: ValueViewData): Boolean = this == other
}

/**
 * Returns a view onto a string's contents.
 *
 * WARNING: This does not copy the string's contents, and will therefore be
 * invalidated if the GC can move the string while the ValueView is alive. It
 * is therefore required that no GC or allocation can happen while there is an
 * active ValueView. This requirement may be relaxed in the future.
 *
 * V8 strings are either encoded as one-byte or two-bytes per character.
 */
public open class ValueView(
    public var field0: UByteArray,
    public var field1: Unit,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun data(): ValueViewData =
        run {
            val data = v8StringValueViewData(this)
            val length = v8StringValueViewLength(this)
            if (v8StringValueViewIsOneByte(this)) {
                ValueViewData.OneByte(linearSliceView(data, length.toInt(), PrimitiveLayouts.U8))
            } else {
                ValueViewData.TwoByte(linearSliceView(data, length.toInt(), PrimitiveLayouts.U8))
            }
        }

    public open fun drop() {
        v8StringValueViewDestruct(this)
    }

    public companion object {
        public fun new(isolate: Isolate, string: Local<String>): ValueView {
            val v = MaybeUninit.uninit(PrimitiveLayouts.U8)
            return run {
                v8StringValueViewConstruct(v.asMutPtr(), isolate.asRealPtr(), string)
                v.assumeInit()
            }
        }
    }
}
