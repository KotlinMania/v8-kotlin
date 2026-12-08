@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.date

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initDateNapiAddon(): Boolean

private val dateNapiAvailable: Boolean = initDateNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8DateV8DateNew(p0, p1)")
private external fun wasmV8DateV8DateNew(p0: String, p1: Double): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8DateV8DateValueOf(p0)")
private external fun wasmV8DateV8DateValueOf(p0: String): Double

public actual fun v8DateNew(context: ConstPtr, value: Double): ConstPtr =
    if (dateNapiAvailable) ConstPtr(wasmV8DateV8DateNew(context.rawAddress.toString(), value).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DateValueOf(thisRef: ConstPtr): Double =
    if (dateNapiAvailable) wasmV8DateV8DateValueOf(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")
