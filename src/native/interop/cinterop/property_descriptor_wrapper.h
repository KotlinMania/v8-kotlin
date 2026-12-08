#ifndef V8_PROPERTY_DESCRIPTOR_PROPERTY_DESCRIPTOR_WRAPPER_H
#define V8_PROPERTY_DESCRIPTOR_PROPERTY_DESCRIPTOR_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8PropertyDescriptorV8PropertyDescriptorConstruct(void* out);
void v8PropertyDescriptorV8PropertyDescriptorConstructValue(void* arg0This, void* value);
void v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(void* arg0This, void* value, bool writable);
void v8PropertyDescriptorV8PropertyDescriptorConstructGetSet(void* arg0This, void* get, void* set);
void v8PropertyDescriptorV8PropertyDescriptorDestruct(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorConfigurable(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorEnumerable(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorWritable(void* arg0This);
void* v8PropertyDescriptorV8PropertyDescriptorValue(void* arg0This);
void* v8PropertyDescriptorV8PropertyDescriptorGet(void* arg0This);
void* v8PropertyDescriptorV8PropertyDescriptorSet(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorHasConfigurable(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorHasEnumerable(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorHasWritable(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorHasValue(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorHasGet(void* arg0This);
bool v8PropertyDescriptorV8PropertyDescriptorHasSet(void* arg0This);
void v8PropertyDescriptorV8PropertyDescriptorSetEnumerable(void* arg0This, bool enumerable);
void v8PropertyDescriptorV8PropertyDescriptorSetConfigurable(void* arg0This, bool configurable);

#ifdef __cplusplus
}
#endif

#endif /* V8_PROPERTY_DESCRIPTOR_PROPERTY_DESCRIPTOR_WRAPPER_H */
