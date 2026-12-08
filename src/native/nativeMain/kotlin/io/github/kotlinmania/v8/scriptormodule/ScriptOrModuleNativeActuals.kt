@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scriptormodule

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.scriptormodule.cinterop.v8ScriptOrModuleV8ScriptOrModuleGetResourceName
import io.github.kotlinmania.v8.scriptormodule.cinterop.v8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ScriptOrModuleGetResourceName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptOrModuleV8ScriptOrModuleGetResourceName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ScriptOrModuleHostDefinedOptions(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
