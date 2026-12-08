@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.unboundscript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.unboundscript.cinterop.v8UnboundScriptV8UnboundScriptBindToCurrentContext
import io.github.kotlinmania.v8.unboundscript.cinterop.v8UnboundScriptV8UnboundScriptCreateCodeCache
import io.github.kotlinmania.v8.unboundscript.cinterop.v8UnboundScriptV8UnboundScriptGetSourceMappingUrl
import io.github.kotlinmania.v8.unboundscript.cinterop.v8UnboundScriptV8UnboundScriptGetSourceUrl
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8UnboundScriptBindToCurrentContext(script: ConstPtr): ConstPtr =
    ConstPtr(v8UnboundScriptV8UnboundScriptBindToCurrentContext(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8UnboundScriptCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(v8UnboundScriptV8UnboundScriptCreateCodeCache(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8UnboundScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    ConstPtr(v8UnboundScriptV8UnboundScriptGetSourceMappingUrl(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8UnboundScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    ConstPtr(v8UnboundScriptV8UnboundScriptGetSourceUrl(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
