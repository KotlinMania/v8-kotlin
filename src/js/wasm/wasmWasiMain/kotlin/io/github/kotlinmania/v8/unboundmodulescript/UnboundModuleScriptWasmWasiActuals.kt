@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.unboundmodulescript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8UnboundModuleScriptCreateCodeCache(script: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache")

public actual fun v8UnboundModuleScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl")

public actual fun v8UnboundModuleScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl")
