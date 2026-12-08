@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.priv

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object PrivPrivateJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8PrivPrivateV8PrivateNew(isolate: Long, name: Long): Long

    @JvmStatic
    external fun v8PrivPrivateV8PrivateForApi(isolate: Long, name: Long): Long

    @JvmStatic
    external fun v8PrivPrivateV8PrivateName(thisRef: Long): Long
}

public actual fun v8PrivateNew(isolate: MutPtr, name: ConstPtr): ConstPtr =
    ConstPtr(PrivPrivateJniBridge.v8PrivPrivateV8PrivateNew(isolate.rawAddress, name.rawAddress))

public actual fun v8PrivateForApi(isolate: MutPtr, name: ConstPtr): ConstPtr =
    ConstPtr(PrivPrivateJniBridge.v8PrivPrivateV8PrivateForApi(isolate.rawAddress, name.rawAddress))

public actual fun v8PrivateName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PrivPrivateJniBridge.v8PrivPrivateV8PrivateName(thisRef.rawAddress))
