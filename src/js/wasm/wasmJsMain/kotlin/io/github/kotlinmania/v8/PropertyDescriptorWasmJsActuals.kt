@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initPropertyDescriptorNapiAddon(): Boolean

private val propertyDescriptorNapiAvailable: Boolean = initPropertyDescriptorNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorConstruct(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorConstruct(p0: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorConstructValue(p0, p1)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorConstructValue(p0: kotlin.String, p1: kotlin.String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(p0, p1, p2)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(p0: kotlin.String, p1: kotlin.String, p2: Boolean)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorConstructGetSet(p0, p1, p2)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorConstructGetSet(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorDestruct(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorDestruct(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorConfigurable(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorConfigurable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorEnumerable(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorEnumerable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorWritable(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorWritable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorValue(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorValue(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorGet(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorGet(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorSet(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorSet(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorHasConfigurable(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorHasConfigurable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorHasEnumerable(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorHasEnumerable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorHasWritable(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorHasWritable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorHasValue(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorHasValue(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorHasGet(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorHasGet(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorHasSet(p0)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorHasSet(p0: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorSetEnumerable(p0, p1)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorSetEnumerable(p0: kotlin.String, p1: Boolean)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PropertyDescriptorV8PropertyDescriptorSetConfigurable(p0, p1)")
private external fun wasmV8PropertyDescriptorV8PropertyDescriptorSetConfigurable(p0: kotlin.String, p1: Boolean)

public actual fun v8PropertyDescriptorConstruct(out: MutPtr) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorConstruct(out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConstructValue(thisRef: ConstPtr, value: ConstPtr) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorConstructValue(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConstructValueWritable(thisRef: ConstPtr, value: ConstPtr, writable: Boolean) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(thisRef.rawAddress.toString(), value.rawAddress.toString(), writable)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConstructGetSet(thisRef: ConstPtr, get: ConstPtr, set: ConstPtr) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorConstructGetSet(thisRef.rawAddress.toString(), get.rawAddress.toString(), set.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorDestruct(thisRef: MutPtr) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConfigurable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorConfigurable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorEnumerable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorEnumerable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorWritable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorWritable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorValue(thisRef: ConstPtr): ConstPtr =
    if (propertyDescriptorNapiAvailable) ConstPtr(wasmV8PropertyDescriptorV8PropertyDescriptorValue(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorGet(thisRef: ConstPtr): ConstPtr =
    if (propertyDescriptorNapiAvailable) ConstPtr(wasmV8PropertyDescriptorV8PropertyDescriptorGet(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorSet(thisRef: ConstPtr): ConstPtr =
    if (propertyDescriptorNapiAvailable) ConstPtr(wasmV8PropertyDescriptorV8PropertyDescriptorSet(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasConfigurable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorHasConfigurable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasEnumerable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorHasEnumerable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasWritable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorHasWritable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasValue(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorHasValue(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasGet(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorHasGet(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasSet(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAvailable) wasmV8PropertyDescriptorV8PropertyDescriptorHasSet(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorSetEnumerable(thisRef: MutPtr, enumerable: Boolean) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorSetEnumerable(thisRef.rawAddress.toString(), enumerable)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorSetConfigurable(thisRef: MutPtr, configurable: Boolean) {
    if (propertyDescriptorNapiAvailable) {
        wasmV8PropertyDescriptorV8PropertyDescriptorSetConfigurable(thisRef.rawAddress.toString(), configurable)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
