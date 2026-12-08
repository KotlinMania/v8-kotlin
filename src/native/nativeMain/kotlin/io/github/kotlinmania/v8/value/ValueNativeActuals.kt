@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.value

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueBooleanValue
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueGetHash
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueInstanceOf
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueInt32Value
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIntegerValue
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsArgumentsObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsArray
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsArrayBuffer
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsArrayBufferView
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsAsyncFunction
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsBigInt
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsBigInt64Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsBigIntObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsBigUint64Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsBoolean
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsBooleanObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsDataView
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsDate
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsExternal
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsFalse
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsFloat16Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsFloat32Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsFloat64Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsFunction
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsGeneratorFunction
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsGeneratorObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsInt16Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsInt32
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsInt32Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsInt8Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsMap
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsMapIterator
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsModuleNamespaceObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsName
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsNativeError
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsNull
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsNullOrUndefined
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsNumber
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsNumberObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsPromise
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsProxy
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsRegExp
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsSet
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsSetGeneratorObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsSetIterator
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsSharedArrayBuffer
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsString
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsStringObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsSymbol
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsSymbolObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsTrue
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsTypedArray
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsUint16Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsUint32
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsUint32Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsUint8Array
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsUint8ClampedArray
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsUndefined
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsWasmMemoryObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsWasmModuleObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsWeakMap
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueIsWeakSet
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueNumberValue
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueSameValue
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueStrictEquals
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToBigInt
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToBoolean
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToDetailString
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToInt32
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToInteger
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToNumber
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToObject
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToString
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueToUint32
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueTypeOf
import io.github.kotlinmania.v8.value.cinterop.v8ValueV8ValueUint32Value
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ValueIsUndefined(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsUndefined(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsNull(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsNull(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsNullOrUndefined(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsNullOrUndefined(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsTrue(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsTrue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsFalse(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsFalse(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsName(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsName(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsString(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsString(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsSymbol(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsSymbol(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsFunction(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsFunction(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsArray(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsArray(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsBigInt(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsBigInt(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsBoolean(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsBoolean(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsNumber(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsExternal(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsExternal(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsInt32(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsInt32(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsUint32(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsUint32(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsDate(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsDate(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsArgumentsObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsArgumentsObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsBigIntObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsBigIntObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsBooleanObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsBooleanObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsNumberObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsNumberObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsStringObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsStringObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsSymbolObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsSymbolObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsNativeError(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsNativeError(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsRegExp(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsRegExp(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsAsyncFunction(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsAsyncFunction(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsGeneratorFunction(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsGeneratorFunction(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsGeneratorObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsGeneratorObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsPromise(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsPromise(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsMap(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsMap(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsSet(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsSet(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsMapIterator(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsMapIterator(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsSetIterator(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsSetIterator(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsSetGeneratorObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsSetGeneratorObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsWeakMap(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsWeakMap(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsWeakSet(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsWeakSet(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsArrayBuffer(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsArrayBuffer(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsArrayBufferView(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsArrayBufferView(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsTypedArray(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsTypedArray(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsUint8Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsUint8Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsUint8ClampedArray(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsUint8ClampedArray(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsInt8Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsInt8Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsUint16Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsUint16Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsInt16Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsInt16Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsUint32Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsUint32Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsInt32Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsInt32Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsFloat16Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsFloat16Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsFloat32Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsFloat32Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsFloat64Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsFloat64Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsBigInt64Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsBigInt64Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsBigUint64Array(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsBigUint64Array(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsDataView(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsDataView(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsSharedArrayBuffer(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsSharedArrayBuffer(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsProxy(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsProxy(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsWasmMemoryObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsWasmMemoryObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsWasmModuleObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsWasmModuleObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueIsModuleNamespaceObject(thisRef: ConstPtr): Boolean =
    v8ValueV8ValueIsModuleNamespaceObject(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, that: ConstPtr): Boolean =
    v8ValueV8ValueStrictEquals(thisRef.rawAddress.toCPointer<ByteVar>(), that.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueSameValue(thisRef: ConstPtr, that: ConstPtr): Boolean =
    v8ValueV8ValueSameValue(thisRef.rawAddress.toCPointer<ByteVar>(), that.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueInstanceOf(thisRef: ConstPtr, context: ConstPtr, obj: ConstPtr, out: MutPtr) {
    v8ValueV8ValueInstanceOf(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), obj.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueToBigInt(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToBigInt(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToNumber(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToNumber(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToString(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToDetailString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToDetailString(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToObject(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToObject(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToInteger(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToInteger(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToUint32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToUint32(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToInt32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToInt32(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueToBoolean(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueToBoolean(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ValueNumberValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    v8ValueV8ValueNumberValue(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueIntegerValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    v8ValueV8ValueIntegerValue(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueUint32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    v8ValueV8ValueUint32Value(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueInt32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    v8ValueV8ValueInt32Value(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueBooleanValue(thisRef: ConstPtr, isolate: MutPtr): Boolean =
    v8ValueV8ValueBooleanValue(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueGetHash(thisRef: ConstPtr): UInt =
    v8ValueV8ValueGetHash(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueTypeOf(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(v8ValueV8ValueTypeOf(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
