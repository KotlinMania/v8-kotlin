#ifndef V8_TEMPLATE_TEMPLATE_WRAPPER_H
#define V8_TEMPLATE_TEMPLATE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8TemplateV8SignatureNew(void* isolate, void* templ);
void* v8TemplateV8FunctionTemplateGetFunction(void* arg0This, void* context);
void* v8TemplateV8FunctionTemplatePrototypeTemplate(void* arg0This);
void* v8TemplateV8FunctionTemplateInstanceTemplate(void* arg0This);
void v8TemplateV8FunctionTemplateSetClassName(void* arg0This, void* name);
void v8TemplateV8FunctionTemplateInherit(void* arg0This, void* parent);
void v8TemplateV8FunctionTemplateReadOnlyPrototype(void* arg0This);
void v8TemplateV8FunctionTemplateRemovePrototype(void* arg0This);
void* v8TemplateV8ObjectTemplateNew(void* isolate, void* templ);
void* v8TemplateV8ObjectTemplateNewInstance(void* arg0This, void* context);
int32_t v8TemplateV8ObjectTemplateInternalFieldCount(void* arg0This);
void v8TemplateV8ObjectTemplateSetInternalFieldCount(void* arg0This, int32_t value);
void v8TemplateV8ObjectTemplateSetIndexedPropertyHandler(void* arg0This, void* getter, void* setter, void* query, void* deleter, void* enumerator, void* definer, void* descriptor, void* dataOrNull);
void v8TemplateV8ObjectTemplateSetImmutableProto(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_TEMPLATE_TEMPLATE_WRAPPER_H */
