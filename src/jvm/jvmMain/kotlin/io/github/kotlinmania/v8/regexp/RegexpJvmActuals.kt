@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.regexp

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object RegexpJniBridge {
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
        val stream = RegexpJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8RegexpV8RegExpExec(thisRef: Long, context: Long, subject: Long): Long

    @JvmStatic
    external fun v8RegexpV8RegExpGetSource(thisRef: Long): Long
}

public actual fun v8RegExpNew(context: ConstPtr, pattern: ConstPtr, flags: RegExpCreationFlags): ConstPtr =
    ConstPtr(0L)

public actual fun v8RegExpExec(thisRef: ConstPtr, context: ConstPtr, subject: ConstPtr): ConstPtr =
    ConstPtr(RegexpJniBridge.v8RegexpV8RegExpExec(thisRef.rawAddress, context.rawAddress, subject.rawAddress))

public actual fun v8RegExpGetSource(thisRef: ConstPtr): ConstPtr =
    ConstPtr(RegexpJniBridge.v8RegexpV8RegExpGetSource(thisRef.rawAddress))
