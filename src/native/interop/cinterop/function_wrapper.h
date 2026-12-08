#ifndef V8_FUNCTION_FUNCTION_WRAPPER_H
#define V8_FUNCTION_FUNCTION_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8FunctionV8FunctionNew(void* context, void* callback, void* dataOrNull, int32_t length, int32_t constructorBehavior, int32_t sideEffectType);
void* v8FunctionV8FunctionCall(void* arg0This, void* context, void* arg2Recv, int32_t argc, void* argv);
void* v8FunctionV8FunctionNewInstance(void* arg0This, void* context, int32_t argc, void* argv);
void* v8FunctionV8FunctionGetName(void* arg0This);
void v8FunctionV8FunctionSetName(void* arg0This, void* name);
int32_t v8FunctionV8FunctionGetScriptColumnNumber(void* arg0This);
int32_t v8FunctionV8FunctionGetScriptLineNumber(void* arg0This);
int32_t v8FunctionV8FunctionScriptId(void* arg0This);
void* v8FunctionV8FunctionGetScriptOrigin(void* arg0This);
void* v8FunctionV8FunctionCreateCodeCache(void* script);
void* v8FunctionV8FunctionCallbackInfoGetIsolate(void* arg0This);
void* v8FunctionV8FunctionCallbackInfoData(void* arg0This);
void* v8FunctionV8FunctionCallbackInfoThis(void* arg0This);
void* v8FunctionV8FunctionCallbackInfoNewTarget(void* arg0This);
bool v8FunctionV8FunctionCallbackInfoIsConstructCall(void* arg0This);
void* v8FunctionV8FunctionCallbackInfoGet(void* arg0This, int32_t arg1Index);
int32_t v8FunctionV8FunctionCallbackInfoLength(void* arg0This);
uint64_t v8FunctionV8FunctionCallbackInfoGetReturnValue(void* arg0This);
void* v8FunctionV8PropertyCallbackInfoGetIsolate(void* arg0This);
void* v8FunctionV8PropertyCallbackInfoData(void* arg0This);
void* v8FunctionV8PropertyCallbackInfoHolder(void* arg0This);
uint64_t v8FunctionV8PropertyCallbackInfoGetReturnValue(void* arg0This);
bool v8FunctionV8PropertyCallbackInfoShouldThrowOnError(void* arg0This);
void v8FunctionV8ReturnValueValueSet(void* arg0This, void* value);
void v8FunctionV8ReturnValueValueSetBool(void* arg0This, bool value);
void v8FunctionV8ReturnValueValueSetInt32(void* arg0This, int32_t value);
void v8FunctionV8ReturnValueValueSetUint32(void* arg0This, uint32_t value);
void v8FunctionV8ReturnValueValueSetDouble(void* arg0This, double value);
void v8FunctionV8ReturnValueValueSetNull(void* arg0This);
void v8FunctionV8ReturnValueValueSetUndefined(void* arg0This);
void v8FunctionV8ReturnValueValueSetEmptyString(void* arg0This);
void* v8FunctionV8ReturnValueValueGet(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_FUNCTION_FUNCTION_WRAPPER_H */
