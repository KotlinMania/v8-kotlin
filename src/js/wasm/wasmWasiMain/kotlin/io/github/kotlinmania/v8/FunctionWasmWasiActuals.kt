@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8FunctionNew(context: ConstPtr, callback: FunctionCallback, dataOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionNew")

public actual fun v8FunctionCall(thisRef: ConstPtr, context: ConstPtr, recv: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCall")

public actual fun v8FunctionNewInstance(thisRef: ConstPtr, context: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionNewInstance")

public actual fun v8FunctionGetName(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionGetName")

public actual fun v8FunctionSetName(thisRef: ConstPtr, name: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionSetName")
}

public actual fun v8FunctionGetScriptColumnNumber(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionGetScriptColumnNumber")

public actual fun v8FunctionGetScriptLineNumber(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionGetScriptLineNumber")

public actual fun v8FunctionScriptId(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionScriptId")

public actual fun v8FunctionGetScriptOrigin(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionGetScriptOrigin")

public actual fun v8FunctionCreateCodeCache(script: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCreateCodeCache")

public actual fun v8FunctionCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoGetIsolate")

public actual fun v8FunctionCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoData")

public actual fun v8FunctionCallbackInfoThis(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoThis")

public actual fun v8FunctionCallbackInfoNewTarget(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoNewTarget")

public actual fun v8FunctionCallbackInfoIsConstructCall(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoIsConstructCall")

public actual fun v8FunctionCallbackInfoGet(thisRef: ConstPtr, index: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoGet")

public actual fun v8FunctionCallbackInfoLength(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoLength")

public actual fun v8FunctionCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8FunctionCallbackInfoGetReturnValue")

public actual fun v8PropertyCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8PropertyCallbackInfoGetIsolate")

public actual fun v8PropertyCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8PropertyCallbackInfoData")

public actual fun v8PropertyCallbackInfoHolder(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8PropertyCallbackInfoHolder")

public actual fun v8PropertyCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8PropertyCallbackInfoGetReturnValue")

public actual fun v8PropertyCallbackInfoShouldThrowOnError(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8PropertyCallbackInfoShouldThrowOnError")

public actual fun v8ReturnValueValueSet(thisRef: MutPtr, value: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSet")
}

public actual fun v8ReturnValueValueSetBool(thisRef: MutPtr, value: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetBool")
}

public actual fun v8ReturnValueValueSetInt32(thisRef: MutPtr, value: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetInt32")
}

public actual fun v8ReturnValueValueSetUint32(thisRef: MutPtr, value: UInt) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetUint32")
}

public actual fun v8ReturnValueValueSetDouble(thisRef: MutPtr, value: Double) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetDouble")
}

public actual fun v8ReturnValueValueSetNull(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetNull")
}

public actual fun v8ReturnValueValueSetUndefined(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetUndefined")
}

public actual fun v8ReturnValueValueSetEmptyString(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueSetEmptyString")
}

public actual fun v8ReturnValueValueGet(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8FunctionV8ReturnValueValueGet")
