@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr

private object ArrayBufferJniBridge {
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
        val stream = ArrayBufferJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator(): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferAllocatorDelete(thisRef: Long)

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferNewWithByteLength(isolate: Long, byteLength: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferNewWithBackingStore(isolate: Long, backingStore: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferSetDetachKey(thisRef: Long, key: Long)

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferData(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferIsDetachable(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferWasDetached(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferByteLength(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(isolate: Long, byteLength: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferNewBackingStoreWithData(data: Long, byteLength: Long, deleter: Long, deleterData: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8BackingStoreData(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8BackingStoreByteLength(thisRef: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8BackingStoreIsShared(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ArrayBufferV8BackingStoreDelete(thisRef: Long)

    @JvmStatic
    external fun v8ArrayBufferV8DataViewNew(arraybuffer: Long, byteOffset: Long, length: Long): Long

    @JvmStatic
    external fun v8ArrayBufferStdSharedPtrV8BackingStoreGet(ptr: Long): Long

    @JvmStatic
    external fun v8ArrayBufferStdSharedPtrV8BackingStoreReset(ptr: Long)

    @JvmStatic
    external fun v8ArrayBufferStdSharedPtrV8BackingStoreUseCount(ptr: Long): Long

    @JvmStatic
    external fun v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(ptr: Long): Long

    @JvmStatic
    external fun v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(ptr: Long)

    @JvmStatic
    external fun v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: Long): Long

    @JvmStatic
    external fun v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(handle: Long, vtable: Long): Long
}

public actual fun v8ArrayBufferAllocatorNewDefaultAllocator(): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator())

public actual fun v8ArrayBufferAllocatorDelete(thisRef: MutPtr) {
    ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferAllocatorDelete(thisRef.rawAddress)
}

public actual fun v8ArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    ConstPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferNewWithByteLength(isolate.rawAddress, byteLength.toLong()))

public actual fun v8ArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    ConstPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferNewWithBackingStore(isolate.rawAddress, backingStore.rawAddress))

public actual fun v8ArrayBufferDetach(thisRef: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ArrayBufferSetDetachKey(thisRef: ConstPtr, key: ConstPtr) {
    ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferSetDetachKey(thisRef.rawAddress, key.rawAddress)
}

public actual fun v8ArrayBufferData(thisRef: ConstPtr): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferData(thisRef.rawAddress))

public actual fun v8ArrayBufferIsDetachable(thisRef: ConstPtr): Boolean =
    ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferIsDetachable(thisRef.rawAddress)

public actual fun v8ArrayBufferWasDetached(thisRef: ConstPtr): Boolean =
    ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferWasDetached(thisRef.rawAddress)

public actual fun v8ArrayBufferByteLength(thisRef: ConstPtr): ULong =
    ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferByteLength(thisRef.rawAddress).toULong()

public actual fun v8ArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    null as SharedRef<BackingStore>

public actual fun v8ArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress, byteLength.toLong()))

public actual fun v8ArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferNewBackingStoreWithData(data.rawAddress, byteLength.toLong(), 0L, deleterData.rawAddress))

public actual fun v8BackingStoreData(thisRef: ConstPtr): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferV8BackingStoreData(thisRef.rawAddress))

public actual fun v8BackingStoreByteLength(thisRef: ConstPtr): ULong =
    ArrayBufferJniBridge.v8ArrayBufferV8BackingStoreByteLength(thisRef.rawAddress).toULong()

public actual fun v8BackingStoreIsShared(thisRef: ConstPtr): Boolean =
    ArrayBufferJniBridge.v8ArrayBufferV8BackingStoreIsShared(thisRef.rawAddress)

public actual fun v8BackingStoreIsResizableByUserJavaScript(thisRef: ConstPtr): Boolean =
    ArrayBufferJniBridge.v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(thisRef.rawAddress)

public actual fun v8BackingStoreDelete(thisRef: MutPtr) {
    ArrayBufferJniBridge.v8ArrayBufferV8BackingStoreDelete(thisRef.rawAddress)
}

public actual fun v8DataViewNew(arraybuffer: ConstPtr, byteOffset: ULong, length: ULong): ConstPtr =
    ConstPtr(ArrayBufferJniBridge.v8ArrayBufferV8DataViewNew(arraybuffer.rawAddress, byteOffset.toLong(), length.toLong()))

public actual fun stdSharedPtrV8BackingStoreCopy(ptr: ConstPtr): SharedPtrBase<BackingStore> =
    null as SharedPtrBase<BackingStore>

public actual fun stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore> =
    null as SharedPtrBase<BackingStore>

public actual fun stdSharedPtrV8BackingStoreGet(ptr: ConstPtr): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferStdSharedPtrV8BackingStoreGet(ptr.rawAddress))

public actual fun stdSharedPtrV8BackingStoreReset(ptr: MutPtr) {
    ArrayBufferJniBridge.v8ArrayBufferStdSharedPtrV8BackingStoreReset(ptr.rawAddress)
}

public actual fun stdSharedPtrV8BackingStoreUseCount(ptr: ConstPtr): Long =
    ArrayBufferJniBridge.v8ArrayBufferStdSharedPtrV8BackingStoreUseCount(ptr.rawAddress)

public actual fun stdSharedPtrV8ArrayBufferAllocatorCopy(ptr: ConstPtr): SharedPtrBase<Allocator> =
    null as SharedPtrBase<Allocator>

public actual fun stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator> =
    null as SharedPtrBase<Allocator>

public actual fun stdSharedPtrV8ArrayBufferAllocatorGet(ptr: ConstPtr): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(ptr.rawAddress))

public actual fun stdSharedPtrV8ArrayBufferAllocatorReset(ptr: MutPtr) {
    ArrayBufferJniBridge.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(ptr.rawAddress)
}

public actual fun stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: ConstPtr): Long =
    ArrayBufferJniBridge.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(ptr.rawAddress)

public actual fun v8ArrayBufferAllocatorNewRustAllocator(handle: ConstPtr, vtable: ConstPtr): MutPtr =
    MutPtr(ArrayBufferJniBridge.v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(handle.rawAddress, vtable.rawAddress))
