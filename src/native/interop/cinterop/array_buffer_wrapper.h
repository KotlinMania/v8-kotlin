#ifndef V8_ARRAY_BUFFER_ARRAY_BUFFER_WRAPPER_H
#define V8_ARRAY_BUFFER_ARRAY_BUFFER_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator(void);
void v8ArrayBufferV8ArrayBufferAllocatorDelete(void* arg0This);
void* v8ArrayBufferV8ArrayBufferNewWithByteLength(void* isolate, uint64_t byteLength);
void* v8ArrayBufferV8ArrayBufferNewWithBackingStore(void* isolate, void* backingStore);
void v8ArrayBufferV8ArrayBufferSetDetachKey(void* arg0This, void* key);
void* v8ArrayBufferV8ArrayBufferData(void* arg0This);
bool v8ArrayBufferV8ArrayBufferIsDetachable(void* arg0This);
bool v8ArrayBufferV8ArrayBufferWasDetached(void* arg0This);
uint64_t v8ArrayBufferV8ArrayBufferByteLength(void* arg0This);
void* v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(void* isolate, uint64_t byteLength);
void* v8ArrayBufferV8ArrayBufferNewBackingStoreWithData(void* data, uint64_t byteLength, void* deleter, void* deleterData);
void* v8ArrayBufferV8BackingStoreData(void* arg0This);
uint64_t v8ArrayBufferV8BackingStoreByteLength(void* arg0This);
bool v8ArrayBufferV8BackingStoreIsShared(void* arg0This);
bool v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(void* arg0This);
void v8ArrayBufferV8BackingStoreDelete(void* arg0This);
void* v8ArrayBufferV8DataViewNew(void* arraybuffer, uint64_t byteOffset, uint64_t length);
void* v8ArrayBufferStdSharedPtrV8BackingStoreGet(void* ptr);
void v8ArrayBufferStdSharedPtrV8BackingStoreReset(void* ptr);
int64_t v8ArrayBufferStdSharedPtrV8BackingStoreUseCount(void* ptr);
void* v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(void* ptr);
void v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(void* ptr);
int64_t v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(void* ptr);
void* v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(void* handle, void* vtable);

#ifdef __cplusplus
}
#endif

#endif /* V8_ARRAY_BUFFER_ARRAY_BUFFER_WRAPPER_H */
