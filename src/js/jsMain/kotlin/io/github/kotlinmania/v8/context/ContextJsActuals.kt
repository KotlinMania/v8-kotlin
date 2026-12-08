@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.context

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val contextNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ContextNew(isolate: MutPtr, templ: ConstPtr, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextNew(isolate.rawAddress.toString(), templ.rawAddress.toString(), globalObject.rawAddress.toString(), microtaskQueue.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCurrent(): MutPtr =
    if (contextNapiAddon != null) MutPtr((contextNapiAddon.v8ContextV8IsolateGetCurrent() as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGlobal(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextGlobal(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetExtrasBindingObject(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextGetExtrasBindingObject(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetNumberOfEmbedderDataFields(thisRef: ConstPtr): UInt =
    if (contextNapiAddon != null) (contextNapiAddon.v8ContextV8ContextGetNumberOfEmbedderDataFields(thisRef.rawAddress.toString()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetAlignedPointerFromEmbedderData(thisRef: ConstPtr, index: Int): MutPtr =
    if (contextNapiAddon != null) MutPtr((contextNapiAddon.v8ContextV8ContextGetAlignedPointerFromEmbedderData(thisRef.rawAddress.toString(), index) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetAlignedPointerInEmbedderData(thisRef: ConstPtr, index: Int, value: MutPtr) {
    if (contextNapiAddon != null) {
        contextNapiAddon.v8ContextV8ContextSetAlignedPointerInEmbedderData(thisRef.rawAddress.toString(), index, value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextGetEmbedderData(thisRef: ConstPtr, index: Int): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextGetEmbedderData(thisRef.rawAddress.toString(), index) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetEmbedderData(thisRef: ConstPtr, index: Int, value: ConstPtr) {
    if (contextNapiAddon != null) {
        contextNapiAddon.v8ContextV8ContextSetEmbedderData(thisRef.rawAddress.toString(), index, value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextFromSnapshot(isolate: MutPtr, contextSnapshotIndex: ULong, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextFromSnapshot(isolate.rawAddress.toString(), contextSnapshotIndex.toLong().toString(), globalObject.rawAddress.toString(), microtaskQueue.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetSecurityToken(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextGetSecurityToken(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetSecurityToken(thisRef: ConstPtr, value: ConstPtr) {
    if (contextNapiAddon != null) {
        contextNapiAddon.v8ContextV8ContextSetSecurityToken(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextUseDefaultSecurityToken(thisRef: ConstPtr) {
    if (contextNapiAddon != null) {
        contextNapiAddon.v8ContextV8ContextUseDefaultSecurityToken(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextAllowCodeGenerationFromStrings(thisRef: ConstPtr, allow: Boolean) {
    if (contextNapiAddon != null) {
        contextNapiAddon.v8ContextV8ContextAllowCodeGenerationFromStrings(thisRef.rawAddress.toString(), allow)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextIsCodeGenerationFromStringsAllowed(thisRef: ConstPtr): Boolean =
    if (contextNapiAddon != null) (contextNapiAddon.v8ContextV8ContextIsCodeGenerationFromStringsAllowed(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextGetMicrotaskQueue(thisRef: ConstPtr): ConstPtr =
    if (contextNapiAddon != null) ConstPtr((contextNapiAddon.v8ContextV8ContextGetMicrotaskQueue(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetMicrotaskQueue(thisRef: ConstPtr, microtaskQueue: ConstPtr) {
    if (contextNapiAddon != null) {
        contextNapiAddon.v8ContextV8ContextSetMicrotaskQueue(thisRef.rawAddress.toString(), microtaskQueue.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
