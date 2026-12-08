@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.date

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object DateJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8DateV8DateNew(context: Long, value: Double): Long

    @JvmStatic
    external fun v8DateV8DateValueOf(thisRef: Long): Double
}

public actual fun v8DateNew(context: ConstPtr, value: Double): ConstPtr =
    ConstPtr(DateJniBridge.v8DateV8DateNew(context.rawAddress, value))

public actual fun v8DateValueOf(thisRef: ConstPtr): Double =
    DateJniBridge.v8DateV8DateValueOf(thisRef.rawAddress)
