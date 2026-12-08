@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.fixedarray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object FixedArrayJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8FixedArrayV8FixedArrayLength(thisRef: Long): Int

    @JvmStatic
    external fun v8FixedArrayV8FixedArrayGet(thisRef: Long, index: Int): Long
}

public actual fun v8FixedArrayLength(thisRef: ConstPtr): Int =
    FixedArrayJniBridge.v8FixedArrayV8FixedArrayLength(thisRef.rawAddress)

public actual fun v8FixedArrayGet(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(FixedArrayJniBridge.v8FixedArrayV8FixedArrayGet(thisRef.rawAddress, index))
