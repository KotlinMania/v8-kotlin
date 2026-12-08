@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scope.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.scope.OnFailure

private object ScopeRawJniBridge {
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
        val stream = ScopeRawJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ScopeRawV8IsolateGetCurrent(): Long

    @JvmStatic
    external fun v8ScopeRawV8IsolateGetCurrentContext(isolate: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(isolate: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8IsolateThrowException(isolate: Long, exception: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8IsolateGetDataFromSnapshotOnce(thisRef: Long, index: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8IsolateGetCurrentHostDefinedOptions(thisRef: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8ContextEnter(thisRef: Long)

    @JvmStatic
    external fun v8ScopeRawV8ContextExit(thisRef: Long)

    @JvmStatic
    external fun v8ScopeRawV8ContextGetDataFromSnapshotOnce(thisRef: Long, index: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8ContextSetPromiseHooks(thisRef: Long, initHook: Long, beforeHook: Long, afterHook: Long, resolveHook: Long)

    @JvmStatic
    external fun v8ScopeRawV8ContextSetContinuationPreservedEmbedderData(thisRef: Long, value: Long)

    @JvmStatic
    external fun v8ScopeRawV8ContextGetContinuationPreservedEmbedderData(thisRef: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8HandleScopeConstruct(buf: Long, isolate: Long)

    @JvmStatic
    external fun v8ScopeRawV8HandleScopeDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ScopeRawV8LocalNew(isolate: Long, other: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8Undefined(isolate: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8TryCatchConstruct(buf: Long, isolate: Long)

    @JvmStatic
    external fun v8ScopeRawV8TryCatchDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ScopeRawV8TryCatchHasCaught(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ScopeRawV8TryCatchCanContinue(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ScopeRawV8TryCatchHasTerminated(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ScopeRawV8TryCatchIsVerbose(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ScopeRawV8TryCatchSetVerbose(thisRef: Long, value: Boolean)

    @JvmStatic
    external fun v8ScopeRawV8TryCatchSetCaptureMessage(thisRef: Long, value: Boolean)

    @JvmStatic
    external fun v8ScopeRawV8TryCatchReset(thisRef: Long)

    @JvmStatic
    external fun v8ScopeRawV8TryCatchException(thisRef: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8TryCatchStackTrace(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8TryCatchMessage(thisRef: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8TryCatchReThrow(thisRef: Long): Long

    @JvmStatic
    external fun v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ScopeRawV8AllowJavascriptExecutionScopeConstruct(buf: Long, isolate: Long)

    @JvmStatic
    external fun v8ScopeRawV8AllowJavascriptExecutionScopeDestruct(thisRef: Long)
}

public actual fun v8IsolateGetCurrent(): MutPtr =
    MutPtr(ScopeRawJniBridge.v8ScopeRawV8IsolateGetCurrent())

public actual fun v8IsolateGetCurrentContext(isolate: MutPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8IsolateGetCurrentContext(isolate.rawAddress))

public actual fun v8IsolateGetEnteredOrMicrotaskContext(isolate: MutPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(isolate.rawAddress))

public actual fun v8IsolateThrowException(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8IsolateThrowException(isolate.rawAddress, exception.rawAddress))

public actual fun v8IsolateGetDataFromSnapshotOnce(thisRef: MutPtr, index: ULong): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8IsolateGetDataFromSnapshotOnce(thisRef.rawAddress, index.toLong()))

public actual fun v8IsolateGetCurrentHostDefinedOptions(thisRef: MutPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8IsolateGetCurrentHostDefinedOptions(thisRef.rawAddress))

public actual fun v8ContextEnter(thisRef: ConstPtr) {
    ScopeRawJniBridge.v8ScopeRawV8ContextEnter(thisRef.rawAddress)
}

public actual fun v8ContextExit(thisRef: ConstPtr) {
    ScopeRawJniBridge.v8ScopeRawV8ContextExit(thisRef.rawAddress)
}

public actual fun v8ContextGetDataFromSnapshotOnce(thisRef: ConstPtr, index: ULong): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8ContextGetDataFromSnapshotOnce(thisRef.rawAddress, index.toLong()))

public actual fun v8ContextSetPromiseHooks(thisRef: ConstPtr, initHook: ConstPtr, beforeHook: ConstPtr, afterHook: ConstPtr, resolveHook: ConstPtr) {
    ScopeRawJniBridge.v8ScopeRawV8ContextSetPromiseHooks(thisRef.rawAddress, initHook.rawAddress, beforeHook.rawAddress, afterHook.rawAddress, resolveHook.rawAddress)
}

public actual fun v8ContextSetContinuationPreservedEmbedderData(thisRef: MutPtr, value: ConstPtr) {
    ScopeRawJniBridge.v8ScopeRawV8ContextSetContinuationPreservedEmbedderData(thisRef.rawAddress, value.rawAddress)
}

public actual fun v8ContextGetContinuationPreservedEmbedderData(thisRef: MutPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8ContextGetContinuationPreservedEmbedderData(thisRef.rawAddress))

public actual fun v8HandleScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8HandleScopeConstruct(buf.rawAddress, isolate.rawAddress)
}

public actual fun v8HandleScopeDestruct(thisRef: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8HandleScopeDestruct(thisRef.rawAddress)
}

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8LocalNew(isolate.rawAddress, other.rawAddress))

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8Undefined(isolate.rawAddress))

public actual fun v8TryCatchConstruct(buf: MutPtr, isolate: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8TryCatchConstruct(buf.rawAddress, isolate.rawAddress)
}

public actual fun v8TryCatchDestruct(thisRef: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8TryCatchDestruct(thisRef.rawAddress)
}

public actual fun v8TryCatchHasCaught(thisRef: ConstPtr): Boolean =
    ScopeRawJniBridge.v8ScopeRawV8TryCatchHasCaught(thisRef.rawAddress)

public actual fun v8TryCatchCanContinue(thisRef: ConstPtr): Boolean =
    ScopeRawJniBridge.v8ScopeRawV8TryCatchCanContinue(thisRef.rawAddress)

public actual fun v8TryCatchHasTerminated(thisRef: ConstPtr): Boolean =
    ScopeRawJniBridge.v8ScopeRawV8TryCatchHasTerminated(thisRef.rawAddress)

public actual fun v8TryCatchIsVerbose(thisRef: ConstPtr): Boolean =
    ScopeRawJniBridge.v8ScopeRawV8TryCatchIsVerbose(thisRef.rawAddress)

public actual fun v8TryCatchSetVerbose(thisRef: MutPtr, value: Boolean) {
    ScopeRawJniBridge.v8ScopeRawV8TryCatchSetVerbose(thisRef.rawAddress, value)
}

public actual fun v8TryCatchSetCaptureMessage(thisRef: MutPtr, value: Boolean) {
    ScopeRawJniBridge.v8ScopeRawV8TryCatchSetCaptureMessage(thisRef.rawAddress, value)
}

public actual fun v8TryCatchReset(thisRef: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8TryCatchReset(thisRef.rawAddress)
}

public actual fun v8TryCatchException(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8TryCatchException(thisRef.rawAddress))

public actual fun v8TryCatchStackTrace(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8TryCatchStackTrace(thisRef.rawAddress, context.rawAddress))

public actual fun v8TryCatchMessage(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8TryCatchMessage(thisRef.rawAddress))

public actual fun v8TryCatchReThrow(thisRef: MutPtr): ConstPtr =
    ConstPtr(ScopeRawJniBridge.v8ScopeRawV8TryCatchReThrow(thisRef.rawAddress))

public actual fun v8DisallowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr, onFailure: OnFailure) {
}

public actual fun v8DisallowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(thisRef.rawAddress)
}

public actual fun v8AllowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8AllowJavascriptExecutionScopeConstruct(buf.rawAddress, isolate.rawAddress)
}

public actual fun v8AllowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    ScopeRawJniBridge.v8ScopeRawV8AllowJavascriptExecutionScopeDestruct(thisRef.rawAddress)
}
