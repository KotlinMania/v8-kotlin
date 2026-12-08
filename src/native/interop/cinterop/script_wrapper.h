#ifndef V8_SCRIPT_SCRIPT_WRAPPER_H
#define V8_SCRIPT_SCRIPT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ScriptV8ScriptCompile(void* context, void* source, void* origin);
void* v8ScriptV8ScriptGetUnboundScript(void* script);
void* v8ScriptV8ScriptRun(void* script, void* context);
void v8ScriptV8ScriptOriginConstruct(void* buf, void* resourceName, int32_t resourceLineOffset, int32_t resourceColumnOffset, bool resourceIsSharedCrossOrigin, int32_t scriptId, void* sourceMapUrl, bool resourceIsOpaque, bool isWasm, bool isModule, void* hostDefinedOptions);
int32_t v8ScriptV8ScriptOriginScriptId(void* origin);
void* v8ScriptV8ScriptOriginResourceName(void* origin);
void* v8ScriptV8ScriptOriginSourceMapUrl(void* origin);

#ifdef __cplusplus
}
#endif

#endif /* V8_SCRIPT_SCRIPT_WRAPPER_H */
