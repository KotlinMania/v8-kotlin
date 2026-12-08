@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initExceptionNapiAddon(): Boolean

private val exceptionNapiAvailable: Boolean = initExceptionNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGet(p0)")
private external fun wasmV8ExceptionV8MessageGet(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetSourceLine(p0, p1)")
private external fun wasmV8ExceptionV8MessageGetSourceLine(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetScriptResourceName(p0)")
private external fun wasmV8ExceptionV8MessageGetScriptResourceName(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetLineNumber(p0, p1)")
private external fun wasmV8ExceptionV8MessageGetLineNumber(p0: kotlin.String, p1: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetStartPosition(p0)")
private external fun wasmV8ExceptionV8MessageGetStartPosition(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetEndPosition(p0)")
private external fun wasmV8ExceptionV8MessageGetEndPosition(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetWasmFunctionIndex(p0)")
private external fun wasmV8ExceptionV8MessageGetWasmFunctionIndex(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageErrorLevel(p0)")
private external fun wasmV8ExceptionV8MessageErrorLevel(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetStartColumn(p0)")
private external fun wasmV8ExceptionV8MessageGetStartColumn(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetEndColumn(p0)")
private external fun wasmV8ExceptionV8MessageGetEndColumn(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageIsSharedCrossOrigin(p0)")
private external fun wasmV8ExceptionV8MessageIsSharedCrossOrigin(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageIsOpaque(p0)")
private external fun wasmV8ExceptionV8MessageIsOpaque(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8MessageGetStackTrace(p0)")
private external fun wasmV8ExceptionV8MessageGetStackTrace(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ExceptionV8StackTraceCurrentStackTrace(p0, p1)")
private external fun wasmV8ExceptionV8StackTraceCurrentStackTrace(p0: kotlin.String, p1: Int): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(p0)")
private external fun wasmV8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackTraceGetFrameCount(p0)")
private external fun wasmV8ExceptionV8StackTraceGetFrameCount(p0: kotlin.String): Int

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ExceptionV8StackTraceGetFrame(p0, p1, p2)")
private external fun wasmV8ExceptionV8StackTraceGetFrame(p0: kotlin.String, p1: kotlin.String, p2: Int): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetLineNumber(p0)")
private external fun wasmV8ExceptionV8StackFrameGetLineNumber(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetColumn(p0)")
private external fun wasmV8ExceptionV8StackFrameGetColumn(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetScriptId(p0)")
private external fun wasmV8ExceptionV8StackFrameGetScriptId(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetScriptName(p0)")
private external fun wasmV8ExceptionV8StackFrameGetScriptName(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetScriptNameOrSourceUrl(p0)")
private external fun wasmV8ExceptionV8StackFrameGetScriptNameOrSourceUrl(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetScriptSource(p0)")
private external fun wasmV8ExceptionV8StackFrameGetScriptSource(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetScriptSourceMappingUrl(p0)")
private external fun wasmV8ExceptionV8StackFrameGetScriptSourceMappingUrl(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameGetFunctionName(p0)")
private external fun wasmV8ExceptionV8StackFrameGetFunctionName(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameIsEval(p0)")
private external fun wasmV8ExceptionV8StackFrameIsEval(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameIsConstructor(p0)")
private external fun wasmV8ExceptionV8StackFrameIsConstructor(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameIsWasm(p0)")
private external fun wasmV8ExceptionV8StackFrameIsWasm(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8StackFrameIsUserJavaScript(p0)")
private external fun wasmV8ExceptionV8StackFrameIsUserJavaScript(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionError(p0)")
private external fun wasmV8ExceptionV8ExceptionError(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionRangeError(p0)")
private external fun wasmV8ExceptionV8ExceptionRangeError(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionReferenceError(p0)")
private external fun wasmV8ExceptionV8ExceptionReferenceError(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionSyntaxError(p0)")
private external fun wasmV8ExceptionV8ExceptionSyntaxError(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionTypeError(p0)")
private external fun wasmV8ExceptionV8ExceptionTypeError(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionCreateMessage(p0, p1)")
private external fun wasmV8ExceptionV8ExceptionCreateMessage(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ExceptionV8ExceptionGetStackTrace(p0)")
private external fun wasmV8ExceptionV8ExceptionGetStackTrace(p0: kotlin.String): kotlin.String

public actual fun v8MessageGet(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8MessageGet(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetSourceLine(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8MessageGetSourceLine(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetScriptResourceName(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8MessageGetScriptResourceName(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetLineNumber(thisRef: ConstPtr, context: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageGetLineNumber(thisRef.rawAddress.toString(), context.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetStartPosition(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageGetStartPosition(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetEndPosition(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageGetEndPosition(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetWasmFunctionIndex(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageGetWasmFunctionIndex(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageErrorLevel(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageErrorLevel(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetStartColumn(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageGetStartColumn(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetEndColumn(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageGetEndColumn(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageIsSharedCrossOrigin(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageIsSharedCrossOrigin(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageIsOpaque(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAvailable) wasmV8ExceptionV8MessageIsOpaque(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetStackTrace(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8MessageGetStackTrace(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceCurrentStackTrace(isolate: MutPtr, frameLimit: Int): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackTraceCurrentStackTrace(isolate.rawAddress.toString(), frameLimit).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceCurrentScriptNameOrSourceUrl(isolate: MutPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceGetFrameCount(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackTraceGetFrameCount(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceGetFrame(thisRef: ConstPtr, isolate: MutPtr, index: UInt): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackTraceGetFrame(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), index.toInt()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetLineNumber(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameGetLineNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetColumn(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameGetColumn(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptId(thisRef: ConstPtr): Int =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameGetScriptId(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptName(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackFrameGetScriptName(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptNameOrSourceUrl(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackFrameGetScriptNameOrSourceUrl(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptSource(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackFrameGetScriptSource(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptSourceMappingUrl(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackFrameGetScriptSourceMappingUrl(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetFunctionName(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8StackFrameGetFunctionName(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsEval(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameIsEval(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsConstructor(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameIsConstructor(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsWasm(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameIsWasm(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsUserJavaScript(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAvailable) wasmV8ExceptionV8StackFrameIsUserJavaScript(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionError(message.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionRangeError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionRangeError(message.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionReferenceError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionReferenceError(message.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionSyntaxError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionSyntaxError(message.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionTypeError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionTypeError(message.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionCreateMessage(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionCreateMessage(isolate.rawAddress.toString(), exception.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionGetStackTrace(exception: ConstPtr): ConstPtr =
    if (exceptionNapiAvailable) ConstPtr(wasmV8ExceptionV8ExceptionGetStackTrace(exception.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionCaptureStackTrace(context: ConstPtr, obj: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")
