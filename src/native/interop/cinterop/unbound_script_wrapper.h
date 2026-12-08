#ifndef V8_UNBOUND_SCRIPT_UNBOUND_SCRIPT_WRAPPER_H
#define V8_UNBOUND_SCRIPT_UNBOUND_SCRIPT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8UnboundScriptV8UnboundScriptBindToCurrentContext(void* script);
void* v8UnboundScriptV8UnboundScriptCreateCodeCache(void* script);
void* v8UnboundScriptV8UnboundScriptGetSourceMappingUrl(void* script);
void* v8UnboundScriptV8UnboundScriptGetSourceUrl(void* script);

#ifdef __cplusplus
}
#endif

#endif /* V8_UNBOUND_SCRIPT_UNBOUND_SCRIPT_WRAPPER_H */
