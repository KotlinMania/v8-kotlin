#ifndef V8_PLATFORM_PLATFORM_WRAPPER_H
#define V8_PLATFORM_PLATFORM_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void* v8PlatformV8PlatformNewDefaultPlatform(int32_t threadPoolSize, bool idleTaskSupport);
void* v8PlatformV8PlatformNewUnprotectedDefaultPlatform(int32_t threadPoolSize, bool idleTaskSupport);
void* v8PlatformV8PlatformNewSingleThreadedDefaultPlatform(bool idleTaskSupport);
void* v8PlatformV8PlatformNewCustomPlatform(int32_t threadPoolSize, bool idleTaskSupport, bool unprotected, void* context);
void v8PlatformV8PlatformDelete(void* arg0This);
bool v8PlatformV8PlatformPumpMessageLoop(void* platform, void* isolate, bool waitForWork);
void v8PlatformV8PlatformRunIdleTasks(void* platform, void* isolate, double idleTimeInSeconds);
void v8PlatformV8PlatformNotifyIsolateShutdown(void* platform, void* isolate);
void* v8PlatformStdSharedPtrV8PlatformGet(void* ptr);
void v8PlatformStdSharedPtrV8PlatformReset(void* ptr);
int64_t v8PlatformStdSharedPtrV8PlatformUseCount(void* ptr);

#ifdef __cplusplus
}
#endif

#endif /* V8_PLATFORM_PLATFORM_WRAPPER_H */
