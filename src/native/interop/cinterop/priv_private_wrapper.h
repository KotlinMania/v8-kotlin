#ifndef V8_PRIV_PRIVATE_PRIV_PRIVATE_WRAPPER_H
#define V8_PRIV_PRIVATE_PRIV_PRIVATE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8PrivPrivateV8PrivateNew(void* isolate, void* name);
void* v8PrivPrivateV8PrivateForApi(void* isolate, void* name);
void* v8PrivPrivateV8PrivateName(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_PRIV_PRIVATE_PRIV_PRIVATE_WRAPPER_H */
