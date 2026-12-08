@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.snapshot

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8SnapshotCreatorConstruct(buf: MutPtr, params: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorConstruct")
}

public actual fun v8SnapshotCreatorDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorDestruct")
}

public actual fun v8SnapshotCreatorGetIsolate(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorGetIsolate")

public actual fun v8SnapshotCreatorCreateBlob(thisRef: MutPtr, functionCodeHandling: FunctionCodeHandling): RawStartupData =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorCreateBlob")

public actual fun v8SnapshotCreatorSetDefaultContext(thisRef: MutPtr, context: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorSetDefaultContext")
}

public actual fun v8SnapshotCreatorAddContext(thisRef: MutPtr, context: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorAddContext")

public actual fun v8SnapshotCreatorAddDataToIsolate(thisRef: MutPtr, data: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorAddDataToIsolate")

public actual fun v8SnapshotCreatorAddDataToContext(thisRef: MutPtr, context: ConstPtr, data: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8SnapshotCreatorAddDataToContext")

public actual fun v8StartupDataCanBeRehashed(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8StartupDataCanBeRehashed")

public actual fun v8StartupDataIsValid(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8StartupDataIsValid")

public actual fun v8StartupDataDataDelete(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SnapshotV8StartupDataDataDelete")
}
