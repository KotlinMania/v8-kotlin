@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.typedarray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.support.SizeT

private object TypedArrayJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8TypedArrayV8TypedArrayLength(thisRef: Long): Long
}

public actual fun v8TypedArrayLength(thisRef: ConstPtr): SizeT =
    TypedArrayJniBridge.v8TypedArrayV8TypedArrayLength(thisRef.rawAddress).toULong()
