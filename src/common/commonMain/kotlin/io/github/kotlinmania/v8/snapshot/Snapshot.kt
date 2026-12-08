// port-lint: source snapshot.rs
package io.github.kotlinmania.v8.snapshot

import io.github.kotlinmania.rustlang.alloc.borrow.Cow
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.externalreferences.ExternalReference
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.OwnedIsolate
import io.github.kotlinmania.v8.isolatecreateparams.CreateParams

public expect fun v8SnapshotCreatorConstruct(buf: MutPtr, params: ConstPtr)

public expect fun v8SnapshotCreatorDestruct(thisRef: MutPtr)

public expect fun v8SnapshotCreatorGetIsolate(thisRef: ConstPtr): MutPtr

public expect fun v8SnapshotCreatorCreateBlob(thisRef: MutPtr, functionCodeHandling: FunctionCodeHandling): RawStartupData

public expect fun v8SnapshotCreatorSetDefaultContext(thisRef: MutPtr, context: ConstPtr)

public expect fun v8SnapshotCreatorAddContext(thisRef: MutPtr, context: ConstPtr): ULong

public expect fun v8SnapshotCreatorAddDataToIsolate(thisRef: MutPtr, data: ConstPtr): ULong

public expect fun v8SnapshotCreatorAddDataToContext(thisRef: MutPtr, context: ConstPtr, data: ConstPtr): ULong

public expect fun v8StartupDataCanBeRehashed(thisRef: ConstPtr): Boolean

public expect fun v8StartupDataIsValid(thisRef: ConstPtr): Boolean

public expect fun v8StartupDataDataDelete(thisRef: ConstPtr)

public open class RawStartupData internal constructor(
    dataCtorArg: ConstPtr,
    public var rawSize: Int,
) {
    public var data: ConstPtr = dataCtorArg
        internal set

    public open fun clone(): RawStartupData = RawStartupData(data, rawSize)

    public companion object {
        public fun typeLayout(): TypeLayout<RawStartupData> =
            object : TypeLayout<RawStartupData> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L
                override fun readNative(addr: Long): RawStartupData =
                    RawStartupData(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                override fun writeNative(addr: Long, value: RawStartupData) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.data)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.rawSize)
                }
                override fun readBytes(buf: ByteArray, offset: Int): RawStartupData =
                    RawStartupData(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                        (PrimitiveLayouts.I32).readBytes(buf, offset + 8),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: RawStartupData) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.data)
                    (PrimitiveLayouts.I32).writeBytes(buf, offset + 8, value.rawSize)
                }
            }

        public operator fun invoke(
            data: ConstPtr,
            rawSize: Int,
        ): RawStartupData = RawStartupData(
            dataCtorArg = data,
            rawSize = rawSize,
        )
    }
}

