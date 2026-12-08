// port-lint: source isolate_create_params.rs
package io.github.kotlinmania.v8.isolatecreateparams

import io.github.kotlinmania.rustlang.alloc.borrow.Cow
import io.github.kotlinmania.rustlang.core.RustAny
import io.github.kotlinmania.rustlang.core.cmp.max
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.rustlang.std.sync.once.Once
import io.github.kotlinmania.v8.arraybuffer.newDefaultAllocator
import io.github.kotlinmania.v8.cppgc.Heap
import io.github.kotlinmania.v8.externalreferences.ExternalReference
import io.github.kotlinmania.v8.snapshot.RawStartupData
import io.github.kotlinmania.v8.snapshot.StartupData
import io.github.kotlinmania.v8.support.UniqueRef

/**
 * Should return a pointer to memory that persists for the scope of the
 * isolate.
 */
public fun interface CounterLookupCallback {
    public operator fun invoke(name: ConstPtr): MutPtr
}

/**
 * Initial configuration parameters for a new Isolate.
 */
public open class CreateParams(
    public var raw: io.github.kotlinmania.v8.isolatecreateparams.raw.CreateParams,
    public var allocations: CreateParamAllocations,
) {
    /**
     * Enables the host application to provide a mechanism for recording
     * statistics counters.
     */
    public open fun counterLookupCallback(callback: CounterLookupCallback): CreateParams {
        this.raw.counterLookupCallback = callback
        return this
    }

    /**
     * Explicitly specify a startup snapshot blob.
     */
    public open fun snapshotBlob(data: StartupData): CreateParams {
        val header = RawStartupData(data = constPtrFromRustCast(data.asPtr()), rawSize = data.len())
        this.raw.snapshotBlob = header
        this.allocations.snapshotBlobData = data
        this.allocations.snapshotBlobHeader = header
        return this
    }

    /**
     * The ArrayBuffer.ArrayBufferAllocator to use for allocating and freeing
     * the backing store of ArrayBuffers.
     */
    public open fun arrayBufferAllocator(arrayBufferAllocator: Any): CreateParams {
        this.raw.arrayBufferAllocatorShared = arrayBufferAllocator.into()
        return this
    }

    /**
     * Check if `arrayBufferAllocator` has already been called. Useful to some
     * embedders that might want to set an allocator but not overwrite if one
     * was already set by a user.
     */
    public open fun hasSetArrayBufferAllocator(): Boolean = !this.raw.arrayBufferAllocatorShared.isNull()

    /**
     * Specifies an optional nullptr-terminated array of raw addresses in the
     * embedder that V8 can match against during serialization and use for
     * deserialization. This array and its content must stay valid for the
     * entire scope of the isolate.
     */
    public open fun externalReferences(extRefs: List<ExternalReference>): CreateParams {
        val extRefs1 =
            if (extRefs.last() == ExternalReference(pointer = MutPtr(0L))) {
                extRefs
            } else {
                Cow.from(extRefs.intoOwned().intoIter().chain(Once(ExternalReference(pointer = MutPtr(0L)))).collect<Vec>())
            }
        this.allocations.externalReferences = extRefs1
        this.raw.externalReferences = (this.allocations.externalReferences?.let({ c -> c.asPtr() }) ?: nullVal())
        return this
    }

    /**
     * Whether calling Atomics.wait (a function that may block) is allowed in
     * this isolate. This can also be configured via SetAllowAtomicsWait.
     */
    public open fun allowAtomicsWait(value: Boolean): CreateParams {
        this.raw.allowAtomicsWait = value
        return this
    }

    /**
     * Configures the constraints with reasonable default values based on the
     * provided lower and upper bounds.
     *
     * By default V8 starts with a small heap and dynamically grows it to match
     * the set of live objects. This may lead to ineffective garbage collections
     * at startup if the live set is large. Setting the initial heap size avoids
     * such garbage collections. Note that this does not affect young generation
     * garbage collections.
     *
     * When the heap size approaches `max`, V8 will perform series of
     * garbage collections and invoke the
     * [NearHeapLimitCallback](struct.Isolate.html#method.addNearHeapLimitCallback).
     * If the garbage collections do not help and the callback does not
     * increase the limit, then V8 will crash with V8.FatalProcessOutOfMemory.
     *
     * The heap size includes both the young and the old generation.
     *
     * # Arguments
     *
     * * `initial` - The initial heap size or zero in bytes
     * * `max` - The hard limit for the heap size in bytes
     */
    public open fun heapLimits(initial: Int, max: Int): CreateParams {
        this.raw.constraints.configureDefaultsFromHeapSize(initial, max)
        return this
    }

    /**
     * Configures the constraints with reasonable default values based on the capabilities
     * of the current device the VM is running on.
     *
     * By default V8 starts with a small heap and dynamically grows it to match
     * the set of live objects. This may lead to ineffective garbage collections
     * at startup if the live set is large. Setting the initial heap size avoids
     * such garbage collections. Note that this does not affect young generation
     * garbage collections.
     *
     * When the heap size approaches its maximum, V8 will perform series of
     * garbage collections and invoke the
     * [NearHeapLimitCallback](struct.Isolate.html#method.addNearHeapLimitCallback).
     * If the garbage collections do not help and the callback does not
     * increase the limit, then V8 will crash with V8.FatalProcessOutOfMemory.
     *
     * # Arguments
     *
     * * `physicalMemory` - The total amount of physical memory on the current device, in bytes.
     * * `virtualMemoryLimit` - The amount of virtual memory on the current device, in bytes, or zero, if there is no limit.
     */
    public open fun heapLimitsFromSystemMemory(physicalMemory: ULong, virtualMemoryLimit: ULong): CreateParams {
        this.raw.constraints.configureDefaults(physicalMemory, virtualMemoryLimit)
        return this
    }

    /**
     * Returns the maximum size of the old generation in bytes.
     */
    public open fun maxOldGenerationSizeInBytes(): Int = this.raw.constraints.maxOldGenerationSizeInBytes()

    /**
     * Sets the maximum size of the old generation in bytes. When the old
     * generation approaches this limit, V8 will perform series of garbage
     * collections and invoke the NearHeapLimitCallback.
     */
    public open fun setMaxOldGenerationSizeInBytes(limit: Int): CreateParams {
        this.raw.constraints.setMaxOldGenerationSizeInBytes(limit)
        return this
    }

    /**
     * Returns the maximum size of the young generation in bytes.
     */
    public open fun maxYoungGenerationSizeInBytes(): Int = this.raw.constraints.maxYoungGenerationSizeInBytes()

    /**
     * Sets the maximum size of the young generation in bytes. The young
     * generation consists of two semi-spaces and a large object space. This
     * affects frequency of Scavenge garbage collections.
     */
    public open fun setMaxYoungGenerationSizeInBytes(limit: Int): CreateParams {
        this.raw.constraints.setMaxYoungGenerationSizeInBytes(limit)
        return this
    }

    /**
     * Returns the code range size in bytes.
     */
    public open fun codeRangeSizeInBytes(): Int = this.raw.constraints.codeRangeSizeInBytes()

    /**
     * Sets the amount of virtual memory reserved for generated code in bytes.
     * This is relevant for 64-bit architectures that rely on code range for
     * calls in code.
     */
    public open fun setCodeRangeSizeInBytes(limit: Int): CreateParams {
        this.raw.constraints.setCodeRangeSizeInBytes(limit)
        return this
    }

    /**
     * Returns the stack limit (the address beyond which the VM's stack may
     * not grow), or null if not set.
     */
    public open fun stackLimit(): MutPtr = this.raw.constraints.stackLimit()

    /**
     * Sets the address beyond which the VM's stack may not grow.
     *
     * # Safety
     *
     * The caller must ensure that the pointer remains valid for the scope
     * of the isolate, and points to a valid stack boundary.
     */
    public open fun setStackLimit(value: MutPtr): CreateParams {
        this.raw.constraints.setStackLimit(value)
        return this
    }

    /**
     * Returns the initial size of the old generation in bytes.
     */
    public open fun initialOldGenerationSizeInBytes(): Int = this.raw.constraints.initialOldGenerationSizeInBytes()

    /**
     * Sets the initial size of the old generation in bytes. Setting the
     * initial size avoids ineffective garbage collections at startup if the
     * live set is large.
     */
    public open fun setInitialOldGenerationSizeInBytes(initialSize: Int): CreateParams {
        this.raw.constraints.setInitialOldGenerationSizeInBytes(initialSize)
        return this
    }

    /**
     * Returns the initial size of the young generation in bytes.
     */
    public open fun initialYoungGenerationSizeInBytes(): Int = this.raw.constraints.initialYoungGenerationSizeInBytes()

    /**
     * Sets the initial size of the young generation in bytes.
     */
    public open fun setInitialYoungGenerationSizeInBytes(initialSize: Int): CreateParams {
        this.raw.constraints.setInitialYoungGenerationSizeInBytes(initialSize)
        return this
    }

    /**
     * A CppHeap used to construct the Isolate. V8 takes ownership of the
     * CppHeap passed this way.
     */
    public open fun cppHeap(heap: UniqueRef<Heap>): CreateParams {
        this.raw.cppHeap = heap.intoRaw()
        return this
    }

    public open fun finalize(): Pair<io.github.kotlinmania.v8.isolatecreateparams.raw.CreateParams, RustAny> {
        var selfMut = this
        if (selfMut.raw.arrayBufferAllocatorShared.isNull()) {
            selfMut = selfMut.arrayBufferAllocator(newDefaultAllocator())
        }
        val raw = selfMut.raw
        val allocations = selfMut.allocations
        return Pair(raw, allocations)
    }

    public companion object
}

public open class CreateParamAllocations(
    // Owner of the snapshot data buffer itself.
    public var snapshotBlobData: StartupData?,
    // Owns `class StartupData` which contains just the (ptr, len) tuple in V8's
    // preferred format. We have to heap allocate this because we need to put a
    // stable pointer to it in `CreateParams`.
    public var snapshotBlobHeader: RawStartupData?,
    public var externalReferences: List<ExternalReference>?,
) {
    public companion object
}
