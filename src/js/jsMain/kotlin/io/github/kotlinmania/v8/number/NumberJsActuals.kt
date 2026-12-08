@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.number

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val numberNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8NumberNew(isolate: MutPtr, value: Double): ConstPtr =
    if (numberNapiAddon != null) ConstPtr((numberNapiAddon.v8NumberV8NumberNew(isolate.rawAddress.toString(), value) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8NumberValue(thisRef: ConstPtr): Double =
    if (numberNapiAddon != null) (numberNapiAddon.v8NumberV8NumberValue(thisRef.rawAddress.toString()) as Double) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IntegerNew(isolate: MutPtr, value: Int): ConstPtr =
    if (numberNapiAddon != null) ConstPtr((numberNapiAddon.v8NumberV8IntegerNew(isolate.rawAddress.toString(), value) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IntegerNewFromUnsigned(isolate: MutPtr, value: UInt): ConstPtr =
    if (numberNapiAddon != null) ConstPtr((numberNapiAddon.v8NumberV8IntegerNewFromUnsigned(isolate.rawAddress.toString(), value.toInt()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IntegerValue(thisRef: ConstPtr): Long =
    if (numberNapiAddon != null) (numberNapiAddon.v8NumberV8IntegerValue(thisRef.rawAddress.toString()) as String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Uint32Value(thisRef: ConstPtr): UInt =
    if (numberNapiAddon != null) (numberNapiAddon.v8NumberV8Uint32Value(thisRef.rawAddress.toString()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Int32Value(thisRef: ConstPtr): Int =
    if (numberNapiAddon != null) (numberNapiAddon.v8NumberV8Int32Value(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")
