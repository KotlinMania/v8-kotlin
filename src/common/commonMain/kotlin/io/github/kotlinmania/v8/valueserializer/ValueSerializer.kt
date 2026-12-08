// port-lint: source value_serializer.rs
package io.github.kotlinmania.v8.valueserializer

import io.github.kotlinmania.rustlang.alloc.alloc.alloc
import io.github.kotlinmania.rustlang.alloc.alloc.dealloc
import io.github.kotlinmania.rustlang.alloc.alloc.realloc
import io.github.kotlinmania.rustlang.core.alloc.layout.Layout
import io.github.kotlinmania.rustlang.core.cmp.Ordering
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOf
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.pin.Pin
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.swap
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.asPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.rustlang.core.sync.atomic.swap
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Exception
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.WasmModuleObject
import io.github.kotlinmania.v8.handle.Global
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.scope.CallbackScope
import io.github.kotlinmania.v8.scope.ContextScope
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.CxxVTable
import io.github.kotlinmania.v8.support.FieldOffset
import io.github.kotlinmania.v8.support.MaybeBool

// Must be == sizeof(v8.ValueSerializer.Delegate),
// see v8ValueSerializerDelegateConstruct().
public open class CxxValueSerializerDelegate(
    public var cxxVtable: CxxVTable,
) {
    public companion object
}

public fun v8ValueSerializerDelegateThrowDataCloneError(thisRef: CxxValueSerializerDelegate, message: Local<String>) {
    val valueSerializerHeap = ValueSerializerHeap.dispatch(thisRef)
    val isolate = Isolate.fromRawPtr(valueSerializerHeap.isolatePtr)
    val scope = CallbackScope.new(isolate)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueSerializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    valueSerializerHeap.valueSerializerImpl.throwDataCloneError(scope3, message)
}

public fun v8ValueSerializerDelegateHasCustomHostObject(thisRef: CxxValueSerializerDelegate, isolate: MutPtr): Boolean {
    val valueSerializerHeap = ValueSerializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    return valueSerializerHeap.valueSerializerImpl.hasCustomHostObject(isolate1)
}

public fun v8ValueSerializerDelegateIsHostObject(thisRef: CxxValueSerializerDelegate, isolate: MutPtr, obj: Local<Object>): MaybeBool {
    val valueSerializerHeap = ValueSerializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueSerializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    return MaybeBool.from(valueSerializerHeap.valueSerializerImpl.isHostObject(scope3, obj))
}

public fun v8ValueSerializerDelegateWriteHostObject(thisRef: CxxValueSerializerDelegate, isolate: MutPtr, obj: Local<Object>): MaybeBool {
    val valueSerializerHeap = ValueSerializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueSerializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    val valueSerializerImpl = valueSerializerHeap.valueSerializerImpl.asRef()
    return MaybeBool.from(valueSerializerImpl.writeHostObject(scope3, obj, valueSerializerHeap.cxxValueSerializer))
}

public fun v8ValueSerializerDelegateGetSharedArrayBufferId(thisRef: CxxValueSerializerDelegate, isolate: MutPtr, sharedArrayBuffer: Local<SharedArrayBuffer>, cloneId: MutPtr): Boolean {
    val cloneId1 = cloneId
    val valueSerializerHeap = ValueSerializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueSerializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    return when (val matchVal = valueSerializerHeap.valueSerializerImpl.getSharedArrayBufferId(scope3, sharedArrayBuffer)) {
        null -> false
        else -> {
            val x = matchVal
            run {
                (PrimitiveLayouts.U32).writeNative((cloneId1).rawAddress, x)
            }
            true
        }
    }
}

public fun v8ValueSerializerDelegateGetWasmModuleTransferId(thisRef: CxxValueSerializerDelegate, isolate: MutPtr, module: Local<WasmModuleObject>, transferId: MutPtr): Boolean {
    val transferId1 = transferId
    val valueSerializerHeap = ValueSerializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueSerializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    return when (val matchVal = valueSerializerHeap.valueSerializerImpl.getWasmModuleTransferId(scope3, module)) {
        null -> false
        else -> {
            val x = matchVal
            run {
                (PrimitiveLayouts.U32).writeNative((transferId1).rawAddress, x)
            }
            true
        }
    }
}

