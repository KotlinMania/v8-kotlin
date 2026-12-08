@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object FunctionJniBridge {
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
        val stream = FunctionJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8FunctionV8FunctionNew(context: Long, callback: Long, dataOrNull: Long, length: Int, constructorBehavior: Int, sideEffectType: Int): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCall(thisRef: Long, context: Long, recv: Long, argc: Int, argv: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionNewInstance(thisRef: Long, context: Long, argc: Int, argv: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionGetName(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionSetName(thisRef: Long, name: Long)

    @JvmStatic
    external fun v8FunctionV8FunctionGetScriptColumnNumber(thisRef: Long): Int

    @JvmStatic
    external fun v8FunctionV8FunctionGetScriptLineNumber(thisRef: Long): Int

    @JvmStatic
    external fun v8FunctionV8FunctionScriptId(thisRef: Long): Int

    @JvmStatic
    external fun v8FunctionV8FunctionGetScriptOrigin(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCreateCodeCache(script: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoGetIsolate(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoData(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoThis(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoNewTarget(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoIsConstructCall(thisRef: Long): Boolean

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoGet(thisRef: Long, index: Int): Long

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoLength(thisRef: Long): Int

    @JvmStatic
    external fun v8FunctionV8FunctionCallbackInfoGetReturnValue(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8PropertyCallbackInfoGetIsolate(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8PropertyCallbackInfoData(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8PropertyCallbackInfoHolder(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8PropertyCallbackInfoGetReturnValue(thisRef: Long): Long

    @JvmStatic
    external fun v8FunctionV8PropertyCallbackInfoShouldThrowOnError(thisRef: Long): Boolean

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSet(thisRef: Long, value: Long)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetBool(thisRef: Long, value: Boolean)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetInt32(thisRef: Long, value: Int)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetUint32(thisRef: Long, value: Int)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetDouble(thisRef: Long, value: Double)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetNull(thisRef: Long)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetUndefined(thisRef: Long)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueSetEmptyString(thisRef: Long)

    @JvmStatic
    external fun v8FunctionV8ReturnValueValueGet(thisRef: Long): Long
}

public actual fun v8FunctionNew(context: ConstPtr, callback: FunctionCallback, dataOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionNew(context.rawAddress, 0L, dataOrNull.rawAddress, length, constructorBehavior.toInt(), sideEffectType.toInt()))

public actual fun v8FunctionCall(thisRef: ConstPtr, context: ConstPtr, recv: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionCall(thisRef.rawAddress, context.rawAddress, recv.rawAddress, argc, argv.rawAddress))

public actual fun v8FunctionNewInstance(thisRef: ConstPtr, context: ConstPtr, argc: Int, argv: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionNewInstance(thisRef.rawAddress, context.rawAddress, argc, argv.rawAddress))

public actual fun v8FunctionGetName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionGetName(thisRef.rawAddress))

public actual fun v8FunctionSetName(thisRef: ConstPtr, name: ConstPtr) {
    FunctionJniBridge.v8FunctionV8FunctionSetName(thisRef.rawAddress, name.rawAddress)
}

public actual fun v8FunctionGetScriptColumnNumber(thisRef: ConstPtr): Int =
    FunctionJniBridge.v8FunctionV8FunctionGetScriptColumnNumber(thisRef.rawAddress)

public actual fun v8FunctionGetScriptLineNumber(thisRef: ConstPtr): Int =
    FunctionJniBridge.v8FunctionV8FunctionGetScriptLineNumber(thisRef.rawAddress)

public actual fun v8FunctionScriptId(thisRef: ConstPtr): Int =
    FunctionJniBridge.v8FunctionV8FunctionScriptId(thisRef.rawAddress)

public actual fun v8FunctionGetScriptOrigin(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionGetScriptOrigin(thisRef.rawAddress))

public actual fun v8FunctionCreateCodeCache(script: ConstPtr): MutPtr =
    MutPtr(FunctionJniBridge.v8FunctionV8FunctionCreateCodeCache(script.rawAddress))

public actual fun v8FunctionCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(FunctionJniBridge.v8FunctionV8FunctionCallbackInfoGetIsolate(thisRef.rawAddress))

public actual fun v8FunctionCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionCallbackInfoData(thisRef.rawAddress))

public actual fun v8FunctionCallbackInfoThis(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionCallbackInfoThis(thisRef.rawAddress))

public actual fun v8FunctionCallbackInfoNewTarget(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionCallbackInfoNewTarget(thisRef.rawAddress))

public actual fun v8FunctionCallbackInfoIsConstructCall(thisRef: ConstPtr): Boolean =
    FunctionJniBridge.v8FunctionV8FunctionCallbackInfoIsConstructCall(thisRef.rawAddress)

public actual fun v8FunctionCallbackInfoGet(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8FunctionCallbackInfoGet(thisRef.rawAddress, index))

public actual fun v8FunctionCallbackInfoLength(thisRef: ConstPtr): Int =
    FunctionJniBridge.v8FunctionV8FunctionCallbackInfoLength(thisRef.rawAddress)

public actual fun v8FunctionCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    FunctionJniBridge.v8FunctionV8FunctionCallbackInfoGetReturnValue(thisRef.rawAddress).toULong()

public actual fun v8PropertyCallbackInfoGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(FunctionJniBridge.v8FunctionV8PropertyCallbackInfoGetIsolate(thisRef.rawAddress))

public actual fun v8PropertyCallbackInfoData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8PropertyCallbackInfoData(thisRef.rawAddress))

public actual fun v8PropertyCallbackInfoHolder(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8PropertyCallbackInfoHolder(thisRef.rawAddress))

public actual fun v8PropertyCallbackInfoGetReturnValue(thisRef: ConstPtr): ULong =
    FunctionJniBridge.v8FunctionV8PropertyCallbackInfoGetReturnValue(thisRef.rawAddress).toULong()

public actual fun v8PropertyCallbackInfoShouldThrowOnError(thisRef: ConstPtr): Boolean =
    FunctionJniBridge.v8FunctionV8PropertyCallbackInfoShouldThrowOnError(thisRef.rawAddress)

public actual fun v8ReturnValueValueSet(thisRef: MutPtr, value: ConstPtr) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSet(thisRef.rawAddress, value.rawAddress)
}

public actual fun v8ReturnValueValueSetBool(thisRef: MutPtr, value: Boolean) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetBool(thisRef.rawAddress, value)
}

public actual fun v8ReturnValueValueSetInt32(thisRef: MutPtr, value: Int) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetInt32(thisRef.rawAddress, value)
}

public actual fun v8ReturnValueValueSetUint32(thisRef: MutPtr, value: UInt) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetUint32(thisRef.rawAddress, value.toInt())
}

public actual fun v8ReturnValueValueSetDouble(thisRef: MutPtr, value: Double) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetDouble(thisRef.rawAddress, value)
}

public actual fun v8ReturnValueValueSetNull(thisRef: MutPtr) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetNull(thisRef.rawAddress)
}

public actual fun v8ReturnValueValueSetUndefined(thisRef: MutPtr) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetUndefined(thisRef.rawAddress)
}

public actual fun v8ReturnValueValueSetEmptyString(thisRef: MutPtr) {
    FunctionJniBridge.v8FunctionV8ReturnValueValueSetEmptyString(thisRef.rawAddress)
}

public actual fun v8ReturnValueValueGet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(FunctionJniBridge.v8FunctionV8ReturnValueValueGet(thisRef.rawAddress))
