#ifndef V8_DATE_DATE_WRAPPER_H
#define V8_DATE_DATE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8DateV8DateNew(void* context, double value);
double v8DateV8DateValueOf(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_DATE_DATE_WRAPPER_H */
