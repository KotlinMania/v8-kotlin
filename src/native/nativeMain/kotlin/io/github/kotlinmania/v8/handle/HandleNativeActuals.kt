@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.handle

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8EternalClear
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8EternalConstruct
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8EternalDestruct
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8EternalGet
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8EternalIsEmpty
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8EternalSet
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8GlobalNew
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8GlobalNewWeak
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8GlobalReset
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8LocalNew
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8TracedReferenceConstruct
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8TracedReferenceDestruct
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8TracedReferenceGet
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8TracedReferenceReset
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8WeakCallbackInfoGetIsolate
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8WeakCallbackInfoGetParameter
import io.github.kotlinmania.v8.handle.cinterop.v8HandleV8WeakCallbackInfoSetSecondPassCallback
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    ConstPtr(v8HandleV8LocalNew(isolate.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8GlobalNew(isolate: MutPtr, data: ConstPtr): ConstPtr =
    ConstPtr(v8HandleV8GlobalNew(isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8GlobalNewWeak(isolate: MutPtr, data: ConstPtr, parameter: ConstPtr, callback: V8GlobalNewWeakCallbackCallback): ConstPtr =
    ConstPtr(v8HandleV8GlobalNewWeak(isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), parameter.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8GlobalReset(data: ConstPtr) {
    v8HandleV8GlobalReset(data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8WeakCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(v8HandleV8WeakCallbackInfoGetIsolate(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8WeakCallbackInfoGetParameter(thisRef: ConstPtr): MutPtr =
    MutPtr(v8HandleV8WeakCallbackInfoGetParameter(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8WeakCallbackInfoSetSecondPassCallback(thisRef: ConstPtr, callback: V8GlobalNewWeakCallbackCallback) {
    v8HandleV8WeakCallbackInfoSetSecondPassCallback(thisRef.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8TracedReferenceConstruct(thisRef: MutPtr) {
    v8HandleV8TracedReferenceConstruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8TracedReferenceDestruct(thisRef: MutPtr) {
    v8HandleV8TracedReferenceDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8TracedReferenceReset(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    v8HandleV8TracedReferenceReset(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8TracedReferenceGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(v8HandleV8TracedReferenceGet(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8EternalConstruct(thisRef: MutPtr) {
    v8HandleV8EternalConstruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8EternalDestruct(thisRef: MutPtr) {
    v8HandleV8EternalDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8EternalClear(thisRef: MutPtr) {
    v8HandleV8EternalClear(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8EternalGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(v8HandleV8EternalGet(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8EternalSet(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    v8HandleV8EternalSet(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8EternalIsEmpty(thisRef: ConstPtr): Boolean =
    v8HandleV8EternalIsEmpty(thisRef.rawAddress.toCPointer<ByteVar>())
