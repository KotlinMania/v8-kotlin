// port-lint: source value_deserializer.rs
package io.github.kotlinmania.v8.valuedeserializer

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOf
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.pin.Pin
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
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

// Must be == sizeof(v8.ValueDeserializer.Delegate),
// see v8ValueDeserializerDelegateConstruct().
public open class CxxValueDeserializerDelegate(
    public var cxxVtable: CxxVTable,
) {
    public companion object
}

public fun v8ValueDeserializerDelegateReadHostObject(thisRef: CxxValueDeserializerDelegate, isolate: MutPtr): ConstPtr {
    val valueDeserializerHeap = ValueDeserializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueDeserializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    return when (val matchVal = valueDeserializerHeap.valueDeserializerImpl.readHostObject(scope3, valueDeserializerHeap.cxxValueDeserializer)) {
        null -> ConstPtr(0L)
        else -> {
            val x = matchVal
            x.asNonNull().asPtr()
        }
    }
}

public fun v8ValueDeserializerDelegateGetSharedArrayBufferFromId(thisRef: CxxValueDeserializerDelegate, isolate: MutPtr, transferId: UInt): ConstPtr {
    val valueDeserializerHeap = ValueDeserializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    // let hs = scope;
    val context = Local.new(scope2, valueDeserializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    return when (val matchVal = valueDeserializerHeap.valueDeserializerImpl.getSharedArrayBufferFromId(scope3, transferId)) {
        null -> ConstPtr(0L)
        else -> {
            val x = matchVal
            x.asNonNull().asPtr()
        }
    }
}

public fun v8ValueDeserializerDelegateGetWasmModuleFromId(thisRef: CxxValueDeserializerDelegate, isolate: MutPtr, cloneId: UInt): ConstPtr {
    val valueDeserializerHeap = ValueDeserializerHeap.dispatch(thisRef)
    val isolate1 = Isolate.fromRawPtr(isolate)
    val scope = CallbackScope.new(isolate1)
    val scope1 = pin(scope)
    val scope2 = scope1.init()
    val context = Local.new(scope2, valueDeserializerHeap.context)
    val scope3 = ContextScope.new(scope2, context)
    return when (val matchVal = valueDeserializerHeap.valueDeserializerImpl.getWasmModuleFromId(scope3, cloneId)) {
        null -> ConstPtr(0L)
        else -> {
            val x = matchVal
            x.asNonNull().asPtr()
        }
    }
}

public expect fun v8ValueDeserializerDelegateConstruct(buf: MutPtr)

// Must be == sizeof(v8.ValueDeserializer),
// see v8ValueDeserializerConstruct().
public open class CxxValueDeserializer(
    public var cxxVtable: CxxVTable,
) : ValueDeserializerHelper {
    public override fun getCxxValueDeserializer(): CxxValueDeserializer = this

    public companion object
}

public expect fun v8ValueDeserializerConstruct(buf: MutPtr, isolate: MutPtr, data: ConstPtr, size: ULong, delegate: MutPtr)

public expect fun v8ValueDeserializerDestruct(thisRef: MutPtr)

public expect fun v8ValueDeserializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>)

public expect fun v8ValueDeserializerTransferSharedArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<SharedArrayBuffer>)

public expect fun v8ValueDeserializerSetSupportsLegacyWireFormat(thisRef: MutPtr, supportsLegacyWireFormat: Boolean)

public expect fun v8ValueDeserializerReadHeader(thisRef: MutPtr, context: Local<Context>): MaybeBool

public expect fun v8ValueDeserializerReadValue(thisRef: MutPtr, context: Local<Context>): ConstPtr

public expect fun v8ValueDeserializerReadUint32(thisRef: MutPtr, value: MutPtr): Boolean

public expect fun v8ValueDeserializerReadUint64(thisRef: MutPtr, value: MutPtr): Boolean

public expect fun v8ValueDeserializerReadDouble(thisRef: MutPtr, value: MutPtr): Boolean

public expect fun v8ValueDeserializerReadRawBytes(thisRef: MutPtr, length: ULong, data: MutPtr): Boolean

public expect fun v8ValueDeserializerGetWireFormatVersion(thisRef: MutPtr): UInt

/**
 * The ValueDeserializerImpl trait allows for
 * custom callback functions used by v8.
 */
