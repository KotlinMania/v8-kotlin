@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.script

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptCompile
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptGetUnboundScript
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptOriginConstruct
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptOriginResourceName
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptOriginScriptId
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptOriginSourceMapUrl
import io.github.kotlinmania.v8.script.cinterop.v8ScriptV8ScriptRun
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ScriptCompile(context: ConstPtr, source: ConstPtr, origin: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptV8ScriptCompile(context.rawAddress.toCPointer<ByteVar>(), source.rawAddress.toCPointer<ByteVar>(), origin.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ScriptGetUnboundScript(script: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptV8ScriptGetUnboundScript(script.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ScriptRun(script: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptV8ScriptRun(script.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ScriptOriginConstruct(buf: MutPtr, resourceName: ConstPtr, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: ConstPtr, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: ConstPtr) {
    v8ScriptV8ScriptOriginConstruct(buf.rawAddress.toCPointer<ByteVar>(), resourceName.rawAddress.toCPointer<ByteVar>(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.rawAddress.toCPointer<ByteVar>(), resourceIsOpaque, isWasm, isModule, hostDefinedOptions.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ScriptOriginScriptId(origin: ConstPtr): Int =
    v8ScriptV8ScriptOriginScriptId(origin.rawAddress.toCPointer<ByteVar>())

public actual fun v8ScriptOriginResourceName(origin: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptV8ScriptOriginResourceName(origin.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ScriptOriginSourceMapUrl(origin: ConstPtr): ConstPtr =
    ConstPtr(v8ScriptV8ScriptOriginSourceMapUrl(origin.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
