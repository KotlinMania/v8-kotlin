@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.microtask

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.isolate.MicrotasksPolicy
import io.github.kotlinmania.v8.microtask.cinterop.v8MicrotaskV8MicrotaskQueueDestruct
import io.github.kotlinmania.v8.microtask.cinterop.v8MicrotaskV8MicrotaskQueueEnqueueMicrotask
import io.github.kotlinmania.v8.microtask.cinterop.v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth
import io.github.kotlinmania.v8.microtask.cinterop.v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks
import io.github.kotlinmania.v8.microtask.cinterop.v8MicrotaskV8MicrotaskQueuePerformCheckpoint
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun v8MicrotaskQueueNew(isolate: MutPtr, policy: MicrotasksPolicy): MutPtr =
    MutPtr(0L)

public actual fun v8MicrotaskQueueDestruct(queue: MutPtr) {
    v8MicrotaskV8MicrotaskQueueDestruct(queue.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8MicrotaskQueuePerformCheckpoint(isolate: MutPtr, queue: ConstPtr) {
    v8MicrotaskV8MicrotaskQueuePerformCheckpoint(isolate.rawAddress.toCPointer<ByteVar>(), queue.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8MicrotaskQueueIsRunningMicrotasks(queue: ConstPtr): Boolean =
    v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(queue.rawAddress.toCPointer<ByteVar>())

public actual fun v8MicrotaskQueueGetMicrotasksScopeDepth(queue: ConstPtr): Int =
    v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(queue.rawAddress.toCPointer<ByteVar>())

public actual fun v8MicrotaskQueueEnqueueMicrotask(isolate: MutPtr, queue: ConstPtr, microtask: ConstPtr) {
    v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(isolate.rawAddress.toCPointer<ByteVar>(), queue.rawAddress.toCPointer<ByteVar>(), microtask.rawAddress.toCPointer<ByteVar>())
}
