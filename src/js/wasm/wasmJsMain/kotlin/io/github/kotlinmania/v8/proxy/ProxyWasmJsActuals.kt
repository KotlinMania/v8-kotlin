@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.proxy

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initProxyNapiAddon(): Boolean

private val proxyNapiAvailable: Boolean = initProxyNapiAddon()

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ProxyV8ProxyNew(p0, p1, p2)")
private external fun wasmV8ProxyV8ProxyNew(p0: String, p1: String, p2: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ProxyV8ProxyGetHandler(p0)")
private external fun wasmV8ProxyV8ProxyGetHandler(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ProxyV8ProxyGetTarget(p0)")
private external fun wasmV8ProxyV8ProxyGetTarget(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ProxyV8ProxyIsRevoked(p0)")
private external fun wasmV8ProxyV8ProxyIsRevoked(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ProxyV8ProxyRevoke(p0)")
private external fun wasmV8ProxyV8ProxyRevoke(p0: String)

public actual fun v8ProxyNew(context: ConstPtr, target: ConstPtr, handler: ConstPtr): ConstPtr =
    if (proxyNapiAvailable) ConstPtr(wasmV8ProxyV8ProxyNew(context.rawAddress.toString(), target.rawAddress.toString(), handler.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ProxyGetHandler(thisRef: ConstPtr): ConstPtr =
    if (proxyNapiAvailable) ConstPtr(wasmV8ProxyV8ProxyGetHandler(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ProxyGetTarget(thisRef: ConstPtr): ConstPtr =
    if (proxyNapiAvailable) ConstPtr(wasmV8ProxyV8ProxyGetTarget(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ProxyIsRevoked(thisRef: ConstPtr): Boolean =
    if (proxyNapiAvailable) wasmV8ProxyV8ProxyIsRevoked(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ProxyRevoke(thisRef: ConstPtr) {
    if (proxyNapiAvailable) {
        wasmV8ProxyV8ProxyRevoke(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
