#ifndef V8_WASM_WASM_WRAPPER_H
#define V8_WASM_WASM_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8WasmV8WasmStreamingUnpack(void* isolate, void* value, void* that);
void v8WasmV8WasmStreamingSharedPtrDestruct(void* arg0This);
void v8WasmV8WasmStreamingSetHasCompiledModuleBytes(void* arg0This);
void v8WasmV8WasmStreamingOnBytesReceived(void* arg0This, void* data, uint64_t len);
void v8WasmV8WasmStreamingFinish(void* arg0This, void* callback);
void v8WasmV8WasmStreamingAbort(void* arg0This, void* exception);
void v8WasmV8WasmStreamingSetUrl(void* arg0This, void* url, uint64_t len);
void* v8WasmV8WasmModuleObjectFromCompiledModule(void* isolate, void* compiledModule);
void* v8WasmV8WasmModuleObjectGetCompiledModule(void* arg0This);
void* v8WasmV8WasmModuleObjectCompile(void* isolate, void* wireBytesData, uint64_t length);
void* v8WasmV8CompiledWasmModuleGetWireBytesRef(void* arg0This, void* length);
void* v8WasmV8CompiledWasmModuleSourceUrl(void* arg0This, void* length);
void v8WasmV8CompiledWasmModuleDelete(void* arg0This);
void* v8WasmV8WasmMemoryObjectBuffer(void* arg0This);
void* v8WasmV8WasmModuleCompilationNew(void);
void v8WasmV8WasmModuleCompilationDelete(void* arg0This);
void v8WasmV8WasmModuleCompilationOnBytesReceived(void* arg0This, void* bytes, uint64_t size);
void v8WasmV8WasmModuleCompilationFinish(void* arg0This, void* isolate, void* cachingCallback, void* resolutionCallback, void* resolutionData, void* dropResolutionData);
void v8WasmV8WasmModuleCompilationAbort(void* arg0This);
void v8WasmV8WasmModuleCompilationSetHasCompiledModuleBytes(void* arg0This);
void v8WasmV8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(void* arg0This, void* callback, void* data, void* dropData);
void v8WasmV8WasmModuleCompilationSetUrl(void* arg0This, void* url, uint64_t length);

#ifdef __cplusplus
}
#endif

#endif /* V8_WASM_WASM_WRAPPER_H */
