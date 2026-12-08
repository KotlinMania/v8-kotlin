@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.platform

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformStdSharedPtrV8PlatformGet
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformStdSharedPtrV8PlatformReset
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformStdSharedPtrV8PlatformUseCount
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformDelete
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformNewCustomPlatform
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformNewDefaultPlatform
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformNewSingleThreadedDefaultPlatform
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformNewUnprotectedDefaultPlatform
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformNotifyIsolateShutdown
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformPumpMessageLoop
import io.github.kotlinmania.v8.platform.cinterop.v8PlatformV8PlatformRunIdleTasks
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.UniquePtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    MutPtr(v8PlatformV8PlatformNewDefaultPlatform(threadPoolSize, idleTaskSupport)?.toLong() ?: 0L)

public actual fun v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    MutPtr(v8PlatformV8PlatformNewUnprotectedDefaultPlatform(threadPoolSize, idleTaskSupport)?.toLong() ?: 0L)

public actual fun v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): MutPtr =
    MutPtr(v8PlatformV8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport)?.toLong() ?: 0L)

public actual fun v8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: MutPtr): MutPtr =
    MutPtr(v8PlatformV8PlatformNewCustomPlatform(threadPoolSize, idleTaskSupport, unprotected, context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PlatformDelete(thisRef: MutPtr) {
    v8PlatformV8PlatformDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PlatformPumpMessageLoop(platform: MutPtr, isolate: MutPtr, waitForWork: Boolean): Boolean =
    v8PlatformV8PlatformPumpMessageLoop(platform.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), waitForWork)

public actual fun v8PlatformRunIdleTasks(platform: MutPtr, isolate: MutPtr, idleTimeInSeconds: Double) {
    v8PlatformV8PlatformRunIdleTasks(platform.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), idleTimeInSeconds)
}

public actual fun v8PlatformNotifyIsolateShutdown(platform: MutPtr, isolate: MutPtr) {
    v8PlatformV8PlatformNotifyIsolateShutdown(platform.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform> =
    null as SharedPtrBase<Platform>

public actual fun stdSharedPtrV8PlatformGet(ptr: ConstPtr): MutPtr =
    MutPtr(v8PlatformStdSharedPtrV8PlatformGet(ptr.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun stdSharedPtrV8PlatformCopy(ptr: ConstPtr): SharedPtrBase<Platform> =
    null as SharedPtrBase<Platform>

public actual fun stdSharedPtrV8PlatformReset(ptr: MutPtr) {
    v8PlatformStdSharedPtrV8PlatformReset(ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun stdSharedPtrV8PlatformUseCount(ptr: ConstPtr): Long =
    v8PlatformStdSharedPtrV8PlatformUseCount(ptr.rawAddress.toCPointer<ByteVar>())
