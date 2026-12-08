@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerSourceConstruct")
}

public actual fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerSourceDestruct")
}

public actual fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerSourceGetCachedData")

public actual fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerCachedDataNew")

public actual fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerCachedDataDelete")
}

public actual fun v8ScriptCompilerCompileModule(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerCompileModule")

public actual fun v8ScriptCompilerCompile(context: ConstPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerCompile")

public actual fun v8ScriptCompilerCompileFunction(context: ConstPtr, source: MutPtr, argumentsCount: ULong, arguments: ConstPtr, contextExtensionsCount: ULong, contextExtensions: ConstPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerCompileFunction")

public actual fun v8ScriptCompilerCompileUnboundScript(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScriptCompilerV8ScriptCompilerCompileUnboundScript")

@kotlin.wasm.WasmImport("v8", "v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag")
private external fun wasiV8ScriptCompilerV8ScriptCompilerCachedDataVersionTag(): Int

public actual fun v8ScriptCompilerCachedDataVersionTag(): UInt =
    wasiV8ScriptCompilerV8ScriptCompilerCachedDataVersionTag().toUInt()
