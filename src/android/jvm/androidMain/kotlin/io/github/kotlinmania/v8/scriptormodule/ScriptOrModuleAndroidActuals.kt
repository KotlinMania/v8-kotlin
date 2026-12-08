@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scriptormodule

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object ScriptOrModuleJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ScriptOrModuleV8ScriptOrModuleGetResourceName(thisRef: Long): Long

    @JvmStatic
    external fun v8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions(thisRef: Long): Long
}

public actual fun v8ScriptOrModuleGetResourceName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ScriptOrModuleJniBridge.v8ScriptOrModuleV8ScriptOrModuleGetResourceName(thisRef.rawAddress))

public actual fun v8ScriptOrModuleHostDefinedOptions(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ScriptOrModuleJniBridge.v8ScriptOrModuleV8ScriptOrModuleHostDefinedOptions(thisRef.rawAddress))
