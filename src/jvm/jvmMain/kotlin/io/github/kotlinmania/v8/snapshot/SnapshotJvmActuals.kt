@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.snapshot

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object SnapshotJniBridge {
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
        val stream = SnapshotJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8SnapshotV8SnapshotCreatorConstruct(buf: Long, params: Long)

    @JvmStatic
    external fun v8SnapshotV8SnapshotCreatorDestruct(thisRef: Long)

    @JvmStatic
    external fun v8SnapshotV8SnapshotCreatorGetIsolate(thisRef: Long): Long

    @JvmStatic
    external fun v8SnapshotV8SnapshotCreatorSetDefaultContext(thisRef: Long, context: Long)

    @JvmStatic
    external fun v8SnapshotV8SnapshotCreatorAddContext(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8SnapshotV8SnapshotCreatorAddDataToIsolate(thisRef: Long, data: Long): Long

    @JvmStatic
    external fun v8SnapshotV8SnapshotCreatorAddDataToContext(thisRef: Long, context: Long, data: Long): Long

    @JvmStatic
    external fun v8SnapshotV8StartupDataCanBeRehashed(thisRef: Long): Boolean

    @JvmStatic
    external fun v8SnapshotV8StartupDataIsValid(thisRef: Long): Boolean

    @JvmStatic
    external fun v8SnapshotV8StartupDataDataDelete(thisRef: Long)
}

public actual fun v8SnapshotCreatorConstruct(buf: MutPtr, params: ConstPtr) {
    SnapshotJniBridge.v8SnapshotV8SnapshotCreatorConstruct(buf.rawAddress, params.rawAddress)
}

public actual fun v8SnapshotCreatorDestruct(thisRef: MutPtr) {
    SnapshotJniBridge.v8SnapshotV8SnapshotCreatorDestruct(thisRef.rawAddress)
}

public actual fun v8SnapshotCreatorGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(SnapshotJniBridge.v8SnapshotV8SnapshotCreatorGetIsolate(thisRef.rawAddress))

public actual fun v8SnapshotCreatorCreateBlob(thisRef: MutPtr, functionCodeHandling: FunctionCodeHandling): RawStartupData =
    RawStartupData()

public actual fun v8SnapshotCreatorSetDefaultContext(thisRef: MutPtr, context: ConstPtr) {
    SnapshotJniBridge.v8SnapshotV8SnapshotCreatorSetDefaultContext(thisRef.rawAddress, context.rawAddress)
}

public actual fun v8SnapshotCreatorAddContext(thisRef: MutPtr, context: ConstPtr): ULong =
    SnapshotJniBridge.v8SnapshotV8SnapshotCreatorAddContext(thisRef.rawAddress, context.rawAddress).toULong()

public actual fun v8SnapshotCreatorAddDataToIsolate(thisRef: MutPtr, data: ConstPtr): ULong =
    SnapshotJniBridge.v8SnapshotV8SnapshotCreatorAddDataToIsolate(thisRef.rawAddress, data.rawAddress).toULong()

public actual fun v8SnapshotCreatorAddDataToContext(thisRef: MutPtr, context: ConstPtr, data: ConstPtr): ULong =
    SnapshotJniBridge.v8SnapshotV8SnapshotCreatorAddDataToContext(thisRef.rawAddress, context.rawAddress, data.rawAddress).toULong()

public actual fun v8StartupDataCanBeRehashed(thisRef: ConstPtr): Boolean =
    SnapshotJniBridge.v8SnapshotV8StartupDataCanBeRehashed(thisRef.rawAddress)

public actual fun v8StartupDataIsValid(thisRef: ConstPtr): Boolean =
    SnapshotJniBridge.v8SnapshotV8StartupDataIsValid(thisRef.rawAddress)

public actual fun v8StartupDataDataDelete(thisRef: ConstPtr) {
    SnapshotJniBridge.v8SnapshotV8StartupDataDataDelete(thisRef.rawAddress)
}
