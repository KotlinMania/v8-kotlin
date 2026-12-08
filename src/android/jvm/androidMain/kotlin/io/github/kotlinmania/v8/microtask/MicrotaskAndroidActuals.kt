@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.microtask

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.isolate.MicrotasksPolicy

private object MicrotaskJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueDestruct(queue: Long)

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueuePerformCheckpoint(isolate: Long, queue: Long)

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(queue: Long): Boolean

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(queue: Long): Int

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(isolate: Long, queue: Long, microtask: Long)
}

public actual fun v8MicrotaskQueueNew(isolate: MutPtr, policy: MicrotasksPolicy): MutPtr =
    MutPtr(0L)

public actual fun v8MicrotaskQueueDestruct(queue: MutPtr) {
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueDestruct(queue.rawAddress)
}

public actual fun v8MicrotaskQueuePerformCheckpoint(isolate: MutPtr, queue: ConstPtr) {
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueuePerformCheckpoint(isolate.rawAddress, queue.rawAddress)
}

public actual fun v8MicrotaskQueueIsRunningMicrotasks(queue: ConstPtr): Boolean =
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(queue.rawAddress)

public actual fun v8MicrotaskQueueGetMicrotasksScopeDepth(queue: ConstPtr): Int =
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(queue.rawAddress)

public actual fun v8MicrotaskQueueEnqueueMicrotask(isolate: MutPtr, queue: ConstPtr, microtask: ConstPtr) {
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(isolate.rawAddress, queue.rawAddress, microtask.rawAddress)
}
