@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.v8.GlobalState.*

private val v8NapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8V8SetFlagsFromCommandLine(argc: MutPtr, argv: MutPtr, usage: ConstPtr) {
    if (v8NapiAddon != null) {
        v8NapiAddon.v8V8V8SetFlagsFromCommandLine(argc.rawAddress.toString(), argv.rawAddress.toString(), usage.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8SetFlagsFromString(flags: ConstPtr, length: ULong) {
    if (v8NapiAddon != null) {
        v8NapiAddon.v8V8V8SetFlagsFromString(flags.rawAddress.toString(), length.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8SetEntropySource(callback: EntropySource) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8V8GetVersion(): ConstPtr =
    if (v8NapiAddon != null) ConstPtr((v8NapiAddon.v8V8V8GetVersion() as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8V8InitializePlatform(platform: MutPtr) {
    if (v8NapiAddon != null) {
        v8NapiAddon.v8V8V8InitializePlatform(platform.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8Initialize() {
    if (v8NapiAddon != null) {
        v8NapiAddon.v8V8V8Initialize()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8Dispose(): Boolean =
    if (v8NapiAddon != null) (v8NapiAddon.v8V8V8Dispose() as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8V8DisposePlatform() {
    if (v8NapiAddon != null) {
        v8NapiAddon.v8V8V8DisposePlatform()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8V8SetFatalErrorHandler(that: V8FatalErrorCallback) {
    if (v8NapiAddon != null) {
        v8NapiAddon.v8V8V8SetFatalErrorHandler(0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
