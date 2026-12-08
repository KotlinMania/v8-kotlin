@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.scriptormodule

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initScriptOrModuleNapiAddon(): Boolean

private val scriptOrModuleNapiAvailable: Boolean = initScriptOrModuleNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptOrModuleV8ScriptOrModuleGetResourceName(p0)")
private external fun wasmV8ScriptOrModuleV8ScriptOrModuleGetResourceName(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions(p0)")
private external fun wasmV8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions(p0: String): String

public actual fun v8ScriptOrModuleGetResourceName(thisRef: ConstPtr): ConstPtr =
    if (scriptOrModuleNapiAvailable) ConstPtr(wasmV8ScriptOrModuleV8ScriptOrModuleGetResourceName(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOrModuleHostDefinedOptions(thisRef: ConstPtr): ConstPtr =
    if (scriptOrModuleNapiAvailable) ConstPtr(wasmV8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
