@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.value

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val valueNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ValueIsUndefined(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsUndefined(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNull(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsNull(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNullOrUndefined(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsNullOrUndefined(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsTrue(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsTrue(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFalse(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsFalse(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsName(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsName(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsString(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsString(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSymbol(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsSymbol(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFunction(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsFunction(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArray(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsArray(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigInt(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsBigInt(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBoolean(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsBoolean(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNumber(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsNumber(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsExternal(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsExternal(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt32(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsInt32(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint32(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsUint32(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsDate(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsDate(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArgumentsObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsArgumentsObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigIntObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsBigIntObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBooleanObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsBooleanObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNumberObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsNumberObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsStringObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsStringObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSymbolObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsSymbolObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsNativeError(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsNativeError(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsRegExp(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsRegExp(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsAsyncFunction(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsAsyncFunction(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsGeneratorFunction(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsGeneratorFunction(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsGeneratorObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsGeneratorObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsPromise(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsPromise(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsMap(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsMap(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSet(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsSet(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsMapIterator(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsMapIterator(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSetIterator(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsSetIterator(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSetGeneratorObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsSetGeneratorObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWeakMap(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsWeakMap(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWeakSet(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsWeakSet(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArrayBuffer(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsArrayBuffer(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsArrayBufferView(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsArrayBufferView(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsTypedArray(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsTypedArray(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint8Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsUint8Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint8ClampedArray(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsUint8ClampedArray(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt8Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsInt8Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint16Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsUint16Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt16Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsInt16Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsUint32Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsUint32Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsInt32Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsInt32Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFloat16Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsFloat16Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFloat32Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsFloat32Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsFloat64Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsFloat64Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigInt64Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsBigInt64Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsBigUint64Array(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsBigUint64Array(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsDataView(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsDataView(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsSharedArrayBuffer(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsSharedArrayBuffer(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsProxy(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsProxy(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWasmMemoryObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsWasmMemoryObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsWasmModuleObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsWasmModuleObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueIsModuleNamespaceObject(thisRef: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueIsModuleNamespaceObject(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, that: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueStrictEquals(thisRef.rawAddress.toString(), that.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueSameValue(thisRef: ConstPtr, that: ConstPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueSameValue(thisRef.rawAddress.toString(), that.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueInstanceOf(thisRef: ConstPtr, context: ConstPtr, obj: ConstPtr, out: MutPtr) {
    if (valueNapiAddon != null) {
        valueNapiAddon.v8ValueV8ValueInstanceOf(thisRef.rawAddress.toString(), context.rawAddress.toString(), obj.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueToBigInt(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToBigInt(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToNumber(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToNumber(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToString(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToDetailString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToDetailString(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToObject(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToObject(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToInteger(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToInteger(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToUint32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToUint32(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToInt32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToInt32(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueToBoolean(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueToBoolean(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueNumberValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAddon != null) {
        valueNapiAddon.v8ValueV8ValueNumberValue(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueIntegerValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAddon != null) {
        valueNapiAddon.v8ValueV8ValueIntegerValue(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueUint32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAddon != null) {
        valueNapiAddon.v8ValueV8ValueUint32Value(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueInt32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    if (valueNapiAddon != null) {
        valueNapiAddon.v8ValueV8ValueInt32Value(thisRef.rawAddress.toString(), context.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ValueBooleanValue(thisRef: ConstPtr, isolate: MutPtr): Boolean =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueBooleanValue(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueGetHash(thisRef: ConstPtr): UInt =
    if (valueNapiAddon != null) (valueNapiAddon.v8ValueV8ValueGetHash(thisRef.rawAddress.toString()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ValueTypeOf(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    if (valueNapiAddon != null) ConstPtr((valueNapiAddon.v8ValueV8ValueTypeOf(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
