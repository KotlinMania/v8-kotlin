@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.isolate

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.GCType
import io.github.kotlinmania.v8.support.SizeT

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8IsolateNew(params: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateNew")

public actual fun v8IsolateDispose(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateDispose")
}

public actual fun v8IsolateGetNumberOfDataSlots(thisRef: ConstPtr): UInt =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetNumberOfDataSlots")

public actual fun v8IsolateGetData(isolate: ConstPtr, slot: UInt): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetData")

public actual fun v8IsolateSetData(isolate: ConstPtr, slot: UInt, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetData")
}

public actual fun v8IsolateEnter(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateEnter")
}

public actual fun v8IsolateExit(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateExit")
}

public actual fun v8IsolateGetCurrent(): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetCurrent")

public actual fun v8IsolateMemoryPressureNotification(thisRef: MutPtr, level: UByte) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateMemoryPressureNotification")
}

public actual fun v8IsolateClearKeptObjects(isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateClearKeptObjects")
}

public actual fun v8IsolateLowMemoryNotification(isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateLowMemoryNotification")
}

public actual fun v8IsolateGetHeapStatistics(thisRef: MutPtr, s: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetHeapStatistics")
}

public actual fun v8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: MutPtr, capture: Boolean, frameLimit: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions")
}

public actual fun v8IsolateAddMessageListener(isolate: MutPtr, callback: MessageCallback): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateAddMessageListener")

public actual fun v8IsolateAddMessageListenerWithErrorLevel(isolate: MutPtr, callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateAddMessageListenerWithErrorLevel")

public actual fun v8IsolateAddGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateAddGcprologueCallback")
}

public actual fun v8IsolateRemoveGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateRemoveGcprologueCallback")
}

public actual fun v8IsolateAddGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateAddGcepilogueCallback")
}

public actual fun v8IsolateRemoveGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateRemoveGcepilogueCallback")
}

public actual fun v8IsolateNumberOfHeapSpaces(isolate: MutPtr): SizeT =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateNumberOfHeapSpaces")

public actual fun v8IsolateGetHeapSpaceStatistics(isolate: MutPtr, spaceStatistics: MutPtr, index: SizeT): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetHeapSpaceStatistics")

public actual fun v8IsolateGetHeapCodeAndMetadataStatistics(isolate: MutPtr, codeStatistics: MutPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics")

public actual fun v8IsolateAddNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateAddNearHeapLimitCallback")
}

public actual fun v8IsolateRemoveNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, heapLimit: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateRemoveNearHeapLimitCallback")
}

public actual fun v8IsolateSetOomerrorHandler(isolate: MutPtr, callback: OomErrorCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetOomerrorHandler")
}

public actual fun v8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: MutPtr, changeInBytes: Long): Long =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory")

public actual fun v8IsolateGetCppHeap(isolate: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetCppHeap")

public actual fun v8IsolateSetPrepareStackTraceCallback(isolate: MutPtr, callback: PrepareStackTraceCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetPrepareStackTraceCallback")
}

public actual fun v8IsolateSetPromiseHook(isolate: MutPtr, hook: PromiseHook) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetPromiseHook")
}

public actual fun v8IsolateSetPromiseRejectCallback(isolate: MutPtr, callback: PromiseRejectCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetPromiseRejectCallback")
}

public actual fun v8IsolateSetWasmAsyncResolvePromiseCallback(isolate: MutPtr, callback: WasmAsyncResolvePromiseCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback")
}

public actual fun v8IsolateSetAllowWasmCodeGenerationCallback(isolate: MutPtr, callback: AllowWasmCodeGenerationCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback")
}

public actual fun v8IsolateSetHostInitializeImportMetaObjectCallback(isolate: MutPtr, callback: HostInitializeImportMetaObjectCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback")
}

public actual fun v8IsolateSetHostImportModuleDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleDynamicallyCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback")
}

public actual fun v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleWithPhaseDynamicallyCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback")
}

public actual fun v8IsolateSetHostCreateShadowRealmContextCallback(isolate: MutPtr, callback: V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback")
}

public actual fun v8IsolateSetUseCounterCallback(isolate: MutPtr, callback: UseCounterCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetUseCounterCallback")
}

public actual fun v8IsolateRequestInterrupt(isolate: ConstPtr, callback: InterruptCallback, data: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateRequestInterrupt")
}

public actual fun v8IsolateTerminateExecution(isolate: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateTerminateExecution")
}

public actual fun v8IsolateIsExecutionTerminating(isolate: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateIsExecutionTerminating")

public actual fun v8IsolateCancelTerminateExecution(isolate: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateCancelTerminateExecution")
}

public actual fun v8IsolateGetMicrotasksPolicy(isolate: ConstPtr): MicrotasksPolicy =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateGetMicrotasksPolicy")

public actual fun v8IsolateSetMicrotasksPolicy(isolate: MutPtr, policy: MicrotasksPolicy) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetMicrotasksPolicy")
}

public actual fun v8IsolatePerformMicrotaskCheckpoint(isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolatePerformMicrotaskCheckpoint")
}

public actual fun v8IsolateEnqueueMicrotask(isolate: MutPtr, function: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateEnqueueMicrotask")
}

public actual fun v8IsolateSetAllowAtomicsWait(isolate: MutPtr, allow: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetAllowAtomicsWait")
}

public actual fun v8IsolateSetWasmStreamingCallback(isolate: MutPtr, callback: V8IsolateSetWasmStreamingCallbackCallbackCallback) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateSetWasmStreamingCallback")
}

public actual fun v8IsolateDateTimeConfigurationChangeNotification(isolate: MutPtr, timeZoneDetection: TimeZoneDetection) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateDateTimeConfigurationChangeNotification")
}

public actual fun v8IsolateHasPendingBackgroundTasks(isolate: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateHasPendingBackgroundTasks")

public actual fun v8IsolateRequestGarbageCollectionForTesting(isolate: MutPtr, type: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8IsolateRequestGarbageCollectionForTesting")
}

public actual fun v8HeapProfilerTakeHeapSnapshot(isolate: MutPtr, callback: V8HeapProfilerTakeHeapSnapshotCallbackCallback, arg: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8IsolateV8HeapProfilerTakeHeapSnapshot")
}
