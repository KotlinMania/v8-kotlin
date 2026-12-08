@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initDataNapiAddon(): Boolean

private val dataNapiAvailable: Boolean = initDataNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8DataV8DataEq(p0, p1)")
private external fun wasmV8DataV8DataEq(p0: kotlin.String, p1: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsBigInt(p0)")
private external fun wasmV8DataV8DataIsBigInt(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsBoolean(p0)")
private external fun wasmV8DataV8DataIsBoolean(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsContext(p0)")
private external fun wasmV8DataV8DataIsContext(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsFixedArray(p0)")
private external fun wasmV8DataV8DataIsFixedArray(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsFunctionTemplate(p0)")
private external fun wasmV8DataV8DataIsFunctionTemplate(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsModule(p0)")
private external fun wasmV8DataV8DataIsModule(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsModuleRequest(p0)")
private external fun wasmV8DataV8DataIsModuleRequest(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsName(p0)")
private external fun wasmV8DataV8DataIsName(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsNumber(p0)")
private external fun wasmV8DataV8DataIsNumber(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsObjectTemplate(p0)")
private external fun wasmV8DataV8DataIsObjectTemplate(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsPrimitive(p0)")
private external fun wasmV8DataV8DataIsPrimitive(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsPrivate(p0)")
private external fun wasmV8DataV8DataIsPrivate(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsString(p0)")
private external fun wasmV8DataV8DataIsString(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsSymbol(p0)")
private external fun wasmV8DataV8DataIsSymbol(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8DataV8DataIsValue(p0)")
private external fun wasmV8DataV8DataIsValue(p0: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8DataV8ValueSameValue(p0, p1)")
private external fun wasmV8DataV8ValueSameValue(p0: kotlin.String, p1: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8DataV8ValueStrictEquals(p0, p1)")
private external fun wasmV8DataV8ValueStrictEquals(p0: kotlin.String, p1: kotlin.String): Boolean

public actual fun v8DataEq(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataEq(thisRef.rawAddress.toString(), other.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsBigInt(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsBigInt(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsBoolean(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsBoolean(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsContext(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsContext(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsFixedArray(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsFixedArray(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsFunctionTemplate(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsFunctionTemplate(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsModule(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsModule(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsModuleRequest(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsModuleRequest(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsName(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsName(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsNumber(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsObjectTemplate(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsObjectTemplate(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsPrimitive(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsPrimitive(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsPrivate(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsPrivate(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsString(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsString(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsSymbol(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsSymbol(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DataIsValue(thisRef: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8DataIsValue(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueSameValue(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8ValueSameValue(thisRef.rawAddress.toString(), other.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    if (dataNapiAvailable) wasmV8DataV8ValueStrictEquals(thisRef.rawAddress.toString(), other.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")
