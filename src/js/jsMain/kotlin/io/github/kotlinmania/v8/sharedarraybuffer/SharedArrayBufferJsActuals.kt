@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.support.SharedRef

private val sharedArrayBufferNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    if (sharedArrayBufferNapiAddon != null) ConstPtr((sharedArrayBufferNapiAddon.v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    if (sharedArrayBufferNapiAddon != null) ConstPtr((sharedArrayBufferNapiAddon.v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate.rawAddress.toString(), backingStore.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong =
    if (sharedArrayBufferNapiAddon != null) (sharedArrayBufferNapiAddon.v8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    if (sharedArrayBufferNapiAddon != null) MutPtr((sharedArrayBufferNapiAddon.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    if (sharedArrayBufferNapiAddon != null) MutPtr((sharedArrayBufferNapiAddon.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data.rawAddress.toString(), byteLength.toLong().toString(), 0L.toString(), deleterData.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
