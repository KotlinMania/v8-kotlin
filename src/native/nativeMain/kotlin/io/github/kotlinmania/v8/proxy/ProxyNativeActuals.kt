@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.proxy

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.proxy.cinterop.v8ProxyV8ProxyGetHandler
import io.github.kotlinmania.v8.proxy.cinterop.v8ProxyV8ProxyGetTarget
import io.github.kotlinmania.v8.proxy.cinterop.v8ProxyV8ProxyIsRevoked
import io.github.kotlinmania.v8.proxy.cinterop.v8ProxyV8ProxyNew
import io.github.kotlinmania.v8.proxy.cinterop.v8ProxyV8ProxyRevoke
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ProxyNew(context: ConstPtr, target: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(v8ProxyV8ProxyNew(context.rawAddress.toCPointer<ByteVar>(), target.rawAddress.toCPointer<ByteVar>(), handler.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ProxyGetHandler(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ProxyV8ProxyGetHandler(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ProxyGetTarget(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ProxyV8ProxyGetTarget(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ProxyIsRevoked(thisRef: ConstPtr): Boolean =
    v8ProxyV8ProxyIsRevoked(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ProxyRevoke(thisRef: ConstPtr) {
    v8ProxyV8ProxyRevoke(thisRef.rawAddress.toCPointer<ByteVar>())
}
