#ifndef V8_HANDLE_HANDLE_WRAPPER_H
#define V8_HANDLE_HANDLE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8HandleV8LocalNew(void* isolate, void* other);
void* v8HandleV8GlobalNew(void* isolate, void* data);
void* v8HandleV8GlobalNewWeak(void* isolate, void* data, void* parameter, void* callback);
void v8HandleV8GlobalReset(void* data);
void* v8HandleV8WeakCallbackInfoGetIsolate(void* arg0This);
void* v8HandleV8WeakCallbackInfoGetParameter(void* arg0This);
void v8HandleV8WeakCallbackInfoSetSecondPassCallback(void* arg0This, void* callback);
void v8HandleV8TracedReferenceConstruct(void* arg0This);
void v8HandleV8TracedReferenceDestruct(void* arg0This);
void v8HandleV8TracedReferenceReset(void* arg0This, void* isolate, void* data);
void* v8HandleV8TracedReferenceGet(void* arg0This, void* isolate);
void v8HandleV8EternalConstruct(void* arg0This);
void v8HandleV8EternalDestruct(void* arg0This);
void v8HandleV8EternalClear(void* arg0This);
void* v8HandleV8EternalGet(void* arg0This, void* isolate);
void v8HandleV8EternalSet(void* arg0This, void* isolate, void* data);
bool v8HandleV8EternalIsEmpty(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_HANDLE_HANDLE_WRAPPER_H */
