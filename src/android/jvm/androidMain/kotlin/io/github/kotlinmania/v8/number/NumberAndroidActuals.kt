@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.number

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object NumberJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8NumberV8NumberNew(isolate: Long, value: Double): Long

    @JvmStatic
    external fun v8NumberV8NumberValue(thisRef: Long): Double

    @JvmStatic
    external fun v8NumberV8IntegerNew(isolate: Long, value: Int): Long

    @JvmStatic
    external fun v8NumberV8IntegerNewFromUnsigned(isolate: Long, value: Int): Long

    @JvmStatic
    external fun v8NumberV8IntegerValue(thisRef: Long): Long

    @JvmStatic
    external fun v8NumberV8Uint32Value(thisRef: Long): Int

    @JvmStatic
    external fun v8NumberV8Int32Value(thisRef: Long): Int
}

public actual fun v8NumberNew(isolate: MutPtr, value: Double): ConstPtr =
    ConstPtr(NumberJniBridge.v8NumberV8NumberNew(isolate.rawAddress, value))

public actual fun v8NumberValue(thisRef: ConstPtr): Double =
    NumberJniBridge.v8NumberV8NumberValue(thisRef.rawAddress)

public actual fun v8IntegerNew(isolate: MutPtr, value: Int): ConstPtr =
    ConstPtr(NumberJniBridge.v8NumberV8IntegerNew(isolate.rawAddress, value))

public actual fun v8IntegerNewFromUnsigned(isolate: MutPtr, value: UInt): ConstPtr =
    ConstPtr(NumberJniBridge.v8NumberV8IntegerNewFromUnsigned(isolate.rawAddress, value.toInt()))

public actual fun v8IntegerValue(thisRef: ConstPtr): Long =
    NumberJniBridge.v8NumberV8IntegerValue(thisRef.rawAddress)

public actual fun v8Uint32Value(thisRef: ConstPtr): UInt =
    NumberJniBridge.v8NumberV8Uint32Value(thisRef.rawAddress).toUInt()

public actual fun v8Int32Value(thisRef: ConstPtr): Int =
    NumberJniBridge.v8NumberV8Int32Value(thisRef.rawAddress)
