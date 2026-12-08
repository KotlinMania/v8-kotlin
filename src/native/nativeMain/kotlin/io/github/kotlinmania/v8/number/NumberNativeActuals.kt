@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.number

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8Int32Value
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8IntegerNew
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8IntegerNewFromUnsigned
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8IntegerValue
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8NumberNew
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8NumberValue
import io.github.kotlinmania.v8.number.cinterop.v8NumberV8Uint32Value
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8NumberNew(isolate: MutPtr, value: Double): ConstPtr =
    ConstPtr(v8NumberV8NumberNew(isolate.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)

public actual fun v8NumberValue(thisRef: ConstPtr): Double =
    v8NumberV8NumberValue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8IntegerNew(isolate: MutPtr, value: Int): ConstPtr =
    ConstPtr(v8NumberV8IntegerNew(isolate.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)

public actual fun v8IntegerNewFromUnsigned(isolate: MutPtr, value: UInt): ConstPtr =
    ConstPtr(v8NumberV8IntegerNewFromUnsigned(isolate.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)

public actual fun v8IntegerValue(thisRef: ConstPtr): Long =
    v8NumberV8IntegerValue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8Uint32Value(thisRef: ConstPtr): UInt =
    v8NumberV8Uint32Value(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8Int32Value(thisRef: ConstPtr): Int =
    v8NumberV8Int32Value(thisRef.rawAddress.toCPointer<ByteVar>())
