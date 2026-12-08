@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.context

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initContextNapiAddon(): Boolean

private val contextNapiAvailable: Boolean = initContextNapiAddon()

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8ContextV8ContextNew(p0, p1, p2, p3)")
private external fun wasmV8ContextV8ContextNew(p0: String, p1: String, p2: String, p3: String): String

@JsFun("() => globalThis.__km_napi_v8.v8ContextV8IsolateGetCurrent()")
private external fun wasmV8ContextV8IsolateGetCurrent(): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextGlobal(p0)")
private external fun wasmV8ContextV8ContextGlobal(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextGetExtrasBindingObject(p0)")
private external fun wasmV8ContextV8ContextGetExtrasBindingObject(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextGetNumberOfEmbedderDataFields(p0)")
private external fun wasmV8ContextV8ContextGetNumberOfEmbedderDataFields(p0: String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ContextV8ContextGetAlignedPointerFromEmbedderData(p0, p1)")
private external fun wasmV8ContextV8ContextGetAlignedPointerFromEmbedderData(p0: String, p1: Int): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ContextV8ContextSetAlignedPointerInEmbedderData(p0, p1, p2)")
private external fun wasmV8ContextV8ContextSetAlignedPointerInEmbedderData(p0: String, p1: Int, p2: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ContextV8ContextGetEmbedderData(p0, p1)")
private external fun wasmV8ContextV8ContextGetEmbedderData(p0: String, p1: Int): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ContextV8ContextSetEmbedderData(p0, p1, p2)")
private external fun wasmV8ContextV8ContextSetEmbedderData(p0: String, p1: Int, p2: String)

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8ContextV8ContextFromSnapshot(p0, p1, p2, p3)")
private external fun wasmV8ContextV8ContextFromSnapshot(p0: String, p1: String, p2: String, p3: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextGetSecurityToken(p0)")
private external fun wasmV8ContextV8ContextGetSecurityToken(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ContextV8ContextSetSecurityToken(p0, p1)")
private external fun wasmV8ContextV8ContextSetSecurityToken(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextUseDefaultSecurityToken(p0)")
private external fun wasmV8ContextV8ContextUseDefaultSecurityToken(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ContextV8ContextAllowCodeGenerationFromStrings(p0, p1)")
private external fun wasmV8ContextV8ContextAllowCodeGenerationFromStrings(p0: String, p1: Boolean)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextIsCodeGenerationFromStringsAllowed(p0)")
private external fun wasmV8ContextV8ContextIsCodeGenerationFromStringsAllowed(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ContextV8ContextGetMicrotaskQueue(p0)")
private external fun wasmV8ContextV8ContextGetMicrotaskQueue(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ContextV8ContextSetMicrotaskQueue(p0, p1)")
private external fun wasmV8ContextV8ContextSetMicrotaskQueue(p0: String, p1: String)

public actual fun v8ContextNew(isolate: MutPtr, templ: ConstPtr, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextNew(isolate.rawAddress.toString(), templ.rawAddress.toString(), globalObject.rawAddress.toString(), microtaskQueue.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCurrent(): MutPtr =
    if (contextNapiAvailable) MutPtr(wasmV8ContextV8IsolateGetCurrent().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGlobal(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextGlobal(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetExtrasBindingObject(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextGetExtrasBindingObject(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetNumberOfEmbedderDataFields(thisRef: ConstPtr): UInt =
    if (contextNapiAvailable) wasmV8ContextV8ContextGetNumberOfEmbedderDataFields(thisRef.rawAddress.toString()).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetAlignedPointerFromEmbedderData(thisRef: ConstPtr, index: Int): MutPtr =
    if (contextNapiAvailable) MutPtr(wasmV8ContextV8ContextGetAlignedPointerFromEmbedderData(thisRef.rawAddress.toString(), index).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetAlignedPointerInEmbedderData(thisRef: ConstPtr, index: Int, value: MutPtr) {
    if (contextNapiAvailable) {
        wasmV8ContextV8ContextSetAlignedPointerInEmbedderData(thisRef.rawAddress.toString(), index, value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextGetEmbedderData(thisRef: ConstPtr, index: Int): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextGetEmbedderData(thisRef.rawAddress.toString(), index).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetEmbedderData(thisRef: ConstPtr, index: Int, value: ConstPtr) {
    if (contextNapiAvailable) {
        wasmV8ContextV8ContextSetEmbedderData(thisRef.rawAddress.toString(), index, value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextFromSnapshot(isolate: MutPtr, contextSnapshotIndex: ULong, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextFromSnapshot(isolate.rawAddress.toString(), contextSnapshotIndex.toLong().toString(), globalObject.rawAddress.toString(), microtaskQueue.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetSecurityToken(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextGetSecurityToken(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetSecurityToken(thisRef: ConstPtr, value: ConstPtr) {
    if (contextNapiAvailable) {
        wasmV8ContextV8ContextSetSecurityToken(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextUseDefaultSecurityToken(thisRef: ConstPtr) {
    if (contextNapiAvailable) {
        wasmV8ContextV8ContextUseDefaultSecurityToken(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextAllowCodeGenerationFromStrings(thisRef: ConstPtr, allow: Boolean) {
    if (contextNapiAvailable) {
        wasmV8ContextV8ContextAllowCodeGenerationFromStrings(thisRef.rawAddress.toString(), allow)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextIsCodeGenerationFromStringsAllowed(thisRef: ConstPtr): Boolean =
    if (contextNapiAvailable) wasmV8ContextV8ContextIsCodeGenerationFromStringsAllowed(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetMicrotaskQueue(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAvailable) ConstPtr(wasmV8ContextV8ContextGetMicrotaskQueue(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetMicrotaskQueue(thisRef: ConstPtr, microtaskQueue: ConstPtr) {
    if (contextNapiAvailable) {
        wasmV8ContextV8ContextSetMicrotaskQueue(thisRef.rawAddress.toString(), microtaskQueue.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
