@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.arraybufferview

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.MemorySpanT

private object ArrayBufferViewJniBridge {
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
        val stream = ArrayBufferViewJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef: Long, dest: Long, byteLength: Int): Long
}

public actual fun v8ArrayBufferViewBuffer(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewBuffer(thisRef.rawAddress))

public actual fun v8ArrayBufferViewBufferData(thisRef: ConstPtr): MutPtr =
    MutPtr(ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewBufferData(thisRef.rawAddress))

public actual fun v8ArrayBufferViewByteLength(thisRef: ConstPtr): ULong =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewByteLength(thisRef.rawAddress).toULong()

public actual fun v8ArrayBufferViewByteOffset(thisRef: ConstPtr): ULong =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewByteOffset(thisRef.rawAddress).toULong()

public actual fun v8ArrayBufferViewHasBuffer(thisRef: ConstPtr): Boolean =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewHasBuffer(thisRef.rawAddress)

public actual fun v8ArrayBufferViewCopyContents(thisRef: ConstPtr, dest: MutPtr, byteLength: Int): ULong =
    ArrayBufferViewJniBridge.v8ArrayBufferViewV8ArrayBufferViewCopyContents(thisRef.rawAddress, dest.rawAddress, byteLength).toULong()

public actual fun v8ArrayBufferViewGetContents(thisRef: ConstPtr, storage: MemorySpanT): MemorySpanT =
    null as MemorySpanT
