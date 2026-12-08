@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.valuedeserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initValueDeserializerNapiAddon(): Boolean

private val valueDeserializerNapiAvailable: Boolean = initValueDeserializerNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerDelegateConstruct(p0)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerDelegateConstruct(p0: String)

@JsFun("(p0, p1, p2, p3, p4) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerConstruct(p0, p1, p2, p3, p4)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerConstruct(p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerDestruct(p0)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerDestruct(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(p0, p1)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(p0: String, p1: Boolean)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerReadUint32(p0, p1)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerReadUint32(p0: String, p1: String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerReadUint64(p0, p1)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerReadUint64(p0: String, p1: String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerReadDouble(p0, p1)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerReadDouble(p0: String, p1: String): Boolean

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerReadRawBytes(p0, p1, p2)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerReadRawBytes(p0: String, p1: String, p2: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(p0)")
private external fun wasmV8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(p0: String): Int

public actual fun v8ValueDeserializerDelegateConstruct(buf: MutPtr) {
    if (valueDeserializerNapiAvailable) {
        wasmV8ValueDeserializerV8ValueDeserializerDelegateConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerConstruct(buf: MutPtr, isolate: MutPtr, data: ConstPtr, size: ULong, delegate: MutPtr) {
    if (valueDeserializerNapiAvailable) {
        wasmV8ValueDeserializerV8ValueDeserializerConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString(), data.rawAddress.toString(), size.toLong().toString(), delegate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerDestruct(thisRef: MutPtr) {
    if (valueDeserializerNapiAvailable) {
        wasmV8ValueDeserializerV8ValueDeserializerDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8ValueDeserializerTransferSharedArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<SharedArrayBuffer>) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8ValueDeserializerSetSupportsLegacyWireFormat(thisRef: MutPtr, supportsLegacyWireFormat: Boolean) {
    if (valueDeserializerNapiAvailable) {
        wasmV8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(thisRef.rawAddress.toString(), supportsLegacyWireFormat)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerReadHeader(thisRef: MutPtr, context: Local<Context>): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadValue(thisRef: MutPtr, context: Local<Context>): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadUint32(thisRef: MutPtr, value: MutPtr): Boolean =
    if (valueDeserializerNapiAvailable) wasmV8ValueDeserializerV8ValueDeserializerReadUint32(thisRef.rawAddress.toString(), value.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadUint64(thisRef: MutPtr, value: MutPtr): Boolean =
    if (valueDeserializerNapiAvailable) wasmV8ValueDeserializerV8ValueDeserializerReadUint64(thisRef.rawAddress.toString(), value.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadDouble(thisRef: MutPtr, value: MutPtr): Boolean =
    if (valueDeserializerNapiAvailable) wasmV8ValueDeserializerV8ValueDeserializerReadDouble(thisRef.rawAddress.toString(), value.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadRawBytes(thisRef: MutPtr, length: ULong, data: MutPtr): Boolean =
    if (valueDeserializerNapiAvailable) wasmV8ValueDeserializerV8ValueDeserializerReadRawBytes(thisRef.rawAddress.toString(), length.toLong().toString(), data.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerGetWireFormatVersion(thisRef: MutPtr): UInt =
    if (valueDeserializerNapiAvailable) wasmV8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(thisRef.rawAddress.toString()).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")
