// port-lint: source shared_array_buffer.rs
package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.Rawable
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr

public expect fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr

public expect fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong

public expect fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore>

public expect fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr

public expect fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr

/**
 * Create a new SharedArrayBuffer. Allocate |byteLength| bytes.
 * Allocated memory will be owned by a created SharedArrayBuffer and
 * will be deallocated when it is garbage-collected,
 * unless the object is externalized.
 */
public fun SharedArrayBuffer.Companion.new(scope: PinScope, byteLength: Int): Local<SharedArrayBuffer>? =
    scope.castLocal({ sd ->
        v8SharedArrayBufferNewWithByteLength(sd.getIsolatePtr(), byteLength.toULong())
    })

public fun SharedArrayBuffer.Companion.withBackingStore(scope: PinScope, backingStore: SharedRef<BackingStore>): Local<SharedArrayBuffer> =
    scope.castLocal({ sd ->
        v8SharedArrayBufferNewWithBackingStore(sd.getIsolatePtr(), backingStore)
    }).unwrap()

/**
 * Data length in bytes.
 */
public fun SharedArrayBuffer.byteLength(): Int = (v8SharedArrayBufferByteLength(this)).toInt()

/**
 * Get a shared pointer to the backing store of this array buffer. This
 * pointer coordinates the scope management of the internal storage
 * with any live ArrayBuffers on the heap, even across isolates. The embedder
 * should not attempt to manage scope of the storage through other means.
 */
public fun SharedArrayBuffer.getBackingStore(): SharedRef<BackingStore> = v8SharedArrayBufferGetBackingStore(this)

/**
 * Returns a new standalone BackingStore that is allocated using the array
 * buffer allocator of the isolate. The result can be later passed to
 * ArrayBuffer.New.
 *
 * If the allocator returns nullptr, then the function may cause GCs in the
 * given isolate and re-try the allocation. If GCs do not help, then the
 * function will crash with an out-of-memory error.
 */
public fun SharedArrayBuffer.Companion.newBackingStore(scope: PinScope, byteLength: Int): UniqueRef<BackingStore> = UniqueRef.fromRaw(v8SharedArrayBufferNewBackingStoreWithByteLength(scope.getIsolatePtr(), byteLength.toULong()))

/**
 * Returns a new standalone BackingStore that takes over the ownership of
 * the given buffer.
 *
 * The destructor of the BackingStore frees owned buffer memory.
 *
 * The result can be later passed to SharedArrayBuffer.New. The raw pointer
 * to the buffer must not be passed again to any V8 API function.
 *
 * Not available in Sandbox Mode, see newBackingStoreFromBytes for a potential alternative
 */
public fun SharedArrayBuffer.Companion.newBackingStoreFromBoxedSlice(data: List<UByte>): UniqueRef<BackingStore> = SharedArrayBuffer.newBackingStoreFromBytes(data)

/**
 * Returns a new standalone BackingStore that takes over the ownership of
 * the given buffer.
 *
 * The destructor of the BackingStore frees owned buffer memory.
 *
 * The result can be later passed to SharedArrayBuffer.New. The raw pointer
 * to the buffer must not be passed again to any V8 API function.
 *
 * Not available in Sandbox Mode, see newBackingStoreFromBytes for a potential alternative
 */
public fun SharedArrayBuffer.Companion.newBackingStoreFromVec(data: List<UByte>): UniqueRef<BackingStore> = SharedArrayBuffer.newBackingStoreFromBytes(data)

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
 * within the sandbox's address space. Within sandbox mode, consider the below alternatives:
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
public fun <T> SharedArrayBuffer.Companion.newBackingStoreFromBytes(bytes: T, intoRawTFn: (T) -> Pair<ConstPtr, ConstPtr>): UniqueRef<BackingStore> where T : Rawable {
    fun <T : Rawable> dropRawable(ptr: MutPtr, len: Int, data: MutPtr, dropRawTFn: (ConstPtr, Int) -> Unit) {
        // SAFETY: We know that data is a raw T from above
        dropRawTFn(data, len)
    }
    val len = bytes.byteLen()
    val (ptr, slice) = intoRawTFn(bytes)
    // SAFETY: We are extending the scope of a slice, but we're locking away the box that we
    // derefed from so there's no way to get another mutable reference.
    return SharedArrayBuffer.newBackingStoreFromPtr(mutPtrFromRustCast(slice), len, dropRawable<T>, mutPtrFromRustCast(ptr))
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
public fun SharedArrayBuffer.Companion.newBackingStoreFromPtr(dataPtr: MutPtr, byteLength: Int, deleterCallback: BackingStoreDeleterCallback, deleterData: MutPtr): UniqueRef<BackingStore> = UniqueRef.fromRaw(v8SharedArrayBufferNewBackingStoreWithData(dataPtr, byteLength.toULong(), deleterCallback, deleterData))
