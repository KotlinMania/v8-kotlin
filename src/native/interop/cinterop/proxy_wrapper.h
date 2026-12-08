#ifndef V8_PROXY_PROXY_WRAPPER_H
#define V8_PROXY_PROXY_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8ProxyV8ProxyNew(void* context, void* target, void* handler);
void* v8ProxyV8ProxyGetHandler(void* arg0This);
void* v8ProxyV8ProxyGetTarget(void* arg0This);
bool v8ProxyV8ProxyIsRevoked(void* arg0This);
void v8ProxyV8ProxyRevoke(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_PROXY_PROXY_WRAPPER_H */
