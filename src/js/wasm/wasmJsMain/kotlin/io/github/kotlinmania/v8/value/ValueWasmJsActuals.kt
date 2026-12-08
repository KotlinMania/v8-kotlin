@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.value

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initValueNapiAddon(): Boolean

private val valueNapiAvailable: Boolean = initValueNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsUndefined(p0)")
private external fun wasmV8ValueV8ValueIsUndefined(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsNull(p0)")
private external fun wasmV8ValueV8ValueIsNull(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsNullOrUndefined(p0)")
private external fun wasmV8ValueV8ValueIsNullOrUndefined(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsTrue(p0)")
private external fun wasmV8ValueV8ValueIsTrue(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsFalse(p0)")
private external fun wasmV8ValueV8ValueIsFalse(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsName(p0)")
private external fun wasmV8ValueV8ValueIsName(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsString(p0)")
private external fun wasmV8ValueV8ValueIsString(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsSymbol(p0)")
private external fun wasmV8ValueV8ValueIsSymbol(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsFunction(p0)")
private external fun wasmV8ValueV8ValueIsFunction(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsArray(p0)")
private external fun wasmV8ValueV8ValueIsArray(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsObject(p0)")
private external fun wasmV8ValueV8ValueIsObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsBigInt(p0)")
private external fun wasmV8ValueV8ValueIsBigInt(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsBoolean(p0)")
private external fun wasmV8ValueV8ValueIsBoolean(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsNumber(p0)")
private external fun wasmV8ValueV8ValueIsNumber(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsExternal(p0)")
private external fun wasmV8ValueV8ValueIsExternal(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsInt32(p0)")
private external fun wasmV8ValueV8ValueIsInt32(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsUint32(p0)")
private external fun wasmV8ValueV8ValueIsUint32(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsDate(p0)")
private external fun wasmV8ValueV8ValueIsDate(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsArgumentsObject(p0)")
private external fun wasmV8ValueV8ValueIsArgumentsObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsBigIntObject(p0)")
private external fun wasmV8ValueV8ValueIsBigIntObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsBooleanObject(p0)")
private external fun wasmV8ValueV8ValueIsBooleanObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsNumberObject(p0)")
private external fun wasmV8ValueV8ValueIsNumberObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsStringObject(p0)")
private external fun wasmV8ValueV8ValueIsStringObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsSymbolObject(p0)")
private external fun wasmV8ValueV8ValueIsSymbolObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsNativeError(p0)")
private external fun wasmV8ValueV8ValueIsNativeError(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsRegExp(p0)")
private external fun wasmV8ValueV8ValueIsRegExp(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsAsyncFunction(p0)")
private external fun wasmV8ValueV8ValueIsAsyncFunction(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsGeneratorFunction(p0)")
private external fun wasmV8ValueV8ValueIsGeneratorFunction(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsGeneratorObject(p0)")
private external fun wasmV8ValueV8ValueIsGeneratorObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsPromise(p0)")
private external fun wasmV8ValueV8ValueIsPromise(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsMap(p0)")
private external fun wasmV8ValueV8ValueIsMap(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsSet(p0)")
private external fun wasmV8ValueV8ValueIsSet(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsMapIterator(p0)")
private external fun wasmV8ValueV8ValueIsMapIterator(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsSetIterator(p0)")
private external fun wasmV8ValueV8ValueIsSetIterator(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsSetGeneratorObject(p0)")
private external fun wasmV8ValueV8ValueIsSetGeneratorObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsWeakMap(p0)")
private external fun wasmV8ValueV8ValueIsWeakMap(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsWeakSet(p0)")
private external fun wasmV8ValueV8ValueIsWeakSet(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsArrayBuffer(p0)")
private external fun wasmV8ValueV8ValueIsArrayBuffer(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsArrayBufferView(p0)")
private external fun wasmV8ValueV8ValueIsArrayBufferView(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsTypedArray(p0)")
private external fun wasmV8ValueV8ValueIsTypedArray(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsUint8Array(p0)")
private external fun wasmV8ValueV8ValueIsUint8Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsUint8ClampedArray(p0)")
private external fun wasmV8ValueV8ValueIsUint8ClampedArray(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsInt8Array(p0)")
private external fun wasmV8ValueV8ValueIsInt8Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsUint16Array(p0)")
private external fun wasmV8ValueV8ValueIsUint16Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsInt16Array(p0)")
private external fun wasmV8ValueV8ValueIsInt16Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsUint32Array(p0)")
private external fun wasmV8ValueV8ValueIsUint32Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsInt32Array(p0)")
private external fun wasmV8ValueV8ValueIsInt32Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsFloat16Array(p0)")
private external fun wasmV8ValueV8ValueIsFloat16Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsFloat32Array(p0)")
private external fun wasmV8ValueV8ValueIsFloat32Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsFloat64Array(p0)")
private external fun wasmV8ValueV8ValueIsFloat64Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsBigInt64Array(p0)")
private external fun wasmV8ValueV8ValueIsBigInt64Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsBigUint64Array(p0)")
private external fun wasmV8ValueV8ValueIsBigUint64Array(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsDataView(p0)")
private external fun wasmV8ValueV8ValueIsDataView(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsSharedArrayBuffer(p0)")
private external fun wasmV8ValueV8ValueIsSharedArrayBuffer(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsProxy(p0)")
private external fun wasmV8ValueV8ValueIsProxy(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsWasmMemoryObject(p0)")
private external fun wasmV8ValueV8ValueIsWasmMemoryObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsWasmModuleObject(p0)")
private external fun wasmV8ValueV8ValueIsWasmModuleObject(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueIsModuleNamespaceObject(p0)")
private external fun wasmV8ValueV8ValueIsModuleNamespaceObject(p0: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueStrictEquals(p0, p1)")
private external fun wasmV8ValueV8ValueStrictEquals(p0: kotlin.String, p1: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueSameValue(p0, p1)")
private external fun wasmV8ValueV8ValueSameValue(p0: kotlin.String, p1: kotlin.String): Boolean

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8ValueV8ValueInstanceOf(p0, p1, p2, p3)")
private external fun wasmV8ValueV8ValueInstanceOf(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToBigInt(p0, p1)")
private external fun wasmV8ValueV8ValueToBigInt(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToNumber(p0, p1)")
private external fun wasmV8ValueV8ValueToNumber(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToString(p0, p1)")
private external fun wasmV8ValueV8ValueToString(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToDetailString(p0, p1)")
private external fun wasmV8ValueV8ValueToDetailString(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToObject(p0, p1)")
private external fun wasmV8ValueV8ValueToObject(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToInteger(p0, p1)")
private external fun wasmV8ValueV8ValueToInteger(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToUint32(p0, p1)")
private external fun wasmV8ValueV8ValueToUint32(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToInt32(p0, p1)")
private external fun wasmV8ValueV8ValueToInt32(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueToBoolean(p0, p1)")
private external fun wasmV8ValueV8ValueToBoolean(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ValueV8ValueNumberValue(p0, p1, p2)")
private external fun wasmV8ValueV8ValueNumberValue(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ValueV8ValueIntegerValue(p0, p1, p2)")
private external fun wasmV8ValueV8ValueIntegerValue(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ValueV8ValueUint32Value(p0, p1, p2)")
private external fun wasmV8ValueV8ValueUint32Value(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ValueV8ValueInt32Value(p0, p1, p2)")
private external fun wasmV8ValueV8ValueInt32Value(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueBooleanValue(p0, p1)")
private external fun wasmV8ValueV8ValueBooleanValue(p0: kotlin.String, p1: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ValueV8ValueGetHash(p0)")
private external fun wasmV8ValueV8ValueGetHash(p0: kotlin.String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ValueV8ValueTypeOf(p0, p1)")
private external fun wasmV8ValueV8ValueTypeOf(p0: kotlin.String, p1: kotlin.String): kotlin.String

public actual fun v8ValueIsUndefined(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsUndefined(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNull(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsNull(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNullOrUndefined(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsNullOrUndefined(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsTrue(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsTrue(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFalse(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsFalse(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsName(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsName(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsString(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsString(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSymbol(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsSymbol(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFunction(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsFunction(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArray(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsArray(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigInt(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsBigInt(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBoolean(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsBoolean(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNumber(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsExternal(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsExternal(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt32(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsInt32(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint32(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsUint32(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsDate(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsDate(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArgumentsObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsArgumentsObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigIntObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsBigIntObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBooleanObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsBooleanObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNumberObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsNumberObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsStringObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsStringObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSymbolObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsSymbolObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNativeError(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsNativeError(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsRegExp(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsRegExp(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsAsyncFunction(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsAsyncFunction(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsGeneratorFunction(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsGeneratorFunction(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsGeneratorObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsGeneratorObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsPromise(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsPromise(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsMap(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsMap(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSet(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsSet(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsMapIterator(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsMapIterator(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSetIterator(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsSetIterator(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSetGeneratorObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsSetGeneratorObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWeakMap(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsWeakMap(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWeakSet(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsWeakSet(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArrayBuffer(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsArrayBuffer(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArrayBufferView(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsArrayBufferView(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsTypedArray(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsTypedArray(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint8Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsUint8Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint8ClampedArray(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsUint8ClampedArray(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt8Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsInt8Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint16Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsUint16Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt16Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsInt16Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint32Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsUint32Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt32Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsInt32Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFloat16Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsFloat16Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFloat32Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsFloat32Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFloat64Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsFloat64Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigInt64Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsBigInt64Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigUint64Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsBigUint64Array(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsDataView(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsDataView(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSharedArrayBuffer(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsSharedArrayBuffer(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsProxy(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsProxy(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWasmMemoryObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsWasmMemoryObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWasmModuleObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsWasmModuleObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsModuleNamespaceObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueIsModuleNamespaceObject(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, that: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueStrictEquals(thisRef.rawAddress.toString(), that.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueSameValue(thisRef: ConstPtr, that: ConstPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueSameValue(thisRef.rawAddress.toString(), that.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueInstanceOf(thisRef: ConstPtr, context: ConstPtr, obj: ConstPtr, out: MutPtr) {
    if (valueNapiAvailable) {
        wasmV8ValueV8ValueInstanceOf(thisRef.rawAddress.toString(), context.rawAddress.toString(), obj.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueToBigInt(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToBigInt(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToNumber(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToNumber(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToString(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToDetailString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToDetailString(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToObject(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToObject(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToInteger(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToInteger(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToUint32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToUint32(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToInt32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToInt32(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToBoolean(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueToBoolean(thisRef.rawAddress.toString(), isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueNumberValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAvailable) {
        wasmV8ValueV8ValueNumberValue(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueIntegerValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAvailable) {
        wasmV8ValueV8ValueIntegerValue(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueUint32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAvailable) {
        wasmV8ValueV8ValueUint32Value(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueInt32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAvailable) {
        wasmV8ValueV8ValueInt32Value(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueBooleanValue(thisRef: ConstPtr, isolate: MutPtr): Boolean =
    if (valueNapiAvailable) wasmV8ValueV8ValueBooleanValue(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueGetHash(thisRef: ConstPtr): UInt =
    if (valueNapiAvailable) wasmV8ValueV8ValueGetHash(thisRef.rawAddress.toString()).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueTypeOf(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (valueNapiAvailable) ConstPtr(wasmV8ValueV8ValueTypeOf(thisRef.rawAddress.toString(), isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
