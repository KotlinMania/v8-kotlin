@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8PrimitivesV8BooleanNew
import io.github.kotlinmania.v8.cinterop.v8PrimitivesV8Null
import io.github.kotlinmania.v8.cinterop.v8PrimitivesV8Undefined
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8Null(isolate: MutPtr): ConstPtr =
    ConstPtr(v8PrimitivesV8Null(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    ConstPtr(v8PrimitivesV8Undefined(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8BooleanNew(isolate: MutPtr, value: Boolean): ConstPtr =
    ConstPtr(v8PrimitivesV8BooleanNew(isolate.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)
