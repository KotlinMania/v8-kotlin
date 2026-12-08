@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valuedeserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

private val valueDeserializerNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ValueDeserializerDelegateConstruct(buf: MutPtr) {
    if (valueDeserializerNapiAddon != null) {
        valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerDelegateConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerConstruct(buf: MutPtr, isolate: MutPtr, data: ConstPtr, size: ULong, delegate: MutPtr) {
    if (valueDeserializerNapiAddon != null) {
        valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString(), data.rawAddress.toString(), size.toLong().toString(), delegate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerDestruct(thisRef: MutPtr) {
    if (valueDeserializerNapiAddon != null) {
        valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerDestruct(thisRef.rawAddress.toString())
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
    if (valueDeserializerNapiAddon != null) {
        valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(thisRef.rawAddress.toString(), supportsLegacyWireFormat)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueDeserializerReadHeader(thisRef: MutPtr, context: Local<Context>): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadValue(thisRef: MutPtr, context: Local<Context>): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadUint32(thisRef: MutPtr, value: MutPtr): Boolean =
    if (valueDeserializerNapiAddon != null) (valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerReadUint32(thisRef.rawAddress.toString(), value.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadUint64(thisRef: MutPtr, value: MutPtr): Boolean =
    if (valueDeserializerNapiAddon != null) (valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerReadUint64(thisRef.rawAddress.toString(), value.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadDouble(thisRef: MutPtr, value: MutPtr): Boolean =
    if (valueDeserializerNapiAddon != null) (valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerReadDouble(thisRef.rawAddress.toString(), value.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerReadRawBytes(thisRef: MutPtr, length: ULong, data: MutPtr): Boolean =
    if (valueDeserializerNapiAddon != null) (valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerReadRawBytes(thisRef.rawAddress.toString(), length.toLong().toString(), data.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueDeserializerGetWireFormatVersion(thisRef: MutPtr): UInt =
    if (valueDeserializerNapiAddon != null) (valueDeserializerNapiAddon.v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(thisRef.rawAddress.toString()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")
