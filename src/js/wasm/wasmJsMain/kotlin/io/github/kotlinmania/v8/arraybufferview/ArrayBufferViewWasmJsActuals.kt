@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.MemorySpanT

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initArrayBufferViewNapiAddon(): Boolean

private val arrayBufferViewNapiAvailable: Boolean = initArrayBufferViewNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferViewV8ArrayBufferViewBuffer(p0)")
private external fun wasmV8ArrayBufferViewV8ArrayBufferViewBuffer(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferViewV8ArrayBufferViewBufferData(p0)")
private external fun wasmV8ArrayBufferViewV8ArrayBufferViewBufferData(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferViewV8ArrayBufferViewByteLength(p0)")
private external fun wasmV8ArrayBufferViewV8ArrayBufferViewByteLength(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferViewV8ArrayBufferViewByteOffset(p0)")
private external fun wasmV8ArrayBufferViewV8ArrayBufferViewByteOffset(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferViewV8ArrayBufferViewHasBuffer(p0)")
private external fun wasmV8ArrayBufferViewV8ArrayBufferViewHasBuffer(p0: String): Boolean

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ArrayBufferViewV8ArrayBufferViewCopyContents(p0, p1, p2)")
private external fun wasmV8ArrayBufferViewV8ArrayBufferViewCopyContents(p0: String, p1: String, p2: Int): String

public actual fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr =
    if (arrayBufferViewNapiAvailable) ConstPtr(wasmV8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr =
    if (arrayBufferViewNapiAvailable) MutPtr(wasmV8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong =
    if (arrayBufferViewNapiAvailable) wasmV8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong =
    if (arrayBufferViewNapiAvailable) wasmV8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean =
    if (arrayBufferViewNapiAvailable) wasmV8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong =
    if (arrayBufferViewNapiAvailable) wasmV8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef.rawAddress.toString(), dest.rawAddress.toString(), byteLength).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT =
    throw UnsupportedOperationException("Native FFI addon is not available")
