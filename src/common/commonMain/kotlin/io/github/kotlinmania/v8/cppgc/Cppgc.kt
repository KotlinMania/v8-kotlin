// port-lint: source cppgc.rs
package io.github.kotlinmania.v8.cppgc

import io.github.kotlinmania.rustlang.core.cell.UnsafeCell
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.alignOf
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.dropInPlace
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.write
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.asPtr
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.RustObj
import io.github.kotlinmania.v8.handle.TracedReference
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.platform.Platform
import io.github.kotlinmania.v8.scope.HandleScope
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun cppgcInitializeProcess(platform: MutPtr)

public expect fun cppgcShutdownProcess()

public expect fun v8CppHeapCreate(platform: MutPtr, markingSupport: MarkingType, sweepingSupport: SweepingType): MutPtr

public expect fun v8CppHeapTerminate(heap: MutPtr)

public expect fun v8CppHeapDelete(heap: MutPtr)

public expect fun cppgcMakeGarbageCollectable(heap: MutPtr, size: ULong, alignment: ULong): MutPtr

public expect fun cppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: MutPtr)

public expect fun cppgcHeapCollectGarbageForTesting(heap: MutPtr, stackState: EmbedderStackState)

public expect fun cppgcVisitorTraceMember(visitor: MutPtr, member: ConstPtr)

public expect fun cppgcVisitorTraceWeakMember(visitor: MutPtr, member: ConstPtr)

public expect fun cppgcVisitorTraceTracedReference(visitor: MutPtr, reference: ConstPtr)

public expect fun cppgcMemberConstruct(member: MutPtr, obj: MutPtr)

public expect fun cppgcMemberDestruct(member: MutPtr)

public expect fun cppgcMemberGet(member: ConstPtr): MutPtr

public expect fun cppgcMemberAssign(member: MutPtr, other: MutPtr)

public expect fun cppgcWeakMemberConstruct(member: MutPtr, obj: MutPtr)

public expect fun cppgcWeakMemberDestruct(member: MutPtr)

public expect fun cppgcWeakMemberGet(member: ConstPtr): MutPtr

public expect fun cppgcWeakMemberAssign(member: MutPtr, other: MutPtr)

public expect fun cppgcPersistentConstruct(obj: MutPtr): MutPtr

public expect fun cppgcPersistentDestruct(thisRef: MutPtr)

public expect fun cppgcPersistentAssign(thisRef: MutPtr, ptr: MutPtr)

public expect fun cppgcPersistentGet(thisRef: ConstPtr): MutPtr

public expect fun cppgcWeakPersistentConstruct(obj: MutPtr): MutPtr

public expect fun cppgcWeakPersistentDestruct(thisRef: MutPtr)

public expect fun cppgcWeakPersistentAssign(thisRef: MutPtr, ptr: MutPtr)

public expect fun cppgcWeakPersistentGet(thisRef: ConstPtr): MutPtr

public fun rustyV8RustObjTrace(obj: ConstPtr, visitor: MutPtr) {
    run {
        val r = getRustObj(obj)
        r.trace(RustMutableReference(MutPtr((visitor).rawAddress), UnresolvedTypeLayout<Visitor>()))
    }
}

public fun rustyV8RustObjGetName(obj: ConstPtr): ConstPtr {
    val r = getRustObj(obj)
    return r.getName().asPtr()
}

public fun rustyV8RustObjDrop(obj: MutPtr) {
    run {
        val r = getRustObjMut(obj)
        dropInPlace(r)
    }
}

/**
 * Process-global initialization of the garbage collector. Must be called before
 * creating a Heap.
 *
 * Can be called multiple times when paired with `ShutdownProcess()`.
 */
