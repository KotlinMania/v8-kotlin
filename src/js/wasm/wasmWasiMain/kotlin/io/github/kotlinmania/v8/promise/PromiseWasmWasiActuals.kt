@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.promise

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.support.MaybeBool

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8PromiseResolverNew(context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseResolverNew")

public actual fun v8PromiseResolverGetPromise(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseResolverGetPromise")

public actual fun v8PromiseResolverResolve(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseResolverResolve")

public actual fun v8PromiseResolverReject(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseResolverReject")

public actual fun v8PromiseState(thisRef: ConstPtr): PromiseState =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseState")

public actual fun v8PromiseHasHandler(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseHasHandler")

public actual fun v8PromiseMarkAsHandled(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseMarkAsHandled")
}

public actual fun v8PromiseResult(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseResult")

public actual fun v8PromiseCatch(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseCatch")

public actual fun v8PromiseThen(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseThen")

public actual fun v8PromiseThen2(thisRef: ConstPtr, context: ConstPtr, onFulfilled: ConstPtr, onRejected: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseThen2")

public actual fun v8PromiseRejectMessageGetPromise(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseRejectMessageGetPromise")

public actual fun v8PromiseRejectMessageGetValue(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseRejectMessageGetValue")

public actual fun v8PromiseRejectMessageGetEvent(thisRef: ConstPtr): PromiseRejectEvent =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PromiseV8PromiseRejectMessageGetEvent")
