#ifndef V8_CPPGC_CPPGC_WRAPPER_H
#define V8_CPPGC_CPPGC_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8CppgcCppgcInitializeProcess(void* platform);
void v8CppgcCppgcShutdownProcess(void);
void* v8CppgcV8CppHeapCreate(void* platform, uint8_t markingSupport, uint8_t sweepingSupport);
void v8CppgcV8CppHeapTerminate(void* heap);
void v8CppgcV8CppHeapDelete(void* heap);
void* v8CppgcCppgcMakeGarbageCollectable(void* heap, uint64_t size, uint64_t alignment);
void v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(void* heap);
void v8CppgcCppgcHeapCollectGarbageForTesting(void* heap, int32_t stackState);
void v8CppgcCppgcVisitorTraceMember(void* visitor, void* member);
void v8CppgcCppgcVisitorTraceWeakMember(void* visitor, void* member);
void v8CppgcCppgcVisitorTraceTracedReference(void* visitor, void* reference);
void v8CppgcCppgcMemberConstruct(void* member, void* obj);
void v8CppgcCppgcMemberDestruct(void* member);
void* v8CppgcCppgcMemberGet(void* member);
void v8CppgcCppgcMemberAssign(void* member, void* other);
void v8CppgcCppgcWeakMemberConstruct(void* member, void* obj);
void v8CppgcCppgcWeakMemberDestruct(void* member);
void* v8CppgcCppgcWeakMemberGet(void* member);
void v8CppgcCppgcWeakMemberAssign(void* member, void* other);
void* v8CppgcCppgcPersistentConstruct(void* obj);
void v8CppgcCppgcPersistentDestruct(void* arg0This);
void v8CppgcCppgcPersistentAssign(void* arg0This, void* ptr);
void* v8CppgcCppgcPersistentGet(void* arg0This);
void* v8CppgcCppgcWeakPersistentConstruct(void* obj);
void v8CppgcCppgcWeakPersistentDestruct(void* arg0This);
void v8CppgcCppgcWeakPersistentAssign(void* arg0This, void* ptr);
void* v8CppgcCppgcWeakPersistentGet(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_CPPGC_CPPGC_WRAPPER_H */
