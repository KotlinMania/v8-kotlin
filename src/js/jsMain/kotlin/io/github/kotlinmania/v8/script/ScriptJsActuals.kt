@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.script

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val scriptNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ScriptCompile(context: ConstPtr, source: ConstPtr, origin: ConstPtr): ConstPtr =
    if (scriptNapiAddon != null) ConstPtr((scriptNapiAddon.v8ScriptV8ScriptCompile(context.rawAddress.toString(), source.rawAddress.toString(), origin.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptGetUnboundScript(script: ConstPtr): ConstPtr =
    if (scriptNapiAddon != null) ConstPtr((scriptNapiAddon.v8ScriptV8ScriptGetUnboundScript(script.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptRun(script: ConstPtr, context: ConstPtr): ConstPtr =
    if (scriptNapiAddon != null) ConstPtr((scriptNapiAddon.v8ScriptV8ScriptRun(script.rawAddress.toString(), context.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOriginConstruct(buf: MutPtr, resourceName: ConstPtr, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: ConstPtr, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: ConstPtr) {
    if (scriptNapiAddon != null) {
        scriptNapiAddon.v8ScriptV8ScriptOriginConstruct(buf.rawAddress.toString(), resourceName.rawAddress.toString(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.rawAddress.toString(), resourceIsOpaque, isWasm, isModule, hostDefinedOptions.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ScriptOriginScriptId(origin: ConstPtr): Int =
    if (scriptNapiAddon != null) (scriptNapiAddon.v8ScriptV8ScriptOriginScriptId(origin.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOriginResourceName(origin: ConstPtr): ConstPtr =
    if (scriptNapiAddon != null) ConstPtr((scriptNapiAddon.v8ScriptV8ScriptOriginResourceName(origin.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ScriptOriginSourceMapUrl(origin: ConstPtr): ConstPtr =
    if (scriptNapiAddon != null) ConstPtr((scriptNapiAddon.v8ScriptV8ScriptOriginSourceMapUrl(origin.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
