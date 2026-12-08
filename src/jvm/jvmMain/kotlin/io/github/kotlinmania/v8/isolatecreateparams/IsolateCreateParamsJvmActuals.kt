@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.isolatecreateparams.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object IsolatecreateparamsRawIsolateCreateParamsJniBridge {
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
        val stream = IsolatecreateparamsRawIsolateCreateParamsJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct(buf: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof(): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints: Long, initialHeapSizeInBytes: Long, maximumHeapSizeInBytes: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults(constraints: Long, physicalMemory: Long, virtualMemoryLimit: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints: Long): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints: Long, limit: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints: Long): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints: Long, limit: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes(constraints: Long): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes(constraints: Long, limit: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit(constraints: Long): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit(constraints: Long, value: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints: Long): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints: Long, initialSize: Long)

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints: Long): Long

    @JvmStatic
    external fun v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints: Long, initialSize: Long)
}

public actual fun v8IsolateCreateParamsConstruct(buf: MutPtr) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsConstruct(buf.rawAddress)
}

public actual fun v8IsolateCreateParamsSizeof(): ULong =
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8IsolateCreateParamsSizeof().toULong()

public actual fun v8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints: MutPtr, initialHeapSizeInBytes: ULong, maximumHeapSizeInBytes: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints.rawAddress, initialHeapSizeInBytes.toLong(), maximumHeapSizeInBytes.toLong())
}

public actual fun v8ResourceConstraintsConfigureDefaults(constraints: MutPtr, physicalMemory: ULong, virtualMemoryLimit: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsConfigureDefaults(constraints.rawAddress, physicalMemory.toLong(), virtualMemoryLimit.toLong())
}

public actual fun v8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints.rawAddress).toULong()

public actual fun v8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints.rawAddress, limit.toLong())
}

public actual fun v8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints.rawAddress).toULong()

public actual fun v8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints: MutPtr, limit: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints.rawAddress, limit.toLong())
}

public actual fun v8ResourceConstraintsCodeRangeSizeInBytes(constraints: ConstPtr): ULong =
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsCodeRangeSizeInBytes(constraints.rawAddress).toULong()

public actual fun v8ResourceConstraintsSetCodeRangeSizeInBytes(constraints: MutPtr, limit: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetCodeRangeSizeInBytes(constraints.rawAddress, limit.toLong())
}

public actual fun v8ResourceConstraintsStackLimit(constraints: ConstPtr): MutPtr =
    MutPtr(IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsStackLimit(constraints.rawAddress))

public actual fun v8ResourceConstraintsSetStackLimit(constraints: MutPtr, value: MutPtr) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetStackLimit(constraints.rawAddress, value.rawAddress)
}

public actual fun v8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints: ConstPtr): ULong =
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints.rawAddress).toULong()

public actual fun v8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints.rawAddress, initialSize.toLong())
}

public actual fun v8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints: ConstPtr): ULong =
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints.rawAddress).toULong()

public actual fun v8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong) {
    IsolatecreateparamsRawIsolateCreateParamsJniBridge.v8IsolatecreateparamsRawIsolateCreateParamsV8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints.rawAddress, initialSize.toLong())
}
