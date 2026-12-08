@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.regexp

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object RegexpJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8RegexpV8RegExpExec(thisRef: Long, context: Long, subject: Long): Long

    @JvmStatic
    external fun v8RegexpV8RegExpGetSource(thisRef: Long): Long
}

public actual fun v8RegExpNew(context: ConstPtr, pattern: ConstPtr, flags: RegExpCreationFlags): ConstPtr =
    ConstPtr(0L)

public actual fun v8RegExpExec(thisRef: ConstPtr, context: ConstPtr, subject: ConstPtr): ConstPtr =
    ConstPtr(RegexpJniBridge.v8RegexpV8RegExpExec(thisRef.rawAddress, context.rawAddress, subject.rawAddress))

public actual fun v8RegExpGetSource(thisRef: ConstPtr): ConstPtr =
    ConstPtr(RegexpJniBridge.v8RegexpV8RegExpGetSource(thisRef.rawAddress))
