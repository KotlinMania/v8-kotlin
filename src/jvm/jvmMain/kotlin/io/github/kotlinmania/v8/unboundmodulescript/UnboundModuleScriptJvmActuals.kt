@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.unboundmodulescript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object UnboundModuleScriptJniBridge {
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
        val stream = UnboundModuleScriptJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache(script: Long): Long

    @JvmStatic
    external fun v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl(script: Long): Long

    @JvmStatic
    external fun v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl(script: Long): Long
}

public actual fun v8UnboundModuleScriptCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(UnboundModuleScriptJniBridge.v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache(script.rawAddress))

public actual fun v8UnboundModuleScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundModuleScriptJniBridge.v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl(script.rawAddress))

public actual fun v8UnboundModuleScriptGetSourceUrl(script: ConstPtr): ConstPtr =
    ConstPtr(UnboundModuleScriptJniBridge.v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl(script.rawAddress))
