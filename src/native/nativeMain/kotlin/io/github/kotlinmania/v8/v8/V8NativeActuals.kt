@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8Dispose
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8DisposePlatform
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8GetVersion
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8Initialize
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8InitializePlatform
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8SetFatalErrorHandler
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8SetFlagsFromCommandLine
import io.github.kotlinmania.v8.v8.cinterop.v8V8V8SetFlagsFromString
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8V8SetFlagsFromCommandLine(argc: MutPtr, argv: MutPtr, usage: ConstPtr) {
    v8V8V8SetFlagsFromCommandLine(argc.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), usage.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8V8SetFlagsFromString(flags: ConstPtr, length: ULong) {
    v8V8V8SetFlagsFromString(flags.rawAddress.toCPointer<ByteVar>(), length)
}

public actual fun v8V8SetEntropySource(callback: EntropySource) {
}

public actual fun v8V8GetVersion(): ConstPtr =
    ConstPtr(v8V8V8GetVersion()?.toLong() ?: 0L)

public actual fun v8V8InitializePlatform(platform: MutPtr) {
    v8V8V8InitializePlatform(platform.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8V8Initialize() {
    v8V8V8Initialize()
}

public actual fun v8V8Dispose(): Boolean =
    v8V8V8Dispose()

public actual fun v8V8DisposePlatform() {
    v8V8V8DisposePlatform()
}

public actual fun v8V8SetFatalErrorHandler(that: V8FatalErrorCallback) {
    v8V8V8SetFatalErrorHandler(0L.toCPointer<ByteVar>())
}