public open class StartupData(
    public var value: StartupDataInner,
) : AutoCloseable {
    public var field0: StartupDataInner
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): StartupData = StartupData(value)

    override fun close() {
        this.drop()
    }

    /**
     * Whether the data created can be rehashed and and the hash seed can be
     * recomputed when deserialized.
     * Only valid for StartupData returned by SnapshotCreator.CreateBlob().
     */
    public open fun canBeRehashed(): Boolean {
        val localStorageL70C4 = AddressableLocal(when (val matchVal = this.value) {
            is StartupDataInner.Cpp -> {
                val (t) = matchVal
                t
            }
            is StartupDataInner.Cow -> {
                val (c) = matchVal
                RawStartupData(data = (c.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, rawSize = c.size)
            }
        }, UnresolvedTypeLayout<Any?>())
        return v8StartupDataCanBeRehashed(tmp)
    }

    /**
     * Allows embedders to verify whether the data is valid for the current
     * V8 instance.
     */
    public open fun isValid(): Boolean {
        val localStorageL83C4 = AddressableLocal(when (val matchVal = this.value) {
            is StartupDataInner.Cpp -> {
                val (t) = matchVal
                t
            }
            is StartupDataInner.Cow -> {
                val (c) = matchVal
                RawStartupData(data = (c.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, rawSize = c.size)
            }
        }, UnresolvedTypeLayout<Any?>())
        return v8StartupDataIsValid(tmp)
    }

    public open fun deref(): List<UByte> =
        when (val matchVal = this.value) {
            is StartupDataInner.Cpp -> {
                val (t) = matchVal
                linearSliceView(t.data, (t.rawSize).toInt(), PrimitiveLayouts.U8)
            }
            is StartupDataInner.Cow -> {
                val (c) = matchVal
                c
            }
        }

    public open fun drop() {
        when (val matchVal = this.value) {
            is StartupDataInner.Cpp -> {
                val (raw) = matchVal
                run {
                    v8StartupDataDataDelete(raw.data)
                }
            }
            else -> {}
        }
    }

    public companion object
}

public sealed class StartupDataInner {
    public data class Cpp(public var value: RawStartupData) : StartupDataInner()
    public data class Cow(public var value: List<UByte>) : StartupDataInner()

    public open fun clone(): StartupDataInner =
        when (this) {
            // Cpp -> Cow to maintain unique ownership of the underlying pointer
            is Cpp -> {
                val (r) = this as Cpp
                StartupDataInner.Cow(linearSliceView(r.data, (r.rawSize).toInt(), PrimitiveLayouts.U8).toVec().into())
            }
            is Cow -> {
                val (c) = this as Cow
                StartupDataInner.Cow(c.clone())
            }
        }
}

public fun fromStartupData(value: List<UByte>): StartupData = StartupData(StartupDataInner.Cow(value))

public sealed class FunctionCodeHandling {
    public data object Clear : FunctionCodeHandling()
    public data object Keep : FunctionCodeHandling()

    private fun kmDiscriminant(): Int =
        when (this) {
        Clear -> 0
        Keep -> 1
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
 * Helper class to create a snapshot data blob.
 */
public open class SnapshotCreator(
    public var value: IntArray,
) : AutoCloseable {
    public var field0: IntArray
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        v8SnapshotCreatorDestruct(this)
    }

    /**
     * Set the default context to be included in the snapshot blob.
     * The snapshot will not contain the global proxy, and we expect one or a
     * global object template to create one, to be provided upon deserialization.
     */
    public open fun setDefaultContext(context: Local<Context>) {
        v8SnapshotCreatorSetDefaultContext(this, context)
    }

    /**
     * Add additional context to be included in the snapshot blob.
     * The snapshot will include the global proxy.
     *
     * Returns the index of the context in the snapshot blob.
     */
    public open fun addContext(context: Local<Context>): Int = (v8SnapshotCreatorAddContext(this, context)).toInt()

    /**
     * Attach arbitrary `v8.Data` to the isolate snapshot, which can be
     * retrieved via `HandleScope.getContextDataFromSnapshotOnce()` after
     * deserialization. This data does not survive when a new snapshot is created
     * from an existing snapshot.
     */
    public open fun <T> addIsolateData(data: Local<T>): Int = (v8SnapshotCreatorAddDataToIsolate(this, data.into())).toInt()

    /**
     * Attach arbitrary `v8.Data` to the context snapshot, which can be
     * retrieved via `HandleScope.getContextDataFromSnapshotOnce()` after
     * deserialization. This data does not survive when a new snapshot is
     * created from an existing snapshot.
     */
    public open fun <T> addContextData(context: Local<Context>, data: Local<T>): Int = (v8SnapshotCreatorAddDataToContext(this, context, data.into())).toInt()

    /**
     * Creates a snapshot data blob.
     * This must not be called from within a handle scope.
     */
    public open fun createBlob(functionCodeHandling: FunctionCodeHandling): StartupData? {
        val blob = v8SnapshotCreatorCreateBlob(this, functionCodeHandling)
        return if (blob.data.isNull()) {
            check(blob.rawSize == 0)
            null
        } else {
            check(blob.rawSize > 0)
            StartupData(StartupDataInner.Cpp(blob))
        }
    }

    public companion object {
        public fun typeLayout(): TypeLayout<SnapshotCreator> =
            object : TypeLayout<SnapshotCreator> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 4L
                override fun readNative(addr: Long): SnapshotCreator =
                    SnapshotCreator(
                        (PrimitiveArrayLayouts.intArray(1)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: SnapshotCreator) {
                    (PrimitiveArrayLayouts.intArray(1)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): SnapshotCreator =
                    SnapshotCreator(
                        (PrimitiveArrayLayouts.intArray(1)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: SnapshotCreator) {
                    (PrimitiveArrayLayouts.intArray(1)).writeBytes(buf, offset, value.value)
                }
            }

        /**
         * Create an isolate, and set it up for serialization.
         * The isolate is created from scratch.
         */
        public fun new(externalReferences: List<ExternalReference>?, params: CreateParams?): OwnedIsolate = SnapshotCreator.newImpl(externalReferences, null, params)

        /**
         * Create an isolate, and set it up for serialization.
         * The isolate is created from scratch.
         */
        public fun fromExistingSnapshot(existingSnapshotBlob: StartupData, externalReferences: List<ExternalReference>?, params: CreateParams?): OwnedIsolate = SnapshotCreator.newImpl(externalReferences, existingSnapshotBlob, params)

        /**
         * Create and enter an isolate, and set it up for serialization.
         * The isolate is created from scratch.
         */
        public fun newImpl(externalReferences: List<ExternalReference>?, existingSnapshotBlob: StartupData?, params: CreateParams?): OwnedIsolate {
            val params1 = params
            val localStorageL185C4 = AddressableLocal(MaybeUninit.uninit(SnapshotCreator.typeLayout()), UnresolvedTypeLayout<MaybeUninit<SnapshotCreator>>())
            val snapshotCreator by localStorageL185C4
            var params2 = params1.unwrapOrDefault()
            if (externalReferences != null) {
                val externalRefs = externalReferences
                params2 = params2.externalReferences(externalRefs)
            }
            if (existingSnapshotBlob != null) {
                val snapshotBlob = existingSnapshotBlob
                params2 = params2.snapshotBlob(snapshotBlob)
            }
            val (rawCreateParams, createParamAllocations) = params2.finalize()
            val localStorageL196C4 = AddressableLocal(run {
                v8SnapshotCreatorConstruct(RustMutableReference(localStorageL185C4.asMutPtr(), localStorageL185C4.layout), rawCreateParams)
                snapshotCreator.assumeInit()
            }, UnresolvedTypeLayout<Any?>())
            val snapshotCreator1 by localStorageL196C4
            val isolatePtr = v8SnapshotCreatorGetIsolate(snapshotCreator1)
            val ownedIsolate = OwnedIsolate.newAlreadyEntered(isolatePtr)
            ownedIsolate.initialize(createParamAllocations)
            ownedIsolate.setSnapshotCreator(snapshotCreator1)
            return ownedIsolate
        }
    }
}
