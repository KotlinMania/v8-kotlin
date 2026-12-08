@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.MemorySpanT

private object ArrayBufferViewJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef: Long, dest: Long, byteLength: Int): Long
}

public actual fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef.rawAddress))

public actual fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr =
    MutPtr(ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef.rawAddress))

public actual fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef.rawAddress).toULong()

public actual fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef.rawAddress).toULong()

public actual fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef.rawAddress)

public actual fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef.rawAddress, dest.rawAddress, byteLength).toULong()

public actual fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT =
    null as MemorySpanT
