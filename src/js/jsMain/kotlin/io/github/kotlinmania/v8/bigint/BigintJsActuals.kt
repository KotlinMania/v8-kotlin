@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.bigint

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val bigintNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8BigIntNew(isolate: MutPtr, value: Long): ConstPtr =
    if (bigintNapiAddon != null) ConstPtr((bigintNapiAddon.v8BigintV8BigIntNew(isolate.rawAddress.toString(), value.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntNewFromUnsigned(isolate: MutPtr, value: ULong): ConstPtr =
    if (bigintNapiAddon != null) ConstPtr((bigintNapiAddon.v8BigintV8BigIntNewFromUnsigned(isolate.rawAddress.toString(), value.toLong().toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntNewFromWords(context: ConstPtr, signBit: Int, wordCount: Int, words: ConstPtr): ConstPtr =
    if (bigintNapiAddon != null) ConstPtr((bigintNapiAddon.v8BigintV8BigIntNewFromWords(context.rawAddress.toString(), signBit, wordCount, words.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntUint64Value(thisRef: ConstPtr, lossless: MutPtr): ULong =
    if (bigintNapiAddon != null) (bigintNapiAddon.v8BigintV8BigIntUint64Value(thisRef.rawAddress.toString(), lossless.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntInt64Value(thisRef: ConstPtr, lossless: MutPtr): Long =
    if (bigintNapiAddon != null) (bigintNapiAddon.v8BigintV8BigIntInt64Value(thisRef.rawAddress.toString(), lossless.rawAddress.toString()) as String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntWordCount(thisRef: ConstPtr): Int =
    if (bigintNapiAddon != null) (bigintNapiAddon.v8BigintV8BigIntWordCount(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BigIntToWordsArray(thisRef: ConstPtr, signBit: MutPtr, wordCount: MutPtr, words: MutPtr) {
    if (bigintNapiAddon != null) {
        bigintNapiAddon.v8BigintV8BigIntToWordsArray(thisRef.rawAddress.toString(), signBit.rawAddress.toString(), wordCount.rawAddress.toString(), words.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
