@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.promise

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.support.MaybeBool

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initPromiseNapiAddon(): Boolean

private val promiseNapiAvailable: Boolean = initPromiseNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseResolverNew(p0)")
private external fun wasmV8PromiseV8PromiseResolverNew(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseResolverGetPromise(p0)")
private external fun wasmV8PromiseV8PromiseResolverGetPromise(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseHasHandler(p0)")
private external fun wasmV8PromiseV8PromiseHasHandler(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseMarkAsHandled(p0)")
private external fun wasmV8PromiseV8PromiseMarkAsHandled(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseResult(p0)")
private external fun wasmV8PromiseV8PromiseResult(p0: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PromiseV8PromiseCatch(p0, p1, p2)")
private external fun wasmV8PromiseV8PromiseCatch(p0: String, p1: String, p2: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PromiseV8PromiseThen(p0, p1, p2)")
private external fun wasmV8PromiseV8PromiseThen(p0: String, p1: String, p2: String): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8PromiseV8PromiseThen2(p0, p1, p2, p3)")
private external fun wasmV8PromiseV8PromiseThen2(p0: String, p1: String, p2: String, p3: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseRejectMessageGetPromise(p0)")
private external fun wasmV8PromiseV8PromiseRejectMessageGetPromise(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PromiseV8PromiseRejectMessageGetValue(p0)")
private external fun wasmV8PromiseV8PromiseRejectMessageGetValue(p0: String): String

public actual fun v8PromiseResolverNew(context: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseResolverNew(context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseResolverGetPromise(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseResolverGetPromise(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseResolverResolve(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseResolverReject(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseState(thisRef: ConstPtr): PromiseState =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseHasHandler(thisRef: ConstPtr): Boolean =
    if (promiseNapiAvailable) wasmV8PromiseV8PromiseHasHandler(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseMarkAsHandled(thisRef: ConstPtr) {
    if (promiseNapiAvailable) {
        wasmV8PromiseV8PromiseMarkAsHandled(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PromiseResult(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseResult(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseCatch(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseCatch(thisRef.rawAddress.toString(), context.rawAddress.toString(), handler.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseThen(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseThen(thisRef.rawAddress.toString(), context.rawAddress.toString(), handler.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseThen2(thisRef: ConstPtr, context: ConstPtr, onFulfilled: ConstPtr, onRejected: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseThen2(thisRef.rawAddress.toString(), context.rawAddress.toString(), onFulfilled.rawAddress.toString(), onRejected.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseRejectMessageGetPromise(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseRejectMessageGetPromise(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseRejectMessageGetValue(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAvailable) ConstPtr(wasmV8PromiseV8PromiseRejectMessageGetValue(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseRejectMessageGetEvent(thisRef: ConstPtr): PromiseRejectEvent =
    throw UnsupportedOperationException("Native FFI addon is not available")
