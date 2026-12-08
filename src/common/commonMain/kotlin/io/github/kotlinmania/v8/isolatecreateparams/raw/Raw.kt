// port-lint: source isolate_create_params.rs
package io.github.kotlinmania.v8.isolatecreateparams.raw

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.v8.isolatecreateparams.CounterLookupCallback
import io.github.kotlinmania.v8.support.SharedPtr
import io.github.kotlinmania.v8.Allocator as ArrayBufferAllocator

public open class CreateParams internal constructor(
    codeEventHandlerCtorArg: ConstPtr,
    // JitCodeEventHandler
    public var constraints: ResourceConstraints,
    snapshotBlobCtorArg: ConstPtr,
    public var counterLookupCallback: CounterLookupCallback?,
    createHistogramCallbackCtorArg: ConstPtr,
    addHistogramSampleCallbackCtorArg: ConstPtr,
    arrayBufferAllocatorCtorArg: MutPtr,
    arrayBufferAllocatorSharedCtorArg: SharedPtr<ArrayBufferAllocator>,
    externalReferencesCtorArg: ConstPtr,
    public var allowAtomicsWait: Boolean,
    fatalErrorHandlerCtorArg: ConstPtr,
    oomErrorHandlerCtorArg: ConstPtr,
    cppHeapCtorArg: ConstPtr,
) {
    public var codeEventHandler: ConstPtr = codeEventHandlerCtorArg
        internal set

    public var snapshotBlob: ConstPtr = snapshotBlobCtorArg
        internal set

    public var createHistogramCallback: ConstPtr = createHistogramCallbackCtorArg
        internal set

    // CreateHistogramCallback
    public var addHistogramSampleCallback: ConstPtr = addHistogramSampleCallbackCtorArg
        internal set

    // AddHistogramSampleCallback
    public var arrayBufferAllocator: MutPtr = arrayBufferAllocatorCtorArg
        internal set

    public var arrayBufferAllocatorShared: SharedPtr<ArrayBufferAllocator> = arrayBufferAllocatorSharedCtorArg
        internal set

    public var externalReferences: ConstPtr = externalReferencesCtorArg
        internal set

    public var fatalErrorHandler: ConstPtr = fatalErrorHandlerCtorArg
        internal set

    // FatalErrorCallback
    public var oomErrorHandler: ConstPtr = oomErrorHandlerCtorArg
        internal set

    // OOMErrorCallback
    public var cppHeap: ConstPtr = cppHeapCtorArg
        internal set

    public companion object {
        public operator fun invoke(
            codeEventHandler: ConstPtr,
            constraints: ResourceConstraints,
            snapshotBlob: ConstPtr,
            counterLookupCallback: CounterLookupCallback?,
            createHistogramCallback: ConstPtr,
            addHistogramSampleCallback: ConstPtr,
            arrayBufferAllocator: MutPtr,
            arrayBufferAllocatorShared: SharedPtr<ArrayBufferAllocator>,
            externalReferences: ConstPtr,
            allowAtomicsWait: Boolean,
            fatalErrorHandler: ConstPtr,
            oomErrorHandler: ConstPtr,
            cppHeap: ConstPtr,
        ): CreateParams = CreateParams(
            codeEventHandlerCtorArg = codeEventHandler,
            constraints = constraints,
            snapshotBlobCtorArg = snapshotBlob,
            counterLookupCallback = counterLookupCallback,
            createHistogramCallbackCtorArg = createHistogramCallback,
            addHistogramSampleCallbackCtorArg = addHistogramSampleCallback,
            arrayBufferAllocatorCtorArg = arrayBufferAllocator,
            arrayBufferAllocatorSharedCtorArg = arrayBufferAllocatorShared,
            externalReferencesCtorArg = externalReferences,
            allowAtomicsWait = allowAtomicsWait,
            fatalErrorHandlerCtorArg = fatalErrorHandler,
            oomErrorHandlerCtorArg = oomErrorHandler,
            cppHeapCtorArg = cppHeap,
        )

        public fun default(): CreateParams {
            val size = v8IsolateCreateParamsSizeof()
            check(size == sizeOf<CreateParams>(typeLayoutT = UnresolvedTypeLayout<CreateParams>()))
            val localStorageL345C6 = AddressableLocal(MaybeUninit.uninit(UnresolvedTypeLayout<CreateParams>()), UnresolvedTypeLayout<Any?>())
            val buf by localStorageL345C6
            v8IsolateCreateParamsConstruct(RustMutableReference(localStorageL345C6.asMutPtr(), localStorageL345C6.layout))
            return buf.assumeInit()
        }
    }
}

