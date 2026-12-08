@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.number

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object NumberJniBridge {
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
        val stream = NumberJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8NumberV8NumberNew(isolate: Long, value: Double): Long

    @JvmStatic
    external fun v8NumberV8NumberValue(thisRef: Long): Double

    @JvmStatic
    external fun v8NumberV8IntegerNew(isolate: Long, value: Int): Long

    @JvmStatic
    external fun v8NumberV8IntegerNewFromUnsigned(isolate: Long, value: Int): Long

    @JvmStatic
    external fun v8NumberV8IntegerValue(thisRef: Long): Long

    @JvmStatic
    external fun v8NumberV8Uint32Value(thisRef: Long): Int

    @JvmStatic
    external fun v8NumberV8Int32Value(thisRef: Long): Int
}

public actual fun v8NumberNew(isolate: MutPtr, value: Double): ConstPtr =
    ConstPtr(NumberJniBridge.v8NumberV8NumberNew(isolate.rawAddress, value))

public actual fun v8NumberValue(thisRef: ConstPtr): Double =
    NumberJniBridge.v8NumberV8NumberValue(thisRef.rawAddress)

public actual fun v8IntegerNew(isolate: MutPtr, value: Int): ConstPtr =
    ConstPtr(NumberJniBridge.v8NumberV8IntegerNew(isolate.rawAddress, value))

public actual fun v8IntegerNewFromUnsigned(isolate: MutPtr, value: UInt): ConstPtr =
    ConstPtr(NumberJniBridge.v8NumberV8IntegerNewFromUnsigned(isolate.rawAddress, value.toInt()))

public actual fun v8IntegerValue(thisRef: ConstPtr): Long =
    NumberJniBridge.v8NumberV8IntegerValue(thisRef.rawAddress)

public actual fun v8Uint32Value(thisRef: ConstPtr): UInt =
    NumberJniBridge.v8NumberV8Uint32Value(thisRef.rawAddress).toUInt()

public actual fun v8Int32Value(thisRef: ConstPtr): Int =
    NumberJniBridge.v8NumberV8Int32Value(thisRef.rawAddress)
