@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.promise

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.support.MaybeBool

private object PromiseJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8PromiseV8PromiseResolverNew(context: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseResolverGetPromise(thisRef: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseHasHandler(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PromiseV8PromiseMarkAsHandled(thisRef: Long)

    @JvmStatic
    external fun v8PromiseV8PromiseResult(thisRef: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseCatch(thisRef: Long, context: Long, handler: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseThen(thisRef: Long, context: Long, handler: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseThen2(thisRef: Long, context: Long, onFulfilled: Long, onRejected: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseRejectMessageGetPromise(thisRef: Long): Long

    @JvmStatic
    external fun v8PromiseV8PromiseRejectMessageGetValue(thisRef: Long): Long
}

public actual fun v8PromiseResolverNew(context: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseResolverNew(context.rawAddress))

public actual fun v8PromiseResolverGetPromise(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseResolverGetPromise(thisRef.rawAddress))

public actual fun v8PromiseResolverResolve(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8PromiseResolverReject(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8PromiseState(thisRef: ConstPtr): PromiseState =
    null as PromiseState

public actual fun v8PromiseHasHandler(thisRef: ConstPtr): Boolean =
    PromiseJniBridge.v8PromiseV8PromiseHasHandler(thisRef.rawAddress)

public actual fun v8PromiseMarkAsHandled(thisRef: ConstPtr) {
    PromiseJniBridge.v8PromiseV8PromiseMarkAsHandled(thisRef.rawAddress)
}

public actual fun v8PromiseResult(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseResult(thisRef.rawAddress))

public actual fun v8PromiseCatch(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseCatch(thisRef.rawAddress, context.rawAddress, handler.rawAddress))

public actual fun v8PromiseThen(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseThen(thisRef.rawAddress, context.rawAddress, handler.rawAddress))

public actual fun v8PromiseThen2(thisRef: ConstPtr, context: ConstPtr, onFulfilled: ConstPtr, onRejected: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseThen2(thisRef.rawAddress, context.rawAddress, onFulfilled.rawAddress, onRejected.rawAddress))

public actual fun v8PromiseRejectMessageGetPromise(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseRejectMessageGetPromise(thisRef.rawAddress))

public actual fun v8PromiseRejectMessageGetValue(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PromiseJniBridge.v8PromiseV8PromiseRejectMessageGetValue(thisRef.rawAddress))

public actual fun v8PromiseRejectMessageGetEvent(thisRef: ConstPtr): PromiseRejectEvent =
    null as PromiseRejectEvent
