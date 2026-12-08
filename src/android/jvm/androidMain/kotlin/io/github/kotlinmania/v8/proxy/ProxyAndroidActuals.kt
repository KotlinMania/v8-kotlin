@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.proxy

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object ProxyJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ProxyV8ProxyNew(context: Long, target: Long, handler: Long): Long

    @JvmStatic
    external fun v8ProxyV8ProxyGetHandler(thisRef: Long): Long

    @JvmStatic
    external fun v8ProxyV8ProxyGetTarget(thisRef: Long): Long

    @JvmStatic
    external fun v8ProxyV8ProxyIsRevoked(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ProxyV8ProxyRevoke(thisRef: Long)
}

public actual fun v8ProxyNew(context: ConstPtr, target: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(ProxyJniBridge.v8ProxyV8ProxyNew(context.rawAddress, target.rawAddress, handler.rawAddress))

public actual fun v8ProxyGetHandler(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ProxyJniBridge.v8ProxyV8ProxyGetHandler(thisRef.rawAddress))

public actual fun v8ProxyGetTarget(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ProxyJniBridge.v8ProxyV8ProxyGetTarget(thisRef.rawAddress))

public actual fun v8ProxyIsRevoked(thisRef: ConstPtr): Boolean =
    ProxyJniBridge.v8ProxyV8ProxyIsRevoked(thisRef.rawAddress)

public actual fun v8ProxyRevoke(thisRef: ConstPtr) {
    ProxyJniBridge.v8ProxyV8ProxyRevoke(thisRef.rawAddress)
}
