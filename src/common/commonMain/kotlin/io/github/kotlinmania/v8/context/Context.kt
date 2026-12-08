// port-lint: source context.rs
package io.github.kotlinmania.v8.context

import io.github.kotlinmania.rustlang.alloc.alloc.Global
import io.github.kotlinmania.rustlang.core.RustTypeId
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.nullMut
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.ObjectTemplate
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.handle.UnsafeRefHandle
import io.github.kotlinmania.v8.handle.Weak
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.isolate.RawSlot
import io.github.kotlinmania.v8.microtask.MicrotaskQueue
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8ContextNew(isolate: MutPtr, templ: ConstPtr, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr

public expect fun v8IsolateGetCurrent(): MutPtr

public expect fun v8ContextGlobal(thisRef: ConstPtr): ConstPtr

public expect fun v8ContextGetExtrasBindingObject(thisRef: ConstPtr): ConstPtr

public expect fun v8ContextGetNumberOfEmbedderDataFields(thisRef: ConstPtr): UInt

public expect fun v8ContextGetAlignedPointerFromEmbedderData(thisRef: ConstPtr, index: Int): MutPtr

public expect fun v8ContextSetAlignedPointerInEmbedderData(thisRef: ConstPtr, index: Int, value: MutPtr)

public expect fun v8ContextGetEmbedderData(thisRef: ConstPtr, index: Int): ConstPtr

public expect fun v8ContextSetEmbedderData(thisRef: ConstPtr, index: Int, value: ConstPtr)

public expect fun v8ContextFromSnapshot(isolate: MutPtr, contextSnapshotIndex: ULong, globalObject: ConstPtr, microtaskQueue: MutPtr): ConstPtr

public expect fun v8ContextGetSecurityToken(thisRef: ConstPtr): ConstPtr

public expect fun v8ContextSetSecurityToken(thisRef: ConstPtr, value: ConstPtr)

public expect fun v8ContextUseDefaultSecurityToken(thisRef: ConstPtr)

public expect fun v8ContextAllowCodeGenerationFromStrings(thisRef: ConstPtr, allow: Boolean)

public expect fun v8ContextIsCodeGenerationFromStringsAllowed(thisRef: ConstPtr): Boolean

public expect fun v8ContextGetMicrotaskQueue(thisRef: ConstPtr): ConstPtr

public expect fun v8ContextSetMicrotaskQueue(thisRef: ConstPtr, microtaskQueue: ConstPtr)

public open class ContextOptions internal constructor(
    globalTemplateCtorArg: Local<ObjectTemplate>?,
    globalObjectCtorArg: Local<Value>?,
    microtaskQueueCtorArg: MutPtr?,
) {
    /**
     * An optional object template from which the global object for the newly created context will
     * be created.
     */
    public var globalTemplate: Local<ObjectTemplate>? = globalTemplateCtorArg
        internal set

    /**
     * An optional global object to be reused for the newly created context. This global object
     * must have been created by a previous call to Context.New with the same global template.
     * The state of the global object will be completely reset and only object identify will
     * remain.
     */
    public var globalObject: Local<Value>? = globalObjectCtorArg
        internal set

    /**
     * An optional microtask queue used to manage the microtasks created in this context. If not
     * set the per-isolate default microtask queue would be used.
     */
    public var microtaskQueue: MutPtr? = microtaskQueueCtorArg
        internal set

    public companion object {
        public operator fun invoke(
            globalTemplate: Local<ObjectTemplate>?,
            globalObject: Local<Value>?,
            microtaskQueue: MutPtr?,
        ): ContextOptions = ContextOptions(
            globalTemplateCtorArg = globalTemplate,
            globalObjectCtorArg = globalObject,
            microtaskQueueCtorArg = microtaskQueue,
        )
    }
}

public val ANNEX_SLOT: Int = 1

public val INTERNAL_SLOT_COUNT: Int = 2

/**
 * Creates a new context.
 */
public fun Context.Companion.new(scope: PinScope<Unit>, options: ContextOptions): Local<Context> =
    (scope.castLocal({ sd ->
        v8ContextNew(sd.getIsolatePtr(), (options.globalTemplate?.let({ t -> constPtrFromRustCast(t) }) ?: nullVal()), (options.globalObject?.let({ o -> constPtrFromRustCast(o) }) ?: nullVal()), (options.microtaskQueue ?: nullMut()))
    }))!!

public fun Context.getExtrasBindingObject(scope: PinScope<Unit>): Local<Object> = scope.castLocal({ v8ContextGetExtrasBindingObject(this) }).unwrap()

/**
 * Returns the global proxy object.
 *
 * Global proxy object is a thin wrapper whose prototype points to actual
 * context's global object with the properties like Object, etc. This is done
 * that way for security reasons (for more details see
 * https://wiki.mozilla.org/Gecko:SplitWindow).
 *
 * Please note that changes to global proxy object prototype most probably
 * would break VM---v8 expects only global object as a prototype of global
 * proxy object.
 */
public fun Context.global(scope: PinScope<Unit>): Local<Object> = scope.castLocal({ v8ContextGlobal(this) }).unwrap()

public fun Context.getMicrotaskQueue(): MicrotaskQueue = (UnresolvedTypeLayout<MicrotaskQueue>()).readNative((v8ContextGetMicrotaskQueue(this)).rawAddress)

public fun Context.setMicrotaskQueue(microtaskQueue: MicrotaskQueue) {
    run {
        v8ContextSetMicrotaskQueue(this, microtaskQueue)
    }
}

public fun Context.getAnnexMut(createIfNotPresent: Boolean): ContextAnnex? {
    val isolate = v8IsolateGetCurrent()
    val isolate1 = Isolate.fromRawPtr(isolate)
    val numDataFields = (v8ContextGetNumberOfEmbedderDataFields(this)).toInt()
    if (numDataFields > Context.ANNEX_SLOT) {
        val annexPtr = (v8ContextGetAlignedPointerFromEmbedderData(this, Context.ANNEX_SLOT)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        if (!annexPtr.isNull()) {
            // SAFETY: This reference doesn't outlive the Context, so it can't outlive
            // the annex itself. Also, any mutations or accesses to the annex after
            // its creation require a mutable reference to the context's isolate, but
            // such a mutable reference is consumed by this reference during its
            // scope.
            return RustMutableReference(MutPtr((annexPtr).rawAddress), UnresolvedTypeLayout<ContextAnnex>())
        }
    }
    if (!createIfNotPresent) {
        return null
    }
    val annex = ContextAnnex(slots = Default.default(), selfWeak = Weak.empty(isolate1))
    val annexPtr1 = Box.intoRaw(annex)
    run {
        v8ContextSetAlignedPointerInEmbedderData(this, Context.ANNEX_SLOT, mutPtrFromRustCast(annexPtr1))
    }
    check((v8ContextGetNumberOfEmbedderDataFields(this)).toInt() > Context.ANNEX_SLOT)
    // Make sure to drop the annex after the context is dropped, by creating a
    // weak handle with a finalizer that drops the annex, and storing the weak
    // in the annex itself.
    val weak = run {
        // SAFETY: `self` can only have been derived from a `Local` or `Global`,
        // and assuming the caller is only using safe code, the `Local` or
        // `Global` must still be alive, so `selfRefHandle` won't outlive it.
        // We also check above that `isolate` is the context's isolate.
        val selfRefHandle = UnsafeRefHandle.new(this, isolate1)
        Weak.withGuaranteedFinalizer(isolate1, selfRefHandle, {
            // SAFETY: The scopes of references to the annex returned by this
            // method are always tied to the context, and because this is the
            // context's finalizer, we know there are no living references to
            // the annex. And since the finalizer is only called once, the annex
            // can't have been dropped before.
            Box.fromRaw(annexPtr1)
        })
    }
    // SAFETY: This reference doesn't outlive the Context, so it can't outlive
    // the annex itself. Also, any mutations or accesses to the annex after
    // its creation require a mutable reference to the context's isolate, but
    // such a mutable reference is consumed by this reference during its
    // scope.
    val annexMut = annexPtr1
    annexMut.selfWeak = weak
    return annexMut
}

/**
 * Get a reference to embedder data added with [Self.setSlot].
 */
public inline fun <reified T> Context.getSlot(): T? =
    when (val matchVal = this.getAnnexMut(false)) {
        null -> {
            null
        }
        else -> {
            val annex = matchVal
            annex.slots.get(RustTypeId.of<T>())?.let({ slot ->
                // SAFETY: `Self.setSlot` guarantees that only values of type T will be
                // stored with T's TypeId as their key.
                slot.borrow<T>().clone()
            })
        }
    }

/**
 * Use with [Context.getSlot] and [Context.getSlotMut] to associate
 * state with a Context.
 *
 * This method gives ownership of value to the Context. Exactly one object of
 * each type can be associated with a Context. If called more than once with
 * an object of the same type, the earlier version will be dropped and
 * replaced.
 *
 * Returns true if value was set without replacing an existing value.
 *
 * The value will be dropped when the context is garbage collected.
 */
public fun <T> Context.setSlot(value: T): T? =
    (this.getAnnexMut(true)!!.slots).put(RustTypeId.of<T>(), RawSlot.new(value)).map({ slot ->
        // SAFETY: `Self.setSlot` guarantees that only values of type T will be
        // stored with T's TypeId as their key.
        slot.intoInner<T>()
    })

/**
 * Removes the embedder data added with [Self.setSlot] and returns it
 * if it exists.
 */
public inline fun <reified T> Context.removeSlot(): T? =
    when (val matchVal = this.getAnnexMut(false)) {
        null -> {
            null
        }
        else -> {
            val annex = matchVal
            annex.slots.remove(RustTypeId.of<T>())?.let({ slot ->
                // SAFETY: `Self.setSlot` guarantees that only values of type T will be
                // stored with T's TypeId as their key.
                slot.intoInner<T>()
            })
        }
    }

/**
 * Removes all embedder data added with [Self.setSlot], and
 * deletes any internal state needed to keep track of such slots.
 *
 * This is needed to make a snapshot with
 * [`SnapshotCreator`](SnapshotCreator), since the internal embedder
 * state uses [Weak] handles, which cannot be alive at the time of
 * snapshotting.
 */
public fun Context.clearAllSlots() {
    when (val matchVal = this.getAnnexMut(false)) {
        null -> {}
        else -> {
            val annexMut = matchVal
            val annexPtr = mutPtrFromRustCast(annexMut)
            Box.fromRaw(annexPtr)
            run {
                v8ContextSetAlignedPointerInEmbedderData(this, Context.ANNEX_SLOT, MutPtr(0L))
            }
        }
    }
}

/**
 * Sets the embedder data with the given index, growing the data as needed.
 *
 * Note that index 0 currently has a special meaning for Chrome's debugger.
 */
public fun Context.setEmbedderData(slot: Int, data: Local<Value>) {
    // Initialize the annex when slot count > INTERNAL_SLOT_COUNT.
    this.getAnnexMut(true)
    run {
        v8ContextSetEmbedderData(this, slot + Context.INTERNAL_SLOT_COUNT, data)
    }
}

/**
 * Gets the embedder data with the given index, which must have been set by
 * a previous call to SetEmbedderData with the same index.
 */
public fun Context.getEmbedderData(scope: PinScope<Unit>, slot: Int): Local<Value>? =
    scope.castLocal({
        v8ContextGetEmbedderData(this, slot + Context.INTERNAL_SLOT_COUNT)
    })

public fun Context.setAlignedPointerInEmbedderData(slot: Int, data: MutPtr) {
    // Initialize the annex when slot count > INTERNAL_SLOT_COUNT.
    this.getAnnexMut(true)
    run {
        v8ContextSetAlignedPointerInEmbedderData(this, slot + Context.INTERNAL_SLOT_COUNT, data)
    }
}

public fun Context.getAlignedPointerFromEmbedderData(slot: Int): MutPtr = v8ContextGetAlignedPointerFromEmbedderData(this, slot + Context.INTERNAL_SLOT_COUNT)

/**
 * Create a new context from a (non-default) context snapshot. There
 * is no way to provide a global object template since we do not create
 * a new global object from template, but we can reuse a global object.
 */
public fun Context.Companion.fromSnapshot(scope: PinScope<Unit>, contextSnapshotIndex: Int, options: ContextOptions): Local<Context>? =
    scope.castLocal({ sd ->
        v8ContextFromSnapshot(sd.getIsolatePtr(), contextSnapshotIndex.toULong(), (options.globalObject?.let({ o -> constPtrFromRustCast(o) }) ?: nullVal()), (options.microtaskQueue ?: nullMut()))
    })

public fun Context.getSecurityToken(scope: PinScope<Unit>): Local<Value> = scope.castLocal({ v8ContextGetSecurityToken(this) }).unwrap()

public fun Context.setSecurityToken(token: Local<Value>) {
    run {
        v8ContextSetSecurityToken(this, token)
    }
}

public fun Context.useDefaultSecurityToken() {
    run {
        v8ContextUseDefaultSecurityToken(this)
    }
}

public fun Context.setAllowGenerationFromStrings(allow: Boolean) {
    run {
        v8ContextAllowCodeGenerationFromStrings(this, allow)
    }
}

public fun Context.isCodeGenerationFromStringsAllowed(): Boolean = v8ContextIsCodeGenerationFromStringsAllowed(this)

public open class ContextAnnex internal constructor(
    public var slots: MutableMap<RustTypeId, RawSlot>,
    selfWeakCtorArg: Weak<Context, Global>,
) {
    // In order to run the finalizer that drops the ContextAnnex when the Context
    // is GC'd, the corresponding Weak must be kept alive until that time.
    public var selfWeak: Weak<Context, Global> = selfWeakCtorArg
        internal set

    public companion object {
        public operator fun invoke(
            slots: MutableMap<RustTypeId, RawSlot>,
            selfWeak: Weak<Context, Global>,
        ): ContextAnnex = ContextAnnex(
            slots = slots,
            selfWeakCtorArg = selfWeak,
        )
    }
}
