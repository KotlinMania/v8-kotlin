// port-lint: source array_buffer.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.cell.Cell
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.dangling
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asMut
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.sliceFromRawPartsMut
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.Shared
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr
import io.github.kotlinmania.v8.support.UniqueRef

public fun interface FnCallback {
    public operator fun invoke(data: MutPtr, byteLength: ULong, deleterData: MutPtr)
}

public expect fun v8ArrayBufferAllocatorNewDefaultAllocator(): MutPtr

public expect fun v8ArrayBufferAllocatorDelete(thisRef: MutPtr)

public expect fun v8ArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr

public expect fun v8ArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr

public expect fun v8ArrayBufferDetach(thisRef: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ArrayBufferSetDetachKey(thisRef: ConstPtr, key: ConstPtr)

public expect fun v8ArrayBufferData(thisRef: ConstPtr): MutPtr

public expect fun v8ArrayBufferIsDetachable(thisRef: ConstPtr): Boolean

public expect fun v8ArrayBufferWasDetached(thisRef: ConstPtr): Boolean

public expect fun v8ArrayBufferByteLength(thisRef: ConstPtr): ULong

public expect fun v8ArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore>

public expect fun v8ArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr

public expect fun v8ArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr

public expect fun v8BackingStoreData(thisRef: ConstPtr): MutPtr

public expect fun v8BackingStoreByteLength(thisRef: ConstPtr): ULong

public expect fun v8BackingStoreIsShared(thisRef: ConstPtr): Boolean

public expect fun v8BackingStoreIsResizableByUserJavaScript(thisRef: ConstPtr): Boolean

public expect fun v8BackingStoreDelete(thisRef: MutPtr)

public expect fun v8DataViewNew(arraybuffer: ConstPtr, byteOffset: ULong, length: ULong): ConstPtr

public expect fun stdSharedPtrV8BackingStoreCopy(ptr: ConstPtr): SharedPtrBase<BackingStore>

public expect fun stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore>

public expect fun stdSharedPtrV8BackingStoreGet(ptr: ConstPtr): MutPtr

public expect fun stdSharedPtrV8BackingStoreReset(ptr: MutPtr)

public expect fun stdSharedPtrV8BackingStoreUseCount(ptr: ConstPtr): Long

public expect fun stdSharedPtrV8ArrayBufferAllocatorCopy(ptr: ConstPtr): SharedPtrBase<Allocator>

public expect fun stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator>

public expect fun stdSharedPtrV8ArrayBufferAllocatorGet(ptr: ConstPtr): MutPtr

public expect fun stdSharedPtrV8ArrayBufferAllocatorReset(ptr: MutPtr)

public expect fun stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: ConstPtr): Long

// Rust allocator feature is only available in non-sandboxed mode
public expect fun v8ArrayBufferAllocatorNewRustAllocator(handle: ConstPtr, vtable: ConstPtr): MutPtr

/**
 * A thread-safe allocator that V8 uses to allocate |ArrayBuffer|'s memory.
 * The allocator is a global V8 setting. It has to be set via
 * Isolate.CreateParams.
 *
 * Memory allocated through this allocator by V8 is accounted for as external
 * memory by V8. Note that V8 keeps track of the memory for all internalized
 * |ArrayBuffer|s. Responsibility for tracking external memory (using
 * Isolate.AdjustAmountOfExternalAllocatedMemory) is handed over to the
 * embedder upon externalization and taken over upon internalization (creating
 * an internalized buffer from an existing buffer).
 *
 * Note that it is unchecked to call back into V8 from any of the allocator
 * functions.
 *
 * This is called v8.ArrayBuffer.Allocator in C++. Rather than use the
 * namespace arrayBuffer, which will contain only the Allocator we opt in Rust
 * to allow it to live in the top level: v8.Allocator
 */
public open class Allocator(
    public var value: Opaque,
) : Shared<Allocator>, AutoCloseable {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        v8ArrayBufferAllocatorDelete(this)
    }

    public companion object {
        public fun clone(ptr: SharedPtrBase<Allocator>): SharedPtrBase<Allocator> = stdSharedPtrV8ArrayBufferAllocatorCopy(ptr)

        public fun fromUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator> = stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr)

        public fun get(ptr: SharedPtrBase<Allocator>): ConstPtr = stdSharedPtrV8ArrayBufferAllocatorGet(ptr)

        public fun reset(ptr: SharedPtrBase<Allocator>) {
            stdSharedPtrV8ArrayBufferAllocatorReset(ptr)
        }

        public fun useCount(ptr: SharedPtrBase<Allocator>): Long = stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr)
    }
}

