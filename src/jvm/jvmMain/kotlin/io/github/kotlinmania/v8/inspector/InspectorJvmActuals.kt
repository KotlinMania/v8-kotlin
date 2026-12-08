@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.inspector

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.UniquePtr

private object InspectorJniBridge {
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
        val stream = InspectorJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8InspectorV8InspectorV8InspectorChannelBaseConstruct(buf: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorClientBaseConstruct(buf: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorClientGenerateUniqueId(thisRef: Long): Long

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef: Long, contextGroupId: Int)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef: Long, contextGroupId: Int)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorClientConsoleApimessage(thisRef: Long, contextGroupId: Int, level: Int, message: Long, url: Long, lineNumber: Int, columnNumber: Int, stackTrace: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorSessionDelete(thisRef: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorStringBufferDelete(thisRef: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorDelete(thisRef: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorCreate(isolate: Long, client: Long): Long

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorContextDestroyed(thisRef: Long, context: Long)

    @JvmStatic
    external fun v8InspectorV8InspectorV8InspectorCreateStackTrace(thisRef: Long, stackTrace: Long): Long

    @JvmStatic
    external fun v8InspectorV8InspectorV8StackTraceDelete(thisRef: Long)
}

public actual fun v8InspectorV8InspectorChannelBaseConstruct(buf: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorChannelBaseConstruct(buf.rawAddress)
}

public actual fun v8InspectorV8InspectorChannelSendResponse(thisRef: MutPtr, callId: Int, message: UniquePtr<StringBuffer>) {
}

public actual fun v8InspectorV8InspectorChannelSendNotification(thisRef: MutPtr, message: UniquePtr<StringBuffer>) {
}

public actual fun v8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef.rawAddress)
}

public actual fun v8InspectorV8InspectorClientBaseConstruct(buf: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorClientBaseConstruct(buf.rawAddress)
}

public actual fun v8InspectorV8InspectorClientGenerateUniqueId(thisRef: MutPtr): Long =
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorClientGenerateUniqueId(thisRef.rawAddress)

public actual fun v8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef: MutPtr, contextGroupId: Int) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef.rawAddress, contextGroupId)
}

public actual fun v8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef.rawAddress)
}

public actual fun v8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef: MutPtr, contextGroupId: Int) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef.rawAddress, contextGroupId)
}

public actual fun v8InspectorV8InspectorClientConsoleApimessage(thisRef: MutPtr, contextGroupId: Int, level: Int, message: ConstPtr, url: ConstPtr, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorClientConsoleApimessage(thisRef.rawAddress, contextGroupId, level, message.rawAddress, url.rawAddress, lineNumber.toInt(), columnNumber.toInt(), stackTrace.rawAddress)
}

public actual fun v8InspectorV8InspectorSessionDelete(thisRef: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorSessionDelete(thisRef.rawAddress)
}

public actual fun v8InspectorV8InspectorSessionDispatchProtocolMessage(session: MutPtr, message: StringView) {
}

public actual fun v8InspectorV8InspectorSessionSchedulePauseOnNextStatement(session: MutPtr, breakReason: StringView, breakDetails: StringView) {
}

public actual fun v8InspectorV8InspectorSessionCanDispatchMethod(method: StringView): Boolean =
    Boolean()

public actual fun v8InspectorStringBufferDelete(thisRef: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorStringBufferDelete(thisRef.rawAddress)
}

public actual fun v8InspectorStringBufferString(thisRef: ConstPtr): StringView =
    null as StringView

public actual fun v8InspectorStringBufferCreate(source: StringView): UniquePtr<StringBuffer> =
    null as UniquePtr<StringBuffer>

public actual fun v8InspectorV8InspectorDelete(thisRef: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorDelete(thisRef.rawAddress)
}

public actual fun v8InspectorV8InspectorCreate(isolate: MutPtr, client: MutPtr): MutPtr =
    MutPtr(InspectorJniBridge.v8InspectorV8InspectorV8InspectorCreate(isolate.rawAddress, client.rawAddress))

public actual fun v8InspectorV8InspectorConnect(inspector: MutPtr, contextGroupId: Int, channel: MutPtr, state: StringView, clientTrustLevel: V8InspectorClientTrustLevel): MutPtr =
    MutPtr(0L)

public actual fun v8InspectorV8InspectorContextCreated(thisRef: MutPtr, context: ConstPtr, contextGroupId: Int, humanReadableName: StringView, auxData: StringView) {
}

public actual fun v8InspectorV8InspectorContextDestroyed(thisRef: MutPtr, context: ConstPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8InspectorContextDestroyed(thisRef.rawAddress, context.rawAddress)
}

public actual fun v8InspectorV8InspectorExceptionThrown(thisRef: MutPtr, context: ConstPtr, message: StringView, exception: ConstPtr, detailedMessage: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: MutPtr, scriptId: Int): UInt =
    0u

public actual fun v8InspectorV8InspectorCreateStackTrace(thisRef: MutPtr, stackTrace: ConstPtr): MutPtr =
    MutPtr(InspectorJniBridge.v8InspectorV8InspectorV8InspectorCreateStackTrace(thisRef.rawAddress, stackTrace.rawAddress))

public actual fun v8InspectorV8StackTraceDelete(thisRef: MutPtr) {
    InspectorJniBridge.v8InspectorV8InspectorV8StackTraceDelete(thisRef.rawAddress)
}
