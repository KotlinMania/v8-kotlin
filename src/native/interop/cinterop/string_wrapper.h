#ifndef V8_STRING_STRING_WRAPPER_H
#define V8_STRING_STRING_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8StringV8StringEmpty(void* isolate);
void* v8StringV8StringNewFromUtf8(void* isolate, void* data, int32_t newType, int32_t length);
void* v8StringV8StringNewFromOneByte(void* isolate, void* data, int32_t newType, int32_t length);
void* v8StringV8StringNewFromTwoByte(void* isolate, void* data, int32_t newType, int32_t length);
int32_t v8StringV8StringLength(void* arg0This);
int32_t v8StringV8StringUtf8Length(void* arg0This, void* isolate);
void v8StringV8StringWriteV2(void* arg0This, void* isolate, uint32_t offset, uint32_t length, void* buffer, int32_t flags);
void v8StringV8StringWriteOneByteV2(void* arg0This, void* isolate, uint32_t offset, uint32_t length, void* buffer, int32_t flags);
int32_t v8StringV8StringWriteUtf8V2(void* arg0This, void* isolate, void* buffer, uint64_t capacity, int32_t flags, void* processedCharactersReturn);
void* v8StringV8StringGetExternalStringResource(void* arg0This);
void* v8StringV8StringGetExternalStringResourceBase(void* arg0This, void* encoding);
void* v8StringV8StringNewExternalOneByteConst(void* isolate, void* onebyteConst);
void* v8StringV8StringNewExternalOneByteStatic(void* isolate, void* buffer, int32_t length);
void* v8StringV8StringNewExternalOneByte(void* isolate, void* buffer, uint64_t length, void* arg3Free);
void* v8StringV8StringNewExternalTwoByteStatic(void* isolate, void* buffer, int32_t length);
bool v8StringV8StringIsExternal(void* arg0This);
bool v8StringV8StringIsExternalOneByte(void* arg0This);
bool v8StringV8StringIsExternalTwoByte(void* arg0This);
bool v8StringV8StringIsOneByte(void* arg0This);
bool v8StringV8StringContainsOnlyOneByte(void* arg0This);
void* v8StringV8ExternalOneByteStringResourceData(void* arg0This);
uint64_t v8StringV8ExternalOneByteStringResourceLength(void* arg0This);
void v8StringV8StringValueViewConstruct(void* buf, void* isolate, void* string);
void v8StringV8StringValueViewDestruct(void* arg0This);
bool v8StringV8StringValueViewIsOneByte(void* arg0This);
void* v8StringV8StringValueViewData(void* arg0This);
int32_t v8StringV8StringValueViewLength(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_STRING_STRING_WRAPPER_H */
