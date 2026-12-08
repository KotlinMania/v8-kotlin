@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.wasm

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ConstMemorySpanT
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8CompiledWasmModuleDelete
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8CompiledWasmModuleGetWireBytesRef
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8CompiledWasmModuleSourceUrl
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmMemoryObjectBuffer
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationAbort
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationDelete
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationFinish
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationNew
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationOnBytesReceived
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleCompilationSetUrl
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleObjectCompile
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleObjectFromCompiledModule
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmModuleObjectGetCompiledModule
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingAbort
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingFinish
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingOnBytesReceived
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingSetHasCompiledModuleBytes
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingSetUrl
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingSharedPtrDestruct
import io.github.kotlinmania.v8.wasm.cinterop.v8WasmV8WasmStreamingUnpack
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8WasmStreamingUnpack(isolate: MutPtr, value: ConstPtr, that: MutPtr) {
    v8WasmV8WasmStreamingUnpack(isolate.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), that.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmStreamingSharedPtrDestruct(thisRef: MutPtr) {
    v8WasmV8WasmStreamingSharedPtrDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmStreamingSetHasCompiledModuleBytes(thisRef: MutPtr) {
    v8WasmV8WasmStreamingSetHasCompiledModuleBytes(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmStreamingOnBytesReceived(thisRef: MutPtr, data: ConstPtr, len: ULong) {
    v8WasmV8WasmStreamingOnBytesReceived(thisRef.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), len)
}

public actual fun v8WasmStreamingFinish(thisRef: MutPtr, callback: ModuleCachingCallback?) {
    v8WasmV8WasmStreamingFinish(thisRef.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8WasmStreamingAbort(thisRef: MutPtr, exception: ConstPtr) {
    v8WasmV8WasmStreamingAbort(thisRef.rawAddress.toCPointer<ByteVar>(), exception.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmStreamingSetUrl(thisRef: MutPtr, url: ConstPtr, len: ULong) {
    v8WasmV8WasmStreamingSetUrl(thisRef.rawAddress.toCPointer<ByteVar>(), url.rawAddress.toCPointer<ByteVar>(), len)
}

public actual fun v8ModuleCachingInterfaceGetWireBytes(iface: ConstPtr): ConstMemorySpanT =
    null as ConstMemorySpanT

public actual fun v8ModuleCachingInterfaceSetCachedCompiledModuleBytes(iface: MutPtr, bytes: ConstMemorySpanT): Boolean =
    Boolean()

public actual fun v8WasmModuleObjectFromCompiledModule(isolate: MutPtr, compiledModule: ConstPtr): ConstPtr =
    ConstPtr(v8WasmV8WasmModuleObjectFromCompiledModule(isolate.rawAddress.toCPointer<ByteVar>(), compiledModule.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8WasmModuleObjectGetCompiledModule(thisRef: ConstPtr): MutPtr =
    MutPtr(v8WasmV8WasmModuleObjectGetCompiledModule(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8WasmModuleObjectCompile(isolate: MutPtr, wireBytesData: ConstPtr, length: ULong): MutPtr =
    MutPtr(v8WasmV8WasmModuleObjectCompile(isolate.rawAddress.toCPointer<ByteVar>(), wireBytesData.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8CompiledWasmModuleGetWireBytesRef(thisRef: MutPtr, length: MutPtr): ConstPtr =
    ConstPtr(v8WasmV8CompiledWasmModuleGetWireBytesRef(thisRef.rawAddress.toCPointer<ByteVar>(), length.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8CompiledWasmModuleSourceUrl(thisRef: MutPtr, length: MutPtr): ConstPtr =
    ConstPtr(v8WasmV8CompiledWasmModuleSourceUrl(thisRef.rawAddress.toCPointer<ByteVar>(), length.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8CompiledWasmModuleDelete(thisRef: MutPtr) {
    v8WasmV8CompiledWasmModuleDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmMemoryObjectBuffer(thisRef: ConstPtr): MutPtr =
    MutPtr(v8WasmV8WasmMemoryObjectBuffer(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8WasmModuleCompilationNew(): MutPtr =
    MutPtr(v8WasmV8WasmModuleCompilationNew()?.toLong() ?: 0L)

public actual fun v8WasmModuleCompilationDelete(thisRef: MutPtr) {
    v8WasmV8WasmModuleCompilationDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmModuleCompilationOnBytesReceived(thisRef: MutPtr, bytes: ConstPtr, size: ULong) {
    v8WasmV8WasmModuleCompilationOnBytesReceived(thisRef.rawAddress.toCPointer<ByteVar>(), bytes.rawAddress.toCPointer<ByteVar>(), size)
}

public actual fun v8WasmModuleCompilationFinish(thisRef: MutPtr, isolate: MutPtr, cachingCallback: ModuleCachingCallback?, resolutionCallback: FnCallback, resolutionData: MutPtr, dropResolutionData: FnCallback1) {
    v8WasmV8WasmModuleCompilationFinish(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), resolutionData.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8WasmModuleCompilationAbort(thisRef: MutPtr) {
    v8WasmV8WasmModuleCompilationAbort(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef: MutPtr) {
    v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef: MutPtr, callback: FnCallback2, data: MutPtr, dropData: FnCallback1) {
    v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8WasmModuleCompilationSetUrl(thisRef: MutPtr, url: ConstPtr, length: ULong) {
    v8WasmV8WasmModuleCompilationSetUrl(thisRef.rawAddress.toCPointer<ByteVar>(), url.rawAddress.toCPointer<ByteVar>(), length)
}
