@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object ScriptCompilerJniBridge {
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
        val stream = ScriptCompilerJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ScriptCompilerV8ScriptCompilerSourceConstruct(buf: Long, sourceString: Long, origin: Long, cachedData: Long)

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef: Long): Long

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerCachedDataNew(data: Long, length: Int): Long

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef: Long)

    @JvmStatic
    external fun v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag(): Int
}

public actual fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr) {
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerSourceConstruct(buf.rawAddress, sourceString.rawAddress, origin.rawAddress, cachedData.rawAddress)
}

public actual fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr) {
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerSourceDestruct(thisRef.rawAddress)
}

public actual fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(thisRef.rawAddress))

public actual fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr =
    MutPtr(ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerCachedDataNew(data.rawAddress, length))

public actual fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr) {
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerCachedDataDelete(thisRef.rawAddress)
}

public actual fun v8ScriptCompilerCompileModule(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCompile(context: ConstPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCompileFunction(context: ConstPtr, source: MutPtr, argumentsCount: ULong, arguments: ConstPtr, contextExtensionsCount: ULong, contextExtensions: ConstPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCompileUnboundScript(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr =
    ConstPtr(0L)

public actual fun v8ScriptCompilerCachedDataVersionTag(): UInt =
    ScriptCompilerJniBridge.v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag().toUInt()
