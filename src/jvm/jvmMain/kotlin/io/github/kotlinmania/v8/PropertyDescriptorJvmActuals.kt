@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object PropertyDescriptorJniBridge {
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
        val stream = PropertyDescriptorJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8PropertyDescriptorV8PropertyDescriptorConstruct(out: Long)

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorConstructValue(thisRef: Long, value: Long)

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(thisRef: Long, value: Long, writable: Boolean)

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorConstructGetSet(thisRef: Long, get: Long, set: Long)

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorDestruct(thisRef: Long)

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorConfigurable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorEnumerable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorWritable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorValue(thisRef: Long): Long

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorGet(thisRef: Long): Long

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorSet(thisRef: Long): Long

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorHasConfigurable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorHasEnumerable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorHasWritable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorHasValue(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorHasGet(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorHasSet(thisRef: Long): Boolean

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorSetEnumerable(thisRef: Long, enumerable: Boolean)

    @JvmStatic
    external fun v8PropertyDescriptorV8PropertyDescriptorSetConfigurable(thisRef: Long, configurable: Boolean)
}

public actual fun v8PropertyDescriptorConstruct(out: MutPtr) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorConstruct(out.rawAddress)
}

public actual fun v8PropertyDescriptorConstructValue(thisRef: ConstPtr, value: ConstPtr) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorConstructValue(thisRef.rawAddress, value.rawAddress)
}

public actual fun v8PropertyDescriptorConstructValueWritable(thisRef: ConstPtr, value: ConstPtr, writable: Boolean) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(thisRef.rawAddress, value.rawAddress, writable)
}

public actual fun v8PropertyDescriptorConstructGetSet(thisRef: ConstPtr, get: ConstPtr, set: ConstPtr) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorConstructGetSet(thisRef.rawAddress, get.rawAddress, set.rawAddress)
}

public actual fun v8PropertyDescriptorDestruct(thisRef: MutPtr) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorDestruct(thisRef.rawAddress)
}

public actual fun v8PropertyDescriptorConfigurable(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorConfigurable(thisRef.rawAddress)

public actual fun v8PropertyDescriptorEnumerable(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorEnumerable(thisRef.rawAddress)

public actual fun v8PropertyDescriptorWritable(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorWritable(thisRef.rawAddress)

public actual fun v8PropertyDescriptorValue(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorValue(thisRef.rawAddress))

public actual fun v8PropertyDescriptorGet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorGet(thisRef.rawAddress))

public actual fun v8PropertyDescriptorSet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorSet(thisRef.rawAddress))

public actual fun v8PropertyDescriptorHasConfigurable(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorHasConfigurable(thisRef.rawAddress)

public actual fun v8PropertyDescriptorHasEnumerable(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorHasEnumerable(thisRef.rawAddress)

public actual fun v8PropertyDescriptorHasWritable(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorHasWritable(thisRef.rawAddress)

public actual fun v8PropertyDescriptorHasValue(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorHasValue(thisRef.rawAddress)

public actual fun v8PropertyDescriptorHasGet(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorHasGet(thisRef.rawAddress)

public actual fun v8PropertyDescriptorHasSet(thisRef: ConstPtr): Boolean =
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorHasSet(thisRef.rawAddress)

public actual fun v8PropertyDescriptorSetEnumerable(thisRef: MutPtr, enumerable: Boolean) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorSetEnumerable(thisRef.rawAddress, enumerable)
}

public actual fun v8PropertyDescriptorSetConfigurable(thisRef: MutPtr, configurable: Boolean) {
    PropertyDescriptorJniBridge.v8PropertyDescriptorV8PropertyDescriptorSetConfigurable(thisRef.rawAddress, configurable)
}
