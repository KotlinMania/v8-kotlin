@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8DataEq(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataEq")

public actual fun v8DataIsBigInt(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsBigInt")

public actual fun v8DataIsBoolean(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsBoolean")

public actual fun v8DataIsContext(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsContext")

public actual fun v8DataIsFixedArray(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsFixedArray")

public actual fun v8DataIsFunctionTemplate(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsFunctionTemplate")

public actual fun v8DataIsModule(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsModule")

public actual fun v8DataIsModuleRequest(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsModuleRequest")

public actual fun v8DataIsName(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsName")

public actual fun v8DataIsNumber(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsNumber")

public actual fun v8DataIsObjectTemplate(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsObjectTemplate")

public actual fun v8DataIsPrimitive(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsPrimitive")

public actual fun v8DataIsPrivate(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsPrivate")

public actual fun v8DataIsString(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsString")

public actual fun v8DataIsSymbol(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsSymbol")

public actual fun v8DataIsValue(thisRef: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8DataIsValue")

public actual fun v8ValueSameValue(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8ValueSameValue")

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8DataV8ValueStrictEquals")
