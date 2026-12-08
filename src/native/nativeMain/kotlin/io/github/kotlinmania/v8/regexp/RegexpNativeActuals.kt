@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.regexp

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.regexp.cinterop.v8RegexpV8RegExpExec
import io.github.kotlinmania.v8.regexp.cinterop.v8RegexpV8RegExpGetSource
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8RegExpNew(context: ConstPtr, pattern: ConstPtr, flags: RegExpCreationFlags): ConstPtr =
    ConstPtr(0L)

public actual fun v8RegExpExec(thisRef: ConstPtr, context: ConstPtr, subject: ConstPtr): ConstPtr =
    ConstPtr(v8RegexpV8RegExpExec(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), subject.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8RegExpGetSource(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8RegexpV8RegExpGetSource(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
