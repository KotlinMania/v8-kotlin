@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.json

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.json.cinterop.v8JsonV8JsonParse
import io.github.kotlinmania.v8.json.cinterop.v8JsonV8JsonStringify
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8JsonParse(context: ConstPtr, jsonString: ConstPtr): ConstPtr =
    ConstPtr(v8JsonV8JsonParse(context.rawAddress.toCPointer<ByteVar>(), jsonString.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8JsonStringify(context: ConstPtr, jsonObject: ConstPtr): ConstPtr =
    ConstPtr(v8JsonV8JsonStringify(context.rawAddress.toCPointer<ByteVar>(), jsonObject.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
