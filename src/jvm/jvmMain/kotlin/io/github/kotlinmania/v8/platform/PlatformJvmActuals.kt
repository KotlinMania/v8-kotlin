@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.platform

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.UniquePtr

private object PlatformJniBridge {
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
        val stream = PlatformJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8PlatformV8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): Long

    @JvmStatic
    external fun v8PlatformV8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): Long

    @JvmStatic
    external fun v8PlatformV8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): Long

    @JvmStatic
    external fun v8PlatformV8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: Long): Long

    @JvmStatic
    external fun v8PlatformV8PlatformDelete(thisRef: Long)

    @JvmStatic
    external fun v8PlatformV8PlatformPumpMessageLoop(platform: Long, isolate: Long, waitForWork: Boolean): Boolean

    @JvmStatic
    external fun v8PlatformV8PlatformRunIdleTasks(platform: Long, isolate: Long, idleTimeInSeconds: Double)

    @JvmStatic
    external fun v8PlatformV8PlatformNotifyIsolateShutdown(platform: Long, isolate: Long)

    @JvmStatic
    external fun v8PlatformStdSharedPtrV8PlatformGet(ptr: Long): Long

    @JvmStatic
    external fun v8PlatformStdSharedPtrV8PlatformReset(ptr: Long)

    @JvmStatic
    external fun v8PlatformStdSharedPtrV8PlatformUseCount(ptr: Long): Long
}

public actual fun v8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    MutPtr(PlatformJniBridge.v8PlatformV8PlatformNewDefaultPlatform(threadPoolSize, idleTaskSupport))

public actual fun v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    MutPtr(PlatformJniBridge.v8PlatformV8PlatformNewUnprotectedDefaultPlatform(threadPoolSize, idleTaskSupport))

public actual fun v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): MutPtr =
    MutPtr(PlatformJniBridge.v8PlatformV8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport))

public actual fun v8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: MutPtr): MutPtr =
    MutPtr(PlatformJniBridge.v8PlatformV8PlatformNewCustomPlatform(threadPoolSize, idleTaskSupport, unprotected, context.rawAddress))

public actual fun v8PlatformDelete(thisRef: MutPtr) {
    PlatformJniBridge.v8PlatformV8PlatformDelete(thisRef.rawAddress)
}

public actual fun v8PlatformPumpMessageLoop(platform: MutPtr, isolate: MutPtr, waitForWork: Boolean): Boolean =
    PlatformJniBridge.v8PlatformV8PlatformPumpMessageLoop(platform.rawAddress, isolate.rawAddress, waitForWork)

public actual fun v8PlatformRunIdleTasks(platform: MutPtr, isolate: MutPtr, idleTimeInSeconds: Double) {
    PlatformJniBridge.v8PlatformV8PlatformRunIdleTasks(platform.rawAddress, isolate.rawAddress, idleTimeInSeconds)
}

public actual fun v8PlatformNotifyIsolateShutdown(platform: MutPtr, isolate: MutPtr) {
    PlatformJniBridge.v8PlatformV8PlatformNotifyIsolateShutdown(platform.rawAddress, isolate.rawAddress)
}

public actual fun stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform> =
    null as SharedPtrBase<Platform>

public actual fun stdSharedPtrV8PlatformGet(ptr: ConstPtr): MutPtr =
    MutPtr(PlatformJniBridge.v8PlatformStdSharedPtrV8PlatformGet(ptr.rawAddress))

public actual fun stdSharedPtrV8PlatformCopy(ptr: ConstPtr): SharedPtrBase<Platform> =
    null as SharedPtrBase<Platform>

public actual fun stdSharedPtrV8PlatformReset(ptr: MutPtr) {
    PlatformJniBridge.v8PlatformStdSharedPtrV8PlatformReset(ptr.rawAddress)
}

public actual fun stdSharedPtrV8PlatformUseCount(ptr: ConstPtr): Long =
    PlatformJniBridge.v8PlatformStdSharedPtrV8PlatformUseCount(ptr.rawAddress)
