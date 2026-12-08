@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val functionNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8FunctionNew(context: ConstPtr, callback: FunctionCallback, dataOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionNew(context.rawAddress.toString(), 0L.toString(), dataOrNull.rawAddress.toString(), length, constructorBehavior.toInt(), sideEffectType.toInt()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCall(thisRef: ConstPtr, context: ConstPtr, recv: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionCall(thisRef.rawAddress.toString(), context.rawAddress.toString(), recv.rawAddress.toString(), argc, argv.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionNewInstance(thisRef: ConstPtr, context: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionNewInstance(thisRef.rawAddress.toString(), context.rawAddress.toString(), argc, argv.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionGetName(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionGetName(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionSetName(thisRef: ConstPtr, name: ConstPtr) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8FunctionSetName(thisRef.rawAddress.toString(), name.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8FunctionGetScriptColumnNumber(thisRef: ConstPtr): Int =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8FunctionGetScriptColumnNumber(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionGetScriptLineNumber(thisRef: ConstPtr): Int =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8FunctionGetScriptLineNumber(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionScriptId(thisRef: ConstPtr): Int =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8FunctionScriptId(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionGetScriptOrigin(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionGetScriptOrigin(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCreateCodeCache(script: ConstPtr): MutPtr =
    if (functionNapiAddon != null) MutPtr((functionNapiAddon.v8FunctionV8FunctionCreateCodeCache(script.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    if (functionNapiAddon != null) MutPtr((functionNapiAddon.v8FunctionV8FunctionCallbackInfoGetIsolate(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionCallbackInfoData(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoThis(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionCallbackInfoThis(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoNewTarget(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionCallbackInfoNewTarget(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoIsConstructCall(thisRef: ConstPtr): Boolean =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8FunctionCallbackInfoIsConstructCall(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoGet(thisRef: ConstPtr, index: Int): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8FunctionCallbackInfoGet(thisRef.rawAddress.toString(), index) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoLength(thisRef: ConstPtr): Int =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8FunctionCallbackInfoLength(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8FunctionCallbackInfoGetReturnValue(thisRef.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    if (functionNapiAddon != null) MutPtr((functionNapiAddon.v8FunctionV8PropertyCallbackInfoGetIsolate(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8PropertyCallbackInfoData(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoHolder(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8PropertyCallbackInfoHolder(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8PropertyCallbackInfoGetReturnValue(thisRef.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PropertyCallbackInfoShouldThrowOnError(thisRef: ConstPtr): Boolean =
    if (functionNapiAddon != null) (functionNapiAddon.v8FunctionV8PropertyCallbackInfoShouldThrowOnError(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ReturnValueValueSet(thisRef: MutPtr, value: ConstPtr) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSet(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetBool(thisRef: MutPtr, value: Boolean) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetBool(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetInt32(thisRef: MutPtr, value: Int) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetInt32(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetUint32(thisRef: MutPtr, value: UInt) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetUint32(thisRef.rawAddress.toString(), value.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetDouble(thisRef: MutPtr, value: Double) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetDouble(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetNull(thisRef: MutPtr) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetNull(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetUndefined(thisRef: MutPtr) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetUndefined(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueSetEmptyString(thisRef: MutPtr) {
    if (functionNapiAddon != null) {
        functionNapiAddon.v8FunctionV8ReturnValueValueSetEmptyString(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ReturnValueValueGet(thisRef: ConstPtr): ConstPtr =
    if (functionNapiAddon != null) ConstPtr((functionNapiAddon.v8FunctionV8ReturnValueValueGet(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
