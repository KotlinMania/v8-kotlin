@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.fixedarray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.fixedarray.cinterop.v8FixedArrayV8FixedArrayGet
import io.github.kotlinmania.v8.fixedarray.cinterop.v8FixedArrayV8FixedArrayLength
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8FixedArrayLength(thisRef: ConstPtr): Int =
    v8FixedArrayV8FixedArrayLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8FixedArrayGet(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(v8FixedArrayV8FixedArrayGet(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)
