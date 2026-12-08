@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.microtask

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.isolate.MicrotasksPolicy

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8MicrotaskQueueNew(isolate: MutPtr, policy: MicrotasksPolicy): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8MicrotaskV8MicrotaskQueueNew")

public actual fun v8MicrotaskQueueDestruct(queue: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8MicrotaskV8MicrotaskQueueDestruct")
}

public actual fun v8MicrotaskQueuePerformCheckpoint(isolate: MutPtr, queue: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8MicrotaskV8MicrotaskQueuePerformCheckpoint")
}

public actual fun v8MicrotaskQueueIsRunningMicrotasks(queue: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks")

public actual fun v8MicrotaskQueueGetMicrotasksScopeDepth(queue: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth")

public actual fun v8MicrotaskQueueEnqueueMicrotask(isolate: MutPtr, queue: ConstPtr, microtask: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8MicrotaskV8MicrotaskQueueEnqueueMicrotask")
}
