@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

private object DataJniBridge {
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
        val stream = DataJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8DataV8DataEq(thisRef: Long, other: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsBigInt(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsBoolean(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsContext(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsFixedArray(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsFunctionTemplate(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsModule(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsModuleRequest(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsName(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsNumber(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsObjectTemplate(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsPrimitive(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsPrivate(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsString(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsSymbol(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8DataIsValue(thisRef: Long): Boolean

    @JvmStatic
    external fun v8DataV8ValueSameValue(thisRef: Long, other: Long): Boolean

    @JvmStatic
    external fun v8DataV8ValueStrictEquals(thisRef: Long, other: Long): Boolean
}

public actual fun v8DataEq(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataEq(thisRef.rawAddress, other.rawAddress)

public actual fun v8DataIsBigInt(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsBigInt(thisRef.rawAddress)

public actual fun v8DataIsBoolean(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsBoolean(thisRef.rawAddress)

public actual fun v8DataIsContext(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsContext(thisRef.rawAddress)

public actual fun v8DataIsFixedArray(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsFixedArray(thisRef.rawAddress)

public actual fun v8DataIsFunctionTemplate(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsFunctionTemplate(thisRef.rawAddress)

public actual fun v8DataIsModule(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsModule(thisRef.rawAddress)

public actual fun v8DataIsModuleRequest(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsModuleRequest(thisRef.rawAddress)

public actual fun v8DataIsName(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsName(thisRef.rawAddress)

public actual fun v8DataIsNumber(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsNumber(thisRef.rawAddress)

public actual fun v8DataIsObjectTemplate(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsObjectTemplate(thisRef.rawAddress)

public actual fun v8DataIsPrimitive(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsPrimitive(thisRef.rawAddress)

public actual fun v8DataIsPrivate(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsPrivate(thisRef.rawAddress)

public actual fun v8DataIsString(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsString(thisRef.rawAddress)

public actual fun v8DataIsSymbol(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsSymbol(thisRef.rawAddress)

public actual fun v8DataIsValue(thisRef: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8DataIsValue(thisRef.rawAddress)

public actual fun v8ValueSameValue(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8ValueSameValue(thisRef.rawAddress, other.rawAddress)

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean =
    DataJniBridge.v8DataV8ValueStrictEquals(thisRef.rawAddress, other.rawAddress)
