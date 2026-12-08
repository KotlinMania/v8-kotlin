#ifndef V8_BIGINT_BIGINT_WRAPPER_H
#define V8_BIGINT_BIGINT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8BigintV8BigIntNew(void* isolate, int64_t value);
void* v8BigintV8BigIntNewFromUnsigned(void* isolate, uint64_t value);
void* v8BigintV8BigIntNewFromWords(void* context, int32_t signBit, int32_t wordCount, void* words);
uint64_t v8BigintV8BigIntUint64Value(void* arg0This, void* lossless);
int64_t v8BigintV8BigIntInt64Value(void* arg0This, void* lossless);
int32_t v8BigintV8BigIntWordCount(void* arg0This);
void v8BigintV8BigIntToWordsArray(void* arg0This, void* signBit, void* wordCount, void* words);

#ifdef __cplusplus
}
#endif

#endif /* V8_BIGINT_BIGINT_WRAPPER_H */
