@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

private val exceptionNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8MessageGet(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8MessageGet(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetSourceLine(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8MessageGetSourceLine(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetScriptResourceName(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8MessageGetScriptResourceName(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetLineNumber(thisRef: ConstPtr, context: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageGetLineNumber(thisRef.rawAddress.toString(), context.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetStartPosition(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageGetStartPosition(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetEndPosition(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageGetEndPosition(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetWasmFunctionIndex(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageGetWasmFunctionIndex(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageErrorLevel(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageErrorLevel(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetStartColumn(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageGetStartColumn(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetEndColumn(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageGetEndColumn(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageIsSharedCrossOrigin(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageIsSharedCrossOrigin(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageIsOpaque(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8MessageIsOpaque(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MessageGetStackTrace(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8MessageGetStackTrace(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceCurrentStackTrace(isolate: MutPtr, frameLimit: Int): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackTraceCurrentStackTrace(isolate.rawAddress.toString(), frameLimit) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceCurrentScriptNameOrSourceUrl(isolate: MutPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceGetFrameCount(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackTraceGetFrameCount(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackTraceGetFrame(thisRef: ConstPtr, isolate: MutPtr, index: UInt): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackTraceGetFrame(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), index.toInt()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetLineNumber(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameGetLineNumber(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetColumn(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameGetColumn(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptId(thisRef: ConstPtr): Int =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameGetScriptId(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptName(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackFrameGetScriptName(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptNameOrSourceUrl(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackFrameGetScriptNameOrSourceUrl(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptSource(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackFrameGetScriptSource(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetScriptSourceMappingUrl(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackFrameGetScriptSourceMappingUrl(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameGetFunctionName(thisRef: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8StackFrameGetFunctionName(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsEval(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameIsEval(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsConstructor(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameIsConstructor(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsWasm(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameIsWasm(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StackFrameIsUserJavaScript(thisRef: ConstPtr): Boolean =
    if (exceptionNapiAddon != null) (exceptionNapiAddon.v8ExceptionV8StackFrameIsUserJavaScript(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionError(message.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionRangeError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionRangeError(message.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionReferenceError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionReferenceError(message.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionSyntaxError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionSyntaxError(message.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionTypeError(message: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionTypeError(message.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionCreateMessage(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionCreateMessage(isolate.rawAddress.toString(), exception.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionGetStackTrace(exception: ConstPtr): ConstPtr =
    if (exceptionNapiAddon != null) ConstPtr((exceptionNapiAddon.v8ExceptionV8ExceptionGetStackTrace(exception.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExceptionCaptureStackTrace(context: ConstPtr, obj: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")
