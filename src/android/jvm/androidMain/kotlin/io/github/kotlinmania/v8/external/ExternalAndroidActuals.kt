@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.external

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object ExternalJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ExternalV8ExternalNew(isolate: Long, value: Long): Long

    @JvmStatic
    external fun v8ExternalV8ExternalValue(thisRef: Long): Long
}

public actual fun v8ExternalNew(isolate: MutPtr, value: MutPtr): ConstPtr =
    ConstPtr(ExternalJniBridge.v8ExternalV8ExternalNew(isolate.rawAddress, value.rawAddress))

public actual fun v8ExternalValue(thisRef: ConstPtr): MutPtr =
    MutPtr(ExternalJniBridge.v8ExternalV8ExternalValue(thisRef.rawAddress))
