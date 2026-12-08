@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valueserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

private val valueSerializerNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ValueSerializerDelegateConstruct(buf: MutPtr) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerDelegateConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerConstruct(buf: MutPtr, isolate: MutPtr, delegate: MutPtr) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString(), delegate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerDestruct(thisRef: MutPtr) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerRelease(thisRef: MutPtr, ptr: MutPtr, size: MutPtr) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerRelease(thisRef.rawAddress.toString(), ptr.rawAddress.toString(), size.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8ValueSerializerWriteHeader(thisRef: MutPtr) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerWriteHeader(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerWriteValue(thisRef: MutPtr, context: Local<Context>, value: Local<Value>): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueSerializerWriteUint32(thisRef: MutPtr, value: UInt) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerWriteUint32(thisRef.rawAddress.toString(), value.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerWriteUint64(thisRef: MutPtr, value: ULong) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerWriteUint64(thisRef.rawAddress.toString(), value.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerWriteDouble(thisRef: MutPtr, value: Double) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerWriteDouble(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerWriteRawBytes(thisRef: MutPtr, source: ConstPtr, length: ULong) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerWriteRawBytes(thisRef.rawAddress.toString(), source.rawAddress.toString(), length.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: MutPtr, mode: Boolean) {
    if (valueSerializerNapiAddon != null) {
        valueSerializerNapiAddon.v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef.rawAddress.toString(), mode)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
