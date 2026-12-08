@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.isolate

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.GCType
import io.github.kotlinmania.v8.support.SizeT

private object IsolateJniBridge {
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
        val stream = IsolateJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8IsolateV8IsolateNew(params: Long): Long

    @JvmStatic
    external fun v8IsolateV8IsolateDispose(thisRef: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateGetNumberOfDataSlots(thisRef: Long): Int

    @JvmStatic
    external fun v8IsolateV8IsolateGetData(isolate: Long, slot: Int): Long

    @JvmStatic
    external fun v8IsolateV8IsolateSetData(isolate: Long, slot: Int, data: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateEnter(thisRef: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateExit(thisRef: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateGetCurrent(): Long

    @JvmStatic
    external fun v8IsolateV8IsolateMemoryPressureNotification(thisRef: Long, level: Byte)

    @JvmStatic
    external fun v8IsolateV8IsolateClearKeptObjects(isolate: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateLowMemoryNotification(isolate: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateGetHeapStatistics(thisRef: Long, s: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: Long, capture: Boolean, frameLimit: Int)

    @JvmStatic
    external fun v8IsolateV8IsolateAddMessageListener(isolate: Long, callback: Long): Boolean

    @JvmStatic
    external fun v8IsolateV8IsolateRemoveGcprologueCallback(isolate: Long, callback: Long, data: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateRemoveGcepilogueCallback(isolate: Long, callback: Long, data: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateNumberOfHeapSpaces(isolate: Long): Long

    @JvmStatic
    external fun v8IsolateV8IsolateGetHeapSpaceStatistics(isolate: Long, spaceStatistics: Long, index: Long): Boolean

    @JvmStatic
    external fun v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(isolate: Long, codeStatistics: Long): Boolean

    @JvmStatic
    external fun v8IsolateV8IsolateAddNearHeapLimitCallback(isolate: Long, callback: Long, data: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateRemoveNearHeapLimitCallback(isolate: Long, callback: Long, heapLimit: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetOomerrorHandler(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: Long, changeInBytes: Long): Long

    @JvmStatic
    external fun v8IsolateV8IsolateGetCppHeap(isolate: Long): Long

    @JvmStatic
    external fun v8IsolateV8IsolateSetPrepareStackTraceCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetPromiseHook(isolate: Long, hook: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetPromiseRejectCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetUseCounterCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateRequestInterrupt(isolate: Long, callback: Long, data: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateTerminateExecution(isolate: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateIsExecutionTerminating(isolate: Long): Boolean

    @JvmStatic
    external fun v8IsolateV8IsolateCancelTerminateExecution(isolate: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetMicrotasksPolicy(isolate: Long, policy: Int)

    @JvmStatic
    external fun v8IsolateV8IsolatePerformMicrotaskCheckpoint(isolate: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateEnqueueMicrotask(isolate: Long, function: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateSetAllowAtomicsWait(isolate: Long, allow: Boolean)

    @JvmStatic
    external fun v8IsolateV8IsolateSetWasmStreamingCallback(isolate: Long, callback: Long)

    @JvmStatic
    external fun v8IsolateV8IsolateDateTimeConfigurationChangeNotification(isolate: Long, timeZoneDetection: Int)

    @JvmStatic
    external fun v8IsolateV8IsolateHasPendingBackgroundTasks(isolate: Long): Boolean

    @JvmStatic
    external fun v8IsolateV8IsolateRequestGarbageCollectionForTesting(isolate: Long, type: Long)

    @JvmStatic
    external fun v8IsolateV8HeapProfilerTakeHeapSnapshot(isolate: Long, callback: Long, arg: Long)
}

public actual fun v8IsolateNew(params: ConstPtr): MutPtr =
    MutPtr(IsolateJniBridge.v8IsolateV8IsolateNew(params.rawAddress))

public actual fun v8IsolateDispose(thisRef: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateDispose(thisRef.rawAddress)
}

public actual fun v8IsolateGetNumberOfDataSlots(thisRef: ConstPtr): UInt =
    IsolateJniBridge.v8IsolateV8IsolateGetNumberOfDataSlots(thisRef.rawAddress).toUInt()

public actual fun v8IsolateGetData(isolate: ConstPtr, slot: UInt): MutPtr =
    MutPtr(IsolateJniBridge.v8IsolateV8IsolateGetData(isolate.rawAddress, slot.toInt()))

public actual fun v8IsolateSetData(isolate: ConstPtr, slot: UInt, data: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateSetData(isolate.rawAddress, slot.toInt(), data.rawAddress)
}

public actual fun v8IsolateEnter(thisRef: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateEnter(thisRef.rawAddress)
}

public actual fun v8IsolateExit(thisRef: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateExit(thisRef.rawAddress)
}

public actual fun v8IsolateGetCurrent(): MutPtr =
    MutPtr(IsolateJniBridge.v8IsolateV8IsolateGetCurrent())

public actual fun v8IsolateMemoryPressureNotification(thisRef: MutPtr, level: UByte) {
    IsolateJniBridge.v8IsolateV8IsolateMemoryPressureNotification(thisRef.rawAddress, level.toByte())
}

public actual fun v8IsolateClearKeptObjects(isolate: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateClearKeptObjects(isolate.rawAddress)
}

public actual fun v8IsolateLowMemoryNotification(isolate: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateLowMemoryNotification(isolate.rawAddress)
}

public actual fun v8IsolateGetHeapStatistics(thisRef: MutPtr, s: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateGetHeapStatistics(thisRef.rawAddress, s.rawAddress)
}

public actual fun v8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: MutPtr, capture: Boolean, frameLimit: Int) {
    IsolateJniBridge.v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef.rawAddress, capture, frameLimit)
}

public actual fun v8IsolateAddMessageListener(isolate: MutPtr, callback: MessageCallback): Boolean =
    IsolateJniBridge.v8IsolateV8IsolateAddMessageListener(isolate.rawAddress, 0L)

public actual fun v8IsolateAddMessageListenerWithErrorLevel(isolate: MutPtr, callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean =
    Boolean()

public actual fun v8IsolateAddGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
}

public actual fun v8IsolateRemoveGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateRemoveGcprologueCallback(isolate.rawAddress, 0L, data.rawAddress)
}

public actual fun v8IsolateAddGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
}

public actual fun v8IsolateRemoveGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateRemoveGcepilogueCallback(isolate.rawAddress, 0L, data.rawAddress)
}

public actual fun v8IsolateNumberOfHeapSpaces(isolate: MutPtr): SizeT =
    IsolateJniBridge.v8IsolateV8IsolateNumberOfHeapSpaces(isolate.rawAddress).toULong()

public actual fun v8IsolateGetHeapSpaceStatistics(isolate: MutPtr, spaceStatistics: MutPtr, index: SizeT): Boolean =
    IsolateJniBridge.v8IsolateV8IsolateGetHeapSpaceStatistics(isolate.rawAddress, spaceStatistics.rawAddress, index.toLong())

public actual fun v8IsolateGetHeapCodeAndMetadataStatistics(isolate: MutPtr, codeStatistics: MutPtr): Boolean =
    IsolateJniBridge.v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(isolate.rawAddress, codeStatistics.rawAddress)

public actual fun v8IsolateAddNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, data: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateAddNearHeapLimitCallback(isolate.rawAddress, 0L, data.rawAddress)
}

public actual fun v8IsolateRemoveNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, heapLimit: ULong) {
    IsolateJniBridge.v8IsolateV8IsolateRemoveNearHeapLimitCallback(isolate.rawAddress, 0L, heapLimit.toLong())
}

public actual fun v8IsolateSetOomerrorHandler(isolate: MutPtr, callback: OomErrorCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetOomerrorHandler(isolate.rawAddress, 0L)
}

public actual fun v8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: MutPtr, changeInBytes: Long): Long =
    IsolateJniBridge.v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(isolate.rawAddress, changeInBytes)

public actual fun v8IsolateGetCppHeap(isolate: MutPtr): MutPtr =
    MutPtr(IsolateJniBridge.v8IsolateV8IsolateGetCppHeap(isolate.rawAddress))

public actual fun v8IsolateSetPrepareStackTraceCallback(isolate: MutPtr, callback: PrepareStackTraceCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetPrepareStackTraceCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetPromiseHook(isolate: MutPtr, hook: PromiseHook) {
    IsolateJniBridge.v8IsolateV8IsolateSetPromiseHook(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetPromiseRejectCallback(isolate: MutPtr, callback: PromiseRejectCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetPromiseRejectCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetWasmAsyncResolvePromiseCallback(isolate: MutPtr, callback: WasmAsyncResolvePromiseCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetAllowWasmCodeGenerationCallback(isolate: MutPtr, callback: AllowWasmCodeGenerationCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetHostInitializeImportMetaObjectCallback(isolate: MutPtr, callback: HostInitializeImportMetaObjectCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetHostImportModuleDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleDynamicallyCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleWithPhaseDynamicallyCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetHostCreateShadowRealmContextCallback(isolate: MutPtr, callback: V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateSetUseCounterCallback(isolate: MutPtr, callback: UseCounterCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetUseCounterCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateRequestInterrupt(isolate: ConstPtr, callback: InterruptCallback, data: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolateRequestInterrupt(isolate.rawAddress, 0L, data.rawAddress)
}

public actual fun v8IsolateTerminateExecution(isolate: ConstPtr) {
    IsolateJniBridge.v8IsolateV8IsolateTerminateExecution(isolate.rawAddress)
}

public actual fun v8IsolateIsExecutionTerminating(isolate: ConstPtr): Boolean =
    IsolateJniBridge.v8IsolateV8IsolateIsExecutionTerminating(isolate.rawAddress)

public actual fun v8IsolateCancelTerminateExecution(isolate: ConstPtr) {
    IsolateJniBridge.v8IsolateV8IsolateCancelTerminateExecution(isolate.rawAddress)
}

public actual fun v8IsolateGetMicrotasksPolicy(isolate: ConstPtr): MicrotasksPolicy =
    null as MicrotasksPolicy

public actual fun v8IsolateSetMicrotasksPolicy(isolate: MutPtr, policy: MicrotasksPolicy) {
    IsolateJniBridge.v8IsolateV8IsolateSetMicrotasksPolicy(isolate.rawAddress, policy.toInt())
}

public actual fun v8IsolatePerformMicrotaskCheckpoint(isolate: MutPtr) {
    IsolateJniBridge.v8IsolateV8IsolatePerformMicrotaskCheckpoint(isolate.rawAddress)
}

public actual fun v8IsolateEnqueueMicrotask(isolate: MutPtr, function: ConstPtr) {
    IsolateJniBridge.v8IsolateV8IsolateEnqueueMicrotask(isolate.rawAddress, function.rawAddress)
}

public actual fun v8IsolateSetAllowAtomicsWait(isolate: MutPtr, allow: Boolean) {
    IsolateJniBridge.v8IsolateV8IsolateSetAllowAtomicsWait(isolate.rawAddress, allow)
}

public actual fun v8IsolateSetWasmStreamingCallback(isolate: MutPtr, callback: V8IsolateSetWasmStreamingCallbackCallbackCallback) {
    IsolateJniBridge.v8IsolateV8IsolateSetWasmStreamingCallback(isolate.rawAddress, 0L)
}

public actual fun v8IsolateDateTimeConfigurationChangeNotification(isolate: MutPtr, timeZoneDetection: TimeZoneDetection) {
    IsolateJniBridge.v8IsolateV8IsolateDateTimeConfigurationChangeNotification(isolate.rawAddress, timeZoneDetection.toInt())
}

public actual fun v8IsolateHasPendingBackgroundTasks(isolate: ConstPtr): Boolean =
    IsolateJniBridge.v8IsolateV8IsolateHasPendingBackgroundTasks(isolate.rawAddress)

public actual fun v8IsolateRequestGarbageCollectionForTesting(isolate: MutPtr, type: ULong) {
    IsolateJniBridge.v8IsolateV8IsolateRequestGarbageCollectionForTesting(isolate.rawAddress, type.toLong())
}

public actual fun v8HeapProfilerTakeHeapSnapshot(isolate: MutPtr, callback: V8HeapProfilerTakeHeapSnapshotCallbackCallback, arg: MutPtr) {
    IsolateJniBridge.v8IsolateV8HeapProfilerTakeHeapSnapshot(isolate.rawAddress, 0L, arg.rawAddress)
}
