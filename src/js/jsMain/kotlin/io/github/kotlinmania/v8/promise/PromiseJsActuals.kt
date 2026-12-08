@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.promise

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.support.MaybeBool

private val promiseNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8PromiseResolverNew(context: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseResolverNew(context.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseResolverGetPromise(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseResolverGetPromise(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseResolverResolve(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseResolverReject(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseState(thisRef: ConstPtr): PromiseState =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseHasHandler(thisRef: ConstPtr): Boolean =
    if (promiseNapiAddon != null) (promiseNapiAddon.v8PromiseV8PromiseHasHandler(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseMarkAsHandled(thisRef: ConstPtr) {
    if (promiseNapiAddon != null) {
        promiseNapiAddon.v8PromiseV8PromiseMarkAsHandled(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PromiseResult(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseResult(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseCatch(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseCatch(thisRef.rawAddress.toString(), context.rawAddress.toString(), handler.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseThen(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseThen(thisRef.rawAddress.toString(), context.rawAddress.toString(), handler.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseThen2(thisRef: ConstPtr, context: ConstPtr, onFulfilled: ConstPtr, onRejected: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseThen2(thisRef.rawAddress.toString(), context.rawAddress.toString(), onFulfilled.rawAddress.toString(), onRejected.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseRejectMessageGetPromise(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseRejectMessageGetPromise(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseRejectMessageGetValue(thisRef: ConstPtr): ConstPtr =
    if (promiseNapiAddon != null) ConstPtr((promiseNapiAddon.v8PromiseV8PromiseRejectMessageGetValue(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PromiseRejectMessageGetEvent(thisRef: ConstPtr): PromiseRejectEvent =
    throw UnsupportedOperationException("Native FFI addon is not available")