public fun v8ValueSerializerDelegateReallocateBufferMemory(thisRef: CxxValueSerializerDelegate, oldBuffer: MutPtr, size: Int, actualSize: MutPtr): MutPtr {
    val actualSize1 = actualSize
    val base = ValueSerializerHeap.dispatch(thisRef)
    val bufferSize = base.bufferSize.swap(size, Ordering.Release)
    val newBuffer =
        if (oldBuffer.isNull()) {
            val layout = Layout.fromSizeAlign(size, 1).unwrap()
            alloc(layout)
        } else {
            val oldLayout = Layout.fromSizeAlign(bufferSize, 1).unwrap()
            realloc(oldBuffer, oldLayout, size)
        }
    run {
        (PrimitiveLayouts.I32).writeNative((actualSize1).rawAddress, size)
    }
    return mutPtrFromRustCast(newBuffer)
}

public fun v8ValueSerializerDelegateFreeBufferMemory(thisRef: CxxValueSerializerDelegate, buffer: MutPtr) {
    val base = ValueSerializerHeap.dispatch(thisRef)
    if (!buffer.isNull()) {
        val layout = Layout.fromSizeAlign(base.bufferSize.load(Ordering.Relaxed), 1).unwrap()
        dealloc(buffer, layout)
    }
}

public expect fun v8ValueSerializerDelegateConstruct(buf: MutPtr)

// Must be == sizeof(v8.ValueSerializer), see v8ValueSerializerConstruct().
public open class CxxValueSerializer(
    public var cxxVtable: CxxVTable,
) : ValueSerializerHelper {
    public override fun getCxxValueSerializer(): CxxValueSerializer = this

    public companion object
}

public expect fun v8ValueSerializerConstruct(buf: MutPtr, isolate: MutPtr, delegate: MutPtr)

public expect fun v8ValueSerializerDestruct(thisRef: MutPtr)

public expect fun v8ValueSerializerRelease(thisRef: MutPtr, ptr: MutPtr, size: MutPtr)

public expect fun v8ValueSerializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>)

public expect fun v8ValueSerializerWriteHeader(thisRef: MutPtr)

public expect fun v8ValueSerializerWriteValue(thisRef: MutPtr, context: Local<Context>, value: Local<Value>): MaybeBool

public expect fun v8ValueSerializerWriteUint32(thisRef: MutPtr, value: UInt)

public expect fun v8ValueSerializerWriteUint64(thisRef: MutPtr, value: ULong)

public expect fun v8ValueSerializerWriteDouble(thisRef: MutPtr, value: Double)

public expect fun v8ValueSerializerWriteRawBytes(thisRef: MutPtr, source: ConstPtr, length: ULong)

public expect fun v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: MutPtr, mode: Boolean)

/**
 * The ValueSerializerImpl trait allows for
 * custom callback functions used by v8.
 */
public interface ValueSerializerImpl {
    public fun throwDataCloneError(scope: PinScope, message: Local<String>)

    public fun hasCustomHostObject(isolate: Isolate): Boolean = false

    public fun isHostObject(scope: PinScope, obj: Local<Object>): Boolean? {
        val msg = String.new(scope, "Deno serializer: is_host_object not implemented").unwrap()
        val exc = Exception.error(scope, msg)
        scope.throwException(exc)
        return null
    }

    public fun writeHostObject(scope: PinScope, obj: Local<Object>, valueSerializer: ValueSerializerHelper): Boolean? {
        val msg = String.new(scope, "Deno serializer: write_host_object not implemented").unwrap()
        val exc = Exception.error(scope, msg)
        scope.throwException(exc)
        return null
    }

    public fun getSharedArrayBufferId(scope: PinScope, sharedArrayBuffer: Local<SharedArrayBuffer>): UInt? = null

    public fun getWasmModuleTransferId(scope: PinScope, module: Local<WasmModuleObject>): UInt? {
        val msg = String.new(scope, "Deno serializer: get_wasm_module_transfer_id not implemented").unwrap()
        val exc = Exception.error(scope, msg)
        scope.throwException(exc)
        return null
    }
}

