#ifndef V8_PRIMITIVES_PRIMITIVES_WRAPPER_H
#define V8_PRIMITIVES_PRIMITIVES_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8PrimitivesV8Null(void* isolate);
void* v8PrimitivesV8Undefined(void* isolate);
void* v8PrimitivesV8BooleanNew(void* isolate, bool value);

#ifdef __cplusplus
}
#endif

#endif /* V8_PRIMITIVES_PRIMITIVES_WRAPPER_H */
