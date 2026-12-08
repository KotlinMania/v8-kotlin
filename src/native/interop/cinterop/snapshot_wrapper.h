#ifndef V8_SNAPSHOT_SNAPSHOT_WRAPPER_H
#define V8_SNAPSHOT_SNAPSHOT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void v8SnapshotV8SnapshotCreatorConstruct(void* buf, void* params);
void v8SnapshotV8SnapshotCreatorDestruct(void* arg0This);
void* v8SnapshotV8SnapshotCreatorGetIsolate(void* arg0This);
void v8SnapshotV8SnapshotCreatorSetDefaultContext(void* arg0This, void* context);
uint64_t v8SnapshotV8SnapshotCreatorAddContext(void* arg0This, void* context);
uint64_t v8SnapshotV8SnapshotCreatorAddDataToIsolate(void* arg0This, void* data);
uint64_t v8SnapshotV8SnapshotCreatorAddDataToContext(void* arg0This, void* context, void* data);
bool v8SnapshotV8StartupDataCanBeRehashed(void* arg0This);
bool v8SnapshotV8StartupDataIsValid(void* arg0This);
void v8SnapshotV8StartupDataDataDelete(void* arg0This);

#ifdef __cplusplus
}
#endif

#endif /* V8_SNAPSHOT_SNAPSHOT_WRAPPER_H */
