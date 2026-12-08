@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.cppgc

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcHeapCollectGarbageForTesting
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcInitializeProcess
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcMakeGarbageCollectable
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcMemberAssign
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcMemberConstruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcMemberDestruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcMemberGet
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcPersistentAssign
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcPersistentConstruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcPersistentDestruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcPersistentGet
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcShutdownProcess
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcVisitorTraceMember
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcVisitorTraceTracedReference
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcVisitorTraceWeakMember
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakMemberAssign
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakMemberConstruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakMemberDestruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakMemberGet
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakPersistentAssign
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakPersistentConstruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakPersistentDestruct
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcCppgcWeakPersistentGet
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcV8CppHeapCreate
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcV8CppHeapDelete
import io.github.kotlinmania.v8.cppgc.cinterop.v8CppgcV8CppHeapTerminate
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun cppgcInitializeProcess(platform: MutPtr) {
    v8CppgcCppgcInitializeProcess(platform.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcShutdownProcess() {
    v8CppgcCppgcShutdownProcess()
}

public actual fun v8CppHeapCreate(platform: MutPtr, markingSupport: MarkingType, sweepingSupport: SweepingType): MutPtr =
    MutPtr(v8CppgcV8CppHeapCreate(platform.rawAddress.toCPointer<ByteVar>(), markingSupport.toUByte(), sweepingSupport.toUByte())?.toLong() ?: 0L)

public actual fun v8CppHeapTerminate(heap: MutPtr) {
    v8CppgcV8CppHeapTerminate(heap.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8CppHeapDelete(heap: MutPtr) {
    v8CppgcV8CppHeapDelete(heap.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcMakeGarbageCollectable(heap: MutPtr, size: ULong, alignment: ULong): MutPtr =
    MutPtr(v8CppgcCppgcMakeGarbageCollectable(heap.rawAddress.toCPointer<ByteVar>(), size, alignment)?.toLong() ?: 0L)

public actual fun cppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: MutPtr) {
    v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(heap.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcHeapCollectGarbageForTesting(heap: MutPtr, stackState: EmbedderStackState) {
    v8CppgcCppgcHeapCollectGarbageForTesting(heap.rawAddress.toCPointer<ByteVar>(), stackState.toInt())
}

public actual fun cppgcVisitorTraceMember(visitor: MutPtr, member: ConstPtr) {
    v8CppgcCppgcVisitorTraceMember(visitor.rawAddress.toCPointer<ByteVar>(), member.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcVisitorTraceWeakMember(visitor: MutPtr, member: ConstPtr) {
    v8CppgcCppgcVisitorTraceWeakMember(visitor.rawAddress.toCPointer<ByteVar>(), member.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcVisitorTraceTracedReference(visitor: MutPtr, reference: ConstPtr) {
    v8CppgcCppgcVisitorTraceTracedReference(visitor.rawAddress.toCPointer<ByteVar>(), reference.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcMemberConstruct(member: MutPtr, obj: MutPtr) {
    v8CppgcCppgcMemberConstruct(member.rawAddress.toCPointer<ByteVar>(), obj.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcMemberDestruct(member: MutPtr) {
    v8CppgcCppgcMemberDestruct(member.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcMemberGet(member: ConstPtr): MutPtr =
    MutPtr(v8CppgcCppgcMemberGet(member.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun cppgcMemberAssign(member: MutPtr, other: MutPtr) {
    v8CppgcCppgcMemberAssign(member.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcWeakMemberConstruct(member: MutPtr, obj: MutPtr) {
    v8CppgcCppgcWeakMemberConstruct(member.rawAddress.toCPointer<ByteVar>(), obj.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcWeakMemberDestruct(member: MutPtr) {
    v8CppgcCppgcWeakMemberDestruct(member.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcWeakMemberGet(member: ConstPtr): MutPtr =
    MutPtr(v8CppgcCppgcWeakMemberGet(member.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun cppgcWeakMemberAssign(member: MutPtr, other: MutPtr) {
    v8CppgcCppgcWeakMemberAssign(member.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcPersistentConstruct(obj: MutPtr): MutPtr =
    MutPtr(v8CppgcCppgcPersistentConstruct(obj.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun cppgcPersistentDestruct(thisRef: MutPtr) {
    v8CppgcCppgcPersistentDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    v8CppgcCppgcPersistentAssign(thisRef.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcPersistentGet(thisRef: ConstPtr): MutPtr =
    MutPtr(v8CppgcCppgcPersistentGet(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun cppgcWeakPersistentConstruct(obj: MutPtr): MutPtr =
    MutPtr(v8CppgcCppgcWeakPersistentConstruct(obj.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun cppgcWeakPersistentDestruct(thisRef: MutPtr) {
    v8CppgcCppgcWeakPersistentDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcWeakPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    v8CppgcCppgcWeakPersistentAssign(thisRef.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())
}

public actual fun cppgcWeakPersistentGet(thisRef: ConstPtr): MutPtr =
    MutPtr(v8CppgcCppgcWeakPersistentGet(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
