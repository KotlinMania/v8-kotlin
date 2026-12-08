@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object PrimitivesJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8PrimitivesV8Null(isolate: Long): Long

    @JvmStatic
    external fun v8PrimitivesV8Undefined(isolate: Long): Long

    @JvmStatic
    external fun v8PrimitivesV8BooleanNew(isolate: Long, value: Boolean): Long
}

public actual fun v8Null(isolate: MutPtr): ConstPtr =
    ConstPtr(PrimitivesJniBridge.v8PrimitivesV8Null(isolate.rawAddress))

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    ConstPtr(PrimitivesJniBridge.v8PrimitivesV8Undefined(isolate.rawAddress))

public actual fun v8BooleanNew(isolate: MutPtr, value: Boolean): ConstPtr =
    ConstPtr(PrimitivesJniBridge.v8PrimitivesV8BooleanNew(isolate.rawAddress, value))
