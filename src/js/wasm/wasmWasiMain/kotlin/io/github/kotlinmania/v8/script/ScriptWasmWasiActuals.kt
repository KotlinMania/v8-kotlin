@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.script

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ScriptCompile(context: ConstPtr, source: ConstPtr, origin: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptCompile")

public actual fun v8ScriptGetUnboundScript(script: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptGetUnboundScript")

public actual fun v8ScriptRun(script: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptRun")

public actual fun v8ScriptOriginConstruct(buf: MutPtr, resourceName: ConstPtr, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: ConstPtr, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptOriginConstruct")
}

public actual fun v8ScriptOriginScriptId(origin: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptOriginScriptId")

public actual fun v8ScriptOriginResourceName(origin: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptOriginResourceName")

public actual fun v8ScriptOriginSourceMapUrl(origin: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptV8ScriptOriginSourceMapUrl")
