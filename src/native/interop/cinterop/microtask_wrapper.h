#ifndef V8_MICROTASK_MICROTASK_WRAPPER_H
#define V8_MICROTASK_MICROTASK_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8MicrotaskV8MicrotaskQueueDestruct(void* queue);
void v8MicrotaskV8MicrotaskQueuePerformCheckpoint(void* isolate, void* queue);
bool v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(void* queue);
int32_t v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(void* queue);
void v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(void* isolate, void* queue, void* microtask);

#ifdef __cplusplus
}
#endif

#endif /* V8_MICROTASK_MICROTASK_WRAPPER_H */