/**
 * A wrapper around the V8 Allocator class.
 */
public open class RustAllocatorVtable<T> internal constructor(
    allocateCtorArg: (ConstPtr, ULong) -> MutPtr,
    allocateUninitializedCtorArg: (ConstPtr, ULong) -> MutPtr,
    freeCtorArg: (ConstPtr, MutPtr, ULong) -> Unit,
    public var drop: (ConstPtr) -> Unit,
) {
    public var allocate: (ConstPtr, ULong) -> MutPtr = allocateCtorArg
        internal set

    public var allocateUninitialized: (ConstPtr, ULong) -> MutPtr = allocateUninitializedCtorArg
        internal set

    public var free: (ConstPtr, MutPtr, ULong) -> Unit = freeCtorArg
        internal set

    public companion object {
        public operator fun <T> invoke(
            allocate: (ConstPtr, ULong) -> MutPtr,
            allocateUninitialized: (ConstPtr, ULong) -> MutPtr,
            free: (ConstPtr, MutPtr, ULong) -> Unit,
            drop: (ConstPtr) -> Unit,
        ): RustAllocatorVtable<T> = RustAllocatorVtable<T>(
            allocateCtorArg = allocate,
            allocateUninitializedCtorArg = allocateUninitialized,
            freeCtorArg = free,
            drop = drop,
        )
    }
}

/**
 * malloc/free based convenience allocator.
 */
public fun newDefaultAllocator(): UniqueRef<Allocator> = UniqueRef.fromRaw(v8ArrayBufferAllocatorNewDefaultAllocator())

/**
 * Creates an allocator managed by Rust code.
 *
 * Marked `unchecked` because the caller must ensure that `handle` is valid and matches what `vtable` expects.
 *
 * Not usable in sandboxed mode
 */
public fun <T> newRustAllocator(handle: ConstPtr, vtable: RustAllocatorVtable<T>): UniqueRef<Allocator> = UniqueRef.fromRaw(v8ArrayBufferAllocatorNewRustAllocator(ConstPtr(handle.rawAddress, handle.rawMeta), (constPtrFromRustCast(vtable)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }))

public fun interface BackingStoreDeleterCallback {
    public operator fun invoke(data: MutPtr, byteLength: ULong, deleterData: MutPtr)
}

public interface Rawable {
    public fun byteLen(): Int

    public fun intoRaw(): Pair<ConstPtr, ConstPtr>

    public fun dropRaw(ptr: ConstPtr, size: Int)
}

public fun List<UByte>.byteLen(): Int = this.asMut().len() * sizeOf<UByte>(typeLayoutT = PrimitiveLayouts.U8)

public fun List<UByte>.intoRaw(): Pair<ConstPtr, ConstPtr> {
    val ptr = this.asMutPtr()
    forget(this)
    return Pair(ptr, ptr)
}

public fun rawableDropRawBoxUByteSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecUByte(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxUByteSlice(ptr, size)
    }
}

public fun rawableDropRawBoxUShortSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecUShort(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxUShortSlice(ptr, size)
    }
}

public fun rawableDropRawBoxUIntSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecUInt(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxUIntSlice(ptr, size)
    }
}

public fun rawableDropRawBoxULongSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecULong(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxULongSlice(ptr, size)
    }
}

public fun rawableDropRawBoxByteSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecByte(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxByteSlice(ptr, size)
    }
}

public fun rawableDropRawBoxShortSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecShort(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxShortSlice(ptr, size)
    }
}

public fun rawableDropRawBoxIntSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecInt(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxIntSlice(ptr, size)
    }
}

public fun rawableDropRawBoxLongSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecLong(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxLongSlice(ptr, size)
    }
}

public fun rawableDropRawBoxFloatSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecFloat(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxFloatSlice(ptr, size)
    }
}

public fun rawableDropRawBoxDoubleSlice(ptr: ConstPtr, len: Int) {
    List.fromRaw(sliceFromRawPartsMut(ptr, len))
}