public interface ValueDeserializerImpl {
    public fun readHostObject(scope: PinScope, valueDeserializer: ValueDeserializerHelper): Local<Object>? {
        val msg = String.new(scope, "Deno deserializer: read_host_object not implemented").unwrap()
        val exc = Exception.error(scope, msg)
        scope.throwException(exc)
        return null
    }

    public fun getSharedArrayBufferFromId(scope: PinScope, transferId: UInt): Local<SharedArrayBuffer>? {
        val msg = String.new(scope, "Deno deserializer: get_shared_array_buffer_from_id not implemented").unwrap()
        val exc = Exception.error(scope, msg)
        scope.throwException(exc)
        return null
    }

    public fun getWasmModuleFromId(scope: PinScope, cloneId: UInt): Local<WasmModuleObject>? {
        val msg = String.new(scope, "Deno deserializer: get_wasm_module_from_id not implemented").unwrap()
        val exc = Exception.error(scope, msg)
        scope.throwException(exc)
        return null
    }
}

public fun <T> castToPtr(t: T): MutPtr = (constPtrFromRustCast(t)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }

/**
 * The ValueDeserializerHeap object contains all objects related to a
 * deserializer. This object has to be pinned to the heap because of the Cpp
 * pointers that have to remain valid. Moving this object would result in the
 * Cpp pointer to the delegate to become invalid and thus causing the delegate
 * callback to fail. Additionally the deserializer and implementation are also
 * pinned in memory because these have to be accessable from within the
 * delegate callback methods.
 */
public open class ValueDeserializerHeap internal constructor(
    public var valueDeserializerImpl: ValueDeserializerImpl,
    public var cxxValueDeserializer: CxxValueDeserializer,
    public var cxxValueDeserializerDelegate: CxxValueDeserializerDelegate,
    contextCtorArg: Global<Context>,
) : ValueDeserializerHelper, AutoCloseable {
    public var context: Global<Context> = contextCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        run {
            v8ValueDeserializerDestruct(this.cxxValueDeserializer)
        }
    }

    public override fun getCxxValueDeserializer(): CxxValueDeserializer = this.cxxValueDeserializer

    public companion object {
        public operator fun invoke(
            valueDeserializerImpl: ValueDeserializerImpl,
            cxxValueDeserializer: CxxValueDeserializer,
            cxxValueDeserializerDelegate: CxxValueDeserializerDelegate,
            context: Global<Context>,
        ): ValueDeserializerHeap = ValueDeserializerHeap(
            valueDeserializerImpl = valueDeserializerImpl,
            cxxValueDeserializer = cxxValueDeserializer,
            cxxValueDeserializerDelegate = cxxValueDeserializerDelegate,
            contextCtorArg = context,
        )

        public fun getCxxValueDeserializerDelegateOffset(): FieldOffset<CxxValueDeserializerDelegate> {
            val buf = MaybeUninit.uninit(UnresolvedTypeLayout<ValueDeserializerHeap>())
            val delegate = addrOf(buf.asPtr().cxxValueDeserializerDelegate)
            return FieldOffset.fromPtrs(buf.asPtr(), delegate)
        }

        /**
         * Starting from `this` pointer a ValueDeserializerHeap ref can be created
         */
        public fun dispatch(valueSerializerDelegate: CxxValueDeserializerDelegate): ValueDeserializerHeap = ValueDeserializerHeap.getCxxValueDeserializerDelegateOffset().toEmbedder<ValueDeserializerHeap>(valueSerializerDelegate)
    }
}

/**
 * Trait used for direct read from the deserialization buffer.
 * Mostly used by the readHostObject callback function in the
 * ValueDeserializerImpl trait to create custom deserialization logic.
 */
public interface ValueDeserializerHelper {
    public fun getCxxValueDeserializer(): CxxValueDeserializer

    public fun readHeader(context: Local<Context>): Boolean? = v8ValueDeserializerReadHeader(castToPtr(this.getCxxValueDeserializer()), context).into()

    public fun readValue(context: Local<Context>): Local<Value>? = Local.fromRaw(v8ValueDeserializerReadValue(castToPtr(this.getCxxValueDeserializer()), context))

    public fun readUint32(value: RustMutableReference<UInt>): Boolean = v8ValueDeserializerReadUint32(castToPtr(this.getCxxValueDeserializer()), value)

    public fun readUint64(value: RustMutableReference<ULong>): Boolean = v8ValueDeserializerReadUint64(castToPtr(this.getCxxValueDeserializer()), value)

    public fun readDouble(value: RustMutableReference<Double>): Boolean = v8ValueDeserializerReadDouble(castToPtr(this.getCxxValueDeserializer()), value)

