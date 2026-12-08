#ifndef V8_SCRIPT_COMPILER_SCRIPT_COMPILER_WRAPPER_H
#define V8_SCRIPT_COMPILER_SCRIPT_COMPILER_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8ScriptCompilerV8ScriptCompilerSourceConstruct(void* buf, void* sourceString, void* origin, void* cachedData);
void v8ScriptCompilerV8ScriptCompilerSourceDestruct(void* arg0This);
void* v8ScriptCompilerV8ScriptCompilerSourceGetCachedData(void* arg0This);
void* v8ScriptCompilerV8ScriptCompilerCachedDataNew(void* data, int32_t length);
void v8ScriptCompilerV8ScriptCompilerCachedDataDelete(void* arg0This);
uint32_t v8ScriptCompilerV8ScriptCompilerCachedDataVersionTag(void);

#ifdef __cplusplus
}
#endif

#endif /* V8_SCRIPT_COMPILER_SCRIPT_COMPILER_WRAPPER_H */