public fun rawableDropRawVecDouble(ptr: ConstPtr, size: Int) {
    run {
        rawableDropRawBoxDoubleSlice(ptr, size)
    }
}

public fun <T> T.byteLen(): Int where T : AsMut<List<UByte>> = this.asMut().asMut().len()

public fun <T> T.intoRaw(): Pair<ConstPtr, ConstPtr> where T : AsMut<List<UByte>> {
    val data = this.asMut().asMut().asMutPtr()
    val ptr = intoRaw(this)
    return Pair(ptr, data)
}

public fun <T> rawableDropRawBoxT(ptr: ConstPtr, len: Int) where T : AsMut<List<UByte>> {
    run {
        fromRaw(ptr)
    }
}

/**
 * A wrapper around the backing store (i.e. the raw memory) of an array buffer.
 * See a document linked in http://crbug.com/v8/9908 for more information.
 *
 * The allocation and destruction of backing stores is generally managed by
 * V8. Clients should always use standard C++ memory ownership types (i.e.
 * std.uniquePtr and std.sharedPtr) to manage scopes of backing stores
 * properly, since V8 internal objects may alias backing stores.
 *
 * This object does not keep the underlying |ArrayBuffer.Allocator| alive by
 * default. Use Isolate.CreateParams.arrayBufferAllocatorShared when
 * creating the Isolate to make it hold a reference to the allocator itself.
 */
