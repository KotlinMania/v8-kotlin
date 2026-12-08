@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.icu

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object IcuJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8IcuIcuGetDefaultLocale(output: Long, outputLen: Long): Long

    @JvmStatic
    external fun v8IcuIcuSetDefaultLocale(locale: Long)

    @JvmStatic
    external fun v8IcuUdataSetCommonData77(thisRef: Long, errorCode: Long)
}

public actual fun icuGetDefaultLocale(output: MutPtr, outputLen: ULong): ULong =
    IcuJniBridge.v8IcuIcuGetDefaultLocale(output.rawAddress, outputLen.toLong()).toULong()

public actual fun icuSetDefaultLocale(locale: ConstPtr) {
    IcuJniBridge.v8IcuIcuSetDefaultLocale(locale.rawAddress)
}

public actual fun udataSetCommonData77(thisRef: ConstPtr, errorCode: MutPtr) {
    IcuJniBridge.v8IcuUdataSetCommonData77(thisRef.rawAddress, errorCode.rawAddress)
}
