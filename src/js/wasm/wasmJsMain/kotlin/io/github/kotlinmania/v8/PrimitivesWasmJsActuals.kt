@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initPrimitivesNapiAddon(): Boolean

private val primitivesNapiAvailable: Boolean = initPrimitivesNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8PrimitivesV8Null(p0)")
private external fun wasmV8PrimitivesV8Null(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PrimitivesV8Undefined(p0)")
private external fun wasmV8PrimitivesV8Undefined(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PrimitivesV8BooleanNew(p0, p1)")
private external fun wasmV8PrimitivesV8BooleanNew(p0: kotlin.String, p1: Boolean): kotlin.String

public actual fun v8Null(isolate: MutPtr): ConstPtr =
    if (primitivesNapiAvailable) ConstPtr(wasmV8PrimitivesV8Null(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    if (primitivesNapiAvailable) ConstPtr(wasmV8PrimitivesV8Undefined(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BooleanNew(isolate: MutPtr, value: Boolean): ConstPtr =
    if (primitivesNapiAvailable) ConstPtr(wasmV8PrimitivesV8BooleanNew(isolate.rawAddress.toString(), value).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
