@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.bigint

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initBigintNapiAddon(): Boolean

private val bigintNapiAvailable: Boolean = initBigintNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8BigintV8BigIntNew(p0, p1)")
private external fun wasmV8BigintV8BigIntNew(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8BigintV8BigIntNewFromUnsigned(p0, p1)")
private external fun wasmV8BigintV8BigIntNewFromUnsigned(p0: String, p1: String): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8BigintV8BigIntNewFromWords(p0, p1, p2, p3)")
private external fun wasmV8BigintV8BigIntNewFromWords(p0: String, p1: Int, p2: Int, p3: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8BigintV8BigIntUint64Value(p0, p1)")
private external fun wasmV8BigintV8BigIntUint64Value(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8BigintV8BigIntInt64Value(p0, p1)")
private external fun wasmV8BigintV8BigIntInt64Value(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8BigintV8BigIntWordCount(p0)")
private external fun wasmV8BigintV8BigIntWordCount(p0: String): Int

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8BigintV8BigIntToWordsArray(p0, p1, p2, p3)")
private external fun wasmV8BigintV8BigIntToWordsArray(p0: String, p1: String, p2: String, p3: String)

public actual fun v8BigIntNew(isolate: MutPtr, value: Long): ConstPtr =
    if (bigintNapiAvailable) ConstPtr(wasmV8BigintV8BigIntNew(isolate.rawAddress.toString(), value.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntNewFromUnsigned(isolate: MutPtr, value: ULong): ConstPtr =
    if (bigintNapiAvailable) ConstPtr(wasmV8BigintV8BigIntNewFromUnsigned(isolate.rawAddress.toString(), value.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntNewFromWords(context: ConstPtr, signBit: Int, wordCount: Int, words: ConstPtr): ConstPtr =
    if (bigintNapiAvailable) ConstPtr(wasmV8BigintV8BigIntNewFromWords(context.rawAddress.toString(), signBit, wordCount, words.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntUint64Value(thisRef: ConstPtr, lossless: MutPtr): ULong =
    if (bigintNapiAvailable) wasmV8BigintV8BigIntUint64Value(thisRef.rawAddress.toString(), lossless.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntInt64Value(thisRef: ConstPtr, lossless: MutPtr): Long =
    if (bigintNapiAvailable) wasmV8BigintV8BigIntInt64Value(thisRef.rawAddress.toString(), lossless.rawAddress.toString()).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntWordCount(thisRef: ConstPtr): Int =
    if (bigintNapiAvailable) wasmV8BigintV8BigIntWordCount(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntToWordsArray(thisRef: ConstPtr, signBit: MutPtr, wordCount: MutPtr, words: MutPtr) {
    if (bigintNapiAvailable) {
        wasmV8BigintV8BigIntToWordsArray(thisRef.rawAddress.toString(), signBit.rawAddress.toString(), wordCount.rawAddress.toString(), words.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