public expect fun v8IsolateCreateParamsConstruct(buf: MutPtr)

public expect fun v8IsolateCreateParamsSizeof(): ULong

public open class ResourceConstraints internal constructor(
    public var codeRangeSize: Int,
    public var maxOldGenerationSize: Int,
    public var maxYoungGenerationSize: Int,
    public var initialOldGenerationSize: Int,
    public var initialYoungGenerationSize: Int,
    public var physicalMemorySize: ULong,
    stackLimitCtorArg: MutPtr,
) {
    public var stackLimit: MutPtr = stackLimitCtorArg
        internal set

    public open fun configureDefaultsFromHeapSize(initialHeapSizeInBytes: Int, maximumHeapSizeInBytes: Int) {
        run {
            v8ResourceConstraintsConfigureDefaultsFromHeapSize(this, initialHeapSizeInBytes.toULong(), maximumHeapSizeInBytes.toULong())
        }
    }

    public open fun configureDefaults(physicalMemory: ULong, virtualMemoryLimit: ULong) {
        run {
            v8ResourceConstraintsConfigureDefaults(this, physicalMemory, virtualMemoryLimit)
        }
    }

    public open fun maxOldGenerationSizeInBytes(): Int = (v8ResourceConstraintsMaxOldGenerationSizeInBytes(this)).toInt()

    public open fun setMaxOldGenerationSizeInBytes(limit: Int) {
        run {
            v8ResourceConstraintsSetMaxOldGenerationSizeInBytes(this, limit.toULong())
        }
    }

    public open fun maxYoungGenerationSizeInBytes(): Int = (v8ResourceConstraintsMaxYoungGenerationSizeInBytes(this)).toInt()

    public open fun setMaxYoungGenerationSizeInBytes(limit: Int) {
        run {
            v8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(this, limit.toULong())
        }
    }

    public open fun codeRangeSizeInBytes(): Int = (v8ResourceConstraintsCodeRangeSizeInBytes(this)).toInt()

    public open fun setCodeRangeSizeInBytes(limit: Int) {
        run {
            v8ResourceConstraintsSetCodeRangeSizeInBytes(this, limit.toULong())
        }
    }

    public open fun stackLimit(): MutPtr = v8ResourceConstraintsStackLimit(this)

    public open fun setStackLimit(value: MutPtr) {
        run {
            v8ResourceConstraintsSetStackLimit(this, value)
        }
    }

    public open fun initialOldGenerationSizeInBytes(): Int = (v8ResourceConstraintsInitialOldGenerationSizeInBytes(this)).toInt()

    public open fun setInitialOldGenerationSizeInBytes(initialSize: Int) {
        run {
            v8ResourceConstraintsSetInitialOldGenerationSizeInBytes(this, initialSize.toULong())
        }
    }

    public open fun initialYoungGenerationSizeInBytes(): Int = (v8ResourceConstraintsInitialYoungGenerationSizeInBytes(this)).toInt()

    public open fun setInitialYoungGenerationSizeInBytes(initialSize: Int) {
        run {
            v8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(this, initialSize.toULong())
        }
    }

    public companion object {
        public fun typeLayout(): TypeLayout<ResourceConstraints> =
            object : TypeLayout<ResourceConstraints> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 40L
                override fun readNative(addr: Long): ResourceConstraints =
                    ResourceConstraints(
                        (PrimitiveLayouts.USIZE32).readNative(addr),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 4L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 8L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 12L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                    )
                override fun writeNative(addr: Long, value: ResourceConstraints) {
                    (PrimitiveLayouts.USIZE32).writeNative(addr, value.codeRangeSize)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 4L, value.maxOldGenerationSize)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 8L, value.maxYoungGenerationSize)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 12L, value.initialOldGenerationSize)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 16L, value.initialYoungGenerationSize)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.physicalMemorySize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.stackLimit)
                }
                override fun readBytes(buf: ByteArray, offset: Int): ResourceConstraints =
                    ResourceConstraints(
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 4),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 8),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 12),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 16),
                        (PrimitiveLayouts.U64).readBytes(buf, offset + 24),
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset + 32),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: ResourceConstraints) {
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset, value.codeRangeSize)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 4, value.maxOldGenerationSize)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 8, value.maxYoungGenerationSize)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 12, value.initialOldGenerationSize)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 16, value.initialYoungGenerationSize)
                    (PrimitiveLayouts.U64).writeBytes(buf, offset + 24, value.physicalMemorySize)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset + 32, value.stackLimit)
                }
            }

        public operator fun invoke(
            codeRangeSize: Int,
            maxOldGenerationSize: Int,
            maxYoungGenerationSize: Int,
            initialOldGenerationSize: Int,
            initialYoungGenerationSize: Int,
            physicalMemorySize: ULong,
            stackLimit: MutPtr,
        ): ResourceConstraints = ResourceConstraints(
            codeRangeSize = codeRangeSize,
            maxOldGenerationSize = maxOldGenerationSize,
            maxYoungGenerationSize = maxYoungGenerationSize,
            initialOldGenerationSize = initialOldGenerationSize,
            initialYoungGenerationSize = initialYoungGenerationSize,
            physicalMemorySize = physicalMemorySize,
            stackLimitCtorArg = stackLimit,
        )
    }
}

