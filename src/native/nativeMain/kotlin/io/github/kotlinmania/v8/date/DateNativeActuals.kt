@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.date

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.date.cinterop.v8DateV8DateNew
import io.github.kotlinmania.v8.date.cinterop.v8DateV8DateValueOf
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8DateNew(context: ConstPtr, value: Double): ConstPtr =
    ConstPtr(v8DateV8DateNew(context.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)

public actual fun v8DateValueOf(thisRef: ConstPtr): Double =
    v8DateV8DateValueOf(thisRef.rawAddress.toCPointer<ByteVar>())
