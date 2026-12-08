@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.primitivearray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object PrimitiveArrayJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArrayNew(isolate: Long, length: Int): Long

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArrayLength(thisRef: Long): Int

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArraySet(thisRef: Long, isolate: Long, index: Int, item: Long)

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArrayGet(thisRef: Long, isolate: Long, index: Int): Long
}

public actual fun v8PrimitiveArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    ConstPtr(PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArrayNew(isolate.rawAddress, length))

public actual fun v8PrimitiveArrayLength(thisRef: ConstPtr): Int =
    PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArrayLength(thisRef.rawAddress)

public actual fun v8PrimitiveArraySet(thisRef: ConstPtr, isolate: MutPtr, index: Int, item: ConstPtr) {
    PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArraySet(thisRef.rawAddress, isolate.rawAddress, index, item.rawAddress)
}

public actual fun v8PrimitiveArrayGet(thisRef: ConstPtr, isolate: MutPtr, index: Int): ConstPtr =
    ConstPtr(PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArrayGet(thisRef.rawAddress, isolate.rawAddress, index))
