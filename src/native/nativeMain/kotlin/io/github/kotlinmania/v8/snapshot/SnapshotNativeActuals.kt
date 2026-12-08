@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.snapshot

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorAddContext
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorAddDataToContext
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorAddDataToIsolate
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorConstruct
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorDestruct
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorGetIsolate
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8SnapshotCreatorSetDefaultContext
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8StartupDataCanBeRehashed
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8StartupDataDataDelete
import io.github.kotlinmania.v8.snapshot.cinterop.v8SnapshotV8StartupDataIsValid
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8SnapshotCreatorConstruct(buf: MutPtr, params: ConstPtr) {
    v8SnapshotV8SnapshotCreatorConstruct(buf.rawAddress.toCPointer<ByteVar>(), params.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8SnapshotCreatorDestruct(thisRef: MutPtr) {
    v8SnapshotV8SnapshotCreatorDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8SnapshotCreatorGetIsolate(thisRef: ConstPtr): MutPtr =
    MutPtr(v8SnapshotV8SnapshotCreatorGetIsolate(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SnapshotCreatorCreateBlob(thisRef: MutPtr, functionCodeHandling: FunctionCodeHandling): RawStartupData =
    RawStartupData()

public actual fun v8SnapshotCreatorSetDefaultContext(thisRef: MutPtr, context: ConstPtr) {
    v8SnapshotV8SnapshotCreatorSetDefaultContext(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8SnapshotCreatorAddContext(thisRef: MutPtr, context: ConstPtr): ULong =
    v8SnapshotV8SnapshotCreatorAddContext(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())

public actual fun v8SnapshotCreatorAddDataToIsolate(thisRef: MutPtr, data: ConstPtr): ULong =
    v8SnapshotV8SnapshotCreatorAddDataToIsolate(thisRef.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())

public actual fun v8SnapshotCreatorAddDataToContext(thisRef: MutPtr, context: ConstPtr, data: ConstPtr): ULong =
    v8SnapshotV8SnapshotCreatorAddDataToContext(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>())

public actual fun v8StartupDataCanBeRehashed(thisRef: ConstPtr): Boolean =
    v8SnapshotV8StartupDataCanBeRehashed(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StartupDataIsValid(thisRef: ConstPtr): Boolean =
    v8SnapshotV8StartupDataIsValid(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StartupDataDataDelete(thisRef: ConstPtr) {
    v8SnapshotV8StartupDataDataDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}
