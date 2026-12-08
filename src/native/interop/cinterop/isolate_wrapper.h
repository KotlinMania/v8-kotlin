#ifndef V8_ISOLATE_ISOLATE_WRAPPER_H
#define V8_ISOLATE_ISOLATE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8IsolateV8IsolateNew(void* params);
void v8IsolateV8IsolateDispose(void* arg0This);
uint32_t v8IsolateV8IsolateGetNumberOfDataSlots(void* arg0This);
void* v8IsolateV8IsolateGetData(void* isolate, uint32_t slot);
void v8IsolateV8IsolateSetData(void* isolate, uint32_t slot, void* data);
void v8IsolateV8IsolateEnter(void* arg0This);
void v8IsolateV8IsolateExit(void* arg0This);
void* v8IsolateV8IsolateGetCurrent(void);
void v8IsolateV8IsolateMemoryPressureNotification(void* arg0This, uint8_t level);
void v8IsolateV8IsolateClearKeptObjects(void* isolate);
void v8IsolateV8IsolateLowMemoryNotification(void* isolate);
void v8IsolateV8IsolateGetHeapStatistics(void* arg0This, void* s);
void v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(void* arg0This, bool capture, int32_t frameLimit);
bool v8IsolateV8IsolateAddMessageListener(void* isolate, void* callback);
void v8IsolateV8IsolateRemoveGcprologueCallback(void* isolate, void* callback, void* data);
void v8IsolateV8IsolateRemoveGcepilogueCallback(void* isolate, void* callback, void* data);
uint64_t v8IsolateV8IsolateNumberOfHeapSpaces(void* isolate);
bool v8IsolateV8IsolateGetHeapSpaceStatistics(void* isolate, void* spaceStatistics, uint64_t arg2Index);
bool v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(void* isolate, void* codeStatistics);
void v8IsolateV8IsolateAddNearHeapLimitCallback(void* isolate, void* callback, void* data);
void v8IsolateV8IsolateRemoveNearHeapLimitCallback(void* isolate, void* callback, uint64_t heapLimit);
void v8IsolateV8IsolateSetOomerrorHandler(void* isolate, void* callback);
int64_t v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(void* isolate, int64_t changeInBytes);
void* v8IsolateV8IsolateGetCppHeap(void* isolate);
void v8IsolateV8IsolateSetPrepareStackTraceCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetPromiseHook(void* isolate, void* hook);
void v8IsolateV8IsolateSetPromiseRejectCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(void* isolate, void* callback);
void v8IsolateV8IsolateSetUseCounterCallback(void* isolate, void* callback);
void v8IsolateV8IsolateRequestInterrupt(void* isolate, void* callback, void* data);
void v8IsolateV8IsolateTerminateExecution(void* isolate);
bool v8IsolateV8IsolateIsExecutionTerminating(void* isolate);
void v8IsolateV8IsolateCancelTerminateExecution(void* isolate);
void v8IsolateV8IsolateSetMicrotasksPolicy(void* isolate, int32_t policy);
void v8IsolateV8IsolatePerformMicrotaskCheckpoint(void* isolate);
void v8IsolateV8IsolateEnqueueMicrotask(void* isolate, void* function);
void v8IsolateV8IsolateSetAllowAtomicsWait(void* isolate, bool allow);
void v8IsolateV8IsolateSetWasmStreamingCallback(void* isolate, void* callback);
void v8IsolateV8IsolateDateTimeConfigurationChangeNotification(void* isolate, int32_t timeZoneDetection);
bool v8IsolateV8IsolateHasPendingBackgroundTasks(void* isolate);
void v8IsolateV8IsolateRequestGarbageCollectionForTesting(void* isolate, uint64_t type);
void v8IsolateV8HeapProfilerTakeHeapSnapshot(void* isolate, void* callback, void* arg);

#ifdef __cplusplus
}
#endif

#endif /* V8_ISOLATE_ISOLATE_WRAPPER_H */
