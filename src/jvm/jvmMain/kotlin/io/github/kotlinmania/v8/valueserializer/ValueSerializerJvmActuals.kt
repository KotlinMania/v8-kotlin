@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valueserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

private object ValueSerializerJniBridge {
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
        val stream = ValueSerializerJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ValueSerializerV8ValueSerializerDelegateConstruct(buf: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerConstruct(buf: Long, isolate: Long, delegate: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerRelease(thisRef: Long, ptr: Long, size: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteHeader(thisRef: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteUint32(thisRef: Long, value: Int)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteUint64(thisRef: Long, value: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteDouble(thisRef: Long, value: Double)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteRawBytes(thisRef: Long, source: Long, length: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: Long, mode: Boolean)
}

public actual fun v8ValueSerializerDelegateConstruct(buf: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerDelegateConstruct(buf.rawAddress)
}

public actual fun v8ValueSerializerConstruct(buf: MutPtr, isolate: MutPtr, delegate: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerConstruct(buf.rawAddress, isolate.rawAddress, delegate.rawAddress)
}

public actual fun v8ValueSerializerDestruct(thisRef: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerDestruct(thisRef.rawAddress)
}

public actual fun v8ValueSerializerRelease(thisRef: MutPtr, ptr: MutPtr, size: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerRelease(thisRef.rawAddress, ptr.rawAddress, size.rawAddress)
}

public actual fun v8ValueSerializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
}

public actual fun v8ValueSerializerWriteHeader(thisRef: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteHeader(thisRef.rawAddress)
}

public actual fun v8ValueSerializerWriteValue(thisRef: MutPtr, context: Local<Context>, value: Local<Value>): MaybeBool =
    null as MaybeBool

public actual fun v8ValueSerializerWriteUint32(thisRef: MutPtr, value: UInt) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteUint32(thisRef.rawAddress, value.toInt())
}

public actual fun v8ValueSerializerWriteUint64(thisRef: MutPtr, value: ULong) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteUint64(thisRef.rawAddress, value.toLong())
}

public actual fun v8ValueSerializerWriteDouble(thisRef: MutPtr, value: Double) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteDouble(thisRef.rawAddress, value)
}

public actual fun v8ValueSerializerWriteRawBytes(thisRef: MutPtr, source: ConstPtr, length: ULong) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteRawBytes(thisRef.rawAddress, source.rawAddress, length.toLong())
}

public actual fun v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: MutPtr, mode: Boolean) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef.rawAddress, mode)
}
