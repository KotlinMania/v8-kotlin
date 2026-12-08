#ifndef V8_UNBOUND_MODULE_SCRIPT_UNBOUND_MODULE_SCRIPT_WRAPPER_H
#define V8_UNBOUND_MODULE_SCRIPT_UNBOUND_MODULE_SCRIPT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8UnboundModuleScriptV8UnboundModuleScriptCreateCodeCache(void* script);
void* v8UnboundModuleScriptV8UnboundModuleScriptGetSourceMappingUrl(void* script);
void* v8UnboundModuleScriptV8UnboundModuleScriptGetSourceUrl(void* script);

#ifdef __cplusplus
}
#endif

#endif /* V8_UNBOUND_MODULE_SCRIPT_UNBOUND_MODULE_SCRIPT_WRAPPER_H */
