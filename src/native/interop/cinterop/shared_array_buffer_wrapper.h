#ifndef V8_SHARED_ARRAY_BUFFER_SHARED_ARRAY_BUFFER_WRAPPER_H
#define V8_SHARED_ARRAY_BUFFER_SHARED_ARRAY_BUFFER_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8SharedArrayBufferV8SharedArrayBufferNewWithByteLength(void* isolate, uint64_t byteLength);
void* v8SharedArrayBufferV8SharedArrayBufferNewWithBackingStore(void* isolate, void* backingStore);
uint64_t v8SharedArrayBufferV8SharedArrayBufferByteLength(void* arg0This);
void* v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithByteLength(void* isolate, uint64_t byteLength);
void* v8SharedArrayBufferV8SharedArrayBufferNewBackingStoreWithData(void* data, uint64_t byteLength, void* deleter, void* deleterData);

#ifdef __cplusplus
}
#endif

#endif /* V8_SHARED_ARRAY_BUFFER_SHARED_ARRAY_BUFFER_WRAPPER_H */
