@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.sharedarraybuffer.cinterop.v8SharedArrayBufferV8SharedArrayBufferByteLength
import io.github.kotlinmania.v8.sharedarraybuffer.cinterop.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength
import io.github.kotlinmania.v8.sharedarraybuffer.cinterop.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData
import io.github.kotlinmania.v8.sharedarraybuffer.cinterop.v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore
import io.github.kotlinmania.v8.sharedarraybuffer.cinterop.v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength
import io.github.kotlinmania.v8.support.SharedRef
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    ConstPtr(v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate.rawAddress.toCPointer<ByteVar>(), byteLength)?.toLong() ?: 0L)

public actual fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    ConstPtr(v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate.rawAddress.toCPointer<ByteVar>(), backingStore.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong =
    v8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    null as SharedRef<BackingStore>

public actual fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    MutPtr(v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress.toCPointer<ByteVar>(), byteLength)?.toLong() ?: 0L)

public actual fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    MutPtr(v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data.rawAddress.toCPointer<ByteVar>(), byteLength, 0L.toCPointer<ByteVar>(), deleterData.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
