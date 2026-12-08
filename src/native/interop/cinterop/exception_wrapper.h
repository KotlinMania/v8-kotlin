#ifndef V8_EXCEPTION_EXCEPTION_WRAPPER_H
#define V8_EXCEPTION_EXCEPTION_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ExceptionV8MessageGet(void* arg0This);
void* v8ExceptionV8MessageGetSourceLine(void* arg0This, void* context);
void* v8ExceptionV8MessageGetScriptResourceName(void* arg0This);
int32_t v8ExceptionV8MessageGetLineNumber(void* arg0This, void* context);
int32_t v8ExceptionV8MessageGetStartPosition(void* arg0This);
int32_t v8ExceptionV8MessageGetEndPosition(void* arg0This);
int32_t v8ExceptionV8MessageGetWasmFunctionIndex(void* arg0This);
int32_t v8ExceptionV8MessageErrorLevel(void* arg0This);
int32_t v8ExceptionV8MessageGetStartColumn(void* arg0This);
int32_t v8ExceptionV8MessageGetEndColumn(void* arg0This);
bool v8ExceptionV8MessageIsSharedCrossOrigin(void* arg0This);
bool v8ExceptionV8MessageIsOpaque(void* arg0This);
void* v8ExceptionV8MessageGetStackTrace(void* arg0This);
void* v8ExceptionV8StackTraceCurrentStackTrace(void* isolate, int32_t frameLimit);
void* v8ExceptionV8StackTraceCurrentScriptNameOrSourceUrl(void* isolate);
int32_t v8ExceptionV8StackTraceGetFrameCount(void* arg0This);
void* v8ExceptionV8StackTraceGetFrame(void* arg0This, void* isolate, uint32_t arg2Index);
int32_t v8ExceptionV8StackFrameGetLineNumber(void* arg0This);
int32_t v8ExceptionV8StackFrameGetColumn(void* arg0This);
int32_t v8ExceptionV8StackFrameGetScriptId(void* arg0This);
void* v8ExceptionV8StackFrameGetScriptName(void* arg0This);
void* v8ExceptionV8StackFrameGetScriptNameOrSourceUrl(void* arg0This);
void* v8ExceptionV8StackFrameGetScriptSource(void* arg0This);
void* v8ExceptionV8StackFrameGetScriptSourceMappingUrl(void* arg0This);
void* v8ExceptionV8StackFrameGetFunctionName(void* arg0This);
bool v8ExceptionV8StackFrameIsEval(void* arg0This);
bool v8ExceptionV8StackFrameIsConstructor(void* arg0This);
bool v8ExceptionV8StackFrameIsWasm(void* arg0This);
bool v8ExceptionV8StackFrameIsUserJavaScript(void* arg0This);
void* v8ExceptionV8ExceptionError(void* message);
void* v8ExceptionV8ExceptionRangeError(void* message);
void* v8ExceptionV8ExceptionReferenceError(void* message);
void* v8ExceptionV8ExceptionSyntaxError(void* message);
void* v8ExceptionV8ExceptionTypeError(void* message);
void* v8ExceptionV8ExceptionCreateMessage(void* isolate, void* exception);
void* v8ExceptionV8ExceptionGetStackTrace(void* exception);

#ifdef __cplusplus
}
#endif

#endif /* V8_EXCEPTION_EXCEPTION_WRAPPER_H */
