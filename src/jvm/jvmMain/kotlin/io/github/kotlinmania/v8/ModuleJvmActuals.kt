@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

private object ModuleJniBridge {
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
        val stream = ModuleJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ModuleV8ModuleGetException(thisRef: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleGetModuleRequests(thisRef: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleSourceOffsetToLocation(thisRef: Long, offset: Int, out: Long)

    @JvmStatic
    external fun v8ModuleV8ModuleGetModuleNamespace(thisRef: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleGetIdentityHash(thisRef: Long): Int

    @JvmStatic
    external fun v8ModuleV8ModuleScriptId(thisRef: Long): Int

    @JvmStatic
    external fun v8ModuleV8ModuleEvaluate(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleIsGraphAsync(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ModuleV8ModuleIsSourceTextModule(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ModuleV8ModuleIsSyntheticModule(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ModuleV8ModuleCreateSyntheticModule(isolate: Long, moduleName: Long, exportNamesLen: Long, exportNamesRaw: Long, evaluationSteps: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleGetUnboundModuleScript(thisRef: Long): Long

    @JvmStatic
    external fun v8ModuleV8LocationGetLineNumber(thisRef: Long): Int

    @JvmStatic
    external fun v8ModuleV8LocationGetColumnNumber(thisRef: Long): Int

    @JvmStatic
    external fun v8ModuleV8ModuleRequestGetSpecifier(thisRef: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleRequestGetSourceOffset(thisRef: Long): Int

    @JvmStatic
    external fun v8ModuleV8ModuleRequestGetImportAttributes(thisRef: Long): Long

    @JvmStatic
    external fun v8ModuleV8ModuleGetStalledTopLevelAwaitMessage(thisRef: Long, isolate: Long, outVec: Long, vecLen: Long): Long
}

public actual fun v8ModuleGetStatus(thisRef: ConstPtr): ModuleStatus =
    null as ModuleStatus

public actual fun v8ModuleGetException(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleGetException(thisRef.rawAddress))

public actual fun v8ModuleGetModuleRequests(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleGetModuleRequests(thisRef.rawAddress))

public actual fun v8ModuleSourceOffsetToLocation(thisRef: ConstPtr, offset: Int, out: MutPtr) {
    ModuleJniBridge.v8ModuleV8ModuleSourceOffsetToLocation(thisRef.rawAddress, offset, out.rawAddress)
}

public actual fun v8ModuleGetModuleNamespace(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleGetModuleNamespace(thisRef.rawAddress))

public actual fun v8ModuleGetIdentityHash(thisRef: ConstPtr): Int =
    ModuleJniBridge.v8ModuleV8ModuleGetIdentityHash(thisRef.rawAddress)

public actual fun v8ModuleScriptId(thisRef: ConstPtr): Int =
    ModuleJniBridge.v8ModuleV8ModuleScriptId(thisRef.rawAddress)

public actual fun v8ModuleInstantiateModule(thisRef: ConstPtr, context: ConstPtr, cb: ResolveModuleCallback, sourceCallback: ResolveSourceCallback?): MaybeBool =
    null as MaybeBool

public actual fun v8ModuleEvaluate(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleEvaluate(thisRef.rawAddress, context.rawAddress))

public actual fun v8ModuleIsGraphAsync(thisRef: ConstPtr): Boolean =
    ModuleJniBridge.v8ModuleV8ModuleIsGraphAsync(thisRef.rawAddress)

public actual fun v8ModuleIsSourceTextModule(thisRef: ConstPtr): Boolean =
    ModuleJniBridge.v8ModuleV8ModuleIsSourceTextModule(thisRef.rawAddress)

public actual fun v8ModuleIsSyntheticModule(thisRef: ConstPtr): Boolean =
    ModuleJniBridge.v8ModuleV8ModuleIsSyntheticModule(thisRef.rawAddress)

public actual fun v8ModuleCreateSyntheticModule(isolate: ConstPtr, moduleName: ConstPtr, exportNamesLen: ULong, exportNamesRaw: ConstPtr, evaluationSteps: SyntheticModuleEvaluationSteps): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleCreateSyntheticModule(isolate.rawAddress, moduleName.rawAddress, exportNamesLen.toLong(), exportNamesRaw.rawAddress, 0L))

public actual fun v8ModuleSetSyntheticModuleExport(thisRef: ConstPtr, isolate: ConstPtr, exportName: ConstPtr, exportValue: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ModuleGetUnboundModuleScript(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleGetUnboundModuleScript(thisRef.rawAddress))

public actual fun v8LocationGetLineNumber(thisRef: ConstPtr): Int =
    ModuleJniBridge.v8ModuleV8LocationGetLineNumber(thisRef.rawAddress)

public actual fun v8LocationGetColumnNumber(thisRef: ConstPtr): Int =
    ModuleJniBridge.v8ModuleV8LocationGetColumnNumber(thisRef.rawAddress)

public actual fun v8ModuleRequestGetSpecifier(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleRequestGetSpecifier(thisRef.rawAddress))

public actual fun v8ModuleRequestGetPhase(thisRef: ConstPtr): ModuleImportPhase =
    null as ModuleImportPhase

public actual fun v8ModuleRequestGetSourceOffset(thisRef: ConstPtr): Int =
    ModuleJniBridge.v8ModuleV8ModuleRequestGetSourceOffset(thisRef.rawAddress)

public actual fun v8ModuleRequestGetImportAttributes(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ModuleJniBridge.v8ModuleV8ModuleRequestGetImportAttributes(thisRef.rawAddress))

public actual fun v8ModuleGetStalledTopLevelAwaitMessage(thisRef: ConstPtr, isolate: ConstPtr, outVec: MutPtr, vecLen: ULong): ULong =
    ModuleJniBridge.v8ModuleV8ModuleGetStalledTopLevelAwaitMessage(thisRef.rawAddress, isolate.rawAddress, outVec.rawAddress, vecLen.toLong()).toULong()
