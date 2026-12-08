@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initScriptCompilerNapiAddon(): Boolean

private val scriptCompilerNapiAvailable: Boolean = initScriptCompilerNapiAddon()

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8ScriptCompilerV8ScriptCompilerSourceConstruct(p0, p1, p2, p3)")
private external fun wasmV8ScriptCompilerV8ScriptCompilerSourceConstruct(p0: String, p1: String, p2: String, p3: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptCompilerV8ScriptCompilerSourceDestruct(p0)")
private external fun wasmV8ScriptCompilerV8ScriptCompilerSourceDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(p0)")
private external fun wasmV8ScriptCompilerV8ScriptCompilerSourceGetCachedData(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScriptCompilerV8ScriptCompilerCachedDataNew(p0, p1)")
private external fun wasmV8ScriptCompilerV8ScriptCompilerCachedDataNew(p0: String, p1: Int): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptCompilerV8ScriptCompilerCachedDataDelete(p0)")
private external fun wasmV8ScriptCompilerV8ScriptCompilerCachedDataDelete(p0: String)

@JsFun("() => globalThis.__km_napi_v8.v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag()")
private external fun wasmV8ScriptCompilerV8ScriptCompilerCachedDataVersionTag(): Int

public actual fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr) {
    if (scriptCompilerNapiAvailable) {
        wasmV8ScriptCompilerV8ScriptCompilerSourceConstruct(buf.rawAddress.toString(), sourceString.rawAddress.toString(), origin.rawAddress.toString(), cachedData.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr) {
    if (scriptCompilerNapiAvailable) {
        wasmV8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr =
    if (scriptCompilerNapiAvailable) ConstPtr(wasmV8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr =
    if (scriptCompilerNapiAvailable) MutPtr(wasmV8ScriptCompilerV8ScriptCompilerCachedDataNew(data.rawAddress.toString(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr) {
    if (scriptCompilerNapiAvailable) {
        wasmV8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptCompilerCompileModule(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCompile(context: ConstPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCompileFunction(context: ConstPtr, source: MutPtr, argumentsCount: ULong, arguments: ConstPtr, contextExtensionsCount: ULong, contextExtensions: ConstPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCompileUnboundScript(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCachedDataVersionTag(): UInt =
    if (scriptCompilerNapiAvailable) wasmV8ScriptCompilerV8ScriptCompilerCachedDataVersionTag().toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")
