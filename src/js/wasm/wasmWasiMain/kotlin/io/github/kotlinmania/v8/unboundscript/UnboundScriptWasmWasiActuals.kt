@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.unboundscript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8UnboundScriptBindToCurrentContext(script: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundScriptV8UnboundScriptBindToCurrentContext")

public actual fun v8UnboundScriptCreateCodeCache(script: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundScriptV8UnboundScriptCreateCodeCache")

public actual fun v8UnboundScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundScriptV8UnboundScriptGetSourceMappingUrl")

public actual fun v8UnboundScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8UnboundScriptV8UnboundScriptGetSourceUrl")
