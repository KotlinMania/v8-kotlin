#ifndef V8_EXTERNAL_EXTERNAL_WRAPPER_H
#define V8_EXTERNAL_EXTERNAL_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ExternalV8ExternalNew(void* isolate, void* value);
void* v8ExternalV8ExternalValue(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_EXTERNAL_EXTERNAL_WRAPPER_H */
