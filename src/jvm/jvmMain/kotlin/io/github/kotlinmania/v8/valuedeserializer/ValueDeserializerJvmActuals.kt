@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valuedeserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

private object ValueDeserializerJniBridge {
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
        val stream = ValueDeserializerJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ValueDeserializerV8ValueDeserializerDelegateConstruct(buf: Long)

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerConstruct(buf: Long, isolate: Long, data: Long, size: Long, delegate: Long)

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(thisRef: Long, supportsLegacyWireFormat: Boolean)

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerReadUint32(thisRef: Long, value: Long): Boolean

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerReadUint64(thisRef: Long, value: Long): Boolean

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerReadDouble(thisRef: Long, value: Long): Boolean

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerReadRawBytes(thisRef: Long, length: Long, data: Long): Boolean

    @JvmStatic
    external fun v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(thisRef: Long): Int
}

public actual fun v8ValueDeserializerDelegateConstruct(buf: MutPtr) {
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerDelegateConstruct(buf.rawAddress)
}

public actual fun v8ValueDeserializerConstruct(buf: MutPtr, isolate: MutPtr, data: ConstPtr, size: ULong, delegate: MutPtr) {
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerConstruct(buf.rawAddress, isolate.rawAddress, data.rawAddress, size.toLong(), delegate.rawAddress)
}

public actual fun v8ValueDeserializerDestruct(thisRef: MutPtr) {
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerDestruct(thisRef.rawAddress)
}

public actual fun v8ValueDeserializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
}

public actual fun v8ValueDeserializerTransferSharedArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<SharedArrayBuffer>) {
}

public actual fun v8ValueDeserializerSetSupportsLegacyWireFormat(thisRef: MutPtr, supportsLegacyWireFormat: Boolean) {
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(thisRef.rawAddress, supportsLegacyWireFormat)
}

public actual fun v8ValueDeserializerReadHeader(thisRef: MutPtr, context: Local<Context>): MaybeBool =
    null as MaybeBool

public actual fun v8ValueDeserializerReadValue(thisRef: MutPtr, context: Local<Context>): ConstPtr =
    ConstPtr(0L)

public actual fun v8ValueDeserializerReadUint32(thisRef: MutPtr, value: MutPtr): Boolean =
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerReadUint32(thisRef.rawAddress, value.rawAddress)

public actual fun v8ValueDeserializerReadUint64(thisRef: MutPtr, value: MutPtr): Boolean =
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerReadUint64(thisRef.rawAddress, value.rawAddress)

public actual fun v8ValueDeserializerReadDouble(thisRef: MutPtr, value: MutPtr): Boolean =
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerReadDouble(thisRef.rawAddress, value.rawAddress)

public actual fun v8ValueDeserializerReadRawBytes(thisRef: MutPtr, length: ULong, data: MutPtr): Boolean =
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerReadRawBytes(thisRef.rawAddress, length.toLong(), data.rawAddress)

public actual fun v8ValueDeserializerGetWireFormatVersion(thisRef: MutPtr): UInt =
    ValueDeserializerJniBridge.v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(thisRef.rawAddress).toUInt()
