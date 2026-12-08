#ifndef V8_VALUE_DESERIALIZER_VALUE_DESERIALIZER_WRAPPER_H
#define V8_VALUE_DESERIALIZER_VALUE_DESERIALIZER_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8ValueDeserializerV8ValueDeserializerDelegateConstruct(void* buf);
void v8ValueDeserializerV8ValueDeserializerConstruct(void* buf, void* isolate, void* data, uint64_t size, void* delegate);
void v8ValueDeserializerV8ValueDeserializerDestruct(void* arg0This);
void v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(void* arg0This, bool supportsLegacyWireFormat);
bool v8ValueDeserializerV8ValueDeserializerReadUint32(void* arg0This, void* value);
bool v8ValueDeserializerV8ValueDeserializerReadUint64(void* arg0This, void* value);
bool v8ValueDeserializerV8ValueDeserializerReadDouble(void* arg0This, void* value);
bool v8ValueDeserializerV8ValueDeserializerReadRawBytes(void* arg0This, uint64_t length, void* data);
uint32_t v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_VALUE_DESERIALIZER_VALUE_DESERIALIZER_WRAPPER_H */
