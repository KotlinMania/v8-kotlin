@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.string

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SizeT

private object StringJniBridge {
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
        val stream = StringJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8StringV8StringEmpty(isolate: Long): Long

    @JvmStatic
    external fun v8StringV8StringNewFromUtf8(isolate: Long, data: Long, newType: Int, length: Int): Long

    @JvmStatic
    external fun v8StringV8StringNewFromOneByte(isolate: Long, data: Long, newType: Int, length: Int): Long

    @JvmStatic
    external fun v8StringV8StringNewFromTwoByte(isolate: Long, data: Long, newType: Int, length: Int): Long

    @JvmStatic
    external fun v8StringV8StringLength(thisRef: Long): Int

    @JvmStatic
    external fun v8StringV8StringUtf8Length(thisRef: Long, isolate: Long): Int

    @JvmStatic
    external fun v8StringV8StringWriteV2(thisRef: Long, isolate: Long, offset: Int, length: Int, buffer: Long, flags: Int)

    @JvmStatic
    external fun v8StringV8StringWriteOneByteV2(thisRef: Long, isolate: Long, offset: Int, length: Int, buffer: Long, flags: Int)

    @JvmStatic
    external fun v8StringV8StringWriteUtf8V2(thisRef: Long, isolate: Long, buffer: Long, capacity: Long, flags: Int, processedCharactersReturn: Long): Int

    @JvmStatic
    external fun v8StringV8StringGetExternalStringResource(thisRef: Long): Long

    @JvmStatic
    external fun v8StringV8StringGetExternalStringResourceBase(thisRef: Long, encoding: Long): Long

    @JvmStatic
    external fun v8StringV8StringNewExternalOneByteConst(isolate: Long, onebyteConst: Long): Long

    @JvmStatic
    external fun v8StringV8StringNewExternalOneByteStatic(isolate: Long, buffer: Long, length: Int): Long

    @JvmStatic
    external fun v8StringV8StringNewExternalOneByte(isolate: Long, buffer: Long, length: Long, free: Long): Long

    @JvmStatic
    external fun v8StringV8StringNewExternalTwoByteStatic(isolate: Long, buffer: Long, length: Int): Long

    @JvmStatic
    external fun v8StringV8StringIsExternal(thisRef: Long): Boolean

    @JvmStatic
    external fun v8StringV8StringIsExternalOneByte(thisRef: Long): Boolean

    @JvmStatic
    external fun v8StringV8StringIsExternalTwoByte(thisRef: Long): Boolean

    @JvmStatic
    external fun v8StringV8StringIsOneByte(thisRef: Long): Boolean

    @JvmStatic
    external fun v8StringV8StringContainsOnlyOneByte(thisRef: Long): Boolean

    @JvmStatic
    external fun v8StringV8ExternalOneByteStringResourceData(thisRef: Long): Long

    @JvmStatic
    external fun v8StringV8ExternalOneByteStringResourceLength(thisRef: Long): Long

    @JvmStatic
    external fun v8StringV8StringValueViewConstruct(buf: Long, isolate: Long, string: Long)

    @JvmStatic
    external fun v8StringV8StringValueViewDestruct(thisRef: Long)

    @JvmStatic
    external fun v8StringV8StringValueViewIsOneByte(thisRef: Long): Boolean

    @JvmStatic
    external fun v8StringV8StringValueViewData(thisRef: Long): Long

    @JvmStatic
    external fun v8StringV8StringValueViewLength(thisRef: Long): Int
}

public actual fun v8StringEmpty(isolate: MutPtr): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringEmpty(isolate.rawAddress))

public actual fun v8StringNewFromUtf8(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewFromUtf8(isolate.rawAddress, data.rawAddress, newType.toInt(), length))

public actual fun v8StringNewFromOneByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewFromOneByte(isolate.rawAddress, data.rawAddress, newType.toInt(), length))

public actual fun v8StringNewFromTwoByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewFromTwoByte(isolate.rawAddress, data.rawAddress, newType.toInt(), length))

public actual fun v8StringLength(thisRef: ConstPtr): Int =
    StringJniBridge.v8StringV8StringLength(thisRef.rawAddress)

public actual fun v8StringUtf8Length(thisRef: ConstPtr, isolate: MutPtr): Int =
    StringJniBridge.v8StringV8StringUtf8Length(thisRef.rawAddress, isolate.rawAddress)

