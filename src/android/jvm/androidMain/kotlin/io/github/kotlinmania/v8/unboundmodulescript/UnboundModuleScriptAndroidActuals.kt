@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.unboundmodulescript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object UnboundModuleScriptJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache(script: Long): Long

    @JvmStatic
    external fun v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl(script: Long): Long

    @JvmStatic
    external fun v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl(script: Long): Long
}

public actual fun v8UnboundModuleScriptCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(UnboundModuleScriptJniBridge.v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache(script.rawAddress))

public actual fun v8UnboundModuleScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundModuleScriptJniBridge.v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl(script.rawAddress))

public actual fun v8UnboundModuleScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundModuleScriptJniBridge.v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl(script.rawAddress))
