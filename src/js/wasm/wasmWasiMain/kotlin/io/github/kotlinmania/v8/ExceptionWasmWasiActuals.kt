@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8MessageGet(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGet")

public actual fun v8MessageGetSourceLine(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetSourceLine")

public actual fun v8MessageGetScriptResourceName(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetScriptResourceName")

public actual fun v8MessageGetLineNumber(thisRef: ConstPtr, context: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetLineNumber")

public actual fun v8MessageGetStartPosition(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetStartPosition")

public actual fun v8MessageGetEndPosition(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetEndPosition")

public actual fun v8MessageGetWasmFunctionIndex(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetWasmFunctionIndex")

public actual fun v8MessageErrorLevel(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageErrorLevel")

public actual fun v8MessageGetStartColumn(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetStartColumn")

public actual fun v8MessageGetEndColumn(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetEndColumn")

public actual fun v8MessageIsSharedCrossOrigin(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageIsSharedCrossOrigin")

public actual fun v8MessageIsOpaque(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageIsOpaque")

public actual fun v8MessageGetStackTrace(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8MessageGetStackTrace")

public actual fun v8StackTraceCurrentStackTrace(isolate: MutPtr, frameLimit: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackTraceCurrentStackTrace")

public actual fun v8StackTraceCurrentScriptNameOrSourceUrl(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl")

public actual fun v8StackTraceGetFrameCount(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackTraceGetFrameCount")

public actual fun v8StackTraceGetFrame(thisRef: ConstPtr, isolate: MutPtr, index: UInt): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackTraceGetFrame")

public actual fun v8StackFrameGetLineNumber(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetLineNumber")

public actual fun v8StackFrameGetColumn(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetColumn")

public actual fun v8StackFrameGetScriptId(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetScriptId")

public actual fun v8StackFrameGetScriptName(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetScriptName")

public actual fun v8StackFrameGetScriptNameOrSourceUrl(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetScriptNameOrSourceUrl")

public actual fun v8StackFrameGetScriptSource(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetScriptSource")

public actual fun v8StackFrameGetScriptSourceMappingUrl(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetScriptSourceMappingUrl")

public actual fun v8StackFrameGetFunctionName(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameGetFunctionName")

public actual fun v8StackFrameIsEval(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameIsEval")

public actual fun v8StackFrameIsConstructor(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameIsConstructor")

public actual fun v8StackFrameIsWasm(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameIsWasm")

public actual fun v8StackFrameIsUserJavaScript(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8StackFrameIsUserJavaScript")

public actual fun v8ExceptionError(message: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionError")

public actual fun v8ExceptionRangeError(message: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionRangeError")

public actual fun v8ExceptionReferenceError(message: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionReferenceError")

public actual fun v8ExceptionSyntaxError(message: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionSyntaxError")

public actual fun v8ExceptionTypeError(message: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionTypeError")

public actual fun v8ExceptionCreateMessage(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionCreateMessage")

public actual fun v8ExceptionGetStackTrace(exception: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionGetStackTrace")

public actual fun v8ExceptionCaptureStackTrace(context: ConstPtr, obj: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ExceptionV8ExceptionCaptureStackTrace")
