@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.unboundmodulescript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.unboundmodulescript.cinterop.v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache
import io.github.kotlinmania.v8.unboundmodulescript.cinterop.v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl
import io.github.kotlinmania.v8.unboundmodulescript.cinterop.v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8UnboundModuleScriptCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8UnboundModuleScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    ConstPtr(v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8UnboundModuleScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    ConstPtr(v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
