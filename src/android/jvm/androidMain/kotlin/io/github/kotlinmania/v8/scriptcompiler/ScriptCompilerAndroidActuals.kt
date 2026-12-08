@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object ScriptCompilerJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerSourceConstruct(buf: Long, sourceString: Long, origin: Long, cachedData: Long)

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef: Long): Long

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerCachedDataNew(data: Long, length: Int): Long

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef: Long)

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag(): Int
}

public actual fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr) {
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerSourceConstruct(buf.rawAddress, sourceString.rawAddress, origin.rawAddress, cachedData.rawAddress)
}

public actual fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr) {
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef.rawAddress)
}

public actual fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef.rawAddress))

public actual fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr =
    MutPtr(ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerCachedDataNew(data.rawAddress, length))

public actual fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr) {
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef.rawAddress)
}

public actual fun v8ScriptCompilerCompileModule(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCompile(context: ConstPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCompileFunction(context: ConstPtr, source: MutPtr, argumentsCount: ULong, arguments: ConstPtr, contextExtensionsCount: ULong, contextExtensions: ConstPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCompileUnboundScript(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCachedDataVersionTag(): UInt =
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag().toUInt()
