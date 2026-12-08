@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val propertyDescriptorNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8PropertyDescriptorConstruct(out: MutPtr) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorConstruct(out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConstructValue(thisRef: ConstPtr, value: ConstPtr) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorConstructValue(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConstructValueWritable(thisRef: ConstPtr, value: ConstPtr, writable: Boolean) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(thisRef.rawAddress.toString(), value.rawAddress.toString(), writable)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConstructGetSet(thisRef: ConstPtr, get: ConstPtr, set: ConstPtr) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorConstructGetSet(thisRef.rawAddress.toString(), get.rawAddress.toString(), set.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorDestruct(thisRef: MutPtr) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorConfigurable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorConfigurable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorEnumerable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorEnumerable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorWritable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorWritable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorValue(thisRef: ConstPtr): ConstPtr =
    if (propertyDescriptorNapiAddon != null) ConstPtr((propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorValue(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorGet(thisRef: ConstPtr): ConstPtr =
    if (propertyDescriptorNapiAddon != null) ConstPtr((propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorGet(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorSet(thisRef: ConstPtr): ConstPtr =
    if (propertyDescriptorNapiAddon != null) ConstPtr((propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorSet(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasConfigurable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorHasConfigurable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasEnumerable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorHasEnumerable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasWritable(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorHasWritable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasValue(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorHasValue(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasGet(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorHasGet(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorHasSet(thisRef: ConstPtr): Boolean =
    if (propertyDescriptorNapiAddon != null) (propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorHasSet(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyDescriptorSetEnumerable(thisRef: MutPtr, enumerable: Boolean) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorSetEnumerable(thisRef.rawAddress.toString(), enumerable)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PropertyDescriptorSetConfigurable(thisRef: MutPtr, configurable: Boolean) {
    if (propertyDescriptorNapiAddon != null) {
        propertyDescriptorNapiAddon.v8PropertyDescriptorV8PropertyDescriptorSetConfigurable(thisRef.rawAddress.toString(), configurable)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
