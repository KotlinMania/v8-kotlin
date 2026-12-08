@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

private object ExceptionJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "v8_jni.dll"
                "macos" -> "libv8_jni.dylib"
                else -> "libv8_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) continue
            val candidate = java.io.File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val resourcePath = "io/github/kotlinmania/v8/native/$hostPlatform-$hostArch/$libFileName"
        val stream = ExceptionJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted = java.nio.file.Files.createTempFile("v8_jni-", suffix).toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
        }
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ExceptionV8MessageGet(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8MessageGetSourceLine(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ExceptionV8MessageGetScriptResourceName(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8MessageGetLineNumber(thisRef: Long, context: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageGetStartPosition(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageGetEndPosition(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageGetWasmFunctionIndex(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageErrorLevel(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageGetStartColumn(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageGetEndColumn(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8MessageIsSharedCrossOrigin(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ExceptionV8MessageIsOpaque(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ExceptionV8MessageGetStackTrace(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackTraceCurrentStackTrace(isolate: Long, frameLimit: Int): Long

    @JvmStatic
    external fun v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(isolate: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackTraceGetFrameCount(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8StackTraceGetFrame(thisRef: Long, isolate: Long, index: Int): Long

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetLineNumber(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetColumn(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetScriptId(thisRef: Long): Int

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetScriptName(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetScriptNameOrSourceUrl(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetScriptSource(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetScriptSourceMappingUrl(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackFrameGetFunctionName(thisRef: Long): Long

    @JvmStatic
    external fun v8ExceptionV8StackFrameIsEval(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ExceptionV8StackFrameIsConstructor(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ExceptionV8StackFrameIsWasm(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ExceptionV8StackFrameIsUserJavaScript(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ExceptionV8ExceptionError(message: Long): Long

    @JvmStatic
    external fun v8ExceptionV8ExceptionRangeError(message: Long): Long

    @JvmStatic
    external fun v8ExceptionV8ExceptionReferenceError(message: Long): Long

    @JvmStatic
    external fun v8ExceptionV8ExceptionSyntaxError(message: Long): Long

    @JvmStatic
    external fun v8ExceptionV8ExceptionTypeError(message: Long): Long

    @JvmStatic
    external fun v8ExceptionV8ExceptionCreateMessage(isolate: Long, exception: Long): Long

    @JvmStatic
    external fun v8ExceptionV8ExceptionGetStackTrace(exception: Long): Long
}

public actual fun v8MessageGet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8MessageGet(thisRef.rawAddress))

public actual fun v8MessageGetSourceLine(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8MessageGetSourceLine(thisRef.rawAddress, context.rawAddress))

public actual fun v8MessageGetScriptResourceName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8MessageGetScriptResourceName(thisRef.rawAddress))

public actual fun v8MessageGetLineNumber(thisRef: ConstPtr, context: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageGetLineNumber(thisRef.rawAddress, context.rawAddress)

public actual fun v8MessageGetStartPosition(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageGetStartPosition(thisRef.rawAddress)

public actual fun v8MessageGetEndPosition(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageGetEndPosition(thisRef.rawAddress)

public actual fun v8MessageGetWasmFunctionIndex(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageGetWasmFunctionIndex(thisRef.rawAddress)

public actual fun v8MessageErrorLevel(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageErrorLevel(thisRef.rawAddress)

public actual fun v8MessageGetStartColumn(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageGetStartColumn(thisRef.rawAddress)

public actual fun v8MessageGetEndColumn(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8MessageGetEndColumn(thisRef.rawAddress)

public actual fun v8MessageIsSharedCrossOrigin(thisRef: ConstPtr): Boolean =
    ExceptionJniBridge.v8ExceptionV8MessageIsSharedCrossOrigin(thisRef.rawAddress)

public actual fun v8MessageIsOpaque(thisRef: ConstPtr): Boolean =
    ExceptionJniBridge.v8ExceptionV8MessageIsOpaque(thisRef.rawAddress)

public actual fun v8MessageGetStackTrace(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8MessageGetStackTrace(thisRef.rawAddress))

public actual fun v8StackTraceCurrentStackTrace(isolate: MutPtr, frameLimit: Int): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackTraceCurrentStackTrace(isolate.rawAddress, frameLimit))

public actual fun v8StackTraceCurrentScriptNameOrSourceUrl(isolate: MutPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(isolate.rawAddress))

public actual fun v8StackTraceGetFrameCount(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8StackTraceGetFrameCount(thisRef.rawAddress)

public actual fun v8StackTraceGetFrame(thisRef: ConstPtr, isolate: MutPtr, index: UInt): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackTraceGetFrame(thisRef.rawAddress, isolate.rawAddress, index.toInt()))

public actual fun v8StackFrameGetLineNumber(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8StackFrameGetLineNumber(thisRef.rawAddress)

public actual fun v8StackFrameGetColumn(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8StackFrameGetColumn(thisRef.rawAddress)

public actual fun v8StackFrameGetScriptId(thisRef: ConstPtr): Int =
    ExceptionJniBridge.v8ExceptionV8StackFrameGetScriptId(thisRef.rawAddress)

public actual fun v8StackFrameGetScriptName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackFrameGetScriptName(thisRef.rawAddress))

public actual fun v8StackFrameGetScriptNameOrSourceUrl(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackFrameGetScriptNameOrSourceUrl(thisRef.rawAddress))

public actual fun v8StackFrameGetScriptSource(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackFrameGetScriptSource(thisRef.rawAddress))

public actual fun v8StackFrameGetScriptSourceMappingUrl(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackFrameGetScriptSourceMappingUrl(thisRef.rawAddress))

public actual fun v8StackFrameGetFunctionName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8StackFrameGetFunctionName(thisRef.rawAddress))

public actual fun v8StackFrameIsEval(thisRef: ConstPtr): Boolean =
    ExceptionJniBridge.v8ExceptionV8StackFrameIsEval(thisRef.rawAddress)

public actual fun v8StackFrameIsConstructor(thisRef: ConstPtr): Boolean =
    ExceptionJniBridge.v8ExceptionV8StackFrameIsConstructor(thisRef.rawAddress)

public actual fun v8StackFrameIsWasm(thisRef: ConstPtr): Boolean =
    ExceptionJniBridge.v8ExceptionV8StackFrameIsWasm(thisRef.rawAddress)

public actual fun v8StackFrameIsUserJavaScript(thisRef: ConstPtr): Boolean =
    ExceptionJniBridge.v8ExceptionV8StackFrameIsUserJavaScript(thisRef.rawAddress)

public actual fun v8ExceptionError(message: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionError(message.rawAddress))

public actual fun v8ExceptionRangeError(message: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionRangeError(message.rawAddress))

public actual fun v8ExceptionReferenceError(message: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionReferenceError(message.rawAddress))

public actual fun v8ExceptionSyntaxError(message: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionSyntaxError(message.rawAddress))

public actual fun v8ExceptionTypeError(message: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionTypeError(message.rawAddress))

public actual fun v8ExceptionCreateMessage(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionCreateMessage(isolate.rawAddress, exception.rawAddress))

public actual fun v8ExceptionGetStackTrace(exception: ConstPtr): ConstPtr =
    ConstPtr(ExceptionJniBridge.v8ExceptionV8ExceptionGetStackTrace(exception.rawAddress))

public actual fun v8ExceptionCaptureStackTrace(context: ConstPtr, obj: ConstPtr): MaybeBool =
    null as MaybeBool
