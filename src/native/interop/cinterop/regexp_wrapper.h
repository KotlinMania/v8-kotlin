#ifndef V8_REGEXP_REGEXP_WRAPPER_H
#define V8_REGEXP_REGEXP_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8RegexpV8RegExpExec(void* arg0This, void* context, void* subject);
void* v8RegexpV8RegExpGetSource(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_REGEXP_REGEXP_WRAPPER_H */
