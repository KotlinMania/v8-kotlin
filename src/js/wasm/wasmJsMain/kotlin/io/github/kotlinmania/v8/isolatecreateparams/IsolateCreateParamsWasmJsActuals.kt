@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.isolatecreateparams.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initIsolatecreateparamsRawIsolateCreateParamsNapiAddon(): Boolean

private val isolatecreateparamsRawIsolateCreateParamsNapiAvailable: Boolean = initIsolatecreateparamsRawIsolateCreateParamsNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct(p0: String)

@JsFun("() => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof()")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof(): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize(p0, p1, p2)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize(p0: String, p1: String, p2: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults(p0, p1, p2)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults(p0: String, p1: String, p2: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes(p0, p1)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(p0, p1)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes(p0, p1)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit(p0, p1)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes(p0, p1)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes(p0)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(p0, p1)")
private external fun wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(p0: String, p1: String)

public actual fun v8IsolateCreateParamsConstruct(buf: MutPtr) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateCreateParamsSizeof(): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) wasmV8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof().toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints: MutPtr, initialHeapSizeInBytes: ULong, maximumHeapSizeInBytes: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints.rawAddress.toString(), initialHeapSizeInBytes.toLong().toString(), maximumHeapSizeInBytes.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsConfigureDefaults(constraints: MutPtr, physicalMemory: ULong, virtualMemoryLimit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults(constraints.rawAddress.toString(), physicalMemory.toLong().toString(), virtualMemoryLimit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints.rawAddress.toString(), limit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints.rawAddress.toString(), limit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsCodeRangeSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes(constraints.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetCodeRangeSizeInBytes(constraints: MutPtr, limit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes(constraints.rawAddress.toString(), limit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsStackLimit(constraints: ConstPtr): MutPtr =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) MutPtr(wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit(constraints.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetStackLimit(constraints: MutPtr, value: MutPtr) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit(constraints.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints.rawAddress.toString(), initialSize.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAvailable) {
        wasmV8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints.rawAddress.toString(), initialSize.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
