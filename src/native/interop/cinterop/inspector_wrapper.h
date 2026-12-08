#ifndef V8_INSPECTOR_INSPECTOR_WRAPPER_H
#define V8_INSPECTOR_INSPECTOR_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8InspectorV8InspectorV8InspectorChannelBaseConstruct(void* buf);
void v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications(void* arg0This);
void v8InspectorV8InspectorV8InspectorClientBaseConstruct(void* buf);
int64_t v8InspectorV8InspectorV8InspectorClientGenerateUniqueId(void* arg0This);
void v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause(void* arg0This, int32_t contextGroupId);
void v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause(void* arg0This);
void v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger(void* arg0This, int32_t contextGroupId);
void v8InspectorV8InspectorV8InspectorClientConsoleApimessage(void* arg0This, int32_t contextGroupId, int32_t level, void* message, void* url, uint32_t lineNumber, uint32_t columnNumber, void* stackTrace);
void v8InspectorV8InspectorV8InspectorSessionDelete(void* arg0This);
void v8InspectorV8InspectorStringBufferDelete(void* arg0This);
void v8InspectorV8InspectorV8InspectorDelete(void* arg0This);
void* v8InspectorV8InspectorV8InspectorCreate(void* isolate, void* client);
void v8InspectorV8InspectorV8InspectorContextDestroyed(void* arg0This, void* context);
void* v8InspectorV8InspectorV8InspectorCreateStackTrace(void* arg0This, void* stackTrace);
void v8InspectorV8InspectorV8StackTraceDelete(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_INSPECTOR_INSPECTOR_WRAPPER_H */
