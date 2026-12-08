@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.icu

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initIcuNapiAddon(): Boolean

private val icuNapiAvailable: Boolean = initIcuNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IcuIcuGetDefaultLocale(p0, p1)")
private external fun wasmV8IcuIcuGetDefaultLocale(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8IcuIcuSetDefaultLocale(p0)")
private external fun wasmV8IcuIcuSetDefaultLocale(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IcuUdataSetCommonData77(p0, p1)")
private external fun wasmV8IcuUdataSetCommonData77(p0: String, p1: String)

public actual fun icuGetDefaultLocale(output: MutPtr, outputLen: ULong): ULong =
    if (icuNapiAvailable) wasmV8IcuIcuGetDefaultLocale(output.rawAddress.toString(), outputLen.toLong().toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun icuSetDefaultLocale(locale: ConstPtr) {
    if (icuNapiAvailable) {
        wasmV8IcuIcuSetDefaultLocale(locale.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun udataSetCommonData77(thisRef: ConstPtr, errorCode: MutPtr) {
    if (icuNapiAvailable) {
        wasmV8IcuUdataSetCommonData77(thisRef.rawAddress.toString(), errorCode.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
