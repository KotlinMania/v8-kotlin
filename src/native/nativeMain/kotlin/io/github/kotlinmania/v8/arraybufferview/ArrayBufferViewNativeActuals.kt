@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.MemorySpanT
import io.github.kotlinmania.v8.arraybufferview.cinterop.v8ArrayBufferViewV8ArrayBufferViewBuffer
import io.github.kotlinmania.v8.arraybufferview.cinterop.v8ArrayBufferViewV8ArrayBufferViewBufferData
import io.github.kotlinmania.v8.arraybufferview.cinterop.v8ArrayBufferViewV8ArrayBufferViewByteLength
import io.github.kotlinmania.v8.arraybufferview.cinterop.v8ArrayBufferViewV8ArrayBufferViewByteOffset
import io.github.kotlinmania.v8.arraybufferview.cinterop.v8ArrayBufferViewV8ArrayBufferViewCopyContents
import io.github.kotlinmania.v8.arraybufferview.cinterop.v8ArrayBufferViewV8ArrayBufferViewHasBuffer
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr =
    MutPtr(v8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong =
    v8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong =
    v8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean =
    v8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong =
    v8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef.rawAddress.toCPointer<ByteVar>(), dest.rawAddress.toCPointer<ByteVar>(), byteLength)

public actual fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT =
    null as MemorySpanT
