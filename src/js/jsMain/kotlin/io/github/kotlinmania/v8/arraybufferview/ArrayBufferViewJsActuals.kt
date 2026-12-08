@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.MemorySpanT

private val arrayBufferViewNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr =
    if (arrayBufferViewNapiAddon != null) ConstPtr((arrayBufferViewNapiAddon.v8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr =
    if (arrayBufferViewNapiAddon != null) MutPtr((arrayBufferViewNapiAddon.v8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong =
    if (arrayBufferViewNapiAddon != null) (arrayBufferViewNapiAddon.v8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong =
    if (arrayBufferViewNapiAddon != null) (arrayBufferViewNapiAddon.v8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean =
    if (arrayBufferViewNapiAddon != null) (arrayBufferViewNapiAddon.v8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong =
    if (arrayBufferViewNapiAddon != null) (arrayBufferViewNapiAddon.v8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef.rawAddress.toString(), dest.rawAddress.toString(), byteLength) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT =
    throw UnsupportedOperationException("Native FFI addon is not available")
