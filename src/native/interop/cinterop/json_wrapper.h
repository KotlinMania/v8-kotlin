#ifndef V8_JSON_JSON_WRAPPER_H
#define V8_JSON_JSON_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8JsonV8JsonParse(void* context, void* jsonString);
void* v8JsonV8JsonStringify(void* context, void* jsonObject);

#ifdef __cplusplus
}
#endif

#endif /* V8_JSON_JSON_WRAPPER_H */
