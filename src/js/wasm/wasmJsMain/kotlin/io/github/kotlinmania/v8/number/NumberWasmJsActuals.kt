@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.number

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initNumberNapiAddon(): Boolean

private val numberNapiAvailable: Boolean = initNumberNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8NumberV8NumberNew(p0, p1)")
private external fun wasmV8NumberV8NumberNew(p0: String, p1: Double): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8NumberV8NumberValue(p0)")
private external fun wasmV8NumberV8NumberValue(p0: String): Double

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8NumberV8IntegerNew(p0, p1)")
private external fun wasmV8NumberV8IntegerNew(p0: String, p1: Int): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8NumberV8IntegerNewFromUnsigned(p0, p1)")
private external fun wasmV8NumberV8IntegerNewFromUnsigned(p0: String, p1: Int): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8NumberV8IntegerValue(p0)")
private external fun wasmV8NumberV8IntegerValue(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8NumberV8Uint32Value(p0)")
private external fun wasmV8NumberV8Uint32Value(p0: String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8NumberV8Int32Value(p0)")
private external fun wasmV8NumberV8Int32Value(p0: String): Int

public actual fun v8NumberNew(isolate: MutPtr, value: Double): ConstPtr =
    if (numberNapiAvailable) ConstPtr(wasmV8NumberV8NumberNew(isolate.rawAddress.toString(), value).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8NumberValue(thisRef: ConstPtr): Double =
    if (numberNapiAvailable) wasmV8NumberV8NumberValue(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IntegerNew(isolate: MutPtr, value: Int): ConstPtr =
    if (numberNapiAvailable) ConstPtr(wasmV8NumberV8IntegerNew(isolate.rawAddress.toString(), value).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IntegerNewFromUnsigned(isolate: MutPtr, value: UInt): ConstPtr =
    if (numberNapiAvailable) ConstPtr(wasmV8NumberV8IntegerNewFromUnsigned(isolate.rawAddress.toString(), value.toInt()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IntegerValue(thisRef: ConstPtr): Long =
    if (numberNapiAvailable) wasmV8NumberV8IntegerValue(thisRef.rawAddress.toString()).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Uint32Value(thisRef: ConstPtr): UInt =
    if (numberNapiAvailable) wasmV8NumberV8Uint32Value(thisRef.rawAddress.toString()).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Int32Value(thisRef: ConstPtr): Int =
    if (numberNapiAvailable) wasmV8NumberV8Int32Value(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")