/**
 * The ValueSerializerHeap object contains all objects related to serializer.
 * This object has to be pinned to the heap because of the Cpp pointers that
 * have to remain valid. Moving this object would result in the Cpp pointer
 * to the delegate to become invalid and thus causing the delegate callback
 * to fail. Additionally the serializer and implementation are also pinned
 * in memory because these have to be accessable from within the delegate
 * callback methods.
 */
public open class ValueSerializerHeap internal constructor(
    public var valueSerializerImpl: ValueSerializerImpl,
    public var cxxValueSerializerDelegate: CxxValueSerializerDelegate,
    public var cxxValueSerializer: CxxValueSerializer,
    public var bufferSize: AtomicUsize,
    contextCtorArg: Global<Context>,
    isolatePtrCtorArg: MutPtr,
) : ValueSerializerHelper, AutoCloseable {
    public var context: Global<Context> = contextCtorArg
        internal set

    public var isolatePtr: MutPtr = isolatePtrCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        v8ValueSerializerDestruct(this.cxxValueSerializer)
    }

    public override fun getCxxValueSerializer(): CxxValueSerializer = this.cxxValueSerializer

    public companion object {
        public operator fun invoke(
            valueSerializerImpl: ValueSerializerImpl,
            cxxValueSerializerDelegate: CxxValueSerializerDelegate,
            cxxValueSerializer: CxxValueSerializer,
            bufferSize: AtomicUsize,
            context: Global<Context>,
            isolatePtr: MutPtr,
        ): ValueSerializerHeap = ValueSerializerHeap(
            valueSerializerImpl = valueSerializerImpl,
            cxxValueSerializerDelegate = cxxValueSerializerDelegate,
            cxxValueSerializer = cxxValueSerializer,
            bufferSize = bufferSize,
            contextCtorArg = context,
            isolatePtrCtorArg = isolatePtr,
        )

        public fun getCxxValueSerializerDelegateOffset(): FieldOffset<CxxValueSerializerDelegate> {
            val buf = MaybeUninit.uninit(UnresolvedTypeLayout<ValueSerializerHeap>())
            val delegate = addrOf(buf.asPtr().cxxValueSerializerDelegate)
            return FieldOffset.fromPtrs(buf.asPtr(), delegate)
        }

        /**
         * Starting from `this` pointer a ValueSerializerHeap ref can be created
         */
        public fun dispatch(valueSerializerDelegate: CxxValueSerializerDelegate): ValueSerializerHeap = ValueSerializerHeap.getCxxValueSerializerDelegateOffset().toEmbedder<ValueSerializerHeap>(valueSerializerDelegate)
    }
}