    public fun readRawBytes(length: Int): List<UByte>? {
        val localStorageL335C4 = AddressableLocal(MutPtr(0L), PrimitiveLayouts.constPtrLayout(64L))
        var data by localStorageL335C4
        val ok = v8ValueDeserializerReadRawBytes(castToPtr(this.getCxxValueDeserializer()), length.toULong(), RustMutableReference(localStorageL335C4.asMutPtr(), localStorageL335C4.layout))
        return if (ok) {
            check(!data.isNull())
            linearSliceView(ConstPtr(data.rawAddress, data.rawMeta), length.toInt(), PrimitiveLayouts.U8)
        } else {
            null
        }
    }

    public fun transferArrayBuffer(transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
        run {
            v8ValueDeserializerTransferArrayBuffer(castToPtr(this.getCxxValueDeserializer()), transferId, arrayBuffer)
        }
    }

    public fun transferSharedArrayBuffer(transferId: UInt, sharedArrayBuffer: Local<SharedArrayBuffer>) {
        run {
            v8ValueDeserializerTransferSharedArrayBuffer(castToPtr(this.getCxxValueDeserializer()), transferId, sharedArrayBuffer)
        }
    }

    public fun getWireFormatVersion(): UInt = v8ValueDeserializerGetWireFormatVersion(castToPtr(this.getCxxValueDeserializer()))
}

/**
 * ValueDeserializer is a stack object used as entry-point for an owned and
 * pinned heap object ValueDeserializerHeap.
 * The a scope is the scope of the ValueDeserializerImpl implementation.
 * The s scope is the scope of the HandleScope which is used to retrieve
 * a Local<s, Context> for the CallbackScopes
 */
public open class ValueDeserializer internal constructor(
    valueDeserializerHeapCtorArg: Pin<ValueDeserializerHeap>,
    // ValueDeserializerHeap is already !Send and !Sync
    // but this is just making it explicit
    public var phantom: Unit,
) : ValueDeserializerHelper {
    public var valueDeserializerHeap: Pin<ValueDeserializerHeap> = valueDeserializerHeapCtorArg
        internal set

    public override fun getCxxValueDeserializer(): CxxValueDeserializer = this.valueDeserializerHeap.cxxValueDeserializer

    public open fun setSupportsLegacyWireFormat(supportsLegacyWireFormat: Boolean) {
        run {
            v8ValueDeserializerSetSupportsLegacyWireFormat(castToPtr(this.valueDeserializerHeap.cxxValueDeserializer), supportsLegacyWireFormat)
        }
    }

    public override fun readValue(context: Local<Context>): Local<Value>? = this.valueDeserializerHeap.readValue(context)

    public companion object {
        public operator fun invoke(
            valueDeserializerHeap: Pin<ValueDeserializerHeap>,
            phantom: Unit,
        ): ValueDeserializer = ValueDeserializer(
            valueDeserializerHeapCtorArg = valueDeserializerHeap,
            phantom = phantom,
        )

        public fun <D : ValueDeserializerImpl> new(scope: PinScope, valueDeserializerImpl: D, data: List<UByte>): ValueDeserializer {
            val context = scope.getCurrentContext()
            // create dummy ValueDeserializerHeap and move to heap + pin to address
            val valueDeserializerHeapPtr = Box.intoRaw(ValueDeserializerHeap(valueDeserializerImpl = valueDeserializerImpl, cxxValueDeserializer = CxxValueDeserializer(cxxVtable = CxxVTable(ConstPtr(0L))), cxxValueDeserializerDelegate = CxxValueDeserializerDelegate(cxxVtable = CxxVTable(ConstPtr(0L))), context = Global.new(scope, context)))
            run {
                val delegatePtr = addrOfMut(valueDeserializerHeapPtr.cxxValueDeserializerDelegate)
                val deserializerPtr = addrOfMut(valueDeserializerHeapPtr.cxxValueDeserializer)
                v8ValueDeserializerDelegateConstruct(delegatePtr.cast())
                v8ValueDeserializerConstruct(deserializerPtr.cast(), scope.getIsolatePtr(), data.asPtr(), data.size.toULong(), delegatePtr)
            }
            // SAFETY: pointer from Box.intoRaw is valid
            val valueDeserializerHeap = Pin.new(Box.fromRaw(valueDeserializerHeapPtr))
            return ValueDeserializer(valueDeserializerHeap = valueDeserializerHeap, phantom = Unit)
        }
    }
}
