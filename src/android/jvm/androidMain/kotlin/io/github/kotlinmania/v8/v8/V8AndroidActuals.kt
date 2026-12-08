@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.v8.GlobalState.*

private object V8JniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8V8V8SetFlagsFromCommandLine(argc: Long, argv: Long, usage: Long)

    @JvmStatic
    external fun v8V8V8SetFlagsFromString(flags: Long, length: Long)

    @JvmStatic
    external fun v8V8V8GetVersion(): Long

    @JvmStatic
    external fun v8V8V8InitializePlatform(platform: Long)

    @JvmStatic
    external fun v8V8V8Initialize()

    @JvmStatic
    external fun v8V8V8Dispose(): Boolean

    @JvmStatic
    external fun v8V8V8DisposePlatform()

    @JvmStatic
    external fun v8V8V8SetFatalErrorHandler(that: Long)
}

public actual fun v8V8SetFlagsFromCommandLine(argc: MutPtr, argv: MutPtr, usage: ConstPtr) {
    V8JniBridge.v8V8V8SetFlagsFromCommandLine(argc.rawAddress, argv.rawAddress, usage.rawAddress)
}

public actual fun v8V8SetFlagsFromString(flags: ConstPtr, length: ULong) {
    V8JniBridge.v8V8V8SetFlagsFromString(flags.rawAddress, length.toLong())
}

public actual fun v8V8SetEntropySource(callback: EntropySource) {
}

public actual fun v8V8GetVersion(): ConstPtr =
    ConstPtr(V8JniBridge.v8V8V8GetVersion())

public actual fun v8V8InitializePlatform(platform: MutPtr) {
    V8JniBridge.v8V8V8InitializePlatform(platform.rawAddress)
}

public actual fun v8V8Initialize() {
    V8JniBridge.v8V8V8Initialize()
}

public actual fun v8V8Dispose(): Boolean =
    V8JniBridge.v8V8V8Dispose()

public actual fun v8V8DisposePlatform() {
    V8JniBridge.v8V8V8DisposePlatform()
}

public actual fun v8V8SetFatalErrorHandler(that: V8FatalErrorCallback) {
    V8JniBridge.v8V8V8SetFatalErrorHandler(0L)
}
