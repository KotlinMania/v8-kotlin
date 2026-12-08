@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.microtask

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.isolate.MicrotasksPolicy

private object MicrotaskJniBridge {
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
        val stream = MicrotaskJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8MicrotaskV8MicrotaskQueueDestruct(queue: Long)

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueuePerformCheckpoint(isolate: Long, queue: Long)

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(queue: Long): Boolean

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(queue: Long): Int

    @JvmStatic
    external fun v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(isolate: Long, queue: Long, microtask: Long)
}

public actual fun v8MicrotaskQueueNew(isolate: MutPtr, policy: MicrotasksPolicy): MutPtr =
    MutPtr(0L)

public actual fun v8MicrotaskQueueDestruct(queue: MutPtr) {
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueDestruct(queue.rawAddress)
}

public actual fun v8MicrotaskQueuePerformCheckpoint(isolate: MutPtr, queue: ConstPtr) {
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueuePerformCheckpoint(isolate.rawAddress, queue.rawAddress)
}

public actual fun v8MicrotaskQueueIsRunningMicrotasks(queue: ConstPtr): Boolean =
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(queue.rawAddress)

public actual fun v8MicrotaskQueueGetMicrotasksScopeDepth(queue: ConstPtr): Int =
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(queue.rawAddress)

public actual fun v8MicrotaskQueueEnqueueMicrotask(isolate: MutPtr, queue: ConstPtr, microtask: ConstPtr) {
    MicrotaskJniBridge.v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(isolate.rawAddress, queue.rawAddress, microtask.rawAddress)
}
