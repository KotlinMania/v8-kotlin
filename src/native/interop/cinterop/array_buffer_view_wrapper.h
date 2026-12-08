#ifndef V8_ARRAY_BUFFER_VIEW_ARRAY_BUFFER_VIEW_WRAPPER_H
#define V8_ARRAY_BUFFER_VIEW_ARRAY_BUFFER_VIEW_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ArrayBufferViewV8ArrayBufferViewBuffer(void* arg0This);
void* v8ArrayBufferViewV8ArrayBufferViewBufferData(void* arg0This);
uint64_t v8ArrayBufferViewV8ArrayBufferViewByteLength(void* arg0This);
uint64_t v8ArrayBufferViewV8ArrayBufferViewByteOffset(void* arg0This);
bool v8ArrayBufferViewV8ArrayBufferViewHasBuffer(void* arg0This);
uint64_t v8ArrayBufferViewV8ArrayBufferViewCopyContents(void* arg0This, void* dest, int32_t byteLength);

#ifdef __cplusplus
}
#endif

#endif /* V8_ARRAY_BUFFER_VIEW_ARRAY_BUFFER_VIEW_WRAPPER_H */
