#ifndef V8_VALUE_SERIALIZER_VALUE_SERIALIZER_WRAPPER_H
#define V8_VALUE_SERIALIZER_VALUE_SERIALIZER_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8ValueSerializerV8ValueSerializerDelegateConstruct(void* buf);
void v8ValueSerializerV8ValueSerializerConstruct(void* buf, void* isolate, void* delegate);
void v8ValueSerializerV8ValueSerializerDestruct(void* arg0This);
void v8ValueSerializerV8ValueSerializerRelease(void* arg0This, void* ptr, void* size);
void v8ValueSerializerV8ValueSerializerWriteHeader(void* arg0This);
void v8ValueSerializerV8ValueSerializerWriteUint32(void* arg0This, uint32_t value);
void v8ValueSerializerV8ValueSerializerWriteUint64(void* arg0This, uint64_t value);
void v8ValueSerializerV8ValueSerializerWriteDouble(void* arg0This, double value);
void v8ValueSerializerV8ValueSerializerWriteRawBytes(void* arg0This, void* source, uint64_t length);
void v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(void* arg0This, bool mode);

#ifdef __cplusplus
}
#endif

#endif /* V8_VALUE_SERIALIZER_VALUE_SERIALIZER_WRAPPER_H */
