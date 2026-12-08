@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.isolate

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.GCType
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8HeapProfilerTakeHeapSnapshot
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateAddMessageListener
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateAddNearHeapLimitCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateCancelTerminateExecution
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateClearKeptObjects
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateDateTimeConfigurationChangeNotification
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateDispose
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateEnqueueMicrotask
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateEnter
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateExit
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetCppHeap
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetCurrent
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetData
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetHeapSpaceStatistics
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetHeapStatistics
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateGetNumberOfDataSlots
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateHasPendingBackgroundTasks
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateIsExecutionTerminating
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateLowMemoryNotification
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateMemoryPressureNotification
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateNew
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateNumberOfHeapSpaces
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolatePerformMicrotaskCheckpoint
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateRemoveGcepilogueCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateRemoveGcprologueCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateRemoveNearHeapLimitCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateRequestGarbageCollectionForTesting
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateRequestInterrupt
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetAllowAtomicsWait
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetData
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetMicrotasksPolicy
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetOomerrorHandler
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetPrepareStackTraceCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetPromiseHook
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetPromiseRejectCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetUseCounterCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateSetWasmStreamingCallback
import io.github.kotlinmania.v8.isolate.cinterop.v8IsolateV8IsolateTerminateExecution
import io.github.kotlinmania.v8.support.SizeT
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8IsolateNew(params: ConstPtr): MutPtr =
    MutPtr(v8IsolateV8IsolateNew(params.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8IsolateDispose(thisRef: MutPtr) {
    v8IsolateV8IsolateDispose(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateGetNumberOfDataSlots(thisRef: ConstPtr): UInt =
    v8IsolateV8IsolateGetNumberOfDataSlots(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8IsolateGetData(isolate: ConstPtr, slot: UInt): MutPtr =
    MutPtr(v8IsolateV8IsolateGetData(isolate.rawAddress.toCPointer<ByteVar>(), slot)?.toLong() ?: 0L)

public actual fun v8IsolateSetData(isolate: ConstPtr, slot: UInt, data: MutPtr) {
    v8IsolateV8IsolateSetData(isolate.rawAddress.toCPointer<ByteVar>(), slot, data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateEnter(thisRef: MutPtr) {
    v8IsolateV8IsolateEnter(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateExit(thisRef: MutPtr) {
    v8IsolateV8IsolateExit(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateGetCurrent(): MutPtr =
    MutPtr(v8IsolateV8IsolateGetCurrent()?.toLong() ?: 0L)

public actual fun v8IsolateMemoryPressureNotification(thisRef: MutPtr, level: UByte) {
    v8IsolateV8IsolateMemoryPressureNotification(thisRef.rawAddress.toCPointer<ByteVar>(), level)
}

public actual fun v8IsolateClearKeptObjects(isolate: MutPtr) {
    v8IsolateV8IsolateClearKeptObjects(isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateLowMemoryNotification(isolate: MutPtr) {
    v8IsolateV8IsolateLowMemoryNotification(isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateGetHeapStatistics(thisRef: MutPtr, s: MutPtr) {
    v8IsolateV8IsolateGetHeapStatistics(thisRef.rawAddress.toCPointer<ByteVar>(), s.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: MutPtr, capture: Boolean, frameLimit: Int) {
    v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef.rawAddress.toCPointer<ByteVar>(), capture, frameLimit)
}

public actual fun v8IsolateAddMessageListener(isolate: MutPtr, callback: MessageCallback): Boolean =
    v8IsolateV8IsolateAddMessageListener(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())

public actual fun v8IsolateAddMessageListenerWithErrorLevel(isolate: MutPtr, callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean =
    Boolean()

public actual fun v8IsolateAddGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
}

public actual fun v8IsolateRemoveGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    v8IsolateV8IsolateRemoveGcprologueCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateAddGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
}

public actual fun v8IsolateRemoveGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    v8IsolateV8IsolateRemoveGcepilogueCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateNumberOfHeapSpaces(isolate: MutPtr): SizeT =
    v8IsolateV8IsolateNumberOfHeapSpaces(isolate.rawAddress.toCPointer<ByteVar>())

public actual fun v8IsolateGetHeapSpaceStatistics(isolate: MutPtr, spaceStatistics: MutPtr, index: SizeT): Boolean =
    v8IsolateV8IsolateGetHeapSpaceStatistics(isolate.rawAddress.toCPointer<ByteVar>(), spaceStatistics.rawAddress.toCPointer<ByteVar>(), index)

public actual fun v8IsolateGetHeapCodeAndMetadataStatistics(isolate: MutPtr, codeStatistics: MutPtr): Boolean =
    v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(isolate.rawAddress.toCPointer<ByteVar>(), codeStatistics.rawAddress.toCPointer<ByteVar>())

public actual fun v8IsolateAddNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, data: MutPtr) {
    v8IsolateV8IsolateAddNearHeapLimitCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateRemoveNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, heapLimit: ULong) {
    v8IsolateV8IsolateRemoveNearHeapLimitCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), heapLimit)
}

public actual fun v8IsolateSetOomerrorHandler(isolate: MutPtr, callback: OomErrorCallback) {
    v8IsolateV8IsolateSetOomerrorHandler(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: MutPtr, changeInBytes: Long): Long =
    v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(isolate.rawAddress.toCPointer<ByteVar>(), changeInBytes)

public actual fun v8IsolateGetCppHeap(isolate: MutPtr): MutPtr =
    MutPtr(v8IsolateV8IsolateGetCppHeap(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8IsolateSetPrepareStackTraceCallback(isolate: MutPtr, callback: PrepareStackTraceCallback) {
    v8IsolateV8IsolateSetPrepareStackTraceCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetPromiseHook(isolate: MutPtr, hook: PromiseHook) {
    v8IsolateV8IsolateSetPromiseHook(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetPromiseRejectCallback(isolate: MutPtr, callback: PromiseRejectCallback) {
    v8IsolateV8IsolateSetPromiseRejectCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetWasmAsyncResolvePromiseCallback(isolate: MutPtr, callback: WasmAsyncResolvePromiseCallback) {
    v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetAllowWasmCodeGenerationCallback(isolate: MutPtr, callback: AllowWasmCodeGenerationCallback) {
    v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetHostInitializeImportMetaObjectCallback(isolate: MutPtr, callback: HostInitializeImportMetaObjectCallback) {
    v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetHostImportModuleDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleDynamicallyCallback) {
    v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleWithPhaseDynamicallyCallback) {
    v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetHostCreateShadowRealmContextCallback(isolate: MutPtr, callback: V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback) {
    v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetUseCounterCallback(isolate: MutPtr, callback: UseCounterCallback) {
    v8IsolateV8IsolateSetUseCounterCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateRequestInterrupt(isolate: ConstPtr, callback: InterruptCallback, data: MutPtr) {
    v8IsolateV8IsolateRequestInterrupt(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateTerminateExecution(isolate: ConstPtr) {
    v8IsolateV8IsolateTerminateExecution(isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateIsExecutionTerminating(isolate: ConstPtr): Boolean =
    v8IsolateV8IsolateIsExecutionTerminating(isolate.rawAddress.toCPointer<ByteVar>())

public actual fun v8IsolateCancelTerminateExecution(isolate: ConstPtr) {
    v8IsolateV8IsolateCancelTerminateExecution(isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateGetMicrotasksPolicy(isolate: ConstPtr): MicrotasksPolicy =
    null as MicrotasksPolicy

public actual fun v8IsolateSetMicrotasksPolicy(isolate: MutPtr, policy: MicrotasksPolicy) {
    v8IsolateV8IsolateSetMicrotasksPolicy(isolate.rawAddress.toCPointer<ByteVar>(), policy.toInt())
}

public actual fun v8IsolatePerformMicrotaskCheckpoint(isolate: MutPtr) {
    v8IsolateV8IsolatePerformMicrotaskCheckpoint(isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateEnqueueMicrotask(isolate: MutPtr, function: ConstPtr) {
    v8IsolateV8IsolateEnqueueMicrotask(isolate.rawAddress.toCPointer<ByteVar>(), function.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8IsolateSetAllowAtomicsWait(isolate: MutPtr, allow: Boolean) {
    v8IsolateV8IsolateSetAllowAtomicsWait(isolate.rawAddress.toCPointer<ByteVar>(), allow)
}

public actual fun v8IsolateSetWasmStreamingCallback(isolate: MutPtr, callback: V8IsolateSetWasmStreamingCallbackCallbackCallback) {
    v8IsolateV8IsolateSetWasmStreamingCallback(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())
}

public actual fun v8IsolateDateTimeConfigurationChangeNotification(isolate: MutPtr, timeZoneDetection: TimeZoneDetection) {
    v8IsolateV8IsolateDateTimeConfigurationChangeNotification(isolate.rawAddress.toCPointer<ByteVar>(), timeZoneDetection.toInt())
}

public actual fun v8IsolateHasPendingBackgroundTasks(isolate: ConstPtr): Boolean =
    v8IsolateV8IsolateHasPendingBackgroundTasks(isolate.rawAddress.toCPointer<ByteVar>())

public actual fun v8IsolateRequestGarbageCollectionForTesting(isolate: MutPtr, type: ULong) {
    v8IsolateV8IsolateRequestGarbageCollectionForTesting(isolate.rawAddress.toCPointer<ByteVar>(), type)
}

public actual fun v8HeapProfilerTakeHeapSnapshot(isolate: MutPtr, callback: V8HeapProfilerTakeHeapSnapshotCallbackCallback, arg: MutPtr) {
    v8IsolateV8HeapProfilerTakeHeapSnapshot(isolate.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>())
}
