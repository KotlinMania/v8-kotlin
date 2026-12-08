@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.primitivearray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initPrimitiveArrayNapiAddon(): Boolean

private val primitiveArrayNapiAvailable: Boolean = initPrimitiveArrayNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PrimitiveArrayV8PrimitiveArrayNew(p0, p1)")
private external fun wasmV8PrimitiveArrayV8PrimitiveArrayNew(p0: String, p1: Int): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PrimitiveArrayV8PrimitiveArrayLength(p0)")
private external fun wasmV8PrimitiveArrayV8PrimitiveArrayLength(p0: String): Int

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8PrimitiveArrayV8PrimitiveArraySet(p0, p1, p2, p3)")
private external fun wasmV8PrimitiveArrayV8PrimitiveArraySet(p0: String, p1: String, p2: Int, p3: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PrimitiveArrayV8PrimitiveArrayGet(p0, p1, p2)")
private external fun wasmV8PrimitiveArrayV8PrimitiveArrayGet(p0: String, p1: String, p2: Int): String

public actual fun v8PrimitiveArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    if (primitiveArrayNapiAvailable) ConstPtr(wasmV8PrimitiveArrayV8PrimitiveArrayNew(isolate.rawAddress.toString(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PrimitiveArrayLength(thisRef: ConstPtr): Int =
    if (primitiveArrayNapiAvailable) wasmV8PrimitiveArrayV8PrimitiveArrayLength(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PrimitiveArraySet(thisRef: ConstPtr, isolate: MutPtr, index: Int, item: ConstPtr) {
    if (primitiveArrayNapiAvailable) {
        wasmV8PrimitiveArrayV8PrimitiveArraySet(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), index, item.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PrimitiveArrayGet(thisRef: ConstPtr, isolate: MutPtr, index: Int): ConstPtr =
    if (primitiveArrayNapiAvailable) ConstPtr(wasmV8PrimitiveArrayV8PrimitiveArrayGet(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), index).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
