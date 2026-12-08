#ifndef V8_NUMBER_NUMBER_WRAPPER_H
#define V8_NUMBER_NUMBER_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8NumberV8NumberNew(void* isolate, double value);
double v8NumberV8NumberValue(void* arg0This);
void* v8NumberV8IntegerNew(void* isolate, int32_t value);
void* v8NumberV8IntegerNewFromUnsigned(void* isolate, uint32_t value);
int64_t v8NumberV8IntegerValue(void* arg0This);
uint32_t v8NumberV8Uint32Value(void* arg0This);
int32_t v8NumberV8Int32Value(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_NUMBER_NUMBER_WRAPPER_H */
