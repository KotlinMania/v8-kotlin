@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.priv

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.priv.cinterop.v8PrivPrivateV8PrivateForApi
import io.github.kotlinmania.v8.priv.cinterop.v8PrivPrivateV8PrivateName
import io.github.kotlinmania.v8.priv.cinterop.v8PrivPrivateV8PrivateNew
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8PrivateNew(isolate: MutPtr, name: ConstPtr): ConstPtr =
    ConstPtr(v8PrivPrivateV8PrivateNew(isolate.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PrivateForApi(isolate: MutPtr, name: ConstPtr): ConstPtr =
    ConstPtr(v8PrivPrivateV8PrivateForApi(isolate.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PrivateName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PrivPrivateV8PrivateName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
