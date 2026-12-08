@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCall
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoData
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoGet
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoGetIsolate
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoGetReturnValue
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoIsConstructCall
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoLength
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoNewTarget
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCallbackInfoThis
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionCreateCodeCache
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionGetName
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionGetScriptColumnNumber
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionGetScriptLineNumber
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionGetScriptOrigin
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionNew
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionNewInstance
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionScriptId
import io.github.kotlinmania.v8.cinterop.v8FunctionV8FunctionSetName
import io.github.kotlinmania.v8.cinterop.v8FunctionV8PropertyCallbackInfoData
import io.github.kotlinmania.v8.cinterop.v8FunctionV8PropertyCallbackInfoGetIsolate
import io.github.kotlinmania.v8.cinterop.v8FunctionV8PropertyCallbackInfoGetReturnValue
import io.github.kotlinmania.v8.cinterop.v8FunctionV8PropertyCallbackInfoHolder
import io.github.kotlinmania.v8.cinterop.v8FunctionV8PropertyCallbackInfoShouldThrowOnError
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueGet
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSet
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetBool
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetDouble
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetEmptyString
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetInt32
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetNull
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetUint32
import io.github.kotlinmania.v8.cinterop.v8FunctionV8ReturnValueValueSetUndefined
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8FunctionNew(context: ConstPtr, callback: FunctionCallback, dataOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType): ConstPtr =
    ConstPtr(v8FunctionV8FunctionNew(context.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), dataOrNull.rawAddress.toCPointer<ByteVar>(), length, constructorBehavior.toInt(), sideEffectType.toInt())?.toLong() ?: 0L)

public actual fun v8FunctionCall(thisRef: ConstPtr, context: ConstPtr, recv: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionCall(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), recv.rawAddress.toCPointer<ByteVar>(), argc, argv.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionNewInstance(thisRef: ConstPtr, context: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionNewInstance(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), argc, argv.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionGetName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionGetName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionSetName(thisRef: ConstPtr, name: ConstPtr) {
    v8FunctionV8FunctionSetName(thisRef.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8FunctionGetScriptColumnNumber(thisRef: ConstPtr): Int =
    v8FunctionV8FunctionGetScriptColumnNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8FunctionGetScriptLineNumber(thisRef: ConstPtr): Int =
    v8FunctionV8FunctionGetScriptLineNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8FunctionScriptId(thisRef: ConstPtr): Int =
    v8FunctionV8FunctionScriptId(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8FunctionGetScriptOrigin(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionGetScriptOrigin(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(v8FunctionV8FunctionCreateCodeCache(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(v8FunctionV8FunctionCallbackInfoGetIsolate(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionCallbackInfoData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionCallbackInfoThis(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionCallbackInfoThis(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionCallbackInfoNewTarget(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8FunctionCallbackInfoNewTarget(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionCallbackInfoIsConstructCall(thisRef: ConstPtr): Boolean =
    v8FunctionV8FunctionCallbackInfoIsConstructCall(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8FunctionCallbackInfoGet(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(v8FunctionV8FunctionCallbackInfoGet(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8FunctionCallbackInfoLength(thisRef: ConstPtr): Int =
    v8FunctionV8FunctionCallbackInfoLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8FunctionCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    v8FunctionV8FunctionCallbackInfoGetReturnValue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(v8FunctionV8PropertyCallbackInfoGetIsolate(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PropertyCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8PropertyCallbackInfoData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PropertyCallbackInfoHolder(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8PropertyCallbackInfoHolder(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PropertyCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    v8FunctionV8PropertyCallbackInfoGetReturnValue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyCallbackInfoShouldThrowOnError(thisRef: ConstPtr): Boolean =
    v8FunctionV8PropertyCallbackInfoShouldThrowOnError(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ReturnValueValueSet(thisRef: MutPtr, value: ConstPtr) {
    v8FunctionV8ReturnValueValueSet(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ReturnValueValueSetBool(thisRef: MutPtr, value: Boolean) {
    v8FunctionV8ReturnValueValueSetBool(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ReturnValueValueSetInt32(thisRef: MutPtr, value: Int) {
    v8FunctionV8ReturnValueValueSetInt32(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ReturnValueValueSetUint32(thisRef: MutPtr, value: UInt) {
    v8FunctionV8ReturnValueValueSetUint32(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ReturnValueValueSetDouble(thisRef: MutPtr, value: Double) {
    v8FunctionV8ReturnValueValueSetDouble(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ReturnValueValueSetNull(thisRef: MutPtr) {
    v8FunctionV8ReturnValueValueSetNull(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ReturnValueValueSetUndefined(thisRef: MutPtr) {
    v8FunctionV8ReturnValueValueSetUndefined(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ReturnValueValueSetEmptyString(thisRef: MutPtr) {
    v8FunctionV8ReturnValueValueSetEmptyString(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ReturnValueValueGet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8FunctionV8ReturnValueValueGet(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
