@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.v8.GlobalState.*

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initV8NapiAddon(): Boolean

private val v8NapiAvailable: Boolean = initV8NapiAddon()

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8V8V8SetFlagsFromCommandLine(p0, p1, p2)")
private external fun wasmV8V8V8SetFlagsFromCommandLine(p0: String, p1: String, p2: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8V8V8SetFlagsFromString(p0, p1)")
private external fun wasmV8V8V8SetFlagsFromString(p0: String, p1: String)

@JsFun("() => globalThis.__km_napi_v8.v8V8V8GetVersion()")
private external fun wasmV8V8V8GetVersion(): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8V8V8InitializePlatform(p0)")
private external fun wasmV8V8V8InitializePlatform(p0: String)

@JsFun("() => globalThis.__km_napi_v8.v8V8V8Initialize()")
private external fun wasmV8V8V8Initialize()

@JsFun("() => globalThis.__km_napi_v8.v8V8V8Dispose()")
private external fun wasmV8V8V8Dispose(): Boolean

@JsFun("() => globalThis.__km_napi_v8.v8V8V8DisposePlatform()")
private external fun wasmV8V8V8DisposePlatform()

@JsFun("(p0) => globalThis.__km_napi_v8.v8V8V8SetFatalErrorHandler(p0)")
private external fun wasmV8V8V8SetFatalErrorHandler(p0: String)

public actual fun v8V8SetFlagsFromCommandLine(argc: MutPtr, argv: MutPtr, usage: ConstPtr) {
    if (v8NapiAvailable) {
        wasmV8V8V8SetFlagsFromCommandLine(argc.rawAddress.toString(), argv.rawAddress.toString(), usage.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8SetFlagsFromString(flags: ConstPtr, length: ULong) {
    if (v8NapiAvailable) {
        wasmV8V8V8SetFlagsFromString(flags.rawAddress.toString(), length.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8SetEntropySource(callback: EntropySource) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8V8GetVersion(): ConstPtr =
    if (v8NapiAvailable) ConstPtr(wasmV8V8V8GetVersion().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8V8InitializePlatform(platform: MutPtr) {
    if (v8NapiAvailable) {
        wasmV8V8V8InitializePlatform(platform.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8Initialize() {
    if (v8NapiAvailable) {
        wasmV8V8V8Initialize()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8Dispose(): Boolean =
    if (v8NapiAvailable) wasmV8V8V8Dispose() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8V8DisposePlatform() {
    if (v8NapiAvailable) {
        wasmV8V8V8DisposePlatform()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8SetFatalErrorHandler(that: V8FatalErrorCallback) {
    if (v8NapiAvailable) {
        wasmV8V8V8SetFatalErrorHandler(0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
