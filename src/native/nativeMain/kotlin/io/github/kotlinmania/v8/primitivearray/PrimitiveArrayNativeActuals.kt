@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.primitivearray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.primitivearray.cinterop.v8PrimitiveArrayV8PrimitiveArrayGet
import io.github.kotlinmania.v8.primitivearray.cinterop.v8PrimitiveArrayV8PrimitiveArrayLength
import io.github.kotlinmania.v8.primitivearray.cinterop.v8PrimitiveArrayV8PrimitiveArrayNew
import io.github.kotlinmania.v8.primitivearray.cinterop.v8PrimitiveArrayV8PrimitiveArraySet
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8PrimitiveArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    ConstPtr(v8PrimitiveArrayV8PrimitiveArrayNew(isolate.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8PrimitiveArrayLength(thisRef: ConstPtr): Int =
    v8PrimitiveArrayV8PrimitiveArrayLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PrimitiveArraySet(thisRef: ConstPtr, isolate: MutPtr, index: Int, item: ConstPtr) {
    v8PrimitiveArrayV8PrimitiveArraySet(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), index, item.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PrimitiveArrayGet(thisRef: ConstPtr, isolate: MutPtr, index: Int): ConstPtr =
    ConstPtr(v8PrimitiveArrayV8PrimitiveArrayGet(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)
