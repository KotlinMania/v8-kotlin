@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.name

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object NameJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8NameV8NameGetIdentityHash(thisRef: Long): Int
}

public actual fun v8NameGetIdentityHash(thisRef: ConstPtr): Int =
    NameJniBridge.v8NameV8NameGetIdentityHash(thisRef.rawAddress)