public fun <T> castToPtr(x: T): MutPtr = (constPtrFromRustCast(x)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

/**
 * Trait used for direct write to the serialization buffer.
 * Mostly used by the writeHostObject callback function in the
 * ValueSerializerImpl trait to create custom serialization logic.
 */
public interface ValueSerializerHelper {
    public fun getCxxValueSerializer(): CxxValueSerializer

    public fun writeHeader() {
        run {
            v8ValueSerializerWriteHeader(castToPtr(this.getCxxValueSerializer()))
        }
    }

    public fun writeValue(context: Local<Context>, value: Local<Value>): Boolean? = v8ValueSerializerWriteValue(castToPtr(this.getCxxValueSerializer()), context, value).into()

    public fun writeUint32(value: UInt) {
        run {
            v8ValueSerializerWriteUint32(castToPtr(this.getCxxValueSerializer()), value)
        }
    }

    public fun writeUint64(value: ULong) {
        run {
            v8ValueSerializerWriteUint64(castToPtr(this.getCxxValueSerializer()), value)
        }
    }

    public fun writeDouble(value: Double) {
        run {
            v8ValueSerializerWriteDouble(castToPtr(this.getCxxValueSerializer()), value)
        }
    }

    public fun writeRawBytes(source: List<UByte>) {
        run {
            v8ValueSerializerWriteRawBytes(castToPtr(this.getCxxValueSerializer()), (source.asPtr()).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, source.size.toULong())
        }
    }

    public fun transferArrayBuffer(transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
        run {
            v8ValueSerializerTransferArrayBuffer(castToPtr(this.getCxxValueSerializer()), transferId, arrayBuffer)
        }
    }

    public fun setTreatArrayBufferViewsAsHostObjects(mode: Boolean) {
        run {
            v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(castToPtr(this.getCxxValueSerializer()), mode)
        }
    }
}

public open class ValueSerializer internal constructor(
    valueSerializerHeapCtorArg: Pin<ValueSerializerHeap>,
    // ValueSerializerHeap is already !Send and !Sync
    // but this is just making it explicit
    public var phantom: Unit,
) : ValueSerializerHelper {
    public var valueSerializerHeap: Pin<ValueSerializerHeap> = valueSerializerHeapCtorArg
        internal set

    public override fun getCxxValueSerializer(): CxxValueSerializer = this.valueSerializerHeap.cxxValueSerializer

    public open fun release(): List<UByte> {
        return run {
            val localStorageL558C6 = AddressableLocal(0, PrimitiveLayouts.USIZE32)
            var size by localStorageL558C6
            val localStorageL559C6 = AddressableLocal(RustMutableReference(allocateNativeCell(0, PrimitiveLayouts.I32), PrimitiveLayouts.I32), PrimitiveLayouts.mutPtrLayout(64L))
            val ptr by localStorageL559C6
            v8ValueSerializerRelease(castToPtr(this.getCxxValueSerializer()), RustMutableReference(localStorageL559C6.asMutPtr(), localStorageL559C6.layout), RustMutableReference(localStorageL558C6.asMutPtr(), localStorageL558C6.layout))
            val capacity = this.valueSerializerHeap.bufferSize.swap(0, Ordering.Relaxed)
            if (ptr.isNull()) {
                return mutableListOf()
            }
            check(size <= capacity)
            // SAFETY: ptr is non-null, was allocated by us in `v8ValueSerializerDelegateReallocateBufferMemory`, and
            // the capacity is correctly updated during reallocation. Size is asserted to be valid above.
            Vec.fromRawParts(ptr, size, capacity)
        }
    }

    public override fun writeValue(context: Local<Context>, value: Local<Value>): Boolean? = this.valueSerializerHeap.writeValue(context, value)

    public companion object {
        public operator fun invoke(
            valueSerializerHeap: Pin<ValueSerializerHeap>,
            phantom: Unit,
        ): ValueSerializer = ValueSerializer(
            valueSerializerHeapCtorArg = valueSerializerHeap,
            phantom = phantom,
        )

        /**
         * ValueSerializer is a stack object used as entry-point for an owned and
         * pinned heap object ValueSerializerHeap.
         * The a scope is the scope of the ValueSerializerImpl implementation.
         * The s scope is the scope of the HandleScope which is used to retrieve
         * a Local<s, Context> for the CallbackScopes
         */
        public fun <D : ValueSerializerImpl> new(scope: PinScope, valueSerializerImpl: D): ValueSerializer {
            val context = scope.getCurrentContext()
            // create dummy ValueSerializerHeap a, and move to heap + pin to address
            val valueSerializerHeapPtr = Box.intoRaw(ValueSerializerHeap(valueSerializerImpl = valueSerializerImpl, cxxValueSerializer = CxxValueSerializer(cxxVtable = CxxVTable(ConstPtr(0L))), cxxValueSerializerDelegate = CxxValueSerializerDelegate(cxxVtable = CxxVTable(ConstPtr(0L))), bufferSize = AtomicUsize.new(0), context = Global.new(scope, context), isolatePtr = scope.getIsolatePtr()))
            run {
                val delegatePtr = addrOfMut(valueSerializerHeapPtr.cxxValueSerializerDelegate)
                val serializerPtr = addrOfMut(valueSerializerHeapPtr.cxxValueSerializer)
                v8ValueSerializerDelegateConstruct(delegatePtr.cast())
                v8ValueSerializerConstruct(serializerPtr.cast(), scope.getIsolatePtr(), delegatePtr)
            }
            // SAFETY: pointer from `Holder.intoRaw` is valid
            val valueSerializerHeap = Pin.new(Box.fromRaw(valueSerializerHeapPtr))
            return ValueSerializer(valueSerializerHeap = valueSerializerHeap, phantom = Unit)
        }
    }
}
