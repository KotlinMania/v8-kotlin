@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.wasm

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ConstMemorySpanT

private object WasmJniBridge {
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
        val stream = WasmJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8WasmV8WasmStreamingUnpack(isolate: Long, value: Long, that: Long)

    @JvmStatic
    external fun v8WasmV8WasmStreamingSharedPtrDestruct(thisRef: Long)

    @JvmStatic
    external fun v8WasmV8WasmStreamingSetHasCompiledModuleBytes(thisRef: Long)

    @JvmStatic
    external fun v8WasmV8WasmStreamingOnBytesReceived(thisRef: Long, data: Long, len: Long)

    @JvmStatic
    external fun v8WasmV8WasmStreamingFinish(thisRef: Long, callback: Long)

    @JvmStatic
    external fun v8WasmV8WasmStreamingAbort(thisRef: Long, exception: Long)

    @JvmStatic
    external fun v8WasmV8WasmStreamingSetUrl(thisRef: Long, url: Long, len: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleObjectFromCompiledModule(isolate: Long, compiledModule: Long): Long

    @JvmStatic
    external fun v8WasmV8WasmModuleObjectGetCompiledModule(thisRef: Long): Long

    @JvmStatic
    external fun v8WasmV8WasmModuleObjectCompile(isolate: Long, wireBytesData: Long, length: Long): Long

    @JvmStatic
    external fun v8WasmV8CompiledWasmModuleGetWireBytesRef(thisRef: Long, length: Long): Long

    @JvmStatic
    external fun v8WasmV8CompiledWasmModuleSourceUrl(thisRef: Long, length: Long): Long

    @JvmStatic
    external fun v8WasmV8CompiledWasmModuleDelete(thisRef: Long)

    @JvmStatic
    external fun v8WasmV8WasmMemoryObjectBuffer(thisRef: Long): Long

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationNew(): Long

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationDelete(thisRef: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationOnBytesReceived(thisRef: Long, bytes: Long, size: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationFinish(thisRef: Long, isolate: Long, cachingCallback: Long, resolutionCallback: Long, resolutionData: Long, dropResolutionData: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationAbort(thisRef: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef: Long, callback: Long, data: Long, dropData: Long)

    @JvmStatic
    external fun v8WasmV8WasmModuleCompilationSetUrl(thisRef: Long, url: Long, length: Long)
}

public actual fun v8WasmStreamingUnpack(isolate: MutPtr, value: ConstPtr, that: MutPtr) {
    WasmJniBridge.v8WasmV8WasmStreamingUnpack(isolate.rawAddress, value.rawAddress, that.rawAddress)
}

public actual fun v8WasmStreamingSharedPtrDestruct(thisRef: MutPtr) {
    WasmJniBridge.v8WasmV8WasmStreamingSharedPtrDestruct(thisRef.rawAddress)
}

public actual fun v8WasmStreamingSetHasCompiledModuleBytes(thisRef: MutPtr) {
    WasmJniBridge.v8WasmV8WasmStreamingSetHasCompiledModuleBytes(thisRef.rawAddress)
}

public actual fun v8WasmStreamingOnBytesReceived(thisRef: MutPtr, data: ConstPtr, len: ULong) {
    WasmJniBridge.v8WasmV8WasmStreamingOnBytesReceived(thisRef.rawAddress, data.rawAddress, len.toLong())
}

public actual fun v8WasmStreamingFinish(thisRef: MutPtr, callback: ModuleCachingCallback?) {
    WasmJniBridge.v8WasmV8WasmStreamingFinish(thisRef.rawAddress, 0L)
}

public actual fun v8WasmStreamingAbort(thisRef: MutPtr, exception: ConstPtr) {
    WasmJniBridge.v8WasmV8WasmStreamingAbort(thisRef.rawAddress, exception.rawAddress)
}

public actual fun v8WasmStreamingSetUrl(thisRef: MutPtr, url: ConstPtr, len: ULong) {
    WasmJniBridge.v8WasmV8WasmStreamingSetUrl(thisRef.rawAddress, url.rawAddress, len.toLong())
}

public actual fun v8ModuleCachingInterfaceGetWireBytes(iface: ConstPtr): ConstMemorySpanT =
    null as ConstMemorySpanT

public actual fun v8ModuleCachingInterfaceSetCachedCompiledModuleBytes(iface: MutPtr, bytes: ConstMemorySpanT): Boolean =
    Boolean()

public actual fun v8WasmModuleObjectFromCompiledModule(isolate: MutPtr, compiledModule: ConstPtr): ConstPtr =
    ConstPtr(WasmJniBridge.v8WasmV8WasmModuleObjectFromCompiledModule(isolate.rawAddress, compiledModule.rawAddress))

public actual fun v8WasmModuleObjectGetCompiledModule(thisRef: ConstPtr): MutPtr =
    MutPtr(WasmJniBridge.v8WasmV8WasmModuleObjectGetCompiledModule(thisRef.rawAddress))

public actual fun v8WasmModuleObjectCompile(isolate: MutPtr, wireBytesData: ConstPtr, length: ULong): MutPtr =
    MutPtr(WasmJniBridge.v8WasmV8WasmModuleObjectCompile(isolate.rawAddress, wireBytesData.rawAddress, length.toLong()))

public actual fun v8CompiledWasmModuleGetWireBytesRef(thisRef: MutPtr, length: MutPtr): ConstPtr =
    ConstPtr(WasmJniBridge.v8WasmV8CompiledWasmModuleGetWireBytesRef(thisRef.rawAddress, length.rawAddress))

public actual fun v8CompiledWasmModuleSourceUrl(thisRef: MutPtr, length: MutPtr): ConstPtr =
    ConstPtr(WasmJniBridge.v8WasmV8CompiledWasmModuleSourceUrl(thisRef.rawAddress, length.rawAddress))

public actual fun v8CompiledWasmModuleDelete(thisRef: MutPtr) {
    WasmJniBridge.v8WasmV8CompiledWasmModuleDelete(thisRef.rawAddress)
}

public actual fun v8WasmMemoryObjectBuffer(thisRef: ConstPtr): MutPtr =
    MutPtr(WasmJniBridge.v8WasmV8WasmMemoryObjectBuffer(thisRef.rawAddress))

public actual fun v8WasmModuleCompilationNew(): MutPtr =
    MutPtr(WasmJniBridge.v8WasmV8WasmModuleCompilationNew())

public actual fun v8WasmModuleCompilationDelete(thisRef: MutPtr) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationDelete(thisRef.rawAddress)
}

public actual fun v8WasmModuleCompilationOnBytesReceived(thisRef: MutPtr, bytes: ConstPtr, size: ULong) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationOnBytesReceived(thisRef.rawAddress, bytes.rawAddress, size.toLong())
}

public actual fun v8WasmModuleCompilationFinish(thisRef: MutPtr, isolate: MutPtr, cachingCallback: ModuleCachingCallback?, resolutionCallback: FnCallback, resolutionData: MutPtr, dropResolutionData: FnCallback1) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationFinish(thisRef.rawAddress, isolate.rawAddress, 0L, 0L, resolutionData.rawAddress, 0L)
}

public actual fun v8WasmModuleCompilationAbort(thisRef: MutPtr) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationAbort(thisRef.rawAddress)
}

public actual fun v8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef: MutPtr) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef.rawAddress)
}

public actual fun v8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef: MutPtr, callback: FnCallback2, data: MutPtr, dropData: FnCallback1) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef.rawAddress, 0L, data.rawAddress, 0L)
}

public actual fun v8WasmModuleCompilationSetUrl(thisRef: MutPtr, url: ConstPtr, length: ULong) {
    WasmJniBridge.v8WasmV8WasmModuleCompilationSetUrl(thisRef.rawAddress, url.rawAddress, length.toLong())
}
