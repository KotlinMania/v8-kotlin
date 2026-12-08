@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.value

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ValueIsUndefined(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsUndefined")

public actual fun v8ValueIsNull(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsNull")

public actual fun v8ValueIsNullOrUndefined(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsNullOrUndefined")

public actual fun v8ValueIsTrue(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsTrue")

public actual fun v8ValueIsFalse(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsFalse")

public actual fun v8ValueIsName(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsName")

public actual fun v8ValueIsString(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsString")

public actual fun v8ValueIsSymbol(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsSymbol")

public actual fun v8ValueIsFunction(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsFunction")

public actual fun v8ValueIsArray(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsArray")

public actual fun v8ValueIsObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsObject")

public actual fun v8ValueIsBigInt(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsBigInt")

public actual fun v8ValueIsBoolean(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsBoolean")

public actual fun v8ValueIsNumber(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsNumber")

public actual fun v8ValueIsExternal(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsExternal")

public actual fun v8ValueIsInt32(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsInt32")

public actual fun v8ValueIsUint32(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsUint32")

public actual fun v8ValueIsDate(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsDate")

public actual fun v8ValueIsArgumentsObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsArgumentsObject")

public actual fun v8ValueIsBigIntObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsBigIntObject")

public actual fun v8ValueIsBooleanObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsBooleanObject")

public actual fun v8ValueIsNumberObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsNumberObject")

public actual fun v8ValueIsStringObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsStringObject")

public actual fun v8ValueIsSymbolObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsSymbolObject")

public actual fun v8ValueIsNativeError(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsNativeError")

public actual fun v8ValueIsRegExp(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsRegExp")

public actual fun v8ValueIsAsyncFunction(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsAsyncFunction")

public actual fun v8ValueIsGeneratorFunction(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsGeneratorFunction")

public actual fun v8ValueIsGeneratorObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsGeneratorObject")

public actual fun v8ValueIsPromise(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsPromise")

public actual fun v8ValueIsMap(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsMap")

public actual fun v8ValueIsSet(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsSet")

public actual fun v8ValueIsMapIterator(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsMapIterator")

public actual fun v8ValueIsSetIterator(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsSetIterator")

public actual fun v8ValueIsSetGeneratorObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsSetGeneratorObject")

public actual fun v8ValueIsWeakMap(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsWeakMap")

public actual fun v8ValueIsWeakSet(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsWeakSet")

public actual fun v8ValueIsArrayBuffer(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsArrayBuffer")

public actual fun v8ValueIsArrayBufferView(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsArrayBufferView")

public actual fun v8ValueIsTypedArray(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsTypedArray")

public actual fun v8ValueIsUint8Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsUint8Array")

public actual fun v8ValueIsUint8ClampedArray(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsUint8ClampedArray")

public actual fun v8ValueIsInt8Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsInt8Array")

public actual fun v8ValueIsUint16Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsUint16Array")

public actual fun v8ValueIsInt16Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsInt16Array")

public actual fun v8ValueIsUint32Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsUint32Array")

public actual fun v8ValueIsInt32Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsInt32Array")

public actual fun v8ValueIsFloat16Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsFloat16Array")

public actual fun v8ValueIsFloat32Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsFloat32Array")

public actual fun v8ValueIsFloat64Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsFloat64Array")

public actual fun v8ValueIsBigInt64Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsBigInt64Array")

public actual fun v8ValueIsBigUint64Array(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsBigUint64Array")

public actual fun v8ValueIsDataView(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsDataView")

public actual fun v8ValueIsSharedArrayBuffer(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsSharedArrayBuffer")

public actual fun v8ValueIsProxy(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsProxy")

public actual fun v8ValueIsWasmMemoryObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsWasmMemoryObject")

public actual fun v8ValueIsWasmModuleObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsWasmModuleObject")

public actual fun v8ValueIsModuleNamespaceObject(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIsModuleNamespaceObject")

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, that: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueStrictEquals")

public actual fun v8ValueSameValue(thisRef: ConstPtr, that: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueSameValue")

public actual fun v8ValueInstanceOf(thisRef: ConstPtr, context: ConstPtr, obj: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueInstanceOf")
}

public actual fun v8ValueToBigInt(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToBigInt")

public actual fun v8ValueToNumber(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToNumber")

public actual fun v8ValueToString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToString")

public actual fun v8ValueToDetailString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToDetailString")

public actual fun v8ValueToObject(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToObject")

public actual fun v8ValueToInteger(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToInteger")

public actual fun v8ValueToUint32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToUint32")

public actual fun v8ValueToInt32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToInt32")

public actual fun v8ValueToBoolean(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueToBoolean")

public actual fun v8ValueNumberValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueNumberValue")
}

public actual fun v8ValueIntegerValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueIntegerValue")
}

public actual fun v8ValueUint32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueUint32Value")
}

public actual fun v8ValueInt32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueInt32Value")
}

public actual fun v8ValueBooleanValue(thisRef: ConstPtr, isolate: MutPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueBooleanValue")

public actual fun v8ValueGetHash(thisRef: ConstPtr): UInt =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueGetHash")

public actual fun v8ValueTypeOf(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueV8ValueTypeOf")
