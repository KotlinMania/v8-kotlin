@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.external

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.external.cinterop.v8ExternalV8ExternalNew
import io.github.kotlinmania.v8.external.cinterop.v8ExternalV8ExternalValue
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ExternalNew(isolate: MutPtr, value: MutPtr): ConstPtr =
    ConstPtr(v8ExternalV8ExternalNew(isolate.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExternalValue(thisRef: ConstPtr): MutPtr =
    MutPtr(v8ExternalV8ExternalValue(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
