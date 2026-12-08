@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private val dataNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8DataEq(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataEq(thisRef.rawAddress.toString(), other.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsBigInt(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsBigInt(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsBoolean(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsBoolean(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsContext(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsContext(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsFixedArray(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsFixedArray(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsFunctionTemplate(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsFunctionTemplate(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsModule(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsModule(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsModuleRequest(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsModuleRequest(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsName(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsName(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsNumber(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsNumber(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsObjectTemplate(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsObjectTemplate(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsPrimitive(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsPrimitive(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsPrivate(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsPrivate(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsString(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsString(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsSymbol(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsSymbol(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsValue(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8DataIsValue(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueSameValue(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8ValueSameValue(thisRef.rawAddress.toString(), other.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    if (dataNapiAddon != null) (dataNapiAddon.v8DataV8ValueStrictEquals(thisRef.rawAddress.toString(), other.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")
