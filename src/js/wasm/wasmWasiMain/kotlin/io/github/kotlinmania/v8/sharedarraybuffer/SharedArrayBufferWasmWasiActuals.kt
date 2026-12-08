@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.support.SharedRef

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength")

public actual fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore")

public actual fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SharedArrayBufferV8SharedArrayBufferByteLength")

public actual fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SharedArrayBufferV8SharedArrayBufferGetBackingStore")

public actual fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength")

public actual fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData")
