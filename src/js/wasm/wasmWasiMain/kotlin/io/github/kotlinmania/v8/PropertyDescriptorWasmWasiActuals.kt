@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8PropertyDescriptorConstruct(out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorConstruct")
}

public actual fun v8PropertyDescriptorConstructValue(thisRef: ConstPtr, value: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorConstructValue")
}

public actual fun v8PropertyDescriptorConstructValueWritable(thisRef: ConstPtr, value: ConstPtr, writable: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable")
}

public actual fun v8PropertyDescriptorConstructGetSet(thisRef: ConstPtr, get: ConstPtr, set: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorConstructGetSet")
}

public actual fun v8PropertyDescriptorDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorDestruct")
}

public actual fun v8PropertyDescriptorConfigurable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorConfigurable")

public actual fun v8PropertyDescriptorEnumerable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorEnumerable")

public actual fun v8PropertyDescriptorWritable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorWritable")

public actual fun v8PropertyDescriptorValue(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorValue")

public actual fun v8PropertyDescriptorGet(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorGet")

public actual fun v8PropertyDescriptorSet(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorSet")

public actual fun v8PropertyDescriptorHasConfigurable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorHasConfigurable")

public actual fun v8PropertyDescriptorHasEnumerable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorHasEnumerable")

public actual fun v8PropertyDescriptorHasWritable(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorHasWritable")

public actual fun v8PropertyDescriptorHasValue(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorHasValue")

public actual fun v8PropertyDescriptorHasGet(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorHasGet")

public actual fun v8PropertyDescriptorHasSet(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorHasSet")

public actual fun v8PropertyDescriptorSetEnumerable(thisRef: MutPtr, enumerable: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorSetEnumerable")
}

public actual fun v8PropertyDescriptorSetConfigurable(thisRef: MutPtr, configurable: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PropertyDescriptorV8PropertyDescriptorSetConfigurable")
}
