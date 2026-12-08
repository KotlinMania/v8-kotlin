@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.value

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object ValueJniBridge {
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
        val stream = ValueJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ValueV8ValueIsUndefined(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsNull(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsNullOrUndefined(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsTrue(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsFalse(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsName(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsString(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsSymbol(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsFunction(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsArray(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsBigInt(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsBoolean(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsNumber(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsExternal(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsInt32(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsUint32(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsDate(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsArgumentsObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsBigIntObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsBooleanObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsNumberObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsStringObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsSymbolObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsNativeError(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsRegExp(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsAsyncFunction(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsGeneratorFunction(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsGeneratorObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsPromise(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsMap(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsSet(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsMapIterator(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsSetIterator(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsSetGeneratorObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsWeakMap(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsWeakSet(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsArrayBuffer(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsArrayBufferView(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsTypedArray(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsUint8Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsUint8ClampedArray(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsInt8Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsUint16Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsInt16Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsUint32Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsInt32Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsFloat16Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsFloat32Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsFloat64Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsBigInt64Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsBigUint64Array(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsDataView(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsSharedArrayBuffer(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsProxy(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsWasmMemoryObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsWasmModuleObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueIsModuleNamespaceObject(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueStrictEquals(thisRef: Long, that: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueSameValue(thisRef: Long, that: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueInstanceOf(thisRef: Long, context: Long, obj: Long, out: Long)

    @JvmStatic
    external fun v8ValueV8ValueToBigInt(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToNumber(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToString(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToDetailString(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToObject(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToInteger(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToUint32(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToInt32(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueToBoolean(thisRef: Long, isolate: Long): Long

    @JvmStatic
    external fun v8ValueV8ValueNumberValue(thisRef: Long, context: Long, out: Long)

    @JvmStatic
    external fun v8ValueV8ValueIntegerValue(thisRef: Long, context: Long, out: Long)

    @JvmStatic
    external fun v8ValueV8ValueUint32Value(thisRef: Long, context: Long, out: Long)

    @JvmStatic
    external fun v8ValueV8ValueInt32Value(thisRef: Long, context: Long, out: Long)

    @JvmStatic
    external fun v8ValueV8ValueBooleanValue(thisRef: Long, isolate: Long): Boolean

    @JvmStatic
    external fun v8ValueV8ValueGetHash(thisRef: Long): Int

    @JvmStatic
    external fun v8ValueV8ValueTypeOf(thisRef: Long, isolate: Long): Long
}

public actual fun v8ValueIsUndefined(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsUndefined(thisRef.rawAddress)

public actual fun v8ValueIsNull(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsNull(thisRef.rawAddress)

public actual fun v8ValueIsNullOrUndefined(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsNullOrUndefined(thisRef.rawAddress)

public actual fun v8ValueIsTrue(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsTrue(thisRef.rawAddress)

public actual fun v8ValueIsFalse(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsFalse(thisRef.rawAddress)

public actual fun v8ValueIsName(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsName(thisRef.rawAddress)

public actual fun v8ValueIsString(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsString(thisRef.rawAddress)

public actual fun v8ValueIsSymbol(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsSymbol(thisRef.rawAddress)

public actual fun v8ValueIsFunction(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsFunction(thisRef.rawAddress)

public actual fun v8ValueIsArray(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsArray(thisRef.rawAddress)

public actual fun v8ValueIsObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsObject(thisRef.rawAddress)

public actual fun v8ValueIsBigInt(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsBigInt(thisRef.rawAddress)

public actual fun v8ValueIsBoolean(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsBoolean(thisRef.rawAddress)

public actual fun v8ValueIsNumber(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsNumber(thisRef.rawAddress)

public actual fun v8ValueIsExternal(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsExternal(thisRef.rawAddress)

public actual fun v8ValueIsInt32(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsInt32(thisRef.rawAddress)

public actual fun v8ValueIsUint32(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsUint32(thisRef.rawAddress)

public actual fun v8ValueIsDate(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsDate(thisRef.rawAddress)

public actual fun v8ValueIsArgumentsObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsArgumentsObject(thisRef.rawAddress)

public actual fun v8ValueIsBigIntObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsBigIntObject(thisRef.rawAddress)

public actual fun v8ValueIsBooleanObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsBooleanObject(thisRef.rawAddress)

public actual fun v8ValueIsNumberObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsNumberObject(thisRef.rawAddress)

public actual fun v8ValueIsStringObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsStringObject(thisRef.rawAddress)

public actual fun v8ValueIsSymbolObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsSymbolObject(thisRef.rawAddress)

public actual fun v8ValueIsNativeError(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsNativeError(thisRef.rawAddress)

public actual fun v8ValueIsRegExp(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsRegExp(thisRef.rawAddress)

public actual fun v8ValueIsAsyncFunction(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsAsyncFunction(thisRef.rawAddress)

public actual fun v8ValueIsGeneratorFunction(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsGeneratorFunction(thisRef.rawAddress)

public actual fun v8ValueIsGeneratorObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsGeneratorObject(thisRef.rawAddress)

public actual fun v8ValueIsPromise(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsPromise(thisRef.rawAddress)

public actual fun v8ValueIsMap(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsMap(thisRef.rawAddress)

public actual fun v8ValueIsSet(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsSet(thisRef.rawAddress)

public actual fun v8ValueIsMapIterator(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsMapIterator(thisRef.rawAddress)

public actual fun v8ValueIsSetIterator(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsSetIterator(thisRef.rawAddress)

public actual fun v8ValueIsSetGeneratorObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsSetGeneratorObject(thisRef.rawAddress)

public actual fun v8ValueIsWeakMap(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsWeakMap(thisRef.rawAddress)

public actual fun v8ValueIsWeakSet(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsWeakSet(thisRef.rawAddress)

public actual fun v8ValueIsArrayBuffer(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsArrayBuffer(thisRef.rawAddress)

public actual fun v8ValueIsArrayBufferView(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsArrayBufferView(thisRef.rawAddress)

public actual fun v8ValueIsTypedArray(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsTypedArray(thisRef.rawAddress)

public actual fun v8ValueIsUint8Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsUint8Array(thisRef.rawAddress)

public actual fun v8ValueIsUint8ClampedArray(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsUint8ClampedArray(thisRef.rawAddress)

public actual fun v8ValueIsInt8Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsInt8Array(thisRef.rawAddress)

public actual fun v8ValueIsUint16Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsUint16Array(thisRef.rawAddress)

public actual fun v8ValueIsInt16Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsInt16Array(thisRef.rawAddress)

public actual fun v8ValueIsUint32Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsUint32Array(thisRef.rawAddress)

public actual fun v8ValueIsInt32Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsInt32Array(thisRef.rawAddress)

public actual fun v8ValueIsFloat16Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsFloat16Array(thisRef.rawAddress)

public actual fun v8ValueIsFloat32Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsFloat32Array(thisRef.rawAddress)

public actual fun v8ValueIsFloat64Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsFloat64Array(thisRef.rawAddress)

public actual fun v8ValueIsBigInt64Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsBigInt64Array(thisRef.rawAddress)

public actual fun v8ValueIsBigUint64Array(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsBigUint64Array(thisRef.rawAddress)

public actual fun v8ValueIsDataView(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsDataView(thisRef.rawAddress)

public actual fun v8ValueIsSharedArrayBuffer(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsSharedArrayBuffer(thisRef.rawAddress)

public actual fun v8ValueIsProxy(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsProxy(thisRef.rawAddress)

public actual fun v8ValueIsWasmMemoryObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsWasmMemoryObject(thisRef.rawAddress)

public actual fun v8ValueIsWasmModuleObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsWasmModuleObject(thisRef.rawAddress)

public actual fun v8ValueIsModuleNamespaceObject(thisRef: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueIsModuleNamespaceObject(thisRef.rawAddress)

public actual fun v8ValueStrictEquals(thisRef: ConstPtr, that: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueStrictEquals(thisRef.rawAddress, that.rawAddress)

public actual fun v8ValueSameValue(thisRef: ConstPtr, that: ConstPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueSameValue(thisRef.rawAddress, that.rawAddress)

public actual fun v8ValueInstanceOf(thisRef: ConstPtr, context: ConstPtr, obj: ConstPtr, out: MutPtr) {
    ValueJniBridge.v8ValueV8ValueInstanceOf(thisRef.rawAddress, context.rawAddress, obj.rawAddress, out.rawAddress)
}

public actual fun v8ValueToBigInt(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToBigInt(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToNumber(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToNumber(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToString(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToDetailString(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToDetailString(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToObject(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToObject(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToInteger(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToInteger(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToUint32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToUint32(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToInt32(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToInt32(thisRef.rawAddress, context.rawAddress))

public actual fun v8ValueToBoolean(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueToBoolean(thisRef.rawAddress, isolate.rawAddress))

public actual fun v8ValueNumberValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    ValueJniBridge.v8ValueV8ValueNumberValue(thisRef.rawAddress, context.rawAddress, out.rawAddress)
}

public actual fun v8ValueIntegerValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    ValueJniBridge.v8ValueV8ValueIntegerValue(thisRef.rawAddress, context.rawAddress, out.rawAddress)
}

public actual fun v8ValueUint32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    ValueJniBridge.v8ValueV8ValueUint32Value(thisRef.rawAddress, context.rawAddress, out.rawAddress)
}

public actual fun v8ValueInt32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr) {
    ValueJniBridge.v8ValueV8ValueInt32Value(thisRef.rawAddress, context.rawAddress, out.rawAddress)
}

public actual fun v8ValueBooleanValue(thisRef: ConstPtr, isolate: MutPtr): Boolean =
    ValueJniBridge.v8ValueV8ValueBooleanValue(thisRef.rawAddress, isolate.rawAddress)

public actual fun v8ValueGetHash(thisRef: ConstPtr): UInt =
    ValueJniBridge.v8ValueV8ValueGetHash(thisRef.rawAddress).toUInt()

public actual fun v8ValueTypeOf(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(ValueJniBridge.v8ValueV8ValueTypeOf(thisRef.rawAddress, isolate.rawAddress))
