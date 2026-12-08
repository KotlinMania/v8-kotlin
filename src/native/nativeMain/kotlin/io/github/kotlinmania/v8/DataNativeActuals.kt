@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.cinterop.v8DataV8DataEq
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsBigInt
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsBoolean
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsContext
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsFixedArray
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsFunctionTemplate
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsModule
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsModuleRequest
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsName
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsNumber
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsObjectTemplate
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsPrimitive
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsPrivate
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsString
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsSymbol
import io.github.kotlinmania.v8.cinterop.v8DataV8DataIsValue
import io.github.kotlinmania.v8.cinterop.v8DataV8ValueSameValue
import io.github.kotlinmania.v8.cinterop.v8DataV8ValueStrictEquals
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun v8DataEq(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    v8DataV8DataEq(thisRef.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsBigInt(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsBigInt(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsBoolean(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsBoolean(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsContext(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsContext(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsFixedArray(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsFixedArray(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsFunctionTemplate(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsFunctionTemplate(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsModule(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsModule(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsModuleRequest(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsModuleRequest(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsName(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsName(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsNumber(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsObjectTemplate(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsObjectTemplate(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsPrimitive(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsPrimitive(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsPrivate(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsPrivate(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsString(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsString(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsSymbol(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsSymbol(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8DataIsValue(thisRef: ConstPtr): kotlin.Boolean =
    v8DataV8DataIsValue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueSameValue(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    v8DataV8ValueSameValue(thisRef.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    v8DataV8ValueStrictEquals(thisRef.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())