public fun initializeProcess(platform: SharedRef<Platform>) {
    run {
        cppgcInitializeProcess((constPtrFromRustCast(platform)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
    }
}

/**
 * # Safety
 *
 * Must be called after destroying the last used heap. Some process-global
 * metadata may not be returned and reused upon a subsequent
 * `initializeProcess()` call.
 */
public fun shutdownProcess() {
    run {
        cppgcShutdownProcess()
    }
}

/**
 * Visitor passed to trace methods. All managed pointers must have called the
 * Visitor's trace method on them.
 *
 * ```kotlin
 * import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
 * import v8.cppgc.GarbageCollected
 * import v8.cppgc.Member
 * import v8.cppgc.Visitor
 *
 * open class Foo(public var foo: Member<Foo>) : GarbageCollected {
 *     public open fun trace(visitor: Visitor) {
 *         visitor.trace(this.foo)
 *     }
 *
 *     public open fun getName(): CStr {
 *         return "Foo"
 *     }
 * }
 * ```
 */
public open class Visitor(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    /**
     * Trace a managed object.
     */
    public open fun trace(member: Traced) {
        member.trace(this)
    }

    public companion object
}

/**
 * Trait for inlined objects that are not allocated
 * themselves but otherwise follow managed heap layout.
 */
public interface Traced {
    /**
     * Called by the `Visitor` when tracing managed objects.
     */
    public fun trace(visitor: Visitor)
}

public fun <T : Traced> T?.trace(visitor: Visitor) {
    if (this != null) {
        val value = this
        visitor.trace(value)
    }
}

public fun <T> TracedReference<T>.trace(visitor: Visitor) {
    run {
        cppgcVisitorTraceTracedReference(visitor, (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
    }
}

public sealed class EmbedderStackState {
    /**
     * Stack may contain interesting heap pointers.
     */
    public data object MayContainHeapPointers : EmbedderStackState()
    /**
     * Stack does not contain any interesting heap pointers.
     */
    public data object NoHeapPointers : EmbedderStackState()

    private fun kmDiscriminant(): Int =
        when (this) {
        MayContainHeapPointers -> 0
        NoHeapPointers -> 1
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

/**
 * Specifies supported marking types.
 */
public sealed class MarkingType {
    /**
     * Atomic stop-the-world marking. This option does not require any write barriers but is the most intrusive in terms of jank.
     */
    public data object Atomic : MarkingType()
    /**
     * Incremental marking interleaves marking with the rest of the application workload on the same thread.
     */
    public data object Incremental : MarkingType()
    /**
     * Incremental and concurrent marking.
     */
    public data object IncrementalAndConcurrent : MarkingType()

    private fun kmDiscriminant(): Int =
        when (this) {
        Atomic -> 0
        Incremental -> 1
        IncrementalAndConcurrent -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

/**
 * Specifies supported sweeping types.
 */
public sealed class SweepingType {
    /**
     * Atomic stop-the-world sweeping. All of sweeping is performed at once.
     */
    public data object Atomic : SweepingType()
    /**
     * Incremental sweeping interleaves sweeping with the rest of the application workload on the same thread.
     */
    public data object Incremental : SweepingType()
    /**
     * Incremental and concurrent sweeping. Sweeping is split and interleaved with the rest of the application.
     */
    public data object IncrementalAndConcurrent : SweepingType()

    private fun kmDiscriminant(): Int =
        when (this) {
        Atomic -> 0
        Incremental -> 1
        IncrementalAndConcurrent -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

public typealias InternalFieldIndex = Int

public open class HeapCreateParams(
    /**
     * Specifies which kind of marking are supported by the heap.
     */
    public var markingSupport: MarkingType,
    /**
     * Specifies which kind of sweeping are supported by the heap.
     */
    public var sweepingSupport: SweepingType,
) {
    public companion object {
        public fun default(): HeapCreateParams = HeapCreateParams(markingSupport = MarkingType.IncrementalAndConcurrent, sweepingSupport = SweepingType.IncrementalAndConcurrent)
    }
}

/**
 * A heap for allocating managed C++ objects.
 *
 * Similar to v8.Isolate, the heap may only be accessed from one thread at a
 * time.
 */
public open class Heap(
    public var value: Opaque,
) : AutoCloseable {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        run {
            v8CppHeapDelete(this)
        }
    }

    public open fun collectGarbageForTesting(stackState: EmbedderStackState) {
        run {
            cppgcHeapCollectGarbageForTesting((constPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, stackState)
        }
    }

    public open fun enableDetachedGarbageCollectionsForTesting() {
        run {
            cppgcHeapEnableDetachedGarbageCollectionsForTesting((constPtrFromRustCast(this)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        }
    }

    public open fun terminate() {
        run {
            v8CppHeapTerminate(this)
        }
    }

    public companion object {
        public fun create(platform: SharedRef<Platform>, params: HeapCreateParams): UniqueRef<Heap> = UniqueRef.fromRaw(v8CppHeapCreate((constPtrFromRustCast(platform)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, params.markingSupport, params.sweepingSupport))
    }
}

/**
 * Base trait for objects supporting garbage collection.
 *
 * # Safety
 *
 * implementors must guarantee that the `trace()`
 * method correctly visits all [Member], [WeakMember], and
 * [TraceReference] pointers held by this object. Failing to do so will leave
 * dangling pointers in the heap as objects are garbage collected.
 */
public interface GarbageCollected {
    /**
     * `trace` must call [Visitor.trace] for each
     * [Member], [WeakMember], or [TracedReference] reachable
     * from `self`.
     */
    public fun trace(visitor: Visitor)

    /**
     * Specifies a name for the garbage-collected object. Such names will never
     * be hidden, as they are explicitly specified by the user of this API.
     *
     * V8 may call this function while generating a heap snapshot or at other
     * times. If V8 is currently generating a heap snapshot (according to
     * HeapProfiler.IsTakingSnapshot), then the returned string must stay alive
     * until the snapshot generation has completed. Otherwise, the returned string
     * must stay alive forever. If you need a place to store a temporary string
     * during snapshot generation, use HeapProfiler.CopyNameForHeapSnapshot.
     */
    public fun getName(): CStr
}

public open class RustObjConcrete<T> internal constructor(
    public var head: RustObj,
    dynamicCtorArg: MutPtr,
    public var value: T,
) {
    public var dynamic: MutPtr = dynamicCtorArg
        internal set

    public companion object {
        public operator fun <T> invoke(
            head: RustObj,
            dynamic: MutPtr,
            value: T,
        ): RustObjConcrete<T> = RustObjConcrete<T>(
            head = head,
            dynamicCtorArg = dynamic,
            value = value,
        )
    }
}

public fun getRustObj(obj: ConstPtr): GarbageCollected =
    run {
        val obj1 = (UnresolvedTypeLayout<RustObjConcrete<Unit>>()).readNative(((ConstPtr(obj.rawAddress, obj.rawMeta))).rawAddress)
        (UnresolvedTypeLayout<GarbageCollected>()).readNative((obj1.dynamic).rawAddress)
    }

public fun getRustObjMut(obj: MutPtr): GarbageCollected =
    run {
        val obj1 = RustMutableReference(MutPtr(((MutPtr(obj.rawAddress, obj.rawMeta))).rawAddress), UnresolvedTypeLayout<RustObjConcrete<Unit>>())
        RustMutableReference(MutPtr((obj1.dynamic).rawAddress), UnresolvedTypeLayout<GarbageCollected>())
    }

/**
 * Constructs an instance of T, which is a garbage collected type.
 *
 * The object will be allocated on the heap and managed by cppgc. During
 * marking, the object will be traced by calling the `trace` method on it.
 *
 * During sweeping, the destructor will be called and the memory will be
 * freed.
 *
 * # Safety
 *
 * The caller must ensure that the returned pointer is always stored on
 * the stack, or is safely moved into one of the other cppgc pointer types.
 */
public fun <T : GarbageCollected> makeGarbageCollected(heap: Heap, obj: T, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): UnsafePtr<T> {
    run {
        // max alignment in cppgc is 16
        check(alignOf<T>(typeLayoutT = typeLayoutT) <= 16)
        check(0 == 0)
    }
    val additionalBytes = sizeOf<RustObjConcrete<T>>(typeLayoutT = UnresolvedTypeLayout<RustObjConcrete<T>>()) - sizeOf<RustObj>(typeLayoutT = UnresolvedTypeLayout<RustObj>())
    val pointer = cppgcMakeGarbageCollectable((constPtrFromRustCast(heap)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, additionalBytes.toULong(), alignOf<RustObjConcrete<T>>(typeLayoutT = UnresolvedTypeLayout<RustObjConcrete<T>>()).toULong())
    check(!pointer.isNull())
    run {
        val pointer1 = RustMutableReference(MutPtr(((MutPtr(pointer.rawAddress, pointer.rawMeta))).rawAddress), UnresolvedTypeLayout<RustObjConcrete<T>>())
        val valuePtr = addrOfMut(pointer1.value)
        valuePtr.write(obj)
        addrOfMut(pointer1.dynamic).write(valuePtr)
    }
    return UnsafePtr(pointer = NonNull.newUnchecked(pointer), phantom = Unit)
}

/**
 * # Safety
 *
 * T must be the correct type for this specific RustObj
 */
public fun <T : GarbageCollected> getValueFromRustObj(obj: MutPtr, typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): ConstPtr =
    run {
        val obj1 = RustMutableReference(MutPtr(((MutPtr(obj.rawAddress, obj.rawMeta))).rawAddress), UnresolvedTypeLayout<RustObjConcrete<T>>())
        addrOfMut(obj1.value)
    }

/**
 * UnsafePtr is used to refer to an on-heap object from the stack.
 */
public open class UnsafePtr<T : GarbageCollected> internal constructor(
    pointerCtorArg: NonNull,
    public var phantom: Unit,
) : GetRustObj<T> {
    public var pointer: NonNull = pointerCtorArg
        internal set

    public open fun clone(): UnsafePtr<T> = UnsafePtr(pointer, phantom)

    public open fun asRef(): T = (UnresolvedTypeLayout<T>()).readNative((getValueFromRustObj(this.pointer.asPtr())).rawAddress)

    public override fun getRustObj(): MutPtr = this.pointer.asPtr()

    public companion object {
        public operator fun <T : GarbageCollected> invoke(
            pointer: NonNull,
            phantom: Unit,
        ): UnsafePtr<T> = UnsafePtr<T>(
            pointerCtorArg = pointer,
            phantom = phantom,
        )

        /**
         * Create a new UnsafePtr.
         *
         * # Safety
         *
         * The caller must ensure that the returned pointer is always stored on
         * the stack, or is safely moved into one of the other cppgc pointer types.
         */
        public fun <T : GarbageCollected> new(value: GetRustObj<T>): UnsafePtr<T>? = NonNull.new(value.getRustObj())?.let({ pointer -> UnsafePtr(pointer = pointer, phantom = Unit) })
    }
}

public interface GetRustObj<T : GarbageCollected> {
    public fun getRustObj(): MutPtr
}

public fun <T : GarbageCollected> MutPtr.getRustObj(): MutPtr = this

/**
 * `GcCell` is a zero-overhead memory cell that provides interior mutability
 * for garbage collected types.
 *
 * Mutable access to the value inside the `GcCell` is granted by delivering
 * proof that the caller has mutable access to the V8 Isolate (such as through
 * a [`HandleScope`](HandleScope)). This statically guarantees that
 * access patterns follow the rules of both the garbage collector and the Rust
 * borrow checker.
 *
 * `GcCell` also implements [Traced], which means that it can hold other
 * garbage collected references, like [Member] or [WeakMember]. If the
 * `GcCell` holds other garbage collected objects, those objects cannot be
 * accessed while the `GcCell` is borrowed, and the caller must construct
 * temporary pointers ([UnsafePtr.T]) on the stack in order to access nested
 * objects in the object graph.
 */
public open class GcCell<T> internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UnsafeCell<T>> = UnresolvedTypeLayout(),
) {
    public var value: UnsafeCell<T>
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: UnsafeCell<T>, fieldLayout: TypeLayout<UnsafeCell<T>> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<GcCell<T>> = TransparentTypeLayout(fieldLayout, { ptr, layout -> GcCell<T>(ptr, layout) }, { it.value })

    public open fun fmt(f: StringBuilder) {
        DebugStruct(f, "GcCell").finish()
    }

    public open fun set(isolate: Isolate, value: T) {
        run {
            // SAFETY: The `isolate` argument is proof that we have mutable access to
            // the value.
            this.value.get() = value
        }
    }

    public open fun get(isolate: Isolate): T = this.value.get()

    public open fun getMut(isolate: Isolate): T = this.value.get()

    public open fun <R> with(scope: HandleScope, f: (HandleScope, T) -> R): R = f(scope, this.value.get())

    public companion object {
        public operator fun <T> invoke(value: UnsafeCell<T>, fieldLayout: TypeLayout<UnsafeCell<T>> = UnresolvedTypeLayout()): GcCell<T> = GcCell<T>(value, fieldLayout)

        public fun <T> fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UnsafeCell<T>> = UnresolvedTypeLayout()): GcCell<T> = GcCell<T>(fieldStorage, fieldLayout)

        public fun <T> new(value: T, fieldLayout: TypeLayout<T> = UnresolvedTypeLayout()): GcCell<T> = GcCell(value = UnsafeCell.new(value), fieldLayout = TransparentTypeLayout(fieldLayout, { ptr, layout -> UnsafeCell<T>(ptr, layout) }, { it.value }))
    }
}

public fun <T : Traced> GcCell<T>.trace(visitor: Visitor) {
    run {
        // SAFETY: This is invoked by the GC, so access is guaranteed to follow
        // its rules.
        visitor.trace((this.value.fieldLayout).readNative((this.value.get()).rawAddress))
    }
}
