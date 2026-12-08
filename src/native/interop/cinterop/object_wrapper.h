#ifndef V8_OBJECT_OBJECT_WRAPPER_H
#define V8_OBJECT_OBJECT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ObjectV8ObjectNew(void* isolate);
void* v8ObjectV8ObjectNewWithPrototypeAndProperties(void* isolate, void* prototypeOrNull, void* names, void* values, uint64_t length);
void* v8ObjectV8ObjectGet(void* arg0This, void* context, void* key);
void* v8ObjectV8ObjectGetWithReceiver(void* arg0This, void* context, void* key, void* receiver);
void* v8ObjectV8ObjectGetIndex(void* arg0This, void* context, uint32_t arg2Index);
void* v8ObjectV8ObjectGetPrototype(void* arg0This);
void* v8ObjectV8ObjectGetConstructorName(void* arg0This);
int32_t v8ObjectV8ObjectGetIdentityHash(void* arg0This);
void* v8ObjectV8ObjectGetCreationContext(void* arg0This);
int32_t v8ObjectV8ObjectInternalFieldCount(void* arg0This);
void* v8ObjectV8ObjectGetInternalField(void* arg0This, int32_t arg1Index);
void* v8ObjectV8ObjectGetAlignedPointerFromInternalField(void* arg0This, int32_t arg1Index, uint16_t tag);
void v8ObjectV8ObjectSetAlignedPointerInInternalField(void* arg0This, int32_t arg1Index, void* value, uint16_t tag);
void v8ObjectV8ObjectSetInternalField(void* arg0This, int32_t arg1Index, void* data);
void* v8ObjectV8ObjectGetPrivate(void* arg0This, void* context, void* key);
void v8ObjectV8ObjectGetPropertyAttributes(void* arg0This, void* context, void* key, void* out);
void* v8ObjectV8ObjectGetOwnPropertyDescriptor(void* arg0This, void* context, void* key);
void* v8ObjectV8ObjectPreviewEntries(void* arg0This, void* isKeyValue);
void* v8ObjectV8ObjectGetRealNamedProperty(void* arg0This, void* context, void* key);
void v8ObjectV8ObjectGetRealNamedPropertyAttributes(void* arg0This, void* context, void* key, void* out);
void v8ObjectV8ObjectWrap(void* isolate, void* wrapper, void* value, uint16_t tag);
void* v8ObjectV8ObjectUnwrap(void* isolate, void* wrapper, uint16_t tag);
bool v8ObjectV8ObjectIsApiWrapper(void* arg0This);
void* v8ObjectV8ArrayNew(void* isolate, int32_t length);
void* v8ObjectV8ArrayNewWithElements(void* isolate, void* elements, uint64_t length);
uint32_t v8ObjectV8ArrayLength(void* array);
void* v8ObjectV8MapNew(void* isolate);
void v8ObjectV8MapClear(void* arg0This);
void* v8ObjectV8MapGet(void* arg0This, void* context, void* key);
void* v8ObjectV8MapSet(void* arg0This, void* context, void* key, void* value);
uint64_t v8ObjectV8MapSize(void* map);
void* v8ObjectV8MapAsArray(void* arg0This);
void* v8ObjectV8SetNew(void* isolate);
void v8ObjectV8SetClear(void* arg0This);
void* v8ObjectV8SetAdd(void* arg0This, void* context, void* key);
uint64_t v8ObjectV8SetSize(void* map);
void* v8ObjectV8SetAsArray(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_OBJECT_OBJECT_WRAPPER_H */
