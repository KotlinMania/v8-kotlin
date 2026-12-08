@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.unboundscript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object UnboundScriptJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8UnboundScriptV8UnboundScriptBindToCurrentContext(script: Long): Long

    @JvmStatic
    external fun v8UnboundScriptV8UnboundScriptCreateCodeCache(script: Long): Long

    @JvmStatic
    external fun v8UnboundScriptV8UnboundScriptGetSourceMappingUrl(script: Long): Long

    @JvmStatic
    external fun v8UnboundScriptV8UnboundScriptGetSourceUrl(script: Long): Long
}

public actual fun v8UnboundScriptBindToCurrentContext(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundScriptJniBridge.v8UnboundScriptV8UnboundScriptBindToCurrentContext(script.rawAddress))

public actual fun v8UnboundScriptCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(UnboundScriptJniBridge.v8UnboundScriptV8UnboundScriptCreateCodeCache(script.rawAddress))

public actual fun v8UnboundScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundScriptJniBridge.v8UnboundScriptV8UnboundScriptGetSourceMappingUrl(script.rawAddress))

public actual fun v8UnboundScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundScriptJniBridge.v8UnboundScriptV8UnboundScriptGetSourceUrl(script.rawAddress))
