#ifndef V8_PROMISE_PROMISE_WRAPPER_H
#define V8_PROMISE_PROMISE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8PromiseV8PromiseResolverNew(void* context);
void* v8PromiseV8PromiseResolverGetPromise(void* arg0This);
bool v8PromiseV8PromiseHasHandler(void* arg0This);
void v8PromiseV8PromiseMarkAsHandled(void* arg0This);
void* v8PromiseV8PromiseResult(void* arg0This);
void* v8PromiseV8PromiseCatch(void* arg0This, void* context, void* handler);
void* v8PromiseV8PromiseThen(void* arg0This, void* context, void* handler);
void* v8PromiseV8PromiseThen2(void* arg0This, void* context, void* onFulfilled, void* onRejected);
void* v8PromiseV8PromiseRejectMessageGetPromise(void* arg0This);
void* v8PromiseV8PromiseRejectMessageGetValue(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_PROMISE_PROMISE_WRAPPER_H */
