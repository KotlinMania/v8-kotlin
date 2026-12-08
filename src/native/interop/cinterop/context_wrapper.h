#ifndef V8_CONTEXT_CONTEXT_WRAPPER_H
#define V8_CONTEXT_CONTEXT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ContextV8ContextNew(void* isolate, void* templ, void* globalObject, void* microtaskQueue);
void* v8ContextV8IsolateGetCurrent(void);
void* v8ContextV8ContextGlobal(void* arg0This);
void* v8ContextV8ContextGetExtrasBindingObject(void* arg0This);
uint32_t v8ContextV8ContextGetNumberOfEmbedderDataFields(void* arg0This);
void* v8ContextV8ContextGetAlignedPointerFromEmbedderData(void* arg0This, int32_t arg1Index);
void v8ContextV8ContextSetAlignedPointerInEmbedderData(void* arg0This, int32_t arg1Index, void* value);
void* v8ContextV8ContextGetEmbedderData(void* arg0This, int32_t arg1Index);
void v8ContextV8ContextSetEmbedderData(void* arg0This, int32_t arg1Index, void* value);
void* v8ContextV8ContextFromSnapshot(void* isolate, uint64_t contextSnapshotIndex, void* globalObject, void* microtaskQueue);
void* v8ContextV8ContextGetSecurityToken(void* arg0This);
void v8ContextV8ContextSetSecurityToken(void* arg0This, void* value);
void v8ContextV8ContextUseDefaultSecurityToken(void* arg0This);
void v8ContextV8ContextAllowCodeGenerationFromStrings(void* arg0This, bool allow);
bool v8ContextV8ContextIsCodeGenerationFromStringsAllowed(void* arg0This);
void* v8ContextV8ContextGetMicrotaskQueue(void* arg0This);
void v8ContextV8ContextSetMicrotaskQueue(void* arg0This, void* microtaskQueue);

#ifdef __cplusplus
}
#endif

#endif /* V8_CONTEXT_CONTEXT_WRAPPER_H */
