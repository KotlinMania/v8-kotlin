@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.icu

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.icu.cinterop.v8IcuIcuGetDefaultLocale
import io.github.kotlinmania.v8.icu.cinterop.v8IcuIcuSetDefaultLocale
import io.github.kotlinmania.v8.icu.cinterop.v8IcuUdataSetCommonData77
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun icuGetDefaultLocale(output: MutPtr, outputLen: ULong): ULong =
    v8IcuIcuGetDefaultLocale(output.rawAddress.toCPointer<ByteVar>(), outputLen)

public actual fun icuSetDefaultLocale(locale: ConstPtr) {
    v8IcuIcuSetDefaultLocale(locale.rawAddress.toCPointer<ByteVar>())
}

public actual fun udataSetCommonData77(thisRef: ConstPtr, errorCode: MutPtr) {
    v8IcuUdataSetCommonData77(thisRef.rawAddress.toCPointer<ByteVar>(), errorCode.rawAddress.toCPointer<ByteVar>())
}
