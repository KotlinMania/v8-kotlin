@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.context

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextAllowCodeGenerationFromStrings
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextFromSnapshot
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGetAlignedPointerFromEmbedderData
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGetEmbedderData
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGetExtrasBindingObject
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGetMicrotaskQueue
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGetNumberOfEmbedderDataFields
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGetSecurityToken
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextGlobal
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextIsCodeGenerationFromStringsAllowed
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextNew
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextSetAlignedPointerInEmbedderData
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextSetEmbedderData
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextSetMicrotaskQueue
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextSetSecurityToken
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8ContextUseDefaultSecurityToken
import io.github.kotlinmania.v8.context.cinterop.v8ContextV8IsolateGetCurrent
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ContextNew(isolate: MutPtr, templ: ConstPtr, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    ConstPtr(v8ContextV8ContextNew(isolate.rawAddress.toCPointer<ByteVar>(), templ.rawAddress.toCPointer<ByteVar>(), globalObject.rawAddress.toCPointer<ByteVar>(), microtaskQueue.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8IsolateGetCurrent(): MutPtr =
    MutPtr(v8ContextV8IsolateGetCurrent()?.toLong() ?: 0L)

public actual fun v8ContextGlobal(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ContextV8ContextGlobal(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ContextGetExtrasBindingObject(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ContextV8ContextGetExtrasBindingObject(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ContextGetNumberOfEmbedderDataFields(thisRef: ConstPtr): UInt =
    v8ContextV8ContextGetNumberOfEmbedderDataFields(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ContextGetAlignedPointerFromEmbedderData(thisRef: ConstPtr, index: Int): MutPtr =
    MutPtr(v8ContextV8ContextGetAlignedPointerFromEmbedderData(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8ContextSetAlignedPointerInEmbedderData(thisRef: ConstPtr, index: Int, value: MutPtr) {
    v8ContextV8ContextSetAlignedPointerInEmbedderData(thisRef.rawAddress.toCPointer<ByteVar>(), index, value.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextGetEmbedderData(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(v8ContextV8ContextGetEmbedderData(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8ContextSetEmbedderData(thisRef: ConstPtr, index: Int, value: ConstPtr) {
    v8ContextV8ContextSetEmbedderData(thisRef.rawAddress.toCPointer<ByteVar>(), index, value.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextFromSnapshot(isolate: MutPtr, contextSnapshotIndex: ULong, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    ConstPtr(v8ContextV8ContextFromSnapshot(isolate.rawAddress.toCPointer<ByteVar>(), contextSnapshotIndex, globalObject.rawAddress.toCPointer<ByteVar>(), microtaskQueue.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ContextGetSecurityToken(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ContextV8ContextGetSecurityToken(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ContextSetSecurityToken(thisRef: ConstPtr, value: ConstPtr) {
    v8ContextV8ContextSetSecurityToken(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextUseDefaultSecurityToken(thisRef: ConstPtr) {
    v8ContextV8ContextUseDefaultSecurityToken(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextAllowCodeGenerationFromStrings(thisRef: ConstPtr, allow: Boolean) {
    v8ContextV8ContextAllowCodeGenerationFromStrings(thisRef.rawAddress.toCPointer<ByteVar>(), allow)
}

public actual fun v8ContextIsCodeGenerationFromStringsAllowed(thisRef: ConstPtr): Boolean =
    v8ContextV8ContextIsCodeGenerationFromStringsAllowed(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ContextGetMicrotaskQueue(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ContextV8ContextGetMicrotaskQueue(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ContextSetMicrotaskQueue(thisRef: ConstPtr, microtaskQueue: ConstPtr) {
    v8ContextV8ContextSetMicrotaskQueue(thisRef.rawAddress.toCPointer<ByteVar>(), microtaskQueue.rawAddress.toCPointer<ByteVar>())
}
