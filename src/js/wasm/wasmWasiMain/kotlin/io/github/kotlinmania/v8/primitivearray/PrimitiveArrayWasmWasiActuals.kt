@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.primitivearray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8PrimitiveArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PrimitiveArrayV8PrimitiveArrayNew")

public actual fun v8PrimitiveArrayLength(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PrimitiveArrayV8PrimitiveArrayLength")

public actual fun v8PrimitiveArraySet(thisRef: ConstPtr, isolate: MutPtr, index: Int, item: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PrimitiveArrayV8PrimitiveArraySet")
}

public actual fun v8PrimitiveArrayGet(thisRef: ConstPtr, isolate: MutPtr, index: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PrimitiveArrayV8PrimitiveArrayGet")
