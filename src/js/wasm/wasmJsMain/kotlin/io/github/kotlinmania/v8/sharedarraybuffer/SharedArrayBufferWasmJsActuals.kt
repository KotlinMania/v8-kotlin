@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.support.SharedRef

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initSharedArrayBufferNapiAddon(): Boolean

private val sharedArrayBufferNapiAvailable: Boolean = initSharedArrayBufferNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(p0, p1)")
private external fun wasmV8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(p0, p1)")
private external fun wasmV8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SharedArrayBufferV8SharedArrayBufferByteLength(p0)")
private external fun wasmV8SharedArrayBufferV8SharedArrayBufferByteLength(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(p0, p1)")
private external fun wasmV8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(p0: String, p1: String): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(p0, p1, p2, p3)")
private external fun wasmV8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(p0: String, p1: String, p2: String, p3: String): String

public actual fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    if (sharedArrayBufferNapiAvailable) ConstPtr(wasmV8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    if (sharedArrayBufferNapiAvailable) ConstPtr(wasmV8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate.rawAddress.toString(), backingStore.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong =
    if (sharedArrayBufferNapiAvailable) wasmV8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    if (sharedArrayBufferNapiAvailable) MutPtr(wasmV8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    if (sharedArrayBufferNapiAvailable) MutPtr(wasmV8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data.rawAddress.toString(), byteLength.toLong().toString(), 0L.toString(), deleterData.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
