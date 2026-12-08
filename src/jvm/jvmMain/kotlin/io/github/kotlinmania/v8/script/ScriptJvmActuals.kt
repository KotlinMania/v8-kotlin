@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.script

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object ScriptJniBridge {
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
        val stream = ScriptJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ScriptV8ScriptCompile(context: Long, source: Long, origin: Long): Long

    @JvmStatic
    external fun v8ScriptV8ScriptGetUnboundScript(script: Long): Long

    @JvmStatic
    external fun v8ScriptV8ScriptRun(script: Long, context: Long): Long

    @JvmStatic
    external fun v8ScriptV8ScriptOriginConstruct(buf: Long, resourceName: Long, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: Long, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: Long)

    @JvmStatic
    external fun v8ScriptV8ScriptOriginScriptId(origin: Long): Int

    @JvmStatic
    external fun v8ScriptV8ScriptOriginResourceName(origin: Long): Long

    @JvmStatic
    external fun v8ScriptV8ScriptOriginSourceMapUrl(origin: Long): Long
}

public actual fun v8ScriptCompile(context: ConstPtr, source: ConstPtr, origin: ConstPtr): ConstPtr =
    ConstPtr(ScriptJniBridge.v8ScriptV8ScriptCompile(context.rawAddress, source.rawAddress, origin.rawAddress))

public actual fun v8ScriptGetUnboundScript(script: ConstPtr): ConstPtr =
    ConstPtr(ScriptJniBridge.v8ScriptV8ScriptGetUnboundScript(script.rawAddress))

public actual fun v8ScriptRun(script: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ScriptJniBridge.v8ScriptV8ScriptRun(script.rawAddress, context.rawAddress))

public actual fun v8ScriptOriginConstruct(buf: MutPtr, resourceName: ConstPtr, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: ConstPtr, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: ConstPtr) {
    ScriptJniBridge.v8ScriptV8ScriptOriginConstruct(buf.rawAddress, resourceName.rawAddress, resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.rawAddress, resourceIsOpaque, isWasm, isModule, hostDefinedOptions.rawAddress)
}

public actual fun v8ScriptOriginScriptId(origin: ConstPtr): Int =
    ScriptJniBridge.v8ScriptV8ScriptOriginScriptId(origin.rawAddress)

public actual fun v8ScriptOriginResourceName(origin: ConstPtr): ConstPtr =
    ConstPtr(ScriptJniBridge.v8ScriptV8ScriptOriginResourceName(origin.rawAddress))

public actual fun v8ScriptOriginSourceMapUrl(origin: ConstPtr): ConstPtr =
    ConstPtr(ScriptJniBridge.v8ScriptV8ScriptOriginSourceMapUrl(origin.rawAddress))
