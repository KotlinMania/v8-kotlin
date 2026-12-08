@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.proxy

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object ProxyJniBridge {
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
        val stream = ProxyJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ProxyV8ProxyNew(context: Long, target: Long, handler: Long): Long

    @JvmStatic
    external fun v8ProxyV8ProxyGetHandler(thisRef: Long): Long

    @JvmStatic
    external fun v8ProxyV8ProxyGetTarget(thisRef: Long): Long

    @JvmStatic
    external fun v8ProxyV8ProxyIsRevoked(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ProxyV8ProxyRevoke(thisRef: Long)
}

public actual fun v8ProxyNew(context: ConstPtr, target: ConstPtr, handler: ConstPtr): ConstPtr =
    ConstPtr(ProxyJniBridge.v8ProxyV8ProxyNew(context.rawAddress, target.rawAddress, handler.rawAddress))

public actual fun v8ProxyGetHandler(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ProxyJniBridge.v8ProxyV8ProxyGetHandler(thisRef.rawAddress))

public actual fun v8ProxyGetTarget(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ProxyJniBridge.v8ProxyV8ProxyGetTarget(thisRef.rawAddress))

public actual fun v8ProxyIsRevoked(thisRef: ConstPtr): Boolean =
    ProxyJniBridge.v8ProxyV8ProxyIsRevoked(thisRef.rawAddress)

public actual fun v8ProxyRevoke(thisRef: ConstPtr) {
    ProxyJniBridge.v8ProxyV8ProxyRevoke(thisRef.rawAddress)
}
