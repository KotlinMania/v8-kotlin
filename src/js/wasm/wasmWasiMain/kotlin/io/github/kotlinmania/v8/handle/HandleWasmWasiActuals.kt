@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.handle

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8LocalNew")

public actual fun v8GlobalNew(isolate: MutPtr, data: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8GlobalNew")

public actual fun v8GlobalNewWeak(isolate: MutPtr, data: ConstPtr, parameter: ConstPtr, callback: V8GlobalNewWeakCallbackCallback): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8GlobalNewWeak")

public actual fun v8GlobalReset(data: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8GlobalReset")
}

public actual fun v8WeakCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8WeakCallbackInfoGetIsolate")

public actual fun v8WeakCallbackInfoGetParameter(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8WeakCallbackInfoGetParameter")

public actual fun v8WeakCallbackInfoSetSecondPassCallback(thisRef: ConstPtr, callback: V8GlobalNewWeakCallbackCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8WeakCallbackInfoSetSecondPassCallback")
}

public actual fun v8TracedReferenceConstruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8TracedReferenceConstruct")
}

public actual fun v8TracedReferenceDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8TracedReferenceDestruct")
}

public actual fun v8TracedReferenceReset(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8TracedReferenceReset")
}

public actual fun v8TracedReferenceGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8TracedReferenceGet")

public actual fun v8EternalConstruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8EternalConstruct")
}

public actual fun v8EternalDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8EternalDestruct")
}

public actual fun v8EternalClear(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8EternalClear")
}

public actual fun v8EternalGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8EternalGet")

public actual fun v8EternalSet(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8EternalSet")
}

public actual fun v8EternalIsEmpty(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8HandleV8EternalIsEmpty")
