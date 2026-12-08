@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.symbol

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initSymbolNapiAddon(): Boolean

private val symbolNapiAvailable: Boolean = initSymbolNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SymbolV8SymbolNew(p0, p1)")
private external fun wasmV8SymbolV8SymbolNew(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SymbolV8SymbolFor(p0, p1)")
private external fun wasmV8SymbolV8SymbolFor(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SymbolV8SymbolForApi(p0, p1)")
private external fun wasmV8SymbolV8SymbolForApi(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SymbolV8SymbolDescription(p0, p1)")
private external fun wasmV8SymbolV8SymbolDescription(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(p0)")
private external fun wasmV8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetHasInstanceExternV8SymbolGetHasInstance(p0)")
private external fun wasmV8SymbolGetHasInstanceExternV8SymbolGetHasInstance(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(p0)")
private external fun wasmV8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetIteratorExternV8SymbolGetIterator(p0)")
private external fun wasmV8SymbolGetIteratorExternV8SymbolGetIterator(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetMatchExternV8SymbolGetMatch(p0)")
private external fun wasmV8SymbolGetMatchExternV8SymbolGetMatch(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetReplaceExternV8SymbolGetReplace(p0)")
private external fun wasmV8SymbolGetReplaceExternV8SymbolGetReplace(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetSearchExternV8SymbolGetSearch(p0)")
private external fun wasmV8SymbolGetSearchExternV8SymbolGetSearch(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetSplitExternV8SymbolGetSplit(p0)")
private external fun wasmV8SymbolGetSplitExternV8SymbolGetSplit(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(p0)")
private external fun wasmV8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetToStringTagExternV8SymbolGetToStringTag(p0)")
private external fun wasmV8SymbolGetToStringTagExternV8SymbolGetToStringTag(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SymbolGetUnscopablesExternV8SymbolGetUnscopables(p0)")
private external fun wasmV8SymbolGetUnscopablesExternV8SymbolGetUnscopables(p0: String): String

public actual fun v8SymbolNew(isolate: MutPtr, description: ConstPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolV8SymbolNew(isolate.rawAddress.toString(), description.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SymbolFor(isolate: MutPtr, description: ConstPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolV8SymbolFor(isolate.rawAddress.toString(), description.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SymbolForApi(isolate: MutPtr, description: ConstPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolV8SymbolForApi(isolate.rawAddress.toString(), description.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SymbolDescription(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolV8SymbolDescription(thisRef.rawAddress.toString(), isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getHasInstanceExternV8SymbolGetHasInstance(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetHasInstanceExternV8SymbolGetHasInstance(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getIteratorExternV8SymbolGetIterator(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetIteratorExternV8SymbolGetIterator(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getMatchExternV8SymbolGetMatch(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetMatchExternV8SymbolGetMatch(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getReplaceExternV8SymbolGetReplace(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetReplaceExternV8SymbolGetReplace(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getSearchExternV8SymbolGetSearch(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetSearchExternV8SymbolGetSearch(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getSplitExternV8SymbolGetSplit(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetSplitExternV8SymbolGetSplit(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getToPrimitiveExternV8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getToStringTagExternV8SymbolGetToStringTag(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetToStringTagExternV8SymbolGetToStringTag(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

internal actual fun getUnscopablesExternV8SymbolGetUnscopables(isolate: MutPtr): ConstPtr =
    if (symbolNapiAvailable) ConstPtr(wasmV8SymbolGetUnscopablesExternV8SymbolGetUnscopables(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
