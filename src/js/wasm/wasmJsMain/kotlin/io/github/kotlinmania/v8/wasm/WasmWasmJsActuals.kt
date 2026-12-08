@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.wasm

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ConstMemorySpanT

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initWasmNapiAddon(): Boolean

private val wasmNapiAvailable: Boolean = initWasmNapiAddon()

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingUnpack(p0, p1, p2)")
private external fun wasmV8WasmV8WasmStreamingUnpack(p0: String, p1: String, p2: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingSharedPtrDestruct(p0)")
private external fun wasmV8WasmV8WasmStreamingSharedPtrDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingSetHasCompiledModuleBytes(p0)")
private external fun wasmV8WasmV8WasmStreamingSetHasCompiledModuleBytes(p0: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingOnBytesReceived(p0, p1, p2)")
private external fun wasmV8WasmV8WasmStreamingOnBytesReceived(p0: String, p1: String, p2: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingFinish(p0, p1)")
private external fun wasmV8WasmV8WasmStreamingFinish(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingAbort(p0, p1)")
private external fun wasmV8WasmV8WasmStreamingAbort(p0: String, p1: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8WasmV8WasmStreamingSetUrl(p0, p1, p2)")
private external fun wasmV8WasmV8WasmStreamingSetUrl(p0: String, p1: String, p2: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8WasmV8WasmModuleObjectFromCompiledModule(p0, p1)")
private external fun wasmV8WasmV8WasmModuleObjectFromCompiledModule(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmModuleObjectGetCompiledModule(p0)")
private external fun wasmV8WasmV8WasmModuleObjectGetCompiledModule(p0: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8WasmV8WasmModuleObjectCompile(p0, p1, p2)")
private external fun wasmV8WasmV8WasmModuleObjectCompile(p0: String, p1: String, p2: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8WasmV8CompiledWasmModuleGetWireBytesRef(p0, p1)")
private external fun wasmV8WasmV8CompiledWasmModuleGetWireBytesRef(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8WasmV8CompiledWasmModuleSourceUrl(p0, p1)")
private external fun wasmV8WasmV8CompiledWasmModuleSourceUrl(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8CompiledWasmModuleDelete(p0)")
private external fun wasmV8WasmV8CompiledWasmModuleDelete(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmMemoryObjectBuffer(p0)")
private external fun wasmV8WasmV8WasmMemoryObjectBuffer(p0: String): String

@JsFun("() => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationNew()")
private external fun wasmV8WasmV8WasmModuleCompilationNew(): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationDelete(p0)")
private external fun wasmV8WasmV8WasmModuleCompilationDelete(p0: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationOnBytesReceived(p0, p1, p2)")
private external fun wasmV8WasmV8WasmModuleCompilationOnBytesReceived(p0: String, p1: String, p2: String)

@JsFun("(p0, p1, p2, p3, p4, p5) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationFinish(p0, p1, p2, p3, p4, p5)")
private external fun wasmV8WasmV8WasmModuleCompilationFinish(p0: String, p1: String, p2: String, p3: String, p4: String, p5: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationAbort(p0)")
private external fun wasmV8WasmV8WasmModuleCompilationAbort(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(p0)")
private external fun wasmV8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(p0: String)

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(p0, p1, p2, p3)")
private external fun wasmV8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(p0: String, p1: String, p2: String, p3: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8WasmV8WasmModuleCompilationSetUrl(p0, p1, p2)")
private external fun wasmV8WasmV8WasmModuleCompilationSetUrl(p0: String, p1: String, p2: String)

public actual fun v8WasmStreamingUnpack(isolate: MutPtr, value: ConstPtr, that: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingUnpack(isolate.rawAddress.toString(), value.rawAddress.toString(), that.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmStreamingSharedPtrDestruct(thisRef: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingSharedPtrDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmStreamingSetHasCompiledModuleBytes(thisRef: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingSetHasCompiledModuleBytes(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmStreamingOnBytesReceived(thisRef: MutPtr, data: ConstPtr, len: ULong) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingOnBytesReceived(thisRef.rawAddress.toString(), data.rawAddress.toString(), len.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmStreamingFinish(thisRef: MutPtr, callback: ModuleCachingCallback?) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingFinish(thisRef.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmStreamingAbort(thisRef: MutPtr, exception: ConstPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingAbort(thisRef.rawAddress.toString(), exception.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmStreamingSetUrl(thisRef: MutPtr, url: ConstPtr, len: ULong) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmStreamingSetUrl(thisRef.rawAddress.toString(), url.rawAddress.toString(), len.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ModuleCachingInterfaceGetWireBytes(iface: ConstPtr): ConstMemorySpanT =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleCachingInterfaceSetCachedCompiledModuleBytes(iface: MutPtr, bytes: ConstMemorySpanT): Boolean =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WasmModuleObjectFromCompiledModule(isolate: MutPtr, compiledModule: ConstPtr): ConstPtr =
    if (wasmNapiAvailable) ConstPtr(wasmV8WasmV8WasmModuleObjectFromCompiledModule(isolate.rawAddress.toString(), compiledModule.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WasmModuleObjectGetCompiledModule(thisRef: ConstPtr): MutPtr =
    if (wasmNapiAvailable) MutPtr(wasmV8WasmV8WasmModuleObjectGetCompiledModule(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WasmModuleObjectCompile(isolate: MutPtr, wireBytesData: ConstPtr, length: ULong): MutPtr =
    if (wasmNapiAvailable) MutPtr(wasmV8WasmV8WasmModuleObjectCompile(isolate.rawAddress.toString(), wireBytesData.rawAddress.toString(), length.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8CompiledWasmModuleGetWireBytesRef(thisRef: MutPtr, length: MutPtr): ConstPtr =
    if (wasmNapiAvailable) ConstPtr(wasmV8WasmV8CompiledWasmModuleGetWireBytesRef(thisRef.rawAddress.toString(), length.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8CompiledWasmModuleSourceUrl(thisRef: MutPtr, length: MutPtr): ConstPtr =
    if (wasmNapiAvailable) ConstPtr(wasmV8WasmV8CompiledWasmModuleSourceUrl(thisRef.rawAddress.toString(), length.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8CompiledWasmModuleDelete(thisRef: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8CompiledWasmModuleDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmMemoryObjectBuffer(thisRef: ConstPtr): MutPtr =
    if (wasmNapiAvailable) MutPtr(wasmV8WasmV8WasmMemoryObjectBuffer(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WasmModuleCompilationNew(): MutPtr =
    if (wasmNapiAvailable) MutPtr(wasmV8WasmV8WasmModuleCompilationNew().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WasmModuleCompilationDelete(thisRef: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmModuleCompilationOnBytesReceived(thisRef: MutPtr, bytes: ConstPtr, size: ULong) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationOnBytesReceived(thisRef.rawAddress.toString(), bytes.rawAddress.toString(), size.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmModuleCompilationFinish(thisRef: MutPtr, isolate: MutPtr, cachingCallback: ModuleCachingCallback?, resolutionCallback: FnCallback, resolutionData: MutPtr, dropResolutionData: FnCallback1) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationFinish(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), 0L.toString(), 0L.toString(), resolutionData.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmModuleCompilationAbort(thisRef: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationAbort(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef: MutPtr) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef: MutPtr, callback: FnCallback2, data: MutPtr, dropData: FnCallback1) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef.rawAddress.toString(), 0L.toString(), data.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WasmModuleCompilationSetUrl(thisRef: MutPtr, url: ConstPtr, length: ULong) {
    if (wasmNapiAvailable) {
        wasmV8WasmV8WasmModuleCompilationSetUrl(thisRef.rawAddress.toString(), url.rawAddress.toString(), length.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
