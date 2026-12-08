@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.name

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.name.cinterop.v8NameV8NameGetIdentityHash
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun v8NameGetIdentityHash(thisRef: ConstPtr): Int =
    v8NameV8NameGetIdentityHash(thisRef.rawAddress.toCPointer<ByteVar>())
