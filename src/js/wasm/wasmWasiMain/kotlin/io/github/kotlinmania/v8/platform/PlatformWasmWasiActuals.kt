@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.platform

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.UniquePtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformNewDefaultPlatform")

public actual fun v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformNewUnprotectedDefaultPlatform")

public actual fun v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformNewSingleThreadedDefaultPlatform")

public actual fun v8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformNewCustomPlatform")

public actual fun v8PlatformDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformDelete")
}

public actual fun v8PlatformPumpMessageLoop(platform: MutPtr, isolate: MutPtr, waitForWork: Boolean): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformPumpMessageLoop")

public actual fun v8PlatformRunIdleTasks(platform: MutPtr, isolate: MutPtr, idleTimeInSeconds: Double) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformRunIdleTasks")
}

public actual fun v8PlatformNotifyIsolateShutdown(platform: MutPtr, isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformV8PlatformNotifyIsolateShutdown")
}

public actual fun stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformStdSharedPtrV8PlatformConvertStdUniquePtr")

public actual fun stdSharedPtrV8PlatformGet(ptr: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformStdSharedPtrV8PlatformGet")

public actual fun stdSharedPtrV8PlatformCopy(ptr: ConstPtr): SharedPtrBase<Platform> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformStdSharedPtrV8PlatformCopy")

public actual fun stdSharedPtrV8PlatformReset(ptr: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformStdSharedPtrV8PlatformReset")
}

public actual fun stdSharedPtrV8PlatformUseCount(ptr: ConstPtr): Long =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8PlatformStdSharedPtrV8PlatformUseCount")
