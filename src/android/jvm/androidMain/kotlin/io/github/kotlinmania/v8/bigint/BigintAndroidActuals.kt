@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.bigint

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object BigintJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8BigintV8BigIntNew(isolate: Long, value: Long): Long

    @JvmStatic
    external fun v8BigintV8BigIntNewFromUnsigned(isolate: Long, value: Long): Long

    @JvmStatic
    external fun v8BigintV8BigIntNewFromWords(context: Long, signBit: Int, wordCount: Int, words: Long): Long

    @JvmStatic
    external fun v8BigintV8BigIntUint64Value(thisRef: Long, lossless: Long): Long

    @JvmStatic
    external fun v8BigintV8BigIntInt64Value(thisRef: Long, lossless: Long): Long

    @JvmStatic
    external fun v8BigintV8BigIntWordCount(thisRef: Long): Int

    @JvmStatic
    external fun v8BigintV8BigIntToWordsArray(thisRef: Long, signBit: Long, wordCount: Long, words: Long)
}

public actual fun v8BigIntNew(isolate: MutPtr, value: Long): ConstPtr =
    ConstPtr(BigintJniBridge.v8BigintV8BigIntNew(isolate.rawAddress, value))

public actual fun v8BigIntNewFromUnsigned(isolate: MutPtr, value: ULong): ConstPtr =
    ConstPtr(BigintJniBridge.v8BigintV8BigIntNewFromUnsigned(isolate.rawAddress, value.toLong()))

public actual fun v8BigIntNewFromWords(context: ConstPtr, signBit: Int, wordCount: Int, words: ConstPtr): ConstPtr =
    ConstPtr(BigintJniBridge.v8BigintV8BigIntNewFromWords(context.rawAddress, signBit, wordCount, words.rawAddress))

public actual fun v8BigIntUint64Value(thisRef: ConstPtr, lossless: MutPtr): ULong =
    BigintJniBridge.v8BigintV8BigIntUint64Value(thisRef.rawAddress, lossless.rawAddress).toULong()

public actual fun v8BigIntInt64Value(thisRef: ConstPtr, lossless: MutPtr): Long =
    BigintJniBridge.v8BigintV8BigIntInt64Value(thisRef.rawAddress, lossless.rawAddress)

public actual fun v8BigIntWordCount(thisRef: ConstPtr): Int =
    BigintJniBridge.v8BigintV8BigIntWordCount(thisRef.rawAddress)

public actual fun v8BigIntToWordsArray(thisRef: ConstPtr, signBit: MutPtr, wordCount: MutPtr, words: MutPtr) {
    BigintJniBridge.v8BigintV8BigIntToWordsArray(thisRef.rawAddress, signBit.rawAddress, wordCount.rawAddress, words.rawAddress)
}
