@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.primitivearray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object PrimitiveArrayJniBridge {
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
        val stream = PrimitiveArrayJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8PrimitiveArrayV8PrimitiveArrayNew(isolate: Long, length: Int): Long

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArrayLength(thisRef: Long): Int

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArraySet(thisRef: Long, isolate: Long, index: Int, item: Long)

    @JvmStatic
    external fun v8PrimitiveArrayV8PrimitiveArrayGet(thisRef: Long, isolate: Long, index: Int): Long
}

public actual fun v8PrimitiveArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    ConstPtr(PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArrayNew(isolate.rawAddress, length))

public actual fun v8PrimitiveArrayLength(thisRef: ConstPtr): Int =
    PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArrayLength(thisRef.rawAddress)

public actual fun v8PrimitiveArraySet(thisRef: ConstPtr, isolate: MutPtr, index: Int, item: ConstPtr) {
    PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArraySet(thisRef.rawAddress, isolate.rawAddress, index, item.rawAddress)
}

public actual fun v8PrimitiveArrayGet(thisRef: ConstPtr, isolate: MutPtr, index: Int): ConstPtr =
    ConstPtr(PrimitiveArrayJniBridge.v8PrimitiveArrayV8PrimitiveArrayGet(thisRef.rawAddress, isolate.rawAddress, index))
