@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.support.SharedRef

private object SharedArrayBufferJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate: Long, byteLength: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate: Long, backingStore: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate: Long, byteLength: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data: Long, byteLength: Long, deleter: Long, deleterData: Long): Long
}

public actual fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    ConstPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate.rawAddress, byteLength.toLong()))

public actual fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    ConstPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate.rawAddress, backingStore.rawAddress))

public actual fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong =
    SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef.rawAddress).toULong()

public actual fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    null as SharedRef<BackingStore>

public actual fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    MutPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress, byteLength.toLong()))

public actual fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    MutPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data.rawAddress, byteLength.toLong(), 0L, deleterData.rawAddress))
