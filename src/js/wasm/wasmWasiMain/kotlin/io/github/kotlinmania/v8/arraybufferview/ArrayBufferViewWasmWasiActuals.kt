@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.MemorySpanT

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewBuffer")

public actual fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewBufferData")

public actual fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewByteLength")

public actual fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewByteOffset")

public actual fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewHasBuffer")

public actual fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewCopyContents")

public actual fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ArrayBufferViewV8ArrayBufferViewGetContents")