public actual fun v8StringWriteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    StringJniBridge.v8StringV8StringWriteV2(thisRef.rawAddress, isolate.rawAddress, offset.toInt(), length.toInt(), buffer.rawAddress, flags)
}

public actual fun v8StringWriteOneByteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    StringJniBridge.v8StringV8StringWriteOneByteV2(thisRef.rawAddress, isolate.rawAddress, offset.toInt(), length.toInt(), buffer.rawAddress, flags)
}

public actual fun v8StringWriteUtf8V2(thisRef: ConstPtr, isolate: MutPtr, buffer: MutPtr, capacity: SizeT, flags: Int, processedCharactersReturn: MutPtr): Int =
    StringJniBridge.v8StringV8StringWriteUtf8V2(thisRef.rawAddress, isolate.rawAddress, buffer.rawAddress, capacity.toLong(), flags, processedCharactersReturn.rawAddress)

public actual fun v8StringGetExternalStringResource(thisRef: ConstPtr): MutPtr =
    MutPtr(StringJniBridge.v8StringV8StringGetExternalStringResource(thisRef.rawAddress))

public actual fun v8StringGetExternalStringResourceBase(thisRef: ConstPtr, encoding: MutPtr): MutPtr =
    MutPtr(StringJniBridge.v8StringV8StringGetExternalStringResourceBase(thisRef.rawAddress, encoding.rawAddress))

public actual fun v8StringNewExternalOneByteConst(isolate: MutPtr, onebyteConst: ConstPtr): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewExternalOneByteConst(isolate.rawAddress, onebyteConst.rawAddress))

public actual fun v8StringNewExternalOneByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewExternalOneByteStatic(isolate.rawAddress, buffer.rawAddress, length))

public actual fun v8StringNewExternalOneByte(isolate: MutPtr, buffer: MutPtr, length: SizeT, free: V8StringNewExternalOneByteFreeCallback): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewExternalOneByte(isolate.rawAddress, buffer.rawAddress, length.toLong(), 0L))

public actual fun v8StringNewExternalTwoByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringNewExternalTwoByteStatic(isolate.rawAddress, buffer.rawAddress, length))

public actual fun v8StringIsExternal(thisRef: ConstPtr): Boolean =
    StringJniBridge.v8StringV8StringIsExternal(thisRef.rawAddress)

public actual fun v8StringIsExternalOneByte(thisRef: ConstPtr): Boolean =
    StringJniBridge.v8StringV8StringIsExternalOneByte(thisRef.rawAddress)

public actual fun v8StringIsExternalTwoByte(thisRef: ConstPtr): Boolean =
    StringJniBridge.v8StringV8StringIsExternalTwoByte(thisRef.rawAddress)

public actual fun v8StringIsOneByte(thisRef: ConstPtr): Boolean =
    StringJniBridge.v8StringV8StringIsOneByte(thisRef.rawAddress)

public actual fun v8StringContainsOnlyOneByte(thisRef: ConstPtr): Boolean =
    StringJniBridge.v8StringV8StringContainsOnlyOneByte(thisRef.rawAddress)

public actual fun v8ExternalOneByteStringResourceData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8ExternalOneByteStringResourceData(thisRef.rawAddress))

public actual fun v8ExternalOneByteStringResourceLength(thisRef: ConstPtr): SizeT =
    StringJniBridge.v8StringV8ExternalOneByteStringResourceLength(thisRef.rawAddress).toULong()

public actual fun v8StringValueViewConstruct(buf: MutPtr, isolate: MutPtr, string: ConstPtr) {
    StringJniBridge.v8StringV8StringValueViewConstruct(buf.rawAddress, isolate.rawAddress, string.rawAddress)
}

public actual fun v8StringValueViewDestruct(thisRef: MutPtr) {
    StringJniBridge.v8StringV8StringValueViewDestruct(thisRef.rawAddress)
}

public actual fun v8StringValueViewIsOneByte(thisRef: ConstPtr): Boolean =
    StringJniBridge.v8StringV8StringValueViewIsOneByte(thisRef.rawAddress)

public actual fun v8StringValueViewData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(StringJniBridge.v8StringV8StringValueViewData(thisRef.rawAddress))

public actual fun v8StringValueViewLength(thisRef: ConstPtr): Int =
    StringJniBridge.v8StringV8StringValueViewLength(thisRef.rawAddress)
