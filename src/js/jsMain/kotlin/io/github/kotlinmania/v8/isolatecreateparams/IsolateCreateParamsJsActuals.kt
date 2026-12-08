@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.isolatecreateparams.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val isolatecreateparamsRawIsolateCreateParamsNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8IsolateCreateParamsConstruct(buf: MutPtr) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateCreateParamsSizeof(): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) (isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof() as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints: MutPtr, initialHeapSizeInBytes: ULong, maximumHeapSizeInBytes: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints.rawAddress.toString(), initialHeapSizeInBytes.toLong().toString(), maximumHeapSizeInBytes.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsConfigureDefaults(constraints: MutPtr, physicalMemory: ULong, virtualMemoryLimit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults(constraints.rawAddress.toString(), physicalMemory.toLong().toString(), virtualMemoryLimit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) (isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints.rawAddress.toString(), limit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) (isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints.rawAddress.toString(), limit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsCodeRangeSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) (isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes(constraints.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetCodeRangeSizeInBytes(constraints: MutPtr, limit: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes(constraints.rawAddress.toString(), limit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsStackLimit(constraints: ConstPtr): MutPtr =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) MutPtr((isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit(constraints.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetStackLimit(constraints: MutPtr, value: MutPtr) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit(constraints.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) (isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints.rawAddress.toString(), initialSize.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) (isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    if (isolatecreateparamsRawIsolateCreateParamsNapiAddon != null) {
        isolatecreateparamsRawIsolateCreateParamsNapiAddon.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints.rawAddress.toString(), initialSize.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
