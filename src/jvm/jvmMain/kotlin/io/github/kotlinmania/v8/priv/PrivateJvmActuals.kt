@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.priv

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object PrivPrivateJniBridge {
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
        val stream = PrivPrivateJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8PrivPrivateV8PrivateNew(isolate: Long, name: Long): Long

    @JvmStatic
    external fun v8PrivPrivateV8PrivateForApi(isolate: Long, name: Long): Long

    @JvmStatic
    external fun v8PrivPrivateV8PrivateName(thisRef: Long): Long
}

public actual fun v8PrivateNew(isolate: MutPtr, name: ConstPtr): ConstPtr =
    ConstPtr(PrivPrivateJniBridge.v8PrivPrivateV8PrivateNew(isolate.rawAddress, name.rawAddress))

public actual fun v8PrivateForApi(isolate: MutPtr, name: ConstPtr): ConstPtr =
    ConstPtr(PrivPrivateJniBridge.v8PrivPrivateV8PrivateForApi(isolate.rawAddress, name.rawAddress))

public actual fun v8PrivateName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PrivPrivateJniBridge.v8PrivPrivateV8PrivateName(thisRef.rawAddress))
