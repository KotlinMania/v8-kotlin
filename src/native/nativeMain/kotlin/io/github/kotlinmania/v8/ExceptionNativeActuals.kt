@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionCreateMessage
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionError
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionGetStackTrace
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionRangeError
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionReferenceError
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionSyntaxError
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8ExceptionTypeError
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageErrorLevel
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGet
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetEndColumn
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetEndPosition
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetLineNumber
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetScriptResourceName
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetSourceLine
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetStackTrace
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetStartColumn
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetStartPosition
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageGetWasmFunctionIndex
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageIsOpaque
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8MessageIsSharedCrossOrigin
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetColumn
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetFunctionName
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetLineNumber
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetScriptId
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetScriptName
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetScriptNameOrSourceUrl
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetScriptSource
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameGetScriptSourceMappingUrl
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameIsConstructor
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameIsEval
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameIsUserJavaScript
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackFrameIsWasm
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackTraceCurrentStackTrace
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackTraceGetFrame
import io.github.kotlinmania.v8.cinterop.v8ExceptionV8StackTraceGetFrameCount
import io.github.kotlinmania.v8.support.MaybeBool
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8MessageGet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8MessageGet(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8MessageGetSourceLine(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8MessageGetSourceLine(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8MessageGetScriptResourceName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8MessageGetScriptResourceName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8MessageGetLineNumber(thisRef: ConstPtr, context: ConstPtr): Int =
    v8ExceptionV8MessageGetLineNumber(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageGetStartPosition(thisRef: ConstPtr): Int =
    v8ExceptionV8MessageGetStartPosition(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageGetEndPosition(thisRef: ConstPtr): Int =
    v8ExceptionV8MessageGetEndPosition(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageGetWasmFunctionIndex(thisRef: ConstPtr): Int =
    v8ExceptionV8MessageGetWasmFunctionIndex(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageErrorLevel(thisRef: ConstPtr): Int =
    v8ExceptionV8MessageErrorLevel(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageGetStartColumn(thisRef: ConstPtr): Int =
    v8ExceptionV8MessageGetStartColumn(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageGetEndColumn(thisRef: ConstPtr): Int =
    v8ExceptionV8MessageGetEndColumn(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageIsSharedCrossOrigin(thisRef: ConstPtr): Boolean =
    v8ExceptionV8MessageIsSharedCrossOrigin(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageIsOpaque(thisRef: ConstPtr): Boolean =
    v8ExceptionV8MessageIsOpaque(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8MessageGetStackTrace(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8MessageGetStackTrace(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackTraceCurrentStackTrace(isolate: MutPtr, frameLimit: Int): ConstPtr =
    ConstPtr(v8ExceptionV8StackTraceCurrentStackTrace(isolate.rawAddress.toCPointer<ByteVar>(), frameLimit)?.toLong() ?: 0L)

public actual fun v8StackTraceCurrentScriptNameOrSourceUrl(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackTraceGetFrameCount(thisRef: ConstPtr): Int =
    v8ExceptionV8StackTraceGetFrameCount(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackTraceGetFrame(thisRef: ConstPtr, isolate: MutPtr, index: UInt): ConstPtr =
    ConstPtr(v8ExceptionV8StackTraceGetFrame(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8StackFrameGetLineNumber(thisRef: ConstPtr): Int =
    v8ExceptionV8StackFrameGetLineNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackFrameGetColumn(thisRef: ConstPtr): Int =
    v8ExceptionV8StackFrameGetColumn(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackFrameGetScriptId(thisRef: ConstPtr): Int =
    v8ExceptionV8StackFrameGetScriptId(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackFrameGetScriptName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8StackFrameGetScriptName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackFrameGetScriptNameOrSourceUrl(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8StackFrameGetScriptNameOrSourceUrl(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackFrameGetScriptSource(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8StackFrameGetScriptSource(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackFrameGetScriptSourceMappingUrl(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8StackFrameGetScriptSourceMappingUrl(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackFrameGetFunctionName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8StackFrameGetFunctionName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StackFrameIsEval(thisRef: ConstPtr): Boolean =
    v8ExceptionV8StackFrameIsEval(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackFrameIsConstructor(thisRef: ConstPtr): Boolean =
    v8ExceptionV8StackFrameIsConstructor(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackFrameIsWasm(thisRef: ConstPtr): Boolean =
    v8ExceptionV8StackFrameIsWasm(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StackFrameIsUserJavaScript(thisRef: ConstPtr): Boolean =
    v8ExceptionV8StackFrameIsUserJavaScript(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ExceptionError(message: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionError(message.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionRangeError(message: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionRangeError(message.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionReferenceError(message: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionReferenceError(message.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionSyntaxError(message: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionSyntaxError(message.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionTypeError(message: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionTypeError(message.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionCreateMessage(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionCreateMessage(isolate.rawAddress.toCPointer<ByteVar>(), exception.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionGetStackTrace(exception: ConstPtr): ConstPtr =
    ConstPtr(v8ExceptionV8ExceptionGetStackTrace(exception.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExceptionCaptureStackTrace(context: ConstPtr, obj: ConstPtr): MaybeBool =
    null as MaybeBool
