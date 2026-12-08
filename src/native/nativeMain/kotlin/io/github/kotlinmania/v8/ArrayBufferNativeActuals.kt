@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferStdSharedPtrV8BackingStoreGet
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferStdSharedPtrV8BackingStoreReset
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferStdSharedPtrV8BackingStoreUseCount
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferAllocatorDelete
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferByteLength
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferData
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferIsDetachable
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferNewBackingStoreWithData
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferNewWithBackingStore
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferNewWithByteLength
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferSetDetachKey
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8ArrayBufferWasDetached
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8BackingStoreByteLength
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8BackingStoreData
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8BackingStoreDelete
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8BackingStoreIsShared
import io.github.kotlinmania.v8.cinterop.v8ArrayBufferV8DataViewNew
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ArrayBufferAllocatorNewDefaultAllocator(): MutPtr =
    MutPtr(v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator()?.toLong() ?: 0L)

public actual fun v8ArrayBufferAllocatorDelete(thisRef: MutPtr) {
    v8ArrayBufferV8ArrayBufferAllocatorDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    ConstPtr(v8ArrayBufferV8ArrayBufferNewWithByteLength(isolate.rawAddress.toCPointer<ByteVar>(), byteLength)?.toLong() ?: 0L)

public actual fun v8ArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    ConstPtr(v8ArrayBufferV8ArrayBufferNewWithBackingStore(isolate.rawAddress.toCPointer<ByteVar>(), backingStore.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ArrayBufferDetach(thisRef: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ArrayBufferSetDetachKey(thisRef: ConstPtr, key: ConstPtr) {
    v8ArrayBufferV8ArrayBufferSetDetachKey(thisRef.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ArrayBufferData(thisRef: ConstPtr): MutPtr =
    MutPtr(v8ArrayBufferV8ArrayBufferData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ArrayBufferIsDetachable(thisRef: ConstPtr): Boolean =
    v8ArrayBufferV8ArrayBufferIsDetachable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferWasDetached(thisRef: ConstPtr): Boolean =
    v8ArrayBufferV8ArrayBufferWasDetached(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferByteLength(thisRef: ConstPtr): ULong =
    v8ArrayBufferV8ArrayBufferByteLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    null as SharedRef<BackingStore>

public actual fun v8ArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    MutPtr(v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress.toCPointer<ByteVar>(), byteLength)?.toLong() ?: 0L)

public actual fun v8ArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    MutPtr(v8ArrayBufferV8ArrayBufferNewBackingStoreWithData(data.rawAddress.toCPointer<ByteVar>(), byteLength, 0L.toCPointer<ByteVar>(), deleterData.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8BackingStoreData(thisRef: ConstPtr): MutPtr =
    MutPtr(v8ArrayBufferV8BackingStoreData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8BackingStoreByteLength(thisRef: ConstPtr): ULong =
    v8ArrayBufferV8BackingStoreByteLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8BackingStoreIsShared(thisRef: ConstPtr): Boolean =
    v8ArrayBufferV8BackingStoreIsShared(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8BackingStoreIsResizableByUserJavaScript(thisRef: ConstPtr): Boolean =
    v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8BackingStoreDelete(thisRef: MutPtr) {
    v8ArrayBufferV8BackingStoreDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8DataViewNew(arraybuffer: ConstPtr, byteOffset: ULong, length: ULong): ConstPtr =
    ConstPtr(v8ArrayBufferV8DataViewNew(arraybuffer.rawAddress.toCPointer<ByteVar>(), byteOffset, length)?.toLong() ?: 0L)

public actual fun stdSharedPtrV8BackingStoreCopy(ptr: ConstPtr): SharedPtrBase<BackingStore> =
    null as SharedPtrBase<BackingStore>

public actual fun stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore> =
    null as SharedPtrBase<BackingStore>

public actual fun stdSharedPtrV8BackingStoreGet(ptr: ConstPtr): MutPtr =
    MutPtr(v8ArrayBufferStdSharedPtrV8BackingStoreGet(ptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun stdSharedPtrV8BackingStoreReset(ptr: MutPtr) {
    v8ArrayBufferStdSharedPtrV8BackingStoreReset(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun stdSharedPtrV8BackingStoreUseCount(ptr: ConstPtr): Long =
    v8ArrayBufferStdSharedPtrV8BackingStoreUseCount(ptr.rawAddress.toCPointer<ByteVar>())

public actual fun stdSharedPtrV8ArrayBufferAllocatorCopy(ptr: ConstPtr): SharedPtrBase<Allocator> =
    null as SharedPtrBase<Allocator>

public actual fun stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator> =
    null as SharedPtrBase<Allocator>

public actual fun stdSharedPtrV8ArrayBufferAllocatorGet(ptr: ConstPtr): MutPtr =
    MutPtr(v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(ptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun stdSharedPtrV8ArrayBufferAllocatorReset(ptr: MutPtr) {
    v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: ConstPtr): Long =
    v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(ptr.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayBufferAllocatorNewRustAllocator(handle: ConstPtr, vtable: ConstPtr): MutPtr =
    MutPtr(v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(handle.rawAddress.toCPointer<ByteVar>(), vtable.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
