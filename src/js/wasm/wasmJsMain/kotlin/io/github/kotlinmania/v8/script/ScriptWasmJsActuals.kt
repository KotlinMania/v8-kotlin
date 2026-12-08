@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.script

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initScriptNapiAddon(): Boolean

private val scriptNapiAvailable: Boolean = initScriptNapiAddon()

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ScriptV8ScriptCompile(p0, p1, p2)")
private external fun wasmV8ScriptV8ScriptCompile(p0: String, p1: String, p2: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptV8ScriptGetUnboundScript(p0)")
private external fun wasmV8ScriptV8ScriptGetUnboundScript(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScriptV8ScriptRun(p0, p1)")
private external fun wasmV8ScriptV8ScriptRun(p0: String, p1: String): String

@JsFun("(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10) => globalThis.__km_napi_v8.v8ScriptV8ScriptOriginConstruct(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10)")
private external fun wasmV8ScriptV8ScriptOriginConstruct(p0: String, p1: String, p2: Int, p3: Int, p4: Boolean, p5: Int, p6: String, p7: Boolean, p8: Boolean, p9: Boolean, p10: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptV8ScriptOriginScriptId(p0)")
private external fun wasmV8ScriptV8ScriptOriginScriptId(p0: String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptV8ScriptOriginResourceName(p0)")
private external fun wasmV8ScriptV8ScriptOriginResourceName(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptV8ScriptOriginSourceMapUrl(p0)")
private external fun wasmV8ScriptV8ScriptOriginSourceMapUrl(p0: String): String

public actual fun v8ScriptCompile(context: ConstPtr, source: ConstPtr, origin: ConstPtr): ConstPtr =
    if (scriptNapiAvailable) ConstPtr(wasmV8ScriptV8ScriptCompile(context.rawAddress.toString(), source.rawAddress.toString(), origin.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptGetUnboundScript(script: ConstPtr): ConstPtr =
    if (scriptNapiAvailable) ConstPtr(wasmV8ScriptV8ScriptGetUnboundScript(script.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptRun(script: ConstPtr, context: ConstPtr): ConstPtr =
    if (scriptNapiAvailable) ConstPtr(wasmV8ScriptV8ScriptRun(script.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOriginConstruct(buf: MutPtr, resourceName: ConstPtr, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: ConstPtr, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: ConstPtr) {
    if (scriptNapiAvailable) {
        wasmV8ScriptV8ScriptOriginConstruct(buf.rawAddress.toString(), resourceName.rawAddress.toString(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.rawAddress.toString(), resourceIsOpaque, isWasm, isModule, hostDefinedOptions.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptOriginScriptId(origin: ConstPtr): Int =
    if (scriptNapiAvailable) wasmV8ScriptV8ScriptOriginScriptId(origin.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOriginResourceName(origin: ConstPtr): ConstPtr =
    if (scriptNapiAvailable) ConstPtr(wasmV8ScriptV8ScriptOriginResourceName(origin.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOriginSourceMapUrl(origin: ConstPtr): ConstPtr =
    if (scriptNapiAvailable) ConstPtr(wasmV8ScriptV8ScriptOriginSourceMapUrl(origin.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
