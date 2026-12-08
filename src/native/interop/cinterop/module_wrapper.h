#ifndef V8_MODULE_MODULE_WRAPPER_H
#define V8_MODULE_MODULE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ModuleV8ModuleGetException(void* arg0This);
void* v8ModuleV8ModuleGetModuleRequests(void* arg0This);
void v8ModuleV8ModuleSourceOffsetToLocation(void* arg0This, int32_t offset, void* out);
void* v8ModuleV8ModuleGetModuleNamespace(void* arg0This);
int32_t v8ModuleV8ModuleGetIdentityHash(void* arg0This);
int32_t v8ModuleV8ModuleScriptId(void* arg0This);
void* v8ModuleV8ModuleEvaluate(void* arg0This, void* context);
bool v8ModuleV8ModuleIsGraphAsync(void* arg0This);
bool v8ModuleV8ModuleIsSourceTextModule(void* arg0This);
bool v8ModuleV8ModuleIsSyntheticModule(void* arg0This);
void* v8ModuleV8ModuleCreateSyntheticModule(void* isolate, void* moduleName, uint64_t exportNamesLen, void* exportNamesRaw, void* evaluationSteps);
void* v8ModuleV8ModuleGetUnboundModuleScript(void* arg0This);
int32_t v8ModuleV8LocationGetLineNumber(void* arg0This);
int32_t v8ModuleV8LocationGetColumnNumber(void* arg0This);
void* v8ModuleV8ModuleRequestGetSpecifier(void* arg0This);
int32_t v8ModuleV8ModuleRequestGetSourceOffset(void* arg0This);
void* v8ModuleV8ModuleRequestGetImportAttributes(void* arg0This);
uint64_t v8ModuleV8ModuleGetStalledTopLevelAwaitMessage(void* arg0This, void* isolate, void* outVec, uint64_t vecLen);

#ifdef __cplusplus
}
#endif

#endif /* V8_MODULE_MODULE_WRAPPER_H */
