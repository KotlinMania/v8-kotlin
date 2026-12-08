@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ArrayBufferAllocatorNewDefaultAllocator(): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator")

public actual fun v8ArrayBufferAllocatorDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferAllocatorDelete")
}

public actual fun v8ArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferNewWithByteLength")

public actual fun v8ArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferNewWithBackingStore")

public actual fun v8ArrayBufferDetach(thisRef: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferDetach")

public actual fun v8ArrayBufferSetDetachKey(thisRef: ConstPtr, key: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferSetDetachKey")
}

public actual fun v8ArrayBufferData(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferData")

public actual fun v8ArrayBufferIsDetachable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferIsDetachable")

public actual fun v8ArrayBufferWasDetached(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferWasDetached")

public actual fun v8ArrayBufferByteLength(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferByteLength")

public actual fun v8ArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferGetBackingStore")

public actual fun v8ArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength")

public actual fun v8ArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferNewBackingStoreWithData")

public actual fun v8BackingStoreData(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8BackingStoreData")

public actual fun v8BackingStoreByteLength(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8BackingStoreByteLength")

public actual fun v8BackingStoreIsShared(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8BackingStoreIsShared")

public actual fun v8BackingStoreIsResizableByUserJavaScript(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript")

public actual fun v8BackingStoreDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8BackingStoreDelete")
}

public actual fun v8DataViewNew(arraybuffer: ConstPtr, byteOffset: ULong, length: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8DataViewNew")

public actual fun stdSharedPtrV8BackingStoreCopy(ptr: ConstPtr): SharedPtrBase<BackingStore> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8BackingStoreCopy")

public actual fun stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8BackingStoreConvertStdUniquePtr")

public actual fun stdSharedPtrV8BackingStoreGet(ptr: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8BackingStoreGet")

public actual fun stdSharedPtrV8BackingStoreReset(ptr: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8BackingStoreReset")
}

public actual fun stdSharedPtrV8BackingStoreUseCount(ptr: ConstPtr): Long =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8BackingStoreUseCount")

public actual fun stdSharedPtrV8ArrayBufferAllocatorCopy(ptr: ConstPtr): SharedPtrBase<Allocator> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorCopy")

public actual fun stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr")

public actual fun stdSharedPtrV8ArrayBufferAllocatorGet(ptr: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet")

public actual fun stdSharedPtrV8ArrayBufferAllocatorReset(ptr: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset")
}

public actual fun stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: ConstPtr): Long =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount")

public actual fun v8ArrayBufferAllocatorNewRustAllocator(handle: ConstPtr, vtable: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator")
