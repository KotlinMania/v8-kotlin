#ifndef V8_PRIMITIVE_ARRAY_PRIMITIVE_ARRAY_WRAPPER_H
#define V8_PRIMITIVE_ARRAY_PRIMITIVE_ARRAY_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8PrimitiveArrayV8PrimitiveArrayNew(void* isolate, int32_t length);
int32_t v8PrimitiveArrayV8PrimitiveArrayLength(void* arg0This);
void v8PrimitiveArrayV8PrimitiveArraySet(void* arg0This, void* isolate, int32_t arg2Index, void* item);
void* v8PrimitiveArrayV8PrimitiveArrayGet(void* arg0This, void* isolate, int32_t arg2Index);

#ifdef __cplusplus
}
#endif

#endif /* V8_PRIMITIVE_ARRAY_PRIMITIVE_ARRAY_WRAPPER_H */
