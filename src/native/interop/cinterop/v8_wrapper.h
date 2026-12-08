#ifndef V8_V8_WRAPPER_H
#define V8_V8_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8V8V8SetFlagsFromCommandLine(void* argc, void* argv, void* usage);
void v8V8V8SetFlagsFromString(void* flags, uint64_t length);
void* v8V8V8GetVersion(void);
void v8V8V8InitializePlatform(void* platform);
void v8V8V8Initialize(void);
bool v8V8V8Dispose(void);
void v8V8V8DisposePlatform(void);
void v8V8V8SetFatalErrorHandler(void* that);

#ifdef __cplusplus
}
#endif

#endif /* V8_V8_WRAPPER_H */
