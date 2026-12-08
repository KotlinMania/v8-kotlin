@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.scriptcompiler.cinterop.v8ScriptCompilerV8ScriptCompilerCachedDataDelete
import io.github.kotlinmania.v8.scriptcompiler.cinterop.v8ScriptCompilerV8ScriptCompilerCachedDataNew
import io.github.kotlinmania.v8.scriptcompiler.cinterop.v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag
import io.github.kotlinmania.v8.scriptcompiler.cinterop.v8ScriptCompilerV8ScriptCompilerSourceConstruct
import io.github.kotlinmania.v8.scriptcompiler.cinterop.v8ScriptCompilerV8ScriptCompilerSourceDestruct
import io.github.kotlinmania.v8.scriptcompiler.cinterop.v8ScriptCompilerV8ScriptCompilerSourceGetCachedData
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr) {
    v8ScriptCompilerV8ScriptCompilerSourceConstruct(buf.rawAddress.toCPointer<ByteVar>(), sourceString.rawAddress.toCPointer<ByteVar>(), origin.rawAddress.toCPointer<ByteVar>(), cachedData.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr) {
    v8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr =
    MutPtr(v8ScriptCompilerV8ScriptCompilerCachedDataNew(data.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr) {
    v8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef.rawAddress.toCPointer<ByteVar>())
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
    v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag()
