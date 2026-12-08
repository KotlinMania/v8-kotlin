@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.context

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object ContextJniBridge {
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
        val stream = ContextJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ContextV8ContextNew(isolate: Long, templ: Long, globalObject: Long, microtaskQueue: Long): Long

    @JvmStatic
    external fun v8ContextV8IsolateGetCurrent(): Long

    @JvmStatic
    external fun v8ContextV8ContextGlobal(thisRef: Long): Long

    @JvmStatic
    external fun v8ContextV8ContextGetExtrasBindingObject(thisRef: Long): Long

    @JvmStatic
    external fun v8ContextV8ContextGetNumberOfEmbedderDataFields(thisRef: Long): Int

    @JvmStatic
    external fun v8ContextV8ContextGetAlignedPointerFromEmbedderData(thisRef: Long, index: Int): Long

    @JvmStatic
    external fun v8ContextV8ContextSetAlignedPointerInEmbedderData(thisRef: Long, index: Int, value: Long)

    @JvmStatic
    external fun v8ContextV8ContextGetEmbedderData(thisRef: Long, index: Int): Long

    @JvmStatic
    external fun v8ContextV8ContextSetEmbedderData(thisRef: Long, index: Int, value: Long)

    @JvmStatic
    external fun v8ContextV8ContextFromSnapshot(isolate: Long, contextSnapshotIndex: Long, globalObject: Long, microtaskQueue: Long): Long

    @JvmStatic
    external fun v8ContextV8ContextGetSecurityToken(thisRef: Long): Long

    @JvmStatic
    external fun v8ContextV8ContextSetSecurityToken(thisRef: Long, value: Long)

    @JvmStatic
    external fun v8ContextV8ContextUseDefaultSecurityToken(thisRef: Long)

    @JvmStatic
    external fun v8ContextV8ContextAllowCodeGenerationFromStrings(thisRef: Long, allow: Boolean)

    @JvmStatic
    external fun v8ContextV8ContextIsCodeGenerationFromStringsAllowed(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ContextV8ContextGetMicrotaskQueue(thisRef: Long): Long

    @JvmStatic
    external fun v8ContextV8ContextSetMicrotaskQueue(thisRef: Long, microtaskQueue: Long)
}

public actual fun v8ContextNew(isolate: MutPtr, templ: ConstPtr, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextNew(isolate.rawAddress, templ.rawAddress, globalObject.rawAddress, microtaskQueue.rawAddress))

public actual fun v8IsolateGetCurrent(): MutPtr =
    MutPtr(ContextJniBridge.v8ContextV8IsolateGetCurrent())

public actual fun v8ContextGlobal(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextGlobal(thisRef.rawAddress))

public actual fun v8ContextGetExtrasBindingObject(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextGetExtrasBindingObject(thisRef.rawAddress))

public actual fun v8ContextGetNumberOfEmbedderDataFields(thisRef: ConstPtr): UInt =
    ContextJniBridge.v8ContextV8ContextGetNumberOfEmbedderDataFields(thisRef.rawAddress).toUInt()

public actual fun v8ContextGetAlignedPointerFromEmbedderData(thisRef: ConstPtr, index: Int): MutPtr =
    MutPtr(ContextJniBridge.v8ContextV8ContextGetAlignedPointerFromEmbedderData(thisRef.rawAddress, index))

public actual fun v8ContextSetAlignedPointerInEmbedderData(thisRef: ConstPtr, index: Int, value: MutPtr) {
    ContextJniBridge.v8ContextV8ContextSetAlignedPointerInEmbedderData(thisRef.rawAddress, index, value.rawAddress)
}

public actual fun v8ContextGetEmbedderData(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextGetEmbedderData(thisRef.rawAddress, index))

public actual fun v8ContextSetEmbedderData(thisRef: ConstPtr, index: Int, value: ConstPtr) {
    ContextJniBridge.v8ContextV8ContextSetEmbedderData(thisRef.rawAddress, index, value.rawAddress)
}

public actual fun v8ContextFromSnapshot(isolate: MutPtr, contextSnapshotIndex: ULong, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextFromSnapshot(isolate.rawAddress, contextSnapshotIndex.toLong(), globalObject.rawAddress, microtaskQueue.rawAddress))

public actual fun v8ContextGetSecurityToken(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextGetSecurityToken(thisRef.rawAddress))

public actual fun v8ContextSetSecurityToken(thisRef: ConstPtr, value: ConstPtr) {
    ContextJniBridge.v8ContextV8ContextSetSecurityToken(thisRef.rawAddress, value.rawAddress)
}

public actual fun v8ContextUseDefaultSecurityToken(thisRef: ConstPtr) {
    ContextJniBridge.v8ContextV8ContextUseDefaultSecurityToken(thisRef.rawAddress)
}

public actual fun v8ContextAllowCodeGenerationFromStrings(thisRef: ConstPtr, allow: Boolean) {
    ContextJniBridge.v8ContextV8ContextAllowCodeGenerationFromStrings(thisRef.rawAddress, allow)
}

public actual fun v8ContextIsCodeGenerationFromStringsAllowed(thisRef: ConstPtr): Boolean =
    ContextJniBridge.v8ContextV8ContextIsCodeGenerationFromStringsAllowed(thisRef.rawAddress)

public actual fun v8ContextGetMicrotaskQueue(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ContextJniBridge.v8ContextV8ContextGetMicrotaskQueue(thisRef.rawAddress))

public actual fun v8ContextSetMicrotaskQueue(thisRef: ConstPtr, microtaskQueue: ConstPtr) {
    ContextJniBridge.v8ContextV8ContextSetMicrotaskQueue(thisRef.rawAddress, microtaskQueue.rawAddress)
}