public expect fun v8ResourceConstraintsConfigureDefaultsFromHeapSize(constraints: MutPtr, initialHeapSizeInBytes: ULong, maximumHeapSizeInBytes: ULong)

public expect fun v8ResourceConstraintsConfigureDefaults(constraints: MutPtr, physicalMemory: ULong, virtualMemoryLimit: ULong)

public expect fun v8ResourceConstraintsMaxOldGenerationSizeInBytes(constraints: ConstPtr): ULong

public expect fun v8ResourceConstraintsSetMaxOldGenerationSizeInBytes(constraints: MutPtr, limit: ULong)

public expect fun v8ResourceConstraintsMaxYoungGenerationSizeInBytes(constraints: ConstPtr): ULong

public expect fun v8ResourceConstraintsSetMaxYoungGenerationSizeInBytes(constraints: MutPtr, limit: ULong)

public expect fun v8ResourceConstraintsCodeRangeSizeInBytes(constraints: ConstPtr): ULong

public expect fun v8ResourceConstraintsSetCodeRangeSizeInBytes(constraints: MutPtr, limit: ULong)

public expect fun v8ResourceConstraintsStackLimit(constraints: ConstPtr): MutPtr

public expect fun v8ResourceConstraintsSetStackLimit(constraints: MutPtr, value: MutPtr)

public expect fun v8ResourceConstraintsInitialOldGenerationSizeInBytes(constraints: ConstPtr): ULong

public expect fun v8ResourceConstraintsSetInitialOldGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong)

public expect fun v8ResourceConstraintsInitialYoungGenerationSizeInBytes(constraints: ConstPtr): ULong

public expect fun v8ResourceConstraintsSetInitialYoungGenerationSizeInBytes(constraints: MutPtr, initialSize: ULong)
