@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.isolatecreateparams.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8IsolateCreateParamsConstruct(buf: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct")
}

@kotlin.wasm.WasmImport("v8", "v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof")
private external fun wasiV8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof(): Long

public actual fun v8IsolateCreateParamsSizeof(): ULong =
    wasiV8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof().toULong()

public actual fun v8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints: MutPtr, initialHeapSizeInBytes: ULong, maximumHeapSizeInBytes: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize")
}

public actual fun v8ResourceConstraintsConfigureDefaults(constraints: MutPtr, physicalMemory: ULong, virtualMemoryLimit: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults")
}

public actual fun v8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes")

public actual fun v8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes")
}

public actual fun v8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes")

public actual fun v8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes")
}

public actual fun v8ResourceConstraintsCodeRangeSizeInBytes(constraints: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes")

public actual fun v8ResourceConstraintsSetCodeRangeSizeInBytes(constraints: MutPtr, limit: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes")
}

public actual fun v8ResourceConstraintsStackLimit(constraints: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit")

public actual fun v8ResourceConstraintsSetStackLimit(constraints: MutPtr, value: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit")
}

public actual fun v8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes")

public actual fun v8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes")
}

public actual fun v8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes")

public actual fun v8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes")
}
