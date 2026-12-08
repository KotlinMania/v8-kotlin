#ifndef V8_ICU_ICU_WRAPPER_H
#define V8_ICU_ICU_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

uint64_t v8IcuIcuGetDefaultLocale(void* output, uint64_t outputLen);
void v8IcuIcuSetDefaultLocale(void* locale);
void v8IcuUdataSetCommonData77(void* arg0This, void* errorCode);

#ifdef __cplusplus
}
#endif

#endif /* V8_ICU_ICU_WRAPPER_H */
