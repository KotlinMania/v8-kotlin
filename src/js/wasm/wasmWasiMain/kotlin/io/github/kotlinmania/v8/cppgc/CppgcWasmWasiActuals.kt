@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.cppgc

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun cppgcInitializeProcess(platform: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcInitializeProcess")
}

@kotlin.wasm.WasmImport("v8", "v8CppgcCppgcShutdownProcess")
private external fun wasiV8CppgcCppgcShutdownProcess(): Unit

public actual fun cppgcShutdownProcess(): Unit =
    wasiV8CppgcCppgcShutdownProcess()

public actual fun v8CppHeapCreate(platform: MutPtr, markingSupport: MarkingType, sweepingSupport: SweepingType): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcV8CppHeapCreate")

public actual fun v8CppHeapTerminate(heap: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcV8CppHeapTerminate")
}

public actual fun v8CppHeapDelete(heap: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcV8CppHeapDelete")
}

public actual fun cppgcMakeGarbageCollectable(heap: MutPtr, size: ULong, alignment: ULong): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcMakeGarbageCollectable")

public actual fun cppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting")
}

public actual fun cppgcHeapCollectGarbageForTesting(heap: MutPtr, stackState: EmbedderStackState) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcHeapCollectGarbageForTesting")
}

public actual fun cppgcVisitorTraceMember(visitor: MutPtr, member: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcVisitorTraceMember")
}

public actual fun cppgcVisitorTraceWeakMember(visitor: MutPtr, member: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcVisitorTraceWeakMember")
}

public actual fun cppgcVisitorTraceTracedReference(visitor: MutPtr, reference: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcVisitorTraceTracedReference")
}

public actual fun cppgcMemberConstruct(member: MutPtr, obj: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcMemberConstruct")
}

public actual fun cppgcMemberDestruct(member: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcMemberDestruct")
}

public actual fun cppgcMemberGet(member: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcMemberGet")

public actual fun cppgcMemberAssign(member: MutPtr, other: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcMemberAssign")
}

public actual fun cppgcWeakMemberConstruct(member: MutPtr, obj: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakMemberConstruct")
}

public actual fun cppgcWeakMemberDestruct(member: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakMemberDestruct")
}

public actual fun cppgcWeakMemberGet(member: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakMemberGet")

public actual fun cppgcWeakMemberAssign(member: MutPtr, other: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakMemberAssign")
}

public actual fun cppgcPersistentConstruct(obj: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcPersistentConstruct")

public actual fun cppgcPersistentDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcPersistentDestruct")
}

public actual fun cppgcPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcPersistentAssign")
}

public actual fun cppgcPersistentGet(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcPersistentGet")

public actual fun cppgcWeakPersistentConstruct(obj: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakPersistentConstruct")

public actual fun cppgcWeakPersistentDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakPersistentDestruct")
}

public actual fun cppgcWeakPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakPersistentAssign")
}

public actual fun cppgcWeakPersistentGet(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8CppgcCppgcWeakPersistentGet")
