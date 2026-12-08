@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.handle

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object HandleJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8HandleV8LocalNew(isolate: Long, other: Long): Long

    @JvmStatic
    external fun v8HandleV8GlobalNew(isolate: Long, data: Long): Long

    @JvmStatic
    external fun v8HandleV8GlobalNewWeak(isolate: Long, data: Long, parameter: Long, callback: Long): Long

    @JvmStatic
    external fun v8HandleV8GlobalReset(data: Long)

    @JvmStatic
    external fun v8HandleV8WeakCallbackInfoGetIsolate(thisRef: Long): Long

    @JvmStatic
    external fun v8HandleV8WeakCallbackInfoGetParameter(thisRef: Long): Long

    @JvmStatic
    external fun v8HandleV8WeakCallbackInfoSetSecondPassCallback(thisRef: Long, callback: Long)

    @JvmStatic
    external fun v8HandleV8TracedReferenceConstruct(thisRef: Long)

    @JvmStatic
    external fun v8HandleV8TracedReferenceDestruct(thisRef: Long)

    @JvmStatic
    external fun v8HandleV8TracedReferenceReset(thisRef: Long, isolate: Long, data: Long)

    @JvmStatic
    external fun v8HandleV8TracedReferenceGet(thisRef: Long, isolate: Long): Long

    @JvmStatic
    external fun v8HandleV8EternalConstruct(thisRef: Long)

    @JvmStatic
    external fun v8HandleV8EternalDestruct(thisRef: Long)

    @JvmStatic
    external fun v8HandleV8EternalClear(thisRef: Long)

    @JvmStatic
    external fun v8HandleV8EternalGet(thisRef: Long, isolate: Long): Long

    @JvmStatic
    external fun v8HandleV8EternalSet(thisRef: Long, isolate: Long, data: Long)

    @JvmStatic
    external fun v8HandleV8EternalIsEmpty(thisRef: Long): Boolean
}

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    ConstPtr(HandleJniBridge.v8HandleV8LocalNew(isolate.rawAddress, other.rawAddress))

public actual fun v8GlobalNew(isolate: MutPtr, data: ConstPtr): ConstPtr =
    ConstPtr(HandleJniBridge.v8HandleV8GlobalNew(isolate.rawAddress, data.rawAddress))

public actual fun v8GlobalNewWeak(isolate: MutPtr, data: ConstPtr, parameter: ConstPtr, callback: V8GlobalNewWeakCallbackCallback): ConstPtr =
    ConstPtr(HandleJniBridge.v8HandleV8GlobalNewWeak(isolate.rawAddress, data.rawAddress, parameter.rawAddress, 0L))

public actual fun v8GlobalReset(data: ConstPtr) {
    HandleJniBridge.v8HandleV8GlobalReset(data.rawAddress)
}

public actual fun v8WeakCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(HandleJniBridge.v8HandleV8WeakCallbackInfoGetIsolate(thisRef.rawAddress))

public actual fun v8WeakCallbackInfoGetParameter(thisRef: ConstPtr): MutPtr =
    MutPtr(HandleJniBridge.v8HandleV8WeakCallbackInfoGetParameter(thisRef.rawAddress))

public actual fun v8WeakCallbackInfoSetSecondPassCallback(thisRef: ConstPtr, callback: V8GlobalNewWeakCallbackCallback) {
    HandleJniBridge.v8HandleV8WeakCallbackInfoSetSecondPassCallback(thisRef.rawAddress, 0L)
}

public actual fun v8TracedReferenceConstruct(thisRef: MutPtr) {
    HandleJniBridge.v8HandleV8TracedReferenceConstruct(thisRef.rawAddress)
}

public actual fun v8TracedReferenceDestruct(thisRef: MutPtr) {
    HandleJniBridge.v8HandleV8TracedReferenceDestruct(thisRef.rawAddress)
}

public actual fun v8TracedReferenceReset(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    HandleJniBridge.v8HandleV8TracedReferenceReset(thisRef.rawAddress, isolate.rawAddress, data.rawAddress)
}

public actual fun v8TracedReferenceGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(HandleJniBridge.v8HandleV8TracedReferenceGet(thisRef.rawAddress, isolate.rawAddress))

public actual fun v8EternalConstruct(thisRef: MutPtr) {
    HandleJniBridge.v8HandleV8EternalConstruct(thisRef.rawAddress)
}

public actual fun v8EternalDestruct(thisRef: MutPtr) {
    HandleJniBridge.v8HandleV8EternalDestruct(thisRef.rawAddress)
}

public actual fun v8EternalClear(thisRef: MutPtr) {
    HandleJniBridge.v8HandleV8EternalClear(thisRef.rawAddress)
}

public actual fun v8EternalGet(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(HandleJniBridge.v8HandleV8EternalGet(thisRef.rawAddress, isolate.rawAddress))

public actual fun v8EternalSet(thisRef: MutPtr, isolate: MutPtr, data: MutPtr) {
    HandleJniBridge.v8HandleV8EternalSet(thisRef.rawAddress, isolate.rawAddress, data.rawAddress)
}

public actual fun v8EternalIsEmpty(thisRef: ConstPtr): Boolean =
    HandleJniBridge.v8HandleV8EternalIsEmpty(thisRef.rawAddress)
