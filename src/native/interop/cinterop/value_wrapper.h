#ifndef V8_VALUE_VALUE_WRAPPER_H
#define V8_VALUE_VALUE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

bool v8ValueV8ValueIsUndefined(void* arg0This);
bool v8ValueV8ValueIsNull(void* arg0This);
bool v8ValueV8ValueIsNullOrUndefined(void* arg0This);
bool v8ValueV8ValueIsTrue(void* arg0This);
bool v8ValueV8ValueIsFalse(void* arg0This);
bool v8ValueV8ValueIsName(void* arg0This);
bool v8ValueV8ValueIsString(void* arg0This);
bool v8ValueV8ValueIsSymbol(void* arg0This);
bool v8ValueV8ValueIsFunction(void* arg0This);
bool v8ValueV8ValueIsArray(void* arg0This);
bool v8ValueV8ValueIsObject(void* arg0This);
bool v8ValueV8ValueIsBigInt(void* arg0This);
bool v8ValueV8ValueIsBoolean(void* arg0This);
bool v8ValueV8ValueIsNumber(void* arg0This);
bool v8ValueV8ValueIsExternal(void* arg0This);
bool v8ValueV8ValueIsInt32(void* arg0This);
bool v8ValueV8ValueIsUint32(void* arg0This);
bool v8ValueV8ValueIsDate(void* arg0This);
bool v8ValueV8ValueIsArgumentsObject(void* arg0This);
bool v8ValueV8ValueIsBigIntObject(void* arg0This);
bool v8ValueV8ValueIsBooleanObject(void* arg0This);
bool v8ValueV8ValueIsNumberObject(void* arg0This);
bool v8ValueV8ValueIsStringObject(void* arg0This);
bool v8ValueV8ValueIsSymbolObject(void* arg0This);
bool v8ValueV8ValueIsNativeError(void* arg0This);
bool v8ValueV8ValueIsRegExp(void* arg0This);
bool v8ValueV8ValueIsAsyncFunction(void* arg0This);
bool v8ValueV8ValueIsGeneratorFunction(void* arg0This);
bool v8ValueV8ValueIsGeneratorObject(void* arg0This);
bool v8ValueV8ValueIsPromise(void* arg0This);
bool v8ValueV8ValueIsMap(void* arg0This);
bool v8ValueV8ValueIsSet(void* arg0This);
bool v8ValueV8ValueIsMapIterator(void* arg0This);
bool v8ValueV8ValueIsSetIterator(void* arg0This);
bool v8ValueV8ValueIsSetGeneratorObject(void* arg0This);
bool v8ValueV8ValueIsWeakMap(void* arg0This);
bool v8ValueV8ValueIsWeakSet(void* arg0This);
bool v8ValueV8ValueIsArrayBuffer(void* arg0This);
bool v8ValueV8ValueIsArrayBufferView(void* arg0This);
bool v8ValueV8ValueIsTypedArray(void* arg0This);
bool v8ValueV8ValueIsUint8Array(void* arg0This);
bool v8ValueV8ValueIsUint8ClampedArray(void* arg0This);
bool v8ValueV8ValueIsInt8Array(void* arg0This);
bool v8ValueV8ValueIsUint16Array(void* arg0This);
bool v8ValueV8ValueIsInt16Array(void* arg0This);
bool v8ValueV8ValueIsUint32Array(void* arg0This);
bool v8ValueV8ValueIsInt32Array(void* arg0This);
bool v8ValueV8ValueIsFloat16Array(void* arg0This);
bool v8ValueV8ValueIsFloat32Array(void* arg0This);
bool v8ValueV8ValueIsFloat64Array(void* arg0This);
bool v8ValueV8ValueIsBigInt64Array(void* arg0This);
bool v8ValueV8ValueIsBigUint64Array(void* arg0This);
bool v8ValueV8ValueIsDataView(void* arg0This);
bool v8ValueV8ValueIsSharedArrayBuffer(void* arg0This);
bool v8ValueV8ValueIsProxy(void* arg0This);
bool v8ValueV8ValueIsWasmMemoryObject(void* arg0This);
bool v8ValueV8ValueIsWasmModuleObject(void* arg0This);
bool v8ValueV8ValueIsModuleNamespaceObject(void* arg0This);
bool v8ValueV8ValueStrictEquals(void* arg0This, void* that);
bool v8ValueV8ValueSameValue(void* arg0This, void* that);
void v8ValueV8ValueInstanceOf(void* arg0This, void* context, void* object, void* out);
void* v8ValueV8ValueToBigInt(void* arg0This, void* context);
void* v8ValueV8ValueToNumber(void* arg0This, void* context);
void* v8ValueV8ValueToString(void* arg0This, void* context);
void* v8ValueV8ValueToDetailString(void* arg0This, void* context);
void* v8ValueV8ValueToObject(void* arg0This, void* context);
void* v8ValueV8ValueToInteger(void* arg0This, void* context);
void* v8ValueV8ValueToUint32(void* arg0This, void* context);
void* v8ValueV8ValueToInt32(void* arg0This, void* context);
void* v8ValueV8ValueToBoolean(void* arg0This, void* isolate);
void v8ValueV8ValueNumberValue(void* arg0This, void* context, void* out);
void v8ValueV8ValueIntegerValue(void* arg0This, void* context, void* out);
void v8ValueV8ValueUint32Value(void* arg0This, void* context, void* out);
void v8ValueV8ValueInt32Value(void* arg0This, void* context, void* out);
bool v8ValueV8ValueBooleanValue(void* arg0This, void* isolate);
uint32_t v8ValueV8ValueGetHash(void* arg0This);
void* v8ValueV8ValueTypeOf(void* arg0This, void* isolate);

#ifdef __cplusplus
}
#endif

#endif /* V8_VALUE_VALUE_WRAPPER_H */
