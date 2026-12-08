#ifndef V8_SCOPE_RAW_SCOPE_RAW_WRAPPER_H
#define V8_SCOPE_RAW_SCOPE_RAW_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ScopeRawV8IsolateGetCurrent(void);
void* v8ScopeRawV8IsolateGetCurrentContext(void* isolate);
void* v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(void* isolate);
void* v8ScopeRawV8IsolateThrowException(void* isolate, void* exception);
void* v8ScopeRawV8IsolateGetDataFromSnapshotOnce(void* arg0This, uint64_t arg1Index);
void* v8ScopeRawV8IsolateGetCurrentHostDefinedOptions(void* arg0This);
void v8ScopeRawV8ContextEnter(void* arg0This);
void v8ScopeRawV8ContextExit(void* arg0This);
void* v8ScopeRawV8ContextGetDataFromSnapshotOnce(void* arg0This, uint64_t arg1Index);
void v8ScopeRawV8ContextSetPromiseHooks(void* arg0This, void* initHook, void* beforeHook, void* afterHook, void* resolveHook);
void v8ScopeRawV8ContextSetContinuationPreservedEmbedderData(void* arg0This, void* value);
void* v8ScopeRawV8ContextGetContinuationPreservedEmbedderData(void* arg0This);
void v8ScopeRawV8HandleScopeConstruct(void* buf, void* isolate);
void v8ScopeRawV8HandleScopeDestruct(void* arg0This);
void* v8ScopeRawV8LocalNew(void* isolate, void* other);
void* v8ScopeRawV8Undefined(void* isolate);
void v8ScopeRawV8TryCatchConstruct(void* buf, void* isolate);
void v8ScopeRawV8TryCatchDestruct(void* arg0This);
bool v8ScopeRawV8TryCatchHasCaught(void* arg0This);
bool v8ScopeRawV8TryCatchCanContinue(void* arg0This);
bool v8ScopeRawV8TryCatchHasTerminated(void* arg0This);
bool v8ScopeRawV8TryCatchIsVerbose(void* arg0This);
void v8ScopeRawV8TryCatchSetVerbose(void* arg0This, bool value);
void v8ScopeRawV8TryCatchSetCaptureMessage(void* arg0This, bool value);
void v8ScopeRawV8TryCatchReset(void* arg0This);
void* v8ScopeRawV8TryCatchException(void* arg0This);
void* v8ScopeRawV8TryCatchStackTrace(void* arg0This, void* context);
void* v8ScopeRawV8TryCatchMessage(void* arg0This);
void* v8ScopeRawV8TryCatchReThrow(void* arg0This);
void v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(void* arg0This);
void v8ScopeRawV8AllowJavascriptExecutionScopeConstruct(void* buf, void* isolate);
void v8ScopeRawV8AllowJavascriptExecutionScopeDestruct(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_SCOPE_RAW_SCOPE_RAW_WRAPPER_H */
