@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.promise

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseCatch
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseHasHandler
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseMarkAsHandled
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseRejectMessageGetPromise
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseRejectMessageGetValue
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseResolverGetPromise
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseResolverNew
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseResult
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseThen
import io.github.kotlinmania.v8.promise.cinterop.v8PromiseV8PromiseThen2
import io.github.kotlinmania.v8.support.MaybeBool
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8PromiseResolverNew(context: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseResolverNew(context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseResolverGetPromise(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseResolverGetPromise(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseResolverResolve(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8PromiseResolverReject(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8PromiseState(thisRef: ConstPtr): PromiseState =
    null as PromiseState

public actual fun v8PromiseHasHandler(thisRef: ConstPtr): Boolean =
    v8PromiseV8PromiseHasHandler(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PromiseMarkAsHandled(thisRef: ConstPtr) {
    v8PromiseV8PromiseMarkAsHandled(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PromiseResult(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseResult(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseCatch(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseCatch(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), handler.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseThen(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseThen(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), handler.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseThen2(thisRef: ConstPtr, context: ConstPtr, onFulfilled: ConstPtr, onRejected: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseThen2(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), onFulfilled.rawAddress.toCPointer<ByteVar>(), onRejected.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseRejectMessageGetPromise(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseRejectMessageGetPromise(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseRejectMessageGetValue(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PromiseV8PromiseRejectMessageGetValue(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PromiseRejectMessageGetEvent(thisRef: ConstPtr): PromiseRejectEvent =
    null as PromiseRejectEvent
