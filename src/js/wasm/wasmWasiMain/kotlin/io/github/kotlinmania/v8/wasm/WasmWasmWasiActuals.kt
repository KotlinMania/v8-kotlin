@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.wasm

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ConstMemorySpanT

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8WasmStreamingUnpack(isolate: MutPtr, value: ConstPtr, that: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingUnpack")
}

public actual fun v8WasmStreamingSharedPtrDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingSharedPtrDestruct")
}

public actual fun v8WasmStreamingSetHasCompiledModuleBytes(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingSetHasCompiledModuleBytes")
}

public actual fun v8WasmStreamingOnBytesReceived(thisRef: MutPtr, data: ConstPtr, len: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingOnBytesReceived")
}

public actual fun v8WasmStreamingFinish(thisRef: MutPtr, callback: ModuleCachingCallback?) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingFinish")
}

public actual fun v8WasmStreamingAbort(thisRef: MutPtr, exception: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingAbort")
}

public actual fun v8WasmStreamingSetUrl(thisRef: MutPtr, url: ConstPtr, len: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmStreamingSetUrl")
}

public actual fun v8ModuleCachingInterfaceGetWireBytes(iface: ConstPtr): ConstMemorySpanT =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8ModuleCachingInterfaceGetWireBytes")

public actual fun v8ModuleCachingInterfaceSetCachedCompiledModuleBytes(iface: MutPtr, bytes: ConstMemorySpanT): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8ModuleCachingInterfaceSetCachedCompiledModuleBytes")

public actual fun v8WasmModuleObjectFromCompiledModule(isolate: MutPtr, compiledModule: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleObjectFromCompiledModule")

public actual fun v8WasmModuleObjectGetCompiledModule(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleObjectGetCompiledModule")

public actual fun v8WasmModuleObjectCompile(isolate: MutPtr, wireBytesData: ConstPtr, length: ULong): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleObjectCompile")

public actual fun v8CompiledWasmModuleGetWireBytesRef(thisRef: MutPtr, length: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8CompiledWasmModuleGetWireBytesRef")

public actual fun v8CompiledWasmModuleSourceUrl(thisRef: MutPtr, length: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8CompiledWasmModuleSourceUrl")

public actual fun v8CompiledWasmModuleDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8CompiledWasmModuleDelete")
}

public actual fun v8WasmMemoryObjectBuffer(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmMemoryObjectBuffer")

public actual fun v8WasmModuleCompilationNew(): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationNew")

public actual fun v8WasmModuleCompilationDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationDelete")
}

public actual fun v8WasmModuleCompilationOnBytesReceived(thisRef: MutPtr, bytes: ConstPtr, size: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationOnBytesReceived")
}

public actual fun v8WasmModuleCompilationFinish(thisRef: MutPtr, isolate: MutPtr, cachingCallback: ModuleCachingCallback?, resolutionCallback: FnCallback, resolutionData: MutPtr, dropResolutionData: FnCallback1) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationFinish")
}

public actual fun v8WasmModuleCompilationAbort(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationAbort")
}

public actual fun v8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes")
}

public actual fun v8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef: MutPtr, callback: FnCallback2, data: MutPtr, dropData: FnCallback1) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback")
}

public actual fun v8WasmModuleCompilationSetUrl(thisRef: MutPtr, url: ConstPtr, length: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8WasmV8WasmModuleCompilationSetUrl")
}
