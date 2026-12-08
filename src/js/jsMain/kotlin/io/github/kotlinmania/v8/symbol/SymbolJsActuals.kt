@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.symbol

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val symbolNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8SymbolNew(isolate: MutPtr, description: ConstPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolV8SymbolNew(isolate.rawAddress.toString(), description.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SymbolFor(isolate: MutPtr, description: ConstPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolV8SymbolFor(isolate.rawAddress.toString(), description.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SymbolForApi(isolate: MutPtr, description: ConstPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolV8SymbolForApi(isolate.rawAddress.toString(), description.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SymbolDescription(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolV8SymbolDescription(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getHasInstanceExternV8SymbolGetHasInstance(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetHasInstanceExternV8SymbolGetHasInstance(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getIteratorExternV8SymbolGetIterator(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetIteratorExternV8SymbolGetIterator(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getMatchExternV8SymbolGetMatch(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetMatchExternV8SymbolGetMatch(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getReplaceExternV8SymbolGetReplace(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetReplaceExternV8SymbolGetReplace(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getSearchExternV8SymbolGetSearch(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetSearchExternV8SymbolGetSearch(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getSplitExternV8SymbolGetSplit(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetSplitExternV8SymbolGetSplit(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getToPrimitiveExternV8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getToStringTagExternV8SymbolGetToStringTag(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetToStringTagExternV8SymbolGetToStringTag(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getUnscopablesExternV8SymbolGetUnscopables(isolate: MutPtr): ConstPtr =
    if (symbolNapiAddon != null) ConstPtr((symbolNapiAddon.v8SymbolGetUnscopablesExternV8SymbolGetUnscopables(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
