@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.typedarray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.support.SizeT
import io.github.kotlinmania.v8.typedarray.cinterop.v8TypedArrayV8TypedArrayLength
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun v8TypedArrayLength(thisRef: ConstPtr): SizeT =
    v8TypedArrayV8TypedArrayLength(thisRef.rawAddress.toCPointer<ByteVar>())
