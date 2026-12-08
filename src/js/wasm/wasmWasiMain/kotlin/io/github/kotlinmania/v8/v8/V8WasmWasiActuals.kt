@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.v8.GlobalState.*

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8V8SetFlagsFromCommandLine(argc: MutPtr, argv: MutPtr, usage: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8V8V8SetFlagsFromCommandLine")
}

public actual fun v8V8SetFlagsFromString(flags: ConstPtr, length: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8V8V8SetFlagsFromString")
}

public actual fun v8V8SetEntropySource(callback: EntropySource) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8V8V8SetEntropySource")
}

public actual fun v8V8GetVersion(): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8V8V8GetVersion")

public actual fun v8V8InitializePlatform(platform: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8V8V8InitializePlatform")
}

@kotlin.wasm.WasmImport("v8", "v8V8V8Initialize")
private external fun wasiV8V8V8Initialize(): Unit

public actual fun v8V8Initialize(): Unit =
    wasiV8V8V8Initialize()

@kotlin.wasm.WasmImport("v8", "v8V8V8Dispose")
private external fun wasiV8V8V8Dispose(): Int

public actual fun v8V8Dispose(): Boolean =
    (wasiV8V8V8Dispose() != 0)

@kotlin.wasm.WasmImport("v8", "v8V8V8DisposePlatform")
private external fun wasiV8V8V8DisposePlatform(): Unit

public actual fun v8V8DisposePlatform(): Unit =
    wasiV8V8V8DisposePlatform()

public actual fun v8V8SetFatalErrorHandler(that: V8FatalErrorCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8V8V8SetFatalErrorHandler")
}
