@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val scriptCompilerNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr) {
    if (scriptCompilerNapiAddon != null) {
        scriptCompilerNapiAddon.v8ScriptCompilerV8ScriptCompilerSourceConstruct(buf.rawAddress.toString(), sourceString.rawAddress.toString(), origin.rawAddress.toString(), cachedData.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr) {
    if (scriptCompilerNapiAddon != null) {
        scriptCompilerNapiAddon.v8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr =
    if (scriptCompilerNapiAddon != null) ConstPtr((scriptCompilerNapiAddon.v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr =
    if (scriptCompilerNapiAddon != null) MutPtr((scriptCompilerNapiAddon.v8ScriptCompilerV8ScriptCompilerCachedDataNew(data.rawAddress.toString(), length) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr) {
    if (scriptCompilerNapiAddon != null) {
        scriptCompilerNapiAddon.v8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptCompilerCompileModule(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCompile(context: ConstPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCompileFunction(context: ConstPtr, source: MutPtr, argumentsCount: ULong, arguments: ConstPtr, contextExtensionsCount: ULong, contextExtensions: ConstPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCompileUnboundScript(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptCompilerCachedDataVersionTag(): UInt =
    if (scriptCompilerNapiAddon != null) (scriptCompilerNapiAddon.v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag() as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")
