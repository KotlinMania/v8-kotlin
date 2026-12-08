@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.json

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object JsonJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8JsonV8JsonParse(context: Long, jsonString: Long): Long

    @JvmStatic
    external fun v8JsonV8JsonStringify(context: Long, jsonObject: Long): Long
}

public actual fun v8JsonParse(context: ConstPtr, jsonString: ConstPtr): ConstPtr =
    ConstPtr(JsonJniBridge.v8JsonV8JsonParse(context.rawAddress, jsonString.rawAddress))

public actual fun v8JsonStringify(context: ConstPtr, jsonObject: ConstPtr): ConstPtr =
    ConstPtr(JsonJniBridge.v8JsonV8JsonStringify(context.rawAddress, jsonObject.rawAddress))
