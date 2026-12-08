// port-lint: source array_buffer_view.rs
package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.byteOffset
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.dangling
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.byteOffset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.ArrayBufferView
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.MemorySpanT
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.SharedRef

public expect fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr

public expect fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr

public expect fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong

public expect fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong

public expect fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean

public expect fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong

public expect fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT

/**
 * Returns underlying ArrayBuffer.
 */
public fun ArrayBufferView.buffer(scope: PinScope<Unit>): Local<ArrayBuffer>? = scope.castLocal({ v8ArrayBufferViewBuffer(this) })

/**
 * Returns true if ArrayBufferView's backing ArrayBuffer has already been allocated.
 */
public fun ArrayBufferView.hasBuffer(): Boolean = v8ArrayBufferViewHasBuffer(this)

/**
 * Get a shared pointer to the backing store of this array buffer. This
 * pointer coordinates the scope management of the internal storage
 * with any live ArrayBuffers on the heap, even across isolates. The embedder
 * should not attempt to manage scope of the storage through other means.
 */
public fun ArrayBufferView.getBackingStore(): SharedRef<BackingStore>? {
    val buffer = v8ArrayBufferViewBuffer(this)
    return buffer.asRef().map({ buffer1 -> buffer1.getBackingStore() })
}

/**
 * Returns the underlying storage for this `ArrayBufferView`, including the built-in `byteOffset`.
 * This is a more efficient way of calling `buffer(scope) -> data()`, and may be called without a
 * scope.
 */
public fun ArrayBufferView.data(): MutPtr = v8ArrayBufferViewBufferData(this).add(v8ArrayBufferViewByteOffset(this).toInt(), PrimitiveLayouts.U8)

/**
 * Size of a view in bytes.
 */
public fun ArrayBufferView.byteLength(): Int = (v8ArrayBufferViewByteLength(this)).toInt()

/**
 * Byte offset in |Buffer|.
 */
public fun ArrayBufferView.byteOffset(): Int = (v8ArrayBufferViewByteOffset(this)).toInt()

/**
 * Copy the contents of the ArrayBufferView's buffer to an embedder defined
 * memory without additional overhead that calling ArrayBufferView.Buffer
 * might incur.
 * Returns the number of bytes actually written.
 */
public fun ArrayBufferView.copyContents(dest: MutableList<UByte>): Int = (v8ArrayBufferViewCopyContents(this, (dest.asMutPtr()).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, dest.size.tryInto().unwrap())).toInt()

/**
 * Copy the contents of the ArrayBufferView's buffer to an embedder defined
 * memory without additional overhead that calling ArrayBufferView.Buffer
 * might incur.
 * Returns the number of bytes actually written.
 */
public fun ArrayBufferView.copyContentsUninit(dest: MutableList<MaybeUninit<UByte>>): Int = (v8ArrayBufferViewCopyContents(this, (dest.asMutPtr()).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, dest.size.tryInto().unwrap())).toInt()

/**
 * Returns the contents of the ArrayBufferView's buffer as a MemorySpan. If
 * the contents are on the V8 heap, they get copied into `storage`. Otherwise
 * a view into the off-heap backing store is returned. The provided storage
 * should be at least as large as the maximum on-heap size of a TypedArray,
 * which is available as `v8.TYPED_ARRAY_MAX_SIZE_IN_HEAP`.
 */
public fun ArrayBufferView.getContentsRawParts(storage: MutableList<UByte>): Pair<MutPtr, Int> =
    run {
        val span = v8ArrayBufferViewGetContents(this, MemorySpanT(data = storage.asMutPtr(), size = storage.size))
        Pair(span.data, span.size)
    }

/**
 * Returns the contents of the ArrayBufferView's buffer as a MemorySpan. If
 * the contents are on the V8 heap, they get copied into `storage`. Otherwise
 * a view into the off-heap backing store is returned. The provided storage
 * should be at least as large as the maximum on-heap size of a TypedArray,
 * which is available as `v8.TYPED_ARRAY_MAX_SIZE_IN_HEAP`.
 */
public fun ArrayBufferView.getContents(storage: MutableList<UByte>): List<UByte> =
    run {
        val (data, size) = this.getContentsRawParts(storage)
        if (data.isNull()) {
            check(size == 0)
            linearSliceView(dangling(), size.toInt(), PrimitiveLayouts.U8)
        } else {
            linearSliceView(data, size.toInt(), PrimitiveLayouts.U8)
        }
    }
