@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initFunctionNapiAddon(): Boolean

private val functionNapiAvailable: Boolean = initFunctionNapiAddon()

@JsFun("(p0, p1, p2, p3, p4, p5) => globalThis.__km_napi_v8.v8FunctionV8FunctionNew(p0, p1, p2, p3, p4, p5)")
private external fun wasmV8FunctionV8FunctionNew(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: Int, p4: Int, p5: Int): kotlin.String

@JsFun("(p0, p1, p2, p3, p4) => globalThis.__km_napi_v8.v8FunctionV8FunctionCall(p0, p1, p2, p3, p4)")
private external fun wasmV8FunctionV8FunctionCall(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: Int, p4: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8FunctionV8FunctionNewInstance(p0, p1, p2, p3)")
private external fun wasmV8FunctionV8FunctionNewInstance(p0: kotlin.String, p1: kotlin.String, p2: Int, p3: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionGetName(p0)")
private external fun wasmV8FunctionV8FunctionGetName(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8FunctionSetName(p0, p1)")
private external fun wasmV8FunctionV8FunctionSetName(p0: kotlin.String, p1: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionGetScriptColumnNumber(p0)")
private external fun wasmV8FunctionV8FunctionGetScriptColumnNumber(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionGetScriptLineNumber(p0)")
private external fun wasmV8FunctionV8FunctionGetScriptLineNumber(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionScriptId(p0)")
private external fun wasmV8FunctionV8FunctionScriptId(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionGetScriptOrigin(p0)")
private external fun wasmV8FunctionV8FunctionGetScriptOrigin(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCreateCodeCache(p0)")
private external fun wasmV8FunctionV8FunctionCreateCodeCache(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoGetIsolate(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoGetIsolate(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoData(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoData(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoThis(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoThis(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoNewTarget(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoNewTarget(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoIsConstructCall(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoIsConstructCall(p0: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoGet(p0, p1)")
private external fun wasmV8FunctionV8FunctionCallbackInfoGet(p0: kotlin.String, p1: Int): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoLength(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoLength(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8FunctionCallbackInfoGetReturnValue(p0)")
private external fun wasmV8FunctionV8FunctionCallbackInfoGetReturnValue(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8PropertyCallbackInfoGetIsolate(p0)")
private external fun wasmV8FunctionV8PropertyCallbackInfoGetIsolate(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8PropertyCallbackInfoData(p0)")
private external fun wasmV8FunctionV8PropertyCallbackInfoData(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8PropertyCallbackInfoHolder(p0)")
private external fun wasmV8FunctionV8PropertyCallbackInfoHolder(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8PropertyCallbackInfoGetReturnValue(p0)")
private external fun wasmV8FunctionV8PropertyCallbackInfoGetReturnValue(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8PropertyCallbackInfoShouldThrowOnError(p0)")
private external fun wasmV8FunctionV8PropertyCallbackInfoShouldThrowOnError(p0: kotlin.String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSet(p0, p1)")
private external fun wasmV8FunctionV8ReturnValueValueSet(p0: kotlin.String, p1: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetBool(p0, p1)")
private external fun wasmV8FunctionV8ReturnValueValueSetBool(p0: kotlin.String, p1: Boolean)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetInt32(p0, p1)")
private external fun wasmV8FunctionV8ReturnValueValueSetInt32(p0: kotlin.String, p1: Int)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetUint32(p0, p1)")
private external fun wasmV8FunctionV8ReturnValueValueSetUint32(p0: kotlin.String, p1: Int)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetDouble(p0, p1)")
private external fun wasmV8FunctionV8ReturnValueValueSetDouble(p0: kotlin.String, p1: Double)

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetNull(p0)")
private external fun wasmV8FunctionV8ReturnValueValueSetNull(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetUndefined(p0)")
private external fun wasmV8FunctionV8ReturnValueValueSetUndefined(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueSetEmptyString(p0)")
private external fun wasmV8FunctionV8ReturnValueValueSetEmptyString(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8FunctionV8ReturnValueValueGet(p0)")
private external fun wasmV8FunctionV8ReturnValueValueGet(p0: kotlin.String): kotlin.String

public actual fun v8FunctionNew(context: ConstPtr, callback: FunctionCallback, dataOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionNew(context.rawAddress.toString(), 0L.toString(), dataOrNull.rawAddress.toString(), length, constructorBehavior.toInt(), sideEffectType.toInt()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCall(thisRef: ConstPtr, context: ConstPtr, recv: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionCall(thisRef.rawAddress.toString(), context.rawAddress.toString(), recv.rawAddress.toString(), argc, argv.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionNewInstance(thisRef: ConstPtr, context: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionNewInstance(thisRef.rawAddress.toString(), context.rawAddress.toString(), argc, argv.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionGetName(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionGetName(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionSetName(thisRef: ConstPtr, name: ConstPtr) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8FunctionSetName(thisRef.rawAddress.toString(), name.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8FunctionGetScriptColumnNumber(thisRef: ConstPtr): Int =
    if (functionNapiAvailable) wasmV8FunctionV8FunctionGetScriptColumnNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionGetScriptLineNumber(thisRef: ConstPtr): Int =
    if (functionNapiAvailable) wasmV8FunctionV8FunctionGetScriptLineNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionScriptId(thisRef: ConstPtr): Int =
    if (functionNapiAvailable) wasmV8FunctionV8FunctionScriptId(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionGetScriptOrigin(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionGetScriptOrigin(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCreateCodeCache(script: ConstPtr): MutPtr =
    if (functionNapiAvailable) MutPtr(wasmV8FunctionV8FunctionCreateCodeCache(script.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    if (functionNapiAvailable) MutPtr(wasmV8FunctionV8FunctionCallbackInfoGetIsolate(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionCallbackInfoData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoThis(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionCallbackInfoThis(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoNewTarget(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionCallbackInfoNewTarget(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoIsConstructCall(thisRef: ConstPtr): Boolean =
    if (functionNapiAvailable) wasmV8FunctionV8FunctionCallbackInfoIsConstructCall(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoGet(thisRef: ConstPtr, index: Int): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8FunctionCallbackInfoGet(thisRef.rawAddress.toString(), index).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoLength(thisRef: ConstPtr): Int =
    if (functionNapiAvailable) wasmV8FunctionV8FunctionCallbackInfoLength(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    if (functionNapiAvailable) wasmV8FunctionV8FunctionCallbackInfoGetReturnValue(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    if (functionNapiAvailable) MutPtr(wasmV8FunctionV8PropertyCallbackInfoGetIsolate(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8PropertyCallbackInfoData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoHolder(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8PropertyCallbackInfoHolder(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    if (functionNapiAvailable) wasmV8FunctionV8PropertyCallbackInfoGetReturnValue(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoShouldThrowOnError(thisRef: ConstPtr): Boolean =
    if (functionNapiAvailable) wasmV8FunctionV8PropertyCallbackInfoShouldThrowOnError(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ReturnValueValueSet(thisRef: MutPtr, value: ConstPtr) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSet(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetBool(thisRef: MutPtr, value: Boolean) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetBool(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetInt32(thisRef: MutPtr, value: Int) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetInt32(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetUint32(thisRef: MutPtr, value: UInt) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetUint32(thisRef.rawAddress.toString(), value.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetDouble(thisRef: MutPtr, value: Double) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetDouble(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetNull(thisRef: MutPtr) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetNull(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetUndefined(thisRef: MutPtr) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetUndefined(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetEmptyString(thisRef: MutPtr) {
    if (functionNapiAvailable) {
        wasmV8FunctionV8ReturnValueValueSetEmptyString(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueGet(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAvailable) ConstPtr(wasmV8FunctionV8ReturnValueValueGet(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
