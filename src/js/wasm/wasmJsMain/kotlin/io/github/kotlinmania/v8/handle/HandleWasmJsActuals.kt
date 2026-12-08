@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.handle

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initHandleNapiAddon(): Boolean

private val handleNapiAvailable: Boolean = initHandleNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8HandleV8LocalNew(p0, p1)")
private external fun wasmV8HandleV8LocalNew(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8HandleV8GlobalNew(p0, p1)")
private external fun wasmV8HandleV8GlobalNew(p0: String, p1: String): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8HandleV8GlobalNewWeak(p0, p1, p2, p3)")
private external fun wasmV8HandleV8GlobalNewWeak(p0: String, p1: String, p2: String, p3: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8GlobalReset(p0)")
private external fun wasmV8HandleV8GlobalReset(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8WeakCallbackInfoGetIsolate(p0)")
private external fun wasmV8HandleV8WeakCallbackInfoGetIsolate(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8WeakCallbackInfoGetParameter(p0)")
private external fun wasmV8HandleV8WeakCallbackInfoGetParameter(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8HandleV8WeakCallbackInfoSetSecondPassCallback(p0, p1)")
private external fun wasmV8HandleV8WeakCallbackInfoSetSecondPassCallback(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8TracedReferenceConstruct(p0)")
private external fun wasmV8HandleV8TracedReferenceConstruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8TracedReferenceDestruct(p0)")
private external fun wasmV8HandleV8TracedReferenceDestruct(p0: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8HandleV8TracedReferenceReset(p0, p1, p2)")
private external fun wasmV8HandleV8TracedReferenceReset(p0: String, p1: String, p2: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8HandleV8TracedReferenceGet(p0, p1)")
private external fun wasmV8HandleV8TracedReferenceGet(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8EternalConstruct(p0)")
private external fun wasmV8HandleV8EternalConstruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8EternalDestruct(p0)")
private external fun wasmV8HandleV8EternalDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8EternalClear(p0)")
private external fun wasmV8HandleV8EternalClear(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8HandleV8EternalGet(p0, p1)")
private external fun wasmV8HandleV8EternalGet(p0: String, p1: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8HandleV8EternalSet(p0, p1, p2)")
private external fun wasmV8HandleV8EternalSet(p0: String, p1: String, p2: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8HandleV8EternalIsEmpty(p0)")
private external fun wasmV8HandleV8EternalIsEmpty(p0: String): Boolean

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    if (handleNapiAvailable) ConstPtr(wasmV8HandleV8LocalNew(isolate.rawAddress.toString(), other.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8GlobalNew(isolate: MutPtr, data: ConstPtr): ConstPtr =
    if (handleNapiAvailable) ConstPtr(wasmV8HandleV8GlobalNew(isolate.rawAddress.toString(), data.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8GlobalNewWeak(isolate: MutPtr, data: ConstPtr, parameter: ConstPtr, callback: V8GlobalNewWeakCallbackCallback): ConstPtr =
    if (handleNapiAvailable) ConstPtr(wasmV8HandleV8GlobalNewWeak(isolate.rawAddress.toString(), data.rawAddress.toString(), parameter.rawAddress.toString(), 0L.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8GlobalReset(data: ConstPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8GlobalReset(data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8WeakCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    if (handleNapiAvailable) MutPtr(wasmV8HandleV8WeakCallbackInfoGetIsolate(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WeakCallbackInfoGetParameter(thisRef: ConstPtr): MutPtr =
    if (handleNapiAvailable) MutPtr(wasmV8HandleV8WeakCallbackInfoGetParameter(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8WeakCallbackInfoSetSecondPassCallback(thisRef: ConstPtr, callback: V8GlobalNewWeakCallbackCallback) {
    if (handleNapiAvailable) {
        wasmV8HandleV8WeakCallbackInfoSetSecondPassCallback(thisRef.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceConstruct(thisRef: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8TracedReferenceConstruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceDestruct(thisRef: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8TracedReferenceDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceReset(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8TracedReferenceReset(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TracedReferenceGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (handleNapiAvailable) ConstPtr(wasmV8HandleV8TracedReferenceGet(thisRef.rawAddress.toString(), isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8EternalConstruct(thisRef: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8EternalConstruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalDestruct(thisRef: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8EternalDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalClear(thisRef: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8EternalClear(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (handleNapiAvailable) ConstPtr(wasmV8HandleV8EternalGet(thisRef.rawAddress.toString(), isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8EternalSet(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    if (handleNapiAvailable) {
        wasmV8HandleV8EternalSet(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8EternalIsEmpty(thisRef: ConstPtr): Boolean =
    if (handleNapiAvailable) wasmV8HandleV8EternalIsEmpty(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")
