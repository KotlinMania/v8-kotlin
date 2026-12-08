@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.handle

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val handleNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    if (handleNapiAddon != null) ConstPtr((handleNapiAddon.v8HandleV8LocalNew(isolate.rawAddress.toString(), other.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8GlobalNew(isolate: MutPtr, data: ConstPtr): ConstPtr =
    if (handleNapiAddon != null) ConstPtr((handleNapiAddon.v8HandleV8GlobalNew(isolate.rawAddress.toString(), data.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8GlobalNewWeak(isolate: MutPtr, data: ConstPtr, parameter: ConstPtr, callback: V8GlobalNewWeakCallbackCallback): ConstPtr =
    if (handleNapiAddon != null) ConstPtr((handleNapiAddon.v8HandleV8GlobalNewWeak(isolate.rawAddress.toString(), data.rawAddress.toString(), parameter.rawAddress.toString(), 0L.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8GlobalReset(data: ConstPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8GlobalReset(data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WeakCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    if (handleNapiAddon != null) MutPtr((handleNapiAddon.v8HandleV8WeakCallbackInfoGetIsolate(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WeakCallbackInfoGetParameter(thisRef: ConstPtr): MutPtr =
    if (handleNapiAddon != null) MutPtr((handleNapiAddon.v8HandleV8WeakCallbackInfoGetParameter(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WeakCallbackInfoSetSecondPassCallback(thisRef: ConstPtr, callback: V8GlobalNewWeakCallbackCallback) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8WeakCallbackInfoSetSecondPassCallback(thisRef.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceConstruct(thisRef: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8TracedReferenceConstruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceDestruct(thisRef: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8TracedReferenceDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceReset(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8TracedReferenceReset(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (handleNapiAddon != null) ConstPtr((handleNapiAddon.v8HandleV8TracedReferenceGet(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8EternalConstruct(thisRef: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8EternalConstruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalDestruct(thisRef: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8EternalDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalClear(thisRef: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8EternalClear(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (handleNapiAddon != null) ConstPtr((handleNapiAddon.v8HandleV8EternalGet(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8EternalSet(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    if (handleNapiAddon != null) {
        handleNapiAddon.v8HandleV8EternalSet(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalIsEmpty(thisRef: ConstPtr): Boolean =
    if (handleNapiAddon != null) (handleNapiAddon.v8HandleV8EternalIsEmpty(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")