public open class BackingStore(
    public var value: IntArray,
) : Shared<BackingStore>, AutoCloseable {
    public var field0: IntArray
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    /**
     * Return a pointer to the beginning of the memory block for this backing
     * store. The pointer is only valid as long as this backing store object
     * lives.
     *
     * Might return `None` if the backing store has zero length.
     */
    public open fun data(): NonNull? {
        val rawPtr = v8BackingStoreData(((constPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }).asConstPtr())
        return NonNull.new(rawPtr)
    }

    /**
     * The length (in bytes) of this backing store.
     */
    public open fun byteLength(): Int = (v8BackingStoreByteLength(this)).toInt()

    /**
     * Indicates whether the backing store was created for an ArrayBuffer or
     * a SharedArrayBuffer.
     */
    public open fun isShared(): Boolean = v8BackingStoreIsShared(this)

    /**
     * Indicates whether the backing store was created for a resizable ArrayBuffer
     * or a growable SharedArrayBuffer, and thus may be resized by user
     * JavaScript code.
     */
    public open fun isResizableByUserJavascript(): Boolean = v8BackingStoreIsResizableByUserJavaScript(this)

    /**
     * Returns a [u8] slice refencing the data in the backing store.
     */
    public open fun deref(): List<Cell<UByte>> {
        // We use a dangling pointer if `self.data()` returns None because it's UB
        // to create even an empty slice from a null pointer.
        val data = (this.data() ?: NonNull.dangling()).cast()
        val len = this.byteLength()
        return linearSliceView(data.asPtr(), len.toInt(), PrimitiveLayouts.U8)
    }

    public open fun drop() {
        v8BackingStoreDelete(this)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<BackingStore> =
            object : TypeLayout<BackingStore> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 24L
                override fun readNative(addr: Long): BackingStore =
                    BackingStore(
                        (PrimitiveArrayLayouts.intArray(6)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: BackingStore) {
                    (PrimitiveArrayLayouts.intArray(6)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): BackingStore =
                    BackingStore(
                        (PrimitiveArrayLayouts.intArray(6)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: BackingStore) {
                    (PrimitiveArrayLayouts.intArray(6)).writeBytes(buf, offset, value.value)
                }
            }

        public fun clone(ptr: SharedPtrBase<BackingStore>): SharedPtrBase<BackingStore> = stdSharedPtrV8BackingStoreCopy(ptr)

        public fun fromUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore> = stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr)

        public fun get(ptr: SharedPtrBase<BackingStore>): ConstPtr = stdSharedPtrV8BackingStoreGet(ptr)

        public fun reset(ptr: SharedPtrBase<BackingStore>) {
            stdSharedPtrV8BackingStoreReset(ptr)
        }

        public fun useCount(ptr: SharedPtrBase<BackingStore>): Long = stdSharedPtrV8BackingStoreUseCount(ptr)
    }
}

/**
 * Create a new ArrayBuffer. Allocate |byteLength| bytes.
 * Allocated memory will be owned by a created ArrayBuffer and
 * will be deallocated when it is garbage-collected,
 * unless the object is externalized.
 */
public fun ArrayBuffer.Companion.new(scope: PinScope<Unit>, byteLength: Int): Local<ArrayBuffer> =
    scope.castLocal({ sd ->
        v8ArrayBufferNewWithByteLength(sd.getIsolatePtr(), byteLength.toULong())
    }).unwrap()

public fun ArrayBuffer.Companion.withBackingStore(scope: PinScope<Unit>, backingStore: SharedRef<BackingStore>): Local<ArrayBuffer> =
    scope.castLocal({ sd ->
        v8ArrayBufferNewWithBackingStore(sd.getIsolatePtr(), backingStore)
    }).unwrap()

/**
 * Data length in bytes.
 */
public fun ArrayBuffer.byteLength(): Int = (v8ArrayBufferByteLength(this)).toInt()

/**
 * Returns true if this ArrayBuffer may be detached.
 */
public fun ArrayBuffer.isDetachable(): Boolean = v8ArrayBufferIsDetachable(this)

/**
 * Returns true if this ArrayBuffer was detached.
 */
public fun ArrayBuffer.wasDetached(): Boolean {
    if (this.byteLength() != 0) {
        return false
    }
    return v8ArrayBufferWasDetached(this)
}

/**
 * Detaches this ArrayBuffer and all its views (typed arrays).
 * Detaching sets the byte length of the buffer and all typed arrays to zero,
 * preventing JavaScript from ever accessing underlying backing store.
 * ArrayBuffer should have been externalized and must be detachable. Returns
 * `None` if the key didn't pass the `[[ArrayBufferDetachKey]]` check,
 * and `Some(true)` otherwise.
 */
public fun ArrayBuffer.detach(key: Local<Value>?): Boolean? {
    // V8 terminates when the ArrayBuffer is not detachable. Non-detachable
    // buffers are buffers that are in use by WebAssembly or asm.js.
    return if (this.isDetachable()) {
        val key1 = run { val optRecv0 = key; val optDefault0 = ConstPtr(0L); if (optRecv0 != null) optRecv0.let({ v -> constPtrFromRustCast(v) }) else optDefault0 }
        v8ArrayBufferDetach(this, key1).into()
    } else {
        true
    }
}

/**
 * Sets the `[[ArrayBufferDetachKey]]`.
 */
public fun ArrayBuffer.setDetachKey(key: Local<Value>) {
    v8ArrayBufferSetDetachKey(this, key)
}

/**
 * More efficient shortcut for GetBackingStore()->Data().
 * The returned pointer is valid as long as the ArrayBuffer is alive.
 */
public fun ArrayBuffer.data(): NonNull? {
    val rawPtr = v8ArrayBufferData(this)
    return NonNull.new(rawPtr)
}

/**
 * Get a shared pointer to the backing store of this array buffer. This
 * pointer coordinates the scope management of the internal storage
 * with any live ArrayBuffers on the heap, even across isolates. The embedder
 * should not attempt to manage scope of the storage through other means.
 */
public fun ArrayBuffer.getBackingStore(): SharedRef<BackingStore> = v8ArrayBufferGetBackingStore(this)

/**
 * Returns a new standalone BackingStore that is allocated using the array
 * buffer allocator of the isolate. The result can be later passed to
 * ArrayBuffer.New.
 *
 * If the allocator returns nullptr, then the function may cause GCs in the
 * given isolate and re-try the allocation. If GCs do not help, then the
 * function will crash with an out-of-memory error.
 */
public fun ArrayBuffer.Companion.newBackingStore(scope: Isolate, byteLength: Int): UniqueRef<BackingStore> = UniqueRef.fromRaw(v8ArrayBufferNewBackingStoreWithByteLength(scope.asRealPtr(), byteLength.toULong()))

/**
 * Returns a new standalone BackingStore that takes over the ownership of
 * the given buffer.
 *
 * The destructor of the BackingStore frees owned buffer memory.
 *
 * The result can be later passed to ArrayBuffer.New. The raw pointer
 * to the buffer must not be passed again to any V8 API function.
 *
 * Not available in Sandbox Mode, see newBackingStoreFromBytes for a potential alternative
 */
public fun ArrayBuffer.Companion.newBackingStoreFromBoxedSlice(data: List<UByte>): UniqueRef<BackingStore> = ArrayBuffer.newBackingStoreFromBytes(data)

/**
 * Returns a new standalone BackingStore that takes over the ownership of
 * the given buffer.
 *
 * The destructor of the BackingStore frees owned buffer memory.
 *
 * The result can be later passed to ArrayBuffer.New. The raw pointer
 * to the buffer must not be passed again to any V8 API function.
 *
 * Not available in Sandbox Mode, see newBackingStoreFromBytes for a potential alternative
 */
public fun ArrayBuffer.Companion.newBackingStoreFromVec(data: List<UByte>): UniqueRef<BackingStore> = ArrayBuffer.newBackingStoreFromBytes(data)

/**
 * Returns a new standalone BackingStore backed by a container that dereferences
 * to a mutable slice of bytes. The object is dereferenced once, and the resulting slice's
 * memory is used for the scope of the buffer.
 *
 * This method may be called with most single-ownership containers that implement `AsMut<[UByte]>`, including
 * `Holder<[UByte]>`, and `List<UByte>`. This will also support most other mutable bytes containers (including `bytes.BytesMut`),
 * though these buffers will need to be boxed to manage ownership of memory.
 *
 * Not available in sandbox mode. Sandbox mode requires data to be allocated
 * within the sandbox's address space. Within sandbox mode, consider the below alternatives
 *
 * 1. consider using newBackingStore and BackingStore.data() followed by doing a std.ptr.copy to copy the data into a BackingStore.
 * 2. If you truly do have data that is allocated inside the sandbox address space, consider using the unchecked newBackingStoreFromPtr API
 *
 * ```kotlin
 * // Vector of bytes
 * val backingStore = ArrayBuffer.newBackingStoreFromBytes(mutableListOf(1, 2, 3))
 * // Boxes slice of bytes
 * val boxedSlice: List<UByte> = mutableListOf(1, 2, 3).intoBoxedSlice()
 * val backingStore1 = ArrayBuffer.newBackingStoreFromBytes(boxedSlice)
 * // BytesMut from bytes crate
 * val backingStore2 = ArrayBuffer.newBackingStoreFromBytes(BytesMut.new())
 * ```
 */
public fun <T> ArrayBuffer.Companion.newBackingStoreFromBytes(bytes: T, intoRawTFn: (T) -> Pair<ConstPtr, ConstPtr>): UniqueRef<BackingStore> where T : Rawable {
    fun <T : Rawable> dropRawable(ptr: MutPtr, len: Int, data: MutPtr, dropRawTFn: (ConstPtr, Int) -> Unit) {
        // SAFETY: We know that data is a raw T from above
        dropRawTFn(ConstPtr(data.rawAddress, data.rawMeta), len)
    }
    val len = bytes.byteLen()
    val (ptr, slice) = intoRawTFn(bytes)
    // SAFETY: We are extending the scope of a slice, but we're locking away the box that we
    // derefed from so there's no way to get another mutable reference.
    return ArrayBuffer.newBackingStoreFromPtr(MutPtr(slice.rawAddress, slice.rawMeta), len, dropRawable<T>, MutPtr(ptr.rawAddress, ptr.rawMeta))
}

/**
 * Returns a new standalone BackingStore backed by given ptr.
 *
 * SAFETY: This API consumes raw pointers so is inherently
 * unchecked. Usually you should use newBackingStoreFromBoxedSlice.
 *
 * WARNING: Using sandbox mode has extra limitations that may cause crashes
 * or memory safety violations if this API is used incorrectly:
 *
 * 1. Sandbox mode requires data to be allocated within the sandbox's address space.
 * 2. It is very easy to cause memory safety errors when using this API with sandbox mode
 */
public fun ArrayBuffer.Companion.newBackingStoreFromPtr(dataPtr: MutPtr, byteLength: Int, deleterCallback: BackingStoreDeleterCallback, deleterData: MutPtr): UniqueRef<BackingStore> = UniqueRef.fromRaw(v8ArrayBufferNewBackingStoreWithData(dataPtr, byteLength.toULong(), deleterCallback, deleterData))

/**
 * Returns a new DataView.
 */
public fun DataView.Companion.new(scope: PinScope<Unit>, arraybuffer: Local<ArrayBuffer>, byteOffset: Int, length: Int): Local<DataView> = scope.castLocal({ v8DataViewNew(arraybuffer, byteOffset.toULong(), length.toULong()) }).unwrap()
