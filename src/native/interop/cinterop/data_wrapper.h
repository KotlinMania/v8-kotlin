#ifndef V8_DATA_DATA_WRAPPER_H
#define V8_DATA_DATA_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

bool v8DataV8DataEq(void* arg0This, void* other);
bool v8DataV8DataIsBigInt(void* arg0This);
bool v8DataV8DataIsBoolean(void* arg0This);
bool v8DataV8DataIsContext(void* arg0This);
bool v8DataV8DataIsFixedArray(void* arg0This);
bool v8DataV8DataIsFunctionTemplate(void* arg0This);
bool v8DataV8DataIsModule(void* arg0This);
bool v8DataV8DataIsModuleRequest(void* arg0This);
bool v8DataV8DataIsName(void* arg0This);
bool v8DataV8DataIsNumber(void* arg0This);
bool v8DataV8DataIsObjectTemplate(void* arg0This);
bool v8DataV8DataIsPrimitive(void* arg0This);
bool v8DataV8DataIsPrivate(void* arg0This);
bool v8DataV8DataIsString(void* arg0This);
bool v8DataV8DataIsSymbol(void* arg0This);
bool v8DataV8DataIsValue(void* arg0This);
bool v8DataV8ValueSameValue(void* arg0This, void* other);
bool v8DataV8ValueStrictEquals(void* arg0This, void* other);

#ifdef __cplusplus
}
#endif

#endif /* V8_DATA_DATA_WRAPPER_H */
