@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.bigint

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntInt64Value
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntNew
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntNewFromUnsigned
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntNewFromWords
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntToWordsArray
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntUint64Value
import io.github.kotlinmania.v8.bigint.cinterop.v8BigintV8BigIntWordCount
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8BigIntNew(isolate: MutPtr, value: Long): ConstPtr =
    ConstPtr(v8BigintV8BigIntNew(isolate.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)

public actual fun v8BigIntNewFromUnsigned(isolate: MutPtr, value: ULong): ConstPtr =
    ConstPtr(v8BigintV8BigIntNewFromUnsigned(isolate.rawAddress.toCPointer<ByteVar>(), value)?.toLong() ?: 0L)

public actual fun v8BigIntNewFromWords(context: ConstPtr, signBit: Int, wordCount: Int, words: ConstPtr): ConstPtr =
    ConstPtr(v8BigintV8BigIntNewFromWords(context.rawAddress.toCPointer<ByteVar>(), signBit, wordCount, words.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8BigIntUint64Value(thisRef: ConstPtr, lossless: MutPtr): ULong =
    v8BigintV8BigIntUint64Value(thisRef.rawAddress.toCPointer<ByteVar>(), lossless.rawAddress.toCPointer<ByteVar>())

public actual fun v8BigIntInt64Value(thisRef: ConstPtr, lossless: MutPtr): Long =
    v8BigintV8BigIntInt64Value(thisRef.rawAddress.toCPointer<ByteVar>(), lossless.rawAddress.toCPointer<ByteVar>())

public actual fun v8BigIntWordCount(thisRef: ConstPtr): Int =
    v8BigintV8BigIntWordCount(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8BigIntToWordsArray(thisRef: ConstPtr, signBit: MutPtr, wordCount: MutPtr, words: MutPtr) {
    v8BigintV8BigIntToWordsArray(thisRef.rawAddress.toCPointer<ByteVar>(), signBit.rawAddress.toCPointer<ByteVar>(), wordCount.rawAddress.toCPointer<ByteVar>(), words.rawAddress.toCPointer<ByteVar>())
}
