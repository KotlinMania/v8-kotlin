@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.sharedarraybuffer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.BackingStore
import io.github.kotlinmania.v8.BackingStoreDeleterCallback
import io.github.kotlinmania.v8.support.SharedRef

private object SharedArrayBufferJniBridge {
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
        val stream = SharedArrayBufferJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate: Long, byteLength: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate: Long, backingStore: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate: Long, byteLength: Long): Long

    @JvmStatic
    external fun v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data: Long, byteLength: Long, deleter: Long, deleterData: Long): Long
}

public actual fun v8SharedArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    ConstPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(isolate.rawAddress, byteLength.toLong()))

public actual fun v8SharedArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    ConstPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(isolate.rawAddress, backingStore.rawAddress))

public actual fun v8SharedArrayBufferByteLength(thisRef: ConstPtr): ULong =
    SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferByteLength(thisRef.rawAddress).toULong()

public actual fun v8SharedArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    null as SharedRef<BackingStore>

public actual fun v8SharedArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    MutPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress, byteLength.toLong()))

public actual fun v8SharedArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    MutPtr(SharedArrayBufferJniBridge.v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(data.rawAddress, byteLength.toLong(), 0L, deleterData.rawAddress))
