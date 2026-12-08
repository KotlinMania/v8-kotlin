// port-lint: source isolate.rs
package io.github.kotlinmania.v8.isolate

import io.github.kotlinmania.rustlang.core.RustAny
import io.github.kotlinmania.rustlang.core.RustTypeId
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.alignOf
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.forget
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.constptr.read
import io.github.kotlinmania.rustlang.core.ptr.dropInPlace
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asMut
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.replace
import io.github.kotlinmania.rustlang.core.ptr.mutptr.write
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.nullMut
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.ptr.write
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.std.sync.nonpoison.mutex.Mutex
import io.github.kotlinmania.v8.Array
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Data
import io.github.kotlinmania.v8.FixedArray
import io.github.kotlinmania.v8.Function
import io.github.kotlinmania.v8.GCCallbackFlags
import io.github.kotlinmania.v8.GCType
import io.github.kotlinmania.v8.Message
import io.github.kotlinmania.v8.Module
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.Promise
import io.github.kotlinmania.v8.PromiseResolver
import io.github.kotlinmania.v8.V8HeapCodeStatistics
import io.github.kotlinmania.v8.V8HeapSpaceStatistics
import io.github.kotlinmania.v8.V8HeapStatistics
import io.github.kotlinmania.v8.V8IsolateUseCounterFeature
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.cppgc.Heap
import io.github.kotlinmania.v8.externalreferences.ExternalReference
import io.github.kotlinmania.v8.handle.FinalizerCallback
import io.github.kotlinmania.v8.handle.FinalizerMap
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolatecreateparams.CreateParams
import io.github.kotlinmania.v8.platform.Platform
import io.github.kotlinmania.v8.promise.PromiseRejectMessage
import io.github.kotlinmania.v8.scope.CallbackScope
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.scope.PinnedRef
import io.github.kotlinmania.v8.snapshot.FunctionCodeHandling
import io.github.kotlinmania.v8.snapshot.SnapshotCreator
import io.github.kotlinmania.v8.snapshot.StartupData
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.SizeT
import io.github.kotlinmania.v8.support.UnitType
import io.github.kotlinmania.v8.support.mapFnTo
import io.github.kotlinmania.v8.v8.assertInitialized
import io.github.kotlinmania.v8.v8.getCurrentPlatform
import io.github.kotlinmania.v8.wasm.WasmStreaming
import io.github.kotlinmania.v8.wasm.trampoline
import io.github.kotlinmania.v8.V8ModuleImportPhase as ModuleImportPhase

public fun interface FnCallback {
    public operator fun invoke(arg0: Local<Message>, arg1: Local<Value>)
}

public fun interface FnCallback1 {
    public operator fun invoke(isolate: UnsafeRawIsolatePtr, type: GCType, flags: GCCallbackFlags, data: MutPtr)
}

public fun interface FnCallback2 {
    public operator fun invoke(data: MutPtr, currentHeapLimit: ULong, initialHeapLimit: ULong): ULong
}

public fun interface FnCallback3 {
    public operator fun invoke(location: ConstPtr, details: ConstPtr)
}

public fun interface FnCallback4 {
    public operator fun invoke(arg0: MutPtr, arg1: Local<Context>, arg2: Local<Value>, arg3: Local<Array>): MutPtr
}

public fun interface FnCallback5 {
    public operator fun invoke(arg0: PromiseHookType, arg1: Local<Promise>, arg2: Local<Value>)
}

public fun interface FnCallback6 {
    public operator fun invoke(arg0: PromiseRejectMessage)
}

public fun interface FnCallback7 {
    public operator fun invoke(arg0: UnsafeRawIsolatePtr, arg1: Local<Context>, arg2: Local<PromiseResolver>, arg3: Local<Value>, arg4: WasmAsyncSuccess)
}

public fun interface FnCallback8 {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<String>): Boolean
}

public fun interface FnCallback9 {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Module>, arg2: Local<Object>)
}

public fun interface FnCallback10 {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Data>, arg2: Local<Value>, arg3: Local<String>, arg4: Local<FixedArray>): MutPtr
}

public fun interface FnCallback11 {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Data>, arg2: Local<Value>, arg3: Local<String>, arg4: ModuleImportPhase, arg5: Local<FixedArray>): MutPtr
}

public fun interface FnCallback12 {
    public operator fun invoke(arg0: RustMutableReference<Isolate>, arg1: UseCounterFeature)
}

public fun interface FnCallback13 {
    public operator fun invoke(isolate: UnsafeRawIsolatePtr, data: MutPtr)
}

public fun interface V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback {
    public operator fun invoke(initiatorContext: Local<Context>): MutPtr
}

public fun interface V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback1 {
    public operator fun invoke(rv: MutPtr, initiatorContext: Local<Context>): MutPtr
}

public fun interface V8IsolateSetWasmStreamingCallbackCallbackCallback {
    public operator fun invoke(arg0: ConstPtr)
}

public fun interface V8HeapProfilerTakeHeapSnapshotCallbackCallback {
    public operator fun invoke(arg0: MutPtr, arg1: ConstPtr, arg2: ULong): Boolean
}

public fun interface FnCallback14 {
    public operator fun invoke(arg0: RawSlotData)
}

/**
 * Policy for running microtasks:
 *   - explicit: microtasks are invoked with the
 *     Isolate.PerformMicrotaskCheckpoint() method;
 *   - auto: microtasks are invoked when the script call depth decrements
 *     to zero.
 */
public sealed class MicrotasksPolicy(
    public val value: Int,
) {
    public data object Explicit : MicrotasksPolicy(0)
    // Scoped = 1 (RAII) is omitted for now, doesn't quite map to idiomatic Rust.
    public data object Auto : MicrotasksPolicy(2)

    public fun rustEquals(other: MicrotasksPolicy): Boolean = this == other

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()
}

/**
 * Memory pressure level for the MemoryPressureNotification.
 * None hints V8 that there is no memory pressure.
 * Moderate hints V8 to speed up incremental garbage collection at the cost
 * of higher latency due to garbage collection pauses.
 * Critical hints V8 to free memory as soon as possible. Garbage collection
 * pauses at this level will be large.
 */
public sealed class MemoryPressureLevel(
    public val value: Int,
) {
    public data object None : MemoryPressureLevel(0)
    public data object Moderate : MemoryPressureLevel(1)
    public data object Critical : MemoryPressureLevel(2)

    public fun rustEquals(other: MemoryPressureLevel): Boolean = this == other

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()
}

/**
 * Time zone redetection indicator for
 * DateTimeConfigurationChangeNotification.
 *
 * kSkip indicates V8 that the notification should not trigger redetecting
 * host time zone. kRedetect indicates V8 that host time zone should be
 * redetected, and used to set the default time zone.
 *
 * The host time zone detection may require file system access or similar
 * operations unlikely to be available inside a sandbox. If v8 is run inside a
 * sandbox, the host time zone has to be detected outside the sandbox before
 * calling DateTimeConfigurationChangeNotification function.
 */
public sealed class TimeZoneDetection(
    public val value: Int,
) {
    public data object Skip : TimeZoneDetection(0)
    public data object Redetect : TimeZoneDetection(1)

    public fun rustEquals(other: TimeZoneDetection): Boolean = this == other

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()
}

/**
 * PromiseHook with type Init is called when a new promise is
 * created. When a new promise is created as part of the chain in the
 * case of Promise.then or in the intermediate promises created by
 * Promise.(race, all)/AsyncFunctionAwait, we pass the parent promise
 * otherwise we pass undefined.
 *
 * PromiseHook with type Resolve is called at the beginning of
 * resolve or reject function defined by CreateResolvingFunctions.
 *
 * PromiseHook with type Before is called at the beginning of the
 * PromiseReactionJob.
 *
 * PromiseHook with type After is called right at the end of the
 * PromiseReactionJob.
 */
public sealed class PromiseHookType {
    public data object Init : PromiseHookType()
    public data object Resolve : PromiseHookType()
    public data object Before : PromiseHookType()
    public data object After : PromiseHookType()

    public fun rustEquals(other: PromiseHookType): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Init -> 0
        Resolve -> 1
        Before -> 2
        After -> 3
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
 * Types of garbage collections that can be requested via
 * [Isolate.requestGarbageCollectionForTesting].
 */
public sealed class GarbageCollectionType {
    public data object Full : GarbageCollectionType()
    public data object Minor : GarbageCollectionType()

    public fun rustEquals(other: GarbageCollectionType): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Full -> 0
        Minor -> 1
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

public fun interface MessageCallback {
    public operator fun invoke(arg0: Local<Message>, arg1: Local<Value>)
}

public fun interface PromiseHook {
    public operator fun invoke(arg0: PromiseHookType, arg1: Local<Promise>, arg2: Local<Value>)
}

public fun interface PromiseRejectCallback {
    public operator fun invoke(arg0: PromiseRejectMessage)
}

public sealed class WasmAsyncSuccess {
    public data object Success : WasmAsyncSuccess()
    public data object Fail : WasmAsyncSuccess()

    public fun rustEquals(other: WasmAsyncSuccess): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Success -> 0
        Fail -> 1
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

public fun interface WasmAsyncResolvePromiseCallback {
    public operator fun invoke(arg0: UnsafeRawIsolatePtr, arg1: Local<Context>, arg2: Local<PromiseResolver>, arg3: Local<Value>, arg4: WasmAsyncSuccess)
}

public fun interface AllowWasmCodeGenerationCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<String>): Boolean
}

/**
 * HostInitializeImportMetaObjectCallback is called the first time import.meta
 * is accessed for a module. Subsequent access will reuse the same value.
 *
 * The method combines two implementation-defined abstract operations into one:
 * HostGetImportMetaProperties and HostFinalizeImportMeta.
 *
 * The embedder should use v8.Object.CreateDataProperty to add properties on
 * the meta object.
 */
public fun interface HostInitializeImportMetaObjectCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Module>, arg2: Local<Object>)
}

/**
 * HostImportModuleDynamicallyCallback is called when we require the embedder
 * to load a module. This is used as part of the dynamic import syntax.
 *
 * The hostDefinedOptions are metadata provided by the host environment, which may be used
 * to customize or further specify how the module should be imported.
 *
 * The resourceName is the identifier or path for the module or script making the import request.
 *
 * The specifier is the name of the module that should be imported.
 *
 * The importAttributes are import assertions for this request in the form:
 * [key1, value1, key2, value2, ...] where the keys and values are of type
 * v8.String. Note, unlike the FixedArray passed to ResolveModuleCallback and
 * returned from ModuleRequest.GetImportAssertions(), this array does not
 * contain the source Locations of the assertions.
 *
 * The embedder must compile, instantiate, evaluate the Module, and obtain its
 * namespace object.
 *
 * The Promise returned from this function is forwarded to userland JavaScript.
 * The embedder must resolve this promise with the module namespace object. In
 * case of an exception, the embedder must reject this promise with the
 * exception. If the promise creation itself fails (e.g. due to stack
 * overflow), the embedder must propagate that exception by returning an empty
 * MaybeLocal.
 *
 * # Example
 *
 * ```kotlin
 * import v8.Data
 * import v8.FixedArray
 * import v8.HandleScope
 * import v8.Local
 * import v8.Promise
 * import v8.Value
 *
 * fun hostImportModuleDynamicallyCallbackExample(scope: HandleScope, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<v8.String>, importAttributes: Local<FixedArray>): Local<Promise>? {
 *     return error("unsupported")
 * }
 * ```
 */
public interface HostImportModuleDynamicallyCallback<T> : UnitType<T>, (PinScope, Local<Data>, Local<Value>, Local<String>, Local<FixedArray>) -> Local<Promise>? {
    public fun toCFn(): RawHostImportModuleDynamicallyCallback
}

public fun interface RawHostImportModuleDynamicallyCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Data>, arg2: Local<Value>, arg3: Local<String>, arg4: Local<FixedArray>): MutPtr
}

public fun ((PinScope, Local<Data>, Local<Value>, Local<String>, Local<FixedArray>) -> Local<Promise>?).toCFn(): RawHostImportModuleDynamicallyCallback {
    fun scopeAdapter(context: Local<Context>, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importAttributes: Local<FixedArray>): Local<Promise>? {
        val scope = pin(CallbackScope.new(context))
        val scope1 = scope.init()
        return (F.get())(scope1, hostDefinedOptions, resourceName, specifier, importAttributes)
    }
    fun abiAdapter(context: Local<Context>, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importAttributes: Local<FixedArray>): MutPtr = ((scopeAdapter<(PinScope, Local<Data>, Local<Value>, Local<String>, Local<FixedArray>) -> Local<Promise>?>(context, hostDefinedOptions, resourceName, specifier, importAttributes))?.let({ returnValue -> returnValue.asNonNull().asPtr() }) ?: nullMut())
    fun abiAdapter(returnValue: MutPtr, context: Local<Context>, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importAttributes: Local<FixedArray>): MutPtr =
        run {
            write(returnValue, ((scopeAdapter<(PinScope, Local<Data>, Local<Value>, Local<String>, Local<FixedArray>) -> Local<Promise>?>(context, hostDefinedOptions, resourceName, specifier, importAttributes))?.let({ returnValue1 -> returnValue1.asNonNull().asPtr() }) ?: nullMut()), typeLayoutT = PrimitiveLayouts.mutPtrLayout(64L))
            returnValue
        }
    return abiAdapter<(PinScope, Local<Data>, Local<Value>, Local<String>, Local<FixedArray>) -> Local<Promise>?>
}

/**
 * HostImportModuleWithPhaseDynamicallyCallback is called when we
 * require the embedder to load a module with a specific phase. This is used
 * as part of the dynamic import syntax.
 *
 * The referrer contains metadata about the script/module that calls
 * import.
 *
 * The specifier is the name of the module that should be imported.
 *
 * The phase is the phase of the import requested.
 *
 * The importAttributes are import attributes for this request in the form:
 * [key1, value1, key2, value2, ...] where the keys and values are of type
 * v8.String. Note, unlike the FixedArray passed to ResolveModuleCallback and
 * returned from ModuleRequest.GetImportAttributes(), this array does not
 * contain the source Locations of the attributes.
 *
 * The Promise returned from this function is forwarded to userland
 * JavaScript. The embedder must resolve this promise according to the phase
 * requested:
 * - For ModuleImportPhase.kSource, the promise must be resolved with a
 *   compiled ModuleSource object, or rejected with a SyntaxError if the
 *   module does not support source representation.
 * - For ModuleImportPhase.kEvaluation, the promise must be resolved with a
 *   ModuleNamespace object of a module that has been compiled, instantiated,
 *   and evaluated.
 *
 * In case of an exception, the embedder must reject this promise with the
 * exception. If the promise creation itself fails (e.g. due to stack
 * overflow), the embedder must propagate that exception by returning an empty
 * MaybeLocal.
 *
 * This callback is still experimental and is only invoked for source phase
 * imports.
 */
public interface HostImportModuleWithPhaseDynamicallyCallback<T> : UnitType<T>, (PinScope, Local<Data>, Local<Value>, Local<String>, ModuleImportPhase, Local<FixedArray>) -> Local<Promise>? {
    public fun toCFn(): RawHostImportModuleWithPhaseDynamicallyCallback
}

public fun interface RawHostImportModuleWithPhaseDynamicallyCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Data>, arg2: Local<Value>, arg3: Local<String>, arg4: ModuleImportPhase, arg5: Local<FixedArray>): MutPtr
}

public fun ((PinScope, Local<Data>, Local<Value>, Local<String>, ModuleImportPhase, Local<FixedArray>) -> Local<Promise>?).toCFn(): RawHostImportModuleWithPhaseDynamicallyCallback {
    fun scopeAdapter(context: Local<Context>, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importPhase: ModuleImportPhase, importAttributes: Local<FixedArray>): Local<Promise>? {
        val scope = pin(CallbackScope.new(context))
        val scope1 = scope.init()
        return (F.get())(scope1, hostDefinedOptions, resourceName, specifier, importPhase, importAttributes)
    }
    fun abiAdapter(context: Local<Context>, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importPhase: ModuleImportPhase, importAttributes: Local<FixedArray>): MutPtr = ((scopeAdapter<(PinScope, Local<Data>, Local<Value>, Local<String>, ModuleImportPhase, Local<FixedArray>) -> Local<Promise>?>(context, hostDefinedOptions, resourceName, specifier, importPhase, importAttributes))?.let({ returnValue -> returnValue.asNonNull().asPtr() }) ?: nullMut())
    fun abiAdapter(returnValue: MutPtr, context: Local<Context>, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importPhase: ModuleImportPhase, importAttributes: Local<FixedArray>): MutPtr =
        run {
            write(returnValue, ((scopeAdapter<(PinScope, Local<Data>, Local<Value>, Local<String>, ModuleImportPhase, Local<FixedArray>) -> Local<Promise>?>(context, hostDefinedOptions, resourceName, specifier, importPhase, importAttributes))?.let({ returnValue1 -> returnValue1.asNonNull().asPtr() }) ?: nullMut()), typeLayoutT = PrimitiveLayouts.mutPtrLayout(64L))
            returnValue
        }
    return abiAdapter<(PinScope, Local<Data>, Local<Value>, Local<String>, ModuleImportPhase, Local<FixedArray>) -> Local<Promise>?>
}

/**
 * `HostCreateShadowRealmContextCallback` is called each time a `ShadowRealm`
 * is being constructed. You can use [HandleScope.getCurrentContext] to
 * get the [Context] in which the constructor is being run.
 *
 * The method combines [Context] creation and the implementation-defined
 * abstract operation `HostInitializeShadowRealm` into one.
 *
 * The embedder should use [Context.new] to create a new context. If the
 * creation fails, the embedder must propagate that exception by returning
 * [None].
 */
public fun interface HostCreateShadowRealmContextCallback {
    public operator fun invoke(scope: PinScope): Local<Context>?
}

public fun interface GcCallbackWithData {
    public operator fun invoke(isolate: UnsafeRawIsolatePtr, type: GCType, flags: GCCallbackFlags, data: MutPtr)
}

public fun interface InterruptCallback {
    public operator fun invoke(isolate: UnsafeRawIsolatePtr, data: MutPtr)
}

public fun interface NearHeapLimitCallback {
    public operator fun invoke(data: MutPtr, currentHeapLimit: ULong, initialHeapLimit: ULong): ULong
}

public open class OomDetails internal constructor(
    public var isHeapOom: Boolean,
    detailCtorArg: ConstPtr,
) {
    public var detail: ConstPtr = detailCtorArg
        internal set

    public companion object {
        public fun typeLayout(): TypeLayout<OomDetails> =
            object : TypeLayout<OomDetails> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L
                override fun readNative(addr: Long): OomDetails =
                    OomDetails(
                        (PrimitiveLayouts.BOOL).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                    )
                override fun writeNative(addr: Long, value: OomDetails) {
                    (PrimitiveLayouts.BOOL).writeNative(addr, value.isHeapOom)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.detail)
                }
                override fun readBytes(buf: ByteArray, offset: Int): OomDetails =
                    OomDetails(
                        (PrimitiveLayouts.BOOL).readBytes(buf, offset),
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset + 8),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: OomDetails) {
                    (PrimitiveLayouts.BOOL).writeBytes(buf, offset, value.isHeapOom)
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset + 8, value.detail)
                }
            }

        public operator fun invoke(
            isHeapOom: Boolean,
            detail: ConstPtr,
        ): OomDetails = OomDetails(
            isHeapOom = isHeapOom,
            detailCtorArg = detail,
        )
    }
}

public fun interface OomErrorCallback {
    public operator fun invoke(location: ConstPtr, details: ConstPtr)
}

// Windows x64 ABI: MaybeLocal<Value> returned on the stack.
public fun interface PrepareStackTraceCallback {
    public operator fun invoke(arg0: MutPtr, arg1: Local<Context>, arg2: Local<Value>, arg3: Local<Array>): MutPtr
}

// System V ABI: MaybeLocal<Value> returned in a register.
// System V i386 ABI: Local<Value> returned in hidden pointer (struct).
public open class PrepareStackTraceCallbackRet internal constructor(
    valueCtorArg: ConstPtr,
) {
    public var value: ConstPtr = valueCtorArg
        internal set

    public var field0: ConstPtr
        get() = value
        set(v) {
            value = v
        }

    public companion object {
        public fun typeLayout(): TypeLayout<PrepareStackTraceCallbackRet> =
            object : TypeLayout<PrepareStackTraceCallbackRet> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): PrepareStackTraceCallbackRet =
                    PrepareStackTraceCallbackRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: PrepareStackTraceCallbackRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): PrepareStackTraceCallbackRet =
                    PrepareStackTraceCallbackRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: PrepareStackTraceCallbackRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: ConstPtr,
        ): PrepareStackTraceCallbackRet = PrepareStackTraceCallbackRet(
            valueCtorArg = value,
        )
    }
}

public typealias UseCounterFeature = V8IsolateUseCounterFeature

public fun interface UseCounterCallback {
    public operator fun invoke(arg0: RustMutableReference<Isolate>, arg1: UseCounterFeature)
}

public expect fun v8IsolateNew(params: ConstPtr): MutPtr

public expect fun v8IsolateDispose(thisRef: MutPtr)

public expect fun v8IsolateGetNumberOfDataSlots(thisRef: ConstPtr): UInt

public expect fun v8IsolateGetData(isolate: ConstPtr, slot: UInt): MutPtr

public expect fun v8IsolateSetData(isolate: ConstPtr, slot: UInt, data: MutPtr)

public expect fun v8IsolateEnter(thisRef: MutPtr)

public expect fun v8IsolateExit(thisRef: MutPtr)

public expect fun v8IsolateGetCurrent(): MutPtr

public expect fun v8IsolateMemoryPressureNotification(thisRef: MutPtr, level: UByte)

public expect fun v8IsolateClearKeptObjects(isolate: MutPtr)

public expect fun v8IsolateLowMemoryNotification(isolate: MutPtr)

public expect fun v8IsolateGetHeapStatistics(thisRef: MutPtr, s: MutPtr)

public expect fun v8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: MutPtr, capture: Boolean, frameLimit: Int)

public expect fun v8IsolateAddMessageListener(isolate: MutPtr, callback: MessageCallback): Boolean

public expect fun v8IsolateAddMessageListenerWithErrorLevel(isolate: MutPtr, callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean

public expect fun v8IsolateAddGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType)

public expect fun v8IsolateRemoveGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr)

public expect fun v8IsolateAddGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType)

public expect fun v8IsolateRemoveGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr)

public expect fun v8IsolateNumberOfHeapSpaces(isolate: MutPtr): SizeT

public expect fun v8IsolateGetHeapSpaceStatistics(isolate: MutPtr, spaceStatistics: MutPtr, index: SizeT): Boolean

public expect fun v8IsolateGetHeapCodeAndMetadataStatistics(isolate: MutPtr, codeStatistics: MutPtr): Boolean

public expect fun v8IsolateAddNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, data: MutPtr)

public expect fun v8IsolateRemoveNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, heapLimit: ULong)

public expect fun v8IsolateSetOomerrorHandler(isolate: MutPtr, callback: OomErrorCallback)

public expect fun v8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: MutPtr, changeInBytes: Long): Long

public expect fun v8IsolateGetCppHeap(isolate: MutPtr): MutPtr

public expect fun v8IsolateSetPrepareStackTraceCallback(isolate: MutPtr, callback: PrepareStackTraceCallback)

public expect fun v8IsolateSetPromiseHook(isolate: MutPtr, hook: PromiseHook)

public expect fun v8IsolateSetPromiseRejectCallback(isolate: MutPtr, callback: PromiseRejectCallback)

public expect fun v8IsolateSetWasmAsyncResolvePromiseCallback(isolate: MutPtr, callback: WasmAsyncResolvePromiseCallback)

public expect fun v8IsolateSetAllowWasmCodeGenerationCallback(isolate: MutPtr, callback: AllowWasmCodeGenerationCallback)

public expect fun v8IsolateSetHostInitializeImportMetaObjectCallback(isolate: MutPtr, callback: HostInitializeImportMetaObjectCallback)

public expect fun v8IsolateSetHostImportModuleDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleDynamicallyCallback)

public expect fun v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleWithPhaseDynamicallyCallback)

public expect fun v8IsolateSetHostCreateShadowRealmContextCallback(isolate: MutPtr, callback: V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback)

public expect fun v8IsolateSetUseCounterCallback(isolate: MutPtr, callback: UseCounterCallback)

public expect fun v8IsolateRequestInterrupt(isolate: ConstPtr, callback: InterruptCallback, data: MutPtr)

public expect fun v8IsolateTerminateExecution(isolate: ConstPtr)

public expect fun v8IsolateIsExecutionTerminating(isolate: ConstPtr): Boolean

public expect fun v8IsolateCancelTerminateExecution(isolate: ConstPtr)

public expect fun v8IsolateGetMicrotasksPolicy(isolate: ConstPtr): MicrotasksPolicy

public expect fun v8IsolateSetMicrotasksPolicy(isolate: MutPtr, policy: MicrotasksPolicy)

public expect fun v8IsolatePerformMicrotaskCheckpoint(isolate: MutPtr)

public expect fun v8IsolateEnqueueMicrotask(isolate: MutPtr, function: ConstPtr)

public expect fun v8IsolateSetAllowAtomicsWait(isolate: MutPtr, allow: Boolean)

public expect fun v8IsolateSetWasmStreamingCallback(isolate: MutPtr, callback: V8IsolateSetWasmStreamingCallbackCallbackCallback)

public expect fun v8IsolateDateTimeConfigurationChangeNotification(isolate: MutPtr, timeZoneDetection: TimeZoneDetection)

public expect fun v8IsolateHasPendingBackgroundTasks(isolate: ConstPtr): Boolean

public expect fun v8IsolateRequestGarbageCollectionForTesting(isolate: MutPtr, type: ULong)

public expect fun v8HeapProfilerTakeHeapSnapshot(isolate: MutPtr, callback: V8HeapProfilerTakeHeapSnapshotCallbackCallback, arg: MutPtr)

/**
 * Isolate represents an isolated instance of the V8 engine.  V8 isolates have
 * completely separate states.  Objects from one isolate must not be used in
 * other isolates.  The embedder can create multiple isolates and use them in
 * parallel in multiple threads.  An isolate can be entered by at most one
 * thread at any given time.  The Locker/Unlocker API must be used to
 * synchronize.
 *
 * rustyV8 note: Unlike in the C++ API, the Isolate is entered when it is
 * constructed and exited when dropped. Because of that v8.OwnedIsolate
 * instances must be dropped in the reverse order of creation
 */
public open class Isolate internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout(),
) : AsMut<Isolate>, AsRef<Isolate> {
    public var field0: NonNull
        get() = value
        set(v) {
            value = v
        }

    public var value: NonNull
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        internal set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<Isolate> = TransparentTypeLayout(fieldLayout, { ptr, layout -> Isolate(ptr, layout) }, { it.value })

    public open fun asRealPtr(): MutPtr = this.value.asPtr()

    public open fun asRawIsolatePtr(): UnsafeRawIsolatePtr = UnsafeRawIsolatePtr(this.value.asPtr())

    public open fun assertEmbedderDataSlotCountAndOffsetCorrect() {
        check(v8IsolateGetNumberOfDataSlots((this.asRealPtr()).asConstPtr()) >= Isolate.INTERNAL_DATA_SLOT_COUNT)
    }

    public open fun initialize(createParamAllocations: RustAny) {
        this.assertEmbedderDataSlotCountAndOffsetCorrect()
        this.createAnnex(createParamAllocations)
    }

    public open fun threadSafeHandle(): IsolateHandle = IsolateHandle.new(this)

    /**
     * See [IsolateHandle.terminateExecution]
     */
    public open fun terminateExecution(): Boolean = this.threadSafeHandle().terminateExecution()

    /**
     * See [IsolateHandle.cancelTerminateExecution]
     */
    public open fun cancelTerminateExecution(): Boolean = this.threadSafeHandle().cancelTerminateExecution()

    /**
     * See [IsolateHandle.isExecutionTerminating]
     */
    public open fun isExecutionTerminating(): Boolean = this.threadSafeHandle().isExecutionTerminating()

    public open fun createAnnex(createParamAllocations: RustAny) {
        val annexArc = IsolateAnnex.new(this, createParamAllocations)
        val annexPtr = Arc.intoRaw(annexArc)
        check(this.getDataInternal(Isolate.ANNEX_SLOT).isNull())
        this.setDataInternal(Isolate.ANNEX_SLOT, mutPtrFromRustCast(annexPtr))
    }

    public open fun disposeAnnex(): RustAny {
        // Set the `isolate` pointer inside the annex struct to null, so any
        // IsolateHandle that outlives the isolate will know that it can't call
        // methods on the isolate.
        val annex = this.getAnnexMut()
        run {
            annex.isolate = MutPtr(0L)
        }
        // Clear slots and drop owned objects that were taken out of `CreateParams`.
        val createParamAllocations = replace(annex.createParamAllocations, Box.new(Unit))
        annex.slots.clear()
        // Run through any remaining guaranteed finalizers.
        for (finalizer in annex.finalizerMap.drain()) {
            if (finalizer is FinalizerCallback.Guaranteed) {
                val (callback) = finalizer
                callback()
            }
        }
        // Subtract one from the Arc<IsolateAnnex> reference count.
        Arc.fromRaw(annex)
        this.setData(0, MutPtr(0L))
        return createParamAllocations
    }

    public open fun getAnnex(): IsolateAnnex {
        val annexPtr = (this.getDataInternal(Isolate.ANNEX_SLOT)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        check(!annexPtr.isNull())
        return (UnresolvedTypeLayout<IsolateAnnex>()).readNative((annexPtr).rawAddress)
    }

    public open fun getAnnexMut(): IsolateAnnex {
        val annexPtr = (this.getDataInternal(Isolate.ANNEX_SLOT)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        check(!annexPtr.isNull())
        return RustMutableReference(MutPtr((annexPtr).rawAddress), UnresolvedTypeLayout<IsolateAnnex>())
    }

    public open fun setSnapshotCreator(snapshotCreator: SnapshotCreator) {
        val prev = this.getAnnexMut().maybeSnapshotCreator.replace(snapshotCreator)
        check(prev == null)
    }

    public open fun getFinalizerMap(): FinalizerMap = this.getAnnex().finalizerMap

    public open fun getFinalizerMapMut(): FinalizerMap = this.getAnnexMut().finalizerMap

    public open fun getAnnexArc(): IsolateAnnex {
        val annexPtr = this.getAnnex()
        val annexArc = Arc.fromRaw(annexPtr)
        Arc.intoRaw(annexArc.clone())
        return annexArc
    }

    /**
     * Retrieve embedder-specific data from the isolate.
     * Returns NULL if SetData has never been called for the given `slot`.
     */
    public open fun getData(slot: UInt): MutPtr = this.getDataInternal(Isolate.INTERNAL_DATA_SLOT_COUNT + slot)

    /**
     * Associate embedder-specific data with the isolate. `slot` has to be
     * between 0 and `Isolate.getNumberOfDataSlots()`.
     */
    public open fun setData(slot: UInt, data: MutPtr) {
        this.setDataInternal(Isolate.INTERNAL_DATA_SLOT_COUNT + slot, data)
    }

    /**
     * Returns the maximum number of available embedder data slots. Valid slots
     * are in the range of `0 <= n<Isolate.getNumberOfDataSlots()`.
     */
    public open fun getNumberOfDataSlots(): UInt {
        val n = v8IsolateGetNumberOfDataSlots((this.asRealPtr()).asConstPtr())
        return n - Isolate.INTERNAL_DATA_SLOT_COUNT
    }

    public open fun getDataInternal(slot: UInt): MutPtr = v8IsolateGetData((this.asRealPtr()).asConstPtr(), slot)

    public open fun setDataInternal(slot: UInt, data: MutPtr) {
        v8IsolateSetData((this.asRealPtr()).asConstPtr(), slot, data)
    }

    // pub(crate) fn initScopeRoot(self) (
    // ScopeData.newRoot(self);
    // )
    // pub(crate) fn disposeScopeRoot(self) (
    // ScopeData.dropRoot(self);
    // )
    // /// Returns a pointer to the `ScopeData` struct for the current scope.
    // @inline(always)
    // pub(crate) fn getCurrentScopeData(&self) -> Option<NonNull<ScopeData>> (
    // let scopeDataPtr = self.getDataInternal(Self.CurrentScopeDataSlot);
    // NonNull.new(scopeDataPtr).map(NonNull.cast)
    // )
    // /// Updates the slot that stores a `ScopeData` pointer for the current scope.
    // @inline(always)
    // pub(crate) fn setCurrentScopeData(
    // self,
    // scopeData: Option<NonNull<ScopeData>>,
    // ) (
    // let scopeDataPtr = scopeData
    // .map(NonNull.cast)
    // .mapOrElse(nullMut, NonNull.asPtr);
    // self.setDataInternal(Self.CurrentScopeDataSlot, scopeDataPtr);
    // )

    /**
     * Get a reference to embedder data added with `setSlot()`.
     */
    public open fun <T> getSlot(): T? = (this.getAnnex().slots).get(RustTypeId.of<T>())?.let({ slot -> slot.borrow<T>() })

    /**
     * Get a mutable reference to embedder data added with `setSlot()`.
     */
    public open fun <T> getSlotMut(): T? = (this.getAnnexMut().slots).get(RustTypeId.of<T>())?.let({ slot -> slot.borrowMut<T>() })

    /**
     * Use with Isolate.getSlot and Isolate.getSlotMut to associate state
     * with an Isolate.
     *
     * This method gives ownership of value to the Isolate. Exactly one object of
     * each type can be associated with an Isolate. If called more than once with
     * an object of the same type, the earlier version will be dropped and
     * replaced.
     *
     * Returns true if value was set without replacing an existing value.
     *
     * The value will be dropped when the isolate is dropped.
     */
    public open fun <T> setSlot(value: T): Boolean = (this.getAnnexMut().slots).put(RustTypeId.of<T>(), RawSlot.new(value)) == null

    /**
     * Removes the embedder data added with `setSlot()` and returns it if it exists.
     */
    public open fun <T> removeSlot(): T? = this.getAnnexMut().slots.remove(RustTypeId.of<T>())?.let({ slot -> slot.intoInner<T>() })

    /**
     * Sets this isolate as the entered one for the current thread.
     * Saves the previously entered one (if any), so that it can be
     * restored when exiting.  Re-entering an isolate is allowed.
     *
     * rustyV8 note: Unlike in the C++ API, the isolate is entered when it is
     * constructed and exited when dropped.
     */
    public open fun enter() {
        run {
            v8IsolateEnter(this.asRealPtr())
        }
    }

    /**
     * Exits this isolate by restoring the previously entered one in the
     * current thread.  The isolate may still stay the same, if it was
     * entered more than once.
     *
     * Requires: self == Isolate.GetCurrent().
     *
     * rustyV8 note: Unlike in the C++ API, the isolate is entered when it is
     * constructed and exited when dropped.
     */
    public open fun exit() {
        run {
            v8IsolateExit(this.asRealPtr())
        }
    }

    /**
     * Optional notification that the system is running low on memory.
     * V8 uses these notifications to guide heuristics.
     * It is allowed to call this function from another thread while
     * the isolate is executing long running JavaScript code.
     */
    public open fun memoryPressureNotification(level: MemoryPressureLevel) {
        v8IsolateMemoryPressureNotification(this.asRealPtr(), level.toUByte())
    }

    /**
     * Clears the set of objects held strongly by the heap. This set of
     * objects are originally built when a WeakRef is created or
     * successfully dereferenced.
     *
     * This is invoked automatically after microtasks are run. See
     * MicrotasksPolicy for when microtasks are run.
     *
     * This needs to be manually invoked only if the embedder is manually
     * running microtasks via a custom MicrotaskQueue class's PerformCheckpoint.
     * In that case, it is the embedder's responsibility to make this call at a
     * time which does not interrupt synchronous ECMAScript code execution.
     */
    public open fun clearKeptObjects() {
        v8IsolateClearKeptObjects(this.asRealPtr())
    }

    /**
     * Optional notification that the system is running low on memory.
     * V8 uses these notifications to attempt to free memory.
     */
    public open fun lowMemoryNotification() {
        v8IsolateLowMemoryNotification(this.asRealPtr())
    }

    /**
     * Get statistics about the heap memory usage.
     */
    public open fun getHeapStatistics(): HeapStatistics {
        val inner =
            run {
                val s = MaybeUninit.zeroed(UnresolvedTypeLayout<HeapStatistics>())
                v8IsolateGetHeapStatistics(this.asRealPtr(), s.asMutPtr())
                s.assumeInit()
            }
        return HeapStatistics(inner)
    }

    /**
     * Returns the number of spaces in the heap.
     */
    public open fun numberOfHeapSpaces(): Int = (v8IsolateNumberOfHeapSpaces(this.asRealPtr())).toInt()

    /**
     * Get the memory usage of a space in the heap.
     *
     * \param spaceStatistics The HeapSpaceStatistics object to fill in
     *   statistics.
     * \param index The index of the space to get statistics from, which ranges
     *   from 0 to NumberOfHeapSpaces() - 1.
     * \returns true on success.
     */
    public open fun getHeapSpaceStatistics(index: Int): HeapSpaceStatistics? {
        val inner =
            run {
                val s = MaybeUninit.zeroed(UnresolvedTypeLayout<HeapSpaceStatistics?>())
                if (!v8IsolateGetHeapSpaceStatistics(this.asRealPtr(), s.asMutPtr(), index.toULong())) {
                    return null
                }
                s.assumeInit()
            }
        return HeapSpaceStatistics(inner)
    }

    /**
     * Get code and metadata statistics for the heap.
     *
     * \returns true on success.
     */
    public open fun getHeapCodeAndMetadataStatistics(): HeapCodeStatistics? {
        val inner =
            run {
                val s = MaybeUninit.zeroed(UnresolvedTypeLayout<HeapCodeStatistics?>())
                if (!v8IsolateGetHeapCodeAndMetadataStatistics(this.asRealPtr(), s.asMutPtr())) {
                    return null
                }
                s.assumeInit()
            }
        return HeapCodeStatistics(inner)
    }

    /**
     * Tells V8 to capture current stack trace when uncaught exception occurs
     * and report it to the message listeners. The option is off by default.
     */
    public open fun setCaptureStackTraceForUncaughtExceptions(capture: Boolean, frameLimit: Int) {
        run {
            v8IsolateSetCaptureStackTraceForUncaughtExceptions(this.asRealPtr(), capture, frameLimit)
        }
    }

    /**
     * Adds a message listener (errors only).
     *
     * The same message listener can be added more than once and in that
     * case it will be called more than once for each message.
     *
     * The exception object will be passed to the callback.
     */
    public open fun addMessageListener(callback: MessageCallback): Boolean = v8IsolateAddMessageListener(this.asRealPtr(), callback)

    /**
     * Adds a message listener for the specified message levels.
     */
    public open fun addMessageListenerWithErrorLevel(callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean = v8IsolateAddMessageListenerWithErrorLevel(this.asRealPtr(), callback, messageLevels)

    /**
     * This specifies the callback called when the stack property of Error
     * is accessed.
     *
     * PrepareStackTraceCallback is called when the stack property of an error is
     * first accessed. The return value will be used as the stack value. If this
     * callback is registed, the |Error.prepareStackTrace| API will be disabled.
     * |sites| is an array of call sites, specified in
     * https://v8.dev/docs/stack-trace-api
     */
    public open fun setPrepareStackTraceCallback(callback: MapFnTo<PrepareStackTraceCallback, DefaultTag>) {
        // Note: the C++ API returns a MaybeLocal but V8 asserts at runtime when
        // it's empty. That is, you can't return None and that's why the Rust API
        // expects Local<Value> instead of Option<Local<Value>>.
        run {
            v8IsolateSetPrepareStackTraceCallback(this.asRealPtr(), callback.mapFnTo())
        }
    }

    /**
     * Set the PromiseHook callback for various promise lifecycle
     * events.
     */
    public open fun setPromiseHook(hook: PromiseHook) {
        v8IsolateSetPromiseHook(this.asRealPtr(), hook)
    }

    /**
     * Set callback to notify about promise reject with no handler, or
     * revocation of such a previous notification once the handler is added.
     */
    public open fun setPromiseRejectCallback(callback: PromiseRejectCallback) {
        v8IsolateSetPromiseRejectCallback(this.asRealPtr(), callback)
    }

    public open fun setWasmAsyncResolvePromiseCallback(callback: WasmAsyncResolvePromiseCallback) {
        v8IsolateSetWasmAsyncResolvePromiseCallback(this.asRealPtr(), callback)
    }

    public open fun setAllowWasmCodeGenerationCallback(callback: AllowWasmCodeGenerationCallback) {
        run {
            v8IsolateSetAllowWasmCodeGenerationCallback(this.asRealPtr(), callback)
        }
    }

    /**
     * This specifies the callback called by the upcoming importa.meta
     * language feature to retrieve host-defined meta data for a module.
     */
    public open fun setHostInitializeImportMetaObjectCallback(callback: HostInitializeImportMetaObjectCallback) {
        run {
            v8IsolateSetHostInitializeImportMetaObjectCallback(this.asRealPtr(), callback)
        }
    }

    /**
     * This specifies the callback called by the upcoming dynamic
     * import() language feature to load modules.
     */
    public open fun setHostImportModuleDynamicallyCallback(callback: HostImportModuleDynamicallyCallback<*>) {
        run {
            v8IsolateSetHostImportModuleDynamicallyCallback(this.asRealPtr(), callback.toCFn())
        }
    }

    /**
     * This specifies the callback called by the upcoming dynamic
     * import() and import.source() language feature to load modules.
     *
     * This API is experimental and is expected to be changed or removed in the
     * future. The callback is currently only called when for source-phase
     * imports. Evaluation-phase imports use the existing
     * HostImportModuleDynamicallyCallback callback.
     */
    public open fun setHostImportModuleWithPhaseDynamicallyCallback(callback: HostImportModuleWithPhaseDynamicallyCallback<*>) {
        run {
            v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(this.asRealPtr(), callback.toCFn())
        }
    }

    /**
     * This specifies the callback called by the upcoming `ShadowRealm`
     * construction language feature to retrieve host created globals.
     */
    public open fun setHostCreateShadowRealmContextCallback(callback: HostCreateShadowRealmContextCallback) {
        fun rustShadowRealmCallback(initiatorContext: Local<Context>): MutPtr {
            val scope = pin(CallbackScope.new(initiatorContext))
            val scope1 = scope.init()
            val isolate = scope1.asRef()
            val callback1 = isolate.getSlot<HostCreateShadowRealmContextCallback>().unwrap()
            val context = callback1(scope1)
            return context.mapOrElse(nullMut, { l -> l.asNonNull().asPtr() })
        }
        // Windows x64 ABI: MaybeLocal<Context> must be returned on the stack.
        fun rustShadowRealmCallbackWindows(rv: MutPtr, initiatorContext: Local<Context>): MutPtr {
            run {
                val ret = rustShadowRealmCallback(initiatorContext)
                rv.write(ret, PrimitiveLayouts.mutPtrLayout(64L))
            }
            return rv
        }
        val slotDidntExistBefore = this.setSlot(callback)
        if (slotDidntExistBefore) {
            run {
                v8IsolateSetHostCreateShadowRealmContextCallback(this.asRealPtr(), ::rustShadowRealmCallbackWindows)
            }
        }
    }

    /**
     * Sets a callback for counting the number of times a feature of V8 is used.
     */
    public open fun setUseCounterCallback(callback: UseCounterCallback) {
        run {
            v8IsolateSetUseCounterCallback(this.asRealPtr(), callback)
        }
    }

    // False positive.

    /**
     * Enables the host application to receive a notification before a
     * garbage collection. Allocations are allowed in the callback function,
     * but the callback is not re-entrant: if the allocation inside it will
     * trigger the garbage collection, the callback won't be called again.
     * It is possible to specify the GCType filter for your callback. But it is
     * not possible to register the same callback function two times with
     * different GCType filters.
     */
    public open fun addGcPrologueCallback(callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
        run {
            v8IsolateAddGcprologueCallback(this.asRealPtr(), callback, data, gcTypeFilter)
        }
    }

    // False positive.

    /**
     * This function removes callback which was installed by
     * AddGCPrologueCallback function.
     */
    public open fun removeGcPrologueCallback(callback: GcCallbackWithData, data: MutPtr) {
        v8IsolateRemoveGcprologueCallback(this.asRealPtr(), callback, data)
    }

    // False positive.

    /**
     * Enables the host application to receive a notification after a
     * garbage collection.
     */
    public open fun addGcEpilogueCallback(callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
        run {
            v8IsolateAddGcepilogueCallback(this.asRealPtr(), callback, data, gcTypeFilter)
        }
    }

    // False positive.

    /**
     * This function removes a callback which was added by
     * `AddGCEpilogueCallback`.
     */
    public open fun removeGcEpilogueCallback(callback: GcCallbackWithData, data: MutPtr) {
        v8IsolateRemoveGcepilogueCallback(this.asRealPtr(), callback, data)
    }

    // False positive.

    /**
     * Add a callback to invoke in case the heap size is close to the heap limit.
     * If multiple callbacks are added, only the most recently added callback is
     * invoked.
     */
    public open fun addNearHeapLimitCallback(callback: NearHeapLimitCallback, data: MutPtr) {
        v8IsolateAddNearHeapLimitCallback(this.asRealPtr(), callback, data)
    }

    /**
     * Remove the given callback and restore the heap limit to the given limit.
     * If the given limit is zero, then it is ignored. If the current heap size
     * is greater than the given limit, then the heap limit is restored to the
     * minimal limit that is possible for the current heap size.
     */
    public open fun removeNearHeapLimitCallback(callback: NearHeapLimitCallback, heapLimit: Int) {
        run {
            v8IsolateRemoveNearHeapLimitCallback(this.asRealPtr(), callback, heapLimit.toULong())
        }
    }

    /**
     * Adjusts the amount of registered external memory. Used to give V8 an
     * indication of the amount of externally allocated memory that is kept
     * alive by JavaScript objects. V8 uses this to decide when to perform
     * global garbage collections. Registering externally allocated memory
     * will trigger global garbage collections more often than it would
     * otherwise in an attempt to garbage collect the JavaScript objects
     * that keep the externally allocated memory alive.
     */
    public open fun adjustAmountOfExternalAllocatedMemory(changeInBytes: Long): Long = v8IsolateAdjustAmountOfExternalAllocatedMemory(this.asRealPtr(), changeInBytes)

    public open fun getCppHeap(): Heap? = v8IsolateGetCppHeap(this.asRealPtr()).asRef()

    public open fun setOomErrorHandler(callback: OomErrorCallback) {
        v8IsolateSetOomerrorHandler(this.asRealPtr(), callback)
    }

    /**
     * Returns the policy controlling how Microtasks are invoked.
     */
    public open fun getMicrotasksPolicy(): MicrotasksPolicy = v8IsolateGetMicrotasksPolicy((this.asRealPtr()).asConstPtr())

    /**
     * Returns the policy controlling how Microtasks are invoked.
     */
    public open fun setMicrotasksPolicy(policy: MicrotasksPolicy) {
        v8IsolateSetMicrotasksPolicy(this.asRealPtr(), policy)
    }

    /**
     * Runs the default MicrotaskQueue until it gets empty and perform other
     * microtask checkpoint steps, such as calling ClearKeptObjects. Asserts that
     * the MicrotasksPolicy is not kScoped. Any exceptions thrown by microtask
     * callbacks are swallowed.
     */
    public open fun performMicrotaskCheckpoint() {
        v8IsolatePerformMicrotaskCheckpoint(this.asRealPtr())
    }

    /**
     * Enqueues the callback to the default MicrotaskQueue
     */
    public open fun enqueueMicrotask(microtask: Local<Function>) {
        v8IsolateEnqueueMicrotask(this.asRealPtr(), microtask)
    }

    /**
     * Set whether calling Atomics.wait (a function that may block) is allowed in
     * this isolate. This can also be configured via
     * CreateParams.allowAtomicsWait.
     */
    public open fun setAllowAtomicsWait(allow: Boolean) {
        v8IsolateSetAllowAtomicsWait(this.asRealPtr(), allow)
    }

    /**
     * Embedder injection point for `WebAssembly.compileStreaming(source)`.
     * The expectation is that the embedder sets it at most once.
     *
     * The callback receives the source argument (string, Promise, etc.)
     * and an instance of [WasmStreaming]. The [WasmStreaming] instance
     * can outlive the callback and is used to feed data chunks to V8
     * asynchronously.
     */
    public open fun setWasmStreamingCallback(arg0: (PinScope, Local<Value>, WasmStreaming) -> Unit) {
        v8IsolateSetWasmStreamingCallback(this.asRealPtr(), trampoline<(PinScope, Local<Value>, WasmStreaming) -> Unit>())
    }

    /**
     * Notification that the embedder has changed the time zone, daylight savings
     * time or other date / time configuration parameters. V8 keeps a cache of
     * various values used for date / time computation. This notification will
     * reset those cached values for the current context so that date / time
     * configuration changes would be reflected.
     *
     * This API should not be called more than needed as it will negatively impact
     * the performance of date operations.
     */
    public open fun dateTimeConfigurationChangeNotification(timeZoneDetection: TimeZoneDetection) {
        run {
            v8IsolateDateTimeConfigurationChangeNotification(this.asRealPtr(), timeZoneDetection)
        }
    }

    /**
     * Returns true if there is ongoing background work within V8 that will
     * eventually post a foreground task, like asynchronous WebAssembly
     * compilation.
     */
    public open fun hasPendingBackgroundTasks(): Boolean = v8IsolateHasPendingBackgroundTasks((this.asRealPtr()).asConstPtr())

    /**
     * Request garbage collection with a specific embedderstack state in this
     * Isolate. It is only valid to call this function if --exposeGc was
     * specified.
     *
     * This should only be used for testing purposes and not to enforce a garbage
     * collection schedule. It has strong negative impact on the garbage
     * collection performance. Use IdleNotificationDeadline() or
     * LowMemoryNotification() instead to influence the garbage collection
     * schedule.
     */
    public open fun requestGarbageCollectionForTesting(type: GarbageCollectionType) {
        run {
            v8IsolateRequestGarbageCollectionForTesting(this.asRealPtr(), when (type) {
                GarbageCollectionType.Full -> 0uL
                GarbageCollectionType.Minor -> 1uL
            })
        }
    }

    /**
     * Disposes the isolate.  The isolate must not be entered by any
     * thread to be disposable.
     */
    public open fun dispose() {
        // No test case in rustyV8 show this, but there have been situations in
        // deno where dropping Annex before the states causes a segfault.
        run {
            v8IsolateDispose(this.asRealPtr())
        }
    }

    /**
     * Take a heap snapshot. The callback is invoked one or more times
     * with byte slices containing the snapshot serialized as JSON.
     * It's the callback's responsibility to reassemble them into
     * a single document, e.g., by writing them to a file.
     * Note that Chrome DevTools refuses to load snapshots without
     * a .heapsnapshot suffix.
     */
    public open fun takeHeapSnapshot(callback: (List<UByte>) -> Boolean) {
        fun trampoline(arg: MutPtr, data: ConstPtr, size: Int): Boolean =
            run {
                val callback1 = NonNull.newUnchecked(arg)
                if (size > 0) {
                    (callback1.asMut())(linearSliceView(data, size.toInt(), PrimitiveLayouts.U8))
                } else {
                    (callback1.asMut())(listOf())
                }
            }
        val arg = addrOfMut(callback)
        run {
            v8HeapProfilerTakeHeapSnapshot(this.asRealPtr(), trampoline<(List<UByte>) -> Boolean>, mutPtrFromRustCast(arg))
        }
    }

    /**
     * Set the default context to be included in the snapshot blob.
     * The snapshot will not contain the global proxy, and we expect one or a
     * global object template to create one, to be provided upon deserialization.
     *
     * # Panics
     *
     * Panics if the isolate was not created using [Isolate.snapshotCreator]
     */
    public open fun setDefaultContext(context: Local<Context>) {
        val snapshotCreator = this.getAnnexMut().maybeSnapshotCreator!!
        snapshotCreator.setDefaultContext(context)
    }

    /**
     * Add additional context to be included in the snapshot blob.
     * The snapshot will include the global proxy.
     *
     * Returns the index of the context in the snapshot blob.
     *
     * # Panics
     *
     * Panics if the isolate was not created using [Isolate.snapshotCreator]
     */
    public open fun addContext(context: Local<Context>): Int {
        val snapshotCreator = this.getAnnexMut().maybeSnapshotCreator!!
        return snapshotCreator.addContext(context)
    }

    /**
     * Attach arbitrary `v8.Data` to the isolate snapshot, which can be
     * retrieved via `HandleScope.getContextDataFromSnapshotOnce()` after
     * deserialization. This data does not survive when a new snapshot is created
     * from an existing snapshot.
     *
     * # Panics
     *
     * Panics if the isolate was not created using [Isolate.snapshotCreator]
     */
    public open fun <T> addIsolateData(data: Local<T>): Int {
        val snapshotCreator = this.getAnnexMut().maybeSnapshotCreator!!
        return snapshotCreator.addIsolateData(data)
    }

    /**
     * Attach arbitrary `v8.Data` to the context snapshot, which can be
     * retrieved via `HandleScope.getContextDataFromSnapshotOnce()` after
     * deserialization. This data does not survive when a new snapshot is
     * created from an existing snapshot.
     *
     * # Panics
     *
     * Panics if the isolate was not created using [Isolate.snapshotCreator]
     */
    public open fun <T> addContextData(context: Local<Context>, data: Local<T>): Int {
        val snapshotCreator = this.getAnnexMut().maybeSnapshotCreator!!
        return snapshotCreator.addContextData(context, data)
    }

    public open fun asMut(): RustMutableReference<Isolate> = this

    public open fun asRef(): Isolate = this

    public companion object {
        public operator fun invoke(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(fieldStorage, fieldLayout)

        public fun fromRawIsolatePtr(ptr: UnsafeRawIsolatePtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(NonNull.new(ptr.value)!!, fieldLayout = fieldLayout)

        public fun fromRawIsolatePtrUnchecked(ptr: UnsafeRawIsolatePtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(NonNull.newUnchecked(ptr.value), fieldLayout = fieldLayout)

        public fun fromRawPtrUnchecked(ptr: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(NonNull.newUnchecked(ptr), fieldLayout = fieldLayout)

        public fun fromRawPtr(ptr: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(NonNull.new(ptr)!!, fieldLayout = fieldLayout)

        public fun refFromRawIsolatePtr(ptr: UnsafeRawIsolatePtr): Isolate {
            if (ptr.isNull()) {
                error("UnsafeRawIsolatePtr is null")
            }
            return (UnresolvedTypeLayout<Isolate>()).readNative((((constPtrFromRustCast(ptr)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)
        }

        public fun refFromRawIsolatePtrUnchecked(ptr: UnsafeRawIsolatePtr): Isolate = (UnresolvedTypeLayout<Isolate>()).readNative((((constPtrFromRustCast(ptr)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

        public fun refFromRawIsolatePtrMut(ptr: UnsafeRawIsolatePtr): RustMutableReference<Isolate> {
            if (ptr.isNull()) {
                error("UnsafeRawIsolatePtr is null")
            }
            return RustMutableReference(MutPtr((((mutPtrFromRustCast(ptr)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress), UnresolvedTypeLayout<Isolate>())
        }

        public fun refFromRawIsolatePtrMutUnchecked(ptr: UnsafeRawIsolatePtr): RustMutableReference<Isolate> = RustMutableReference(MutPtr((((mutPtrFromRustCast(ptr)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress), UnresolvedTypeLayout<Isolate>())

        public fun fromNonNull(ptr: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): Isolate = Isolate(ptr, fieldLayout = fieldLayout)

        public fun fromRawRef(ptr: NonNull): Isolate {
            // SAFETY: Isolate is a repr(transparent) wrapper around NonNull<RealIsolate>
            return (UnresolvedTypeLayout<Isolate>()).readNative((((constPtrFromRustCast(ptr)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)
        }

        public fun fromRawRefMut(ptr: NonNull): RustMutableReference<Isolate> {
            // SAFETY: Isolate is a repr(transparent) wrapper around NonNull<RealIsolate>
            return RustMutableReference(MutPtr((((mutPtrFromRustCast(ptr)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress), UnresolvedTypeLayout<Isolate>())
        }

        // Isolate data slots used internally by rustyV8.
        public val ANNEX_SLOT: UInt = 0u

        public val INTERNAL_DATA_SLOT_COUNT: UInt = 2u

        public fun newImpl(params: CreateParams, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): MutPtr {
            assertInitialized()
            val (rawCreateParams, createParamAllocations) = params.finalize()
            val cxxIsolate = v8IsolateNew(rawCreateParams)
            val isolate = Isolate.fromRawPtr(cxxIsolate, fieldLayout = fieldLayout)
            isolate.initialize(createParamAllocations)
            return cxxIsolate
        }

        /**
         * Creates a new isolate.  Does not change the currently entered
         * isolate.
         *
         * When an isolate is no longer used its resources should be freed
         * by calling V8.dispose().  Using the delete operator is not allowed.
         *
         * V8.initialize() must have run prior to this.
         */
        public fun new(params: CreateParams, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): OwnedIsolate = OwnedIsolate.new(Isolate.newImpl(params, fieldLayout = fieldLayout))

        public fun snapshotCreator(externalReferences: List<ExternalReference>?, params: CreateParams?): OwnedIsolate = SnapshotCreator.new(externalReferences, params)

        public fun snapshotCreatorFromExistingSnapshot(existingSnapshotBlob: StartupData, externalReferences: List<ExternalReference>?, params: CreateParams?): OwnedIsolate = SnapshotCreator.fromExistingSnapshot(existingSnapshotBlob, externalReferences, params)

        /**
         * Initial configuration parameters for a new Isolate.
         */
        public fun createParams(): CreateParams = CreateParams.default()
    }
}

public open class UnsafeRawIsolatePtr internal constructor(
    valueCtorArg: MutPtr,
) {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): UnsafeRawIsolatePtr = UnsafeRawIsolatePtr(value)

    public open fun isNull(): Boolean = this.value.isNull()

    public companion object {
        public fun typeLayout(): TypeLayout<UnsafeRawIsolatePtr> =
            object : TypeLayout<UnsafeRawIsolatePtr> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): UnsafeRawIsolatePtr =
                    UnsafeRawIsolatePtr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: UnsafeRawIsolatePtr) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): UnsafeRawIsolatePtr =
                    UnsafeRawIsolatePtr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: UnsafeRawIsolatePtr) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: MutPtr,
        ): UnsafeRawIsolatePtr = UnsafeRawIsolatePtr(
            valueCtorArg = value,
        )

        public fun nullVal(): UnsafeRawIsolatePtr = UnsafeRawIsolatePtr(MutPtr(0L))
    }
}

public open class RealIsolate(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

public open class IsolateAnnex internal constructor(
    public var createParamAllocations: RustAny,
    public var slots: MutableMap<RustTypeId, RawSlot>,
    public var finalizerMap: FinalizerMap,
    public var maybeSnapshotCreator: SnapshotCreator?,
    isolateCtorArg: MutPtr,
    isolateMutexCtorArg: Mutex<Unit>,
) {
    // The `isolate` and `isolateMutex` fields are there so an `IsolateHandle`
    // (which may outlive the isolate itself) can determine whether the isolate
    // is still alive, and if so, get a reference to it. Safety rules:
    // - The main thread' must lock the mutex and reset `isolate` to null just
    // before the isolate is disposed.
    // - Any other thread must lock the mutex while it's reading/using the
    // `isolate` pointer.
    public var isolate: MutPtr = isolateCtorArg
        internal set

    public var isolateMutex: Mutex<Unit> = isolateMutexCtorArg
        internal set

    public open fun fmt(f: Formatter) {
        DebugStruct(f, "IsolateAnnex").field("isolate", this.isolate).field("isolate_mutex", this.isolateMutex).finish()
    }

    public companion object {
        public operator fun invoke(
            createParamAllocations: RustAny,
            slots: MutableMap<RustTypeId, RawSlot>,
            finalizerMap: FinalizerMap,
            maybeSnapshotCreator: SnapshotCreator?,
            isolate: MutPtr,
            isolateMutex: Mutex<Unit>,
        ): IsolateAnnex = IsolateAnnex(
            createParamAllocations = createParamAllocations,
            slots = slots,
            finalizerMap = finalizerMap,
            maybeSnapshotCreator = maybeSnapshotCreator,
            isolateCtorArg = isolate,
            isolateMutexCtorArg = isolateMutex,
        )

        public fun new(isolate: RustMutableReference<Isolate>, createParamAllocations: RustAny): IsolateAnnex = IsolateAnnex(createParamAllocations = createParamAllocations, slots = HashMap.default(), finalizerMap = FinalizerMap.default(), maybeSnapshotCreator = null, isolate = (isolate).read().asRealPtr(), isolateMutex = Mutex.new(Unit))
    }
}

/**
 * IsolateHandle is a thread-safe reference to an Isolate. It's main use is to
 * terminate execution of a running isolate from another thread.
 *
 * It is created with Isolate.threadSafeHandle().
 *
 * IsolateHandle is Cloneable, Send, and Sync.
 */
public open class IsolateHandle(
    public var value: IsolateAnnex,
) {
    public var field0: IsolateAnnex
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): IsolateHandle = IsolateHandle(value)

    // This function is marked unchecked because it must be called only with either
    // IsolateAnnex.mutex locked, or from the main thread associated with the V8
    // isolate.
    public open fun getIsolatePtr(): MutPtr = this.value.isolate

    /**
     * Forcefully terminate the current thread of JavaScript execution
     * in the given isolate.
     *
     * This method can be used by any thread even if that thread has not
     * acquired the V8 lock with a Locker object.
     *
     * Returns false if Isolate was already destroyed.
     */
    public open fun terminateExecution(): Boolean =
        if (this.value.isolate.isNull()) {
            false
        } else {
            v8IsolateTerminateExecution((this.value.isolate).asConstPtr())
            true
        }

    /**
     * Resume execution capability in the given isolate, whose execution
     * was previously forcefully terminated using TerminateExecution().
     *
     * When execution is forcefully terminated using TerminateExecution(),
     * the isolate can not resume execution until all JavaScript frames
     * have propagated the uncatchable exception which is generated.  This
     * method allows the program embedding the engine to handle the
     * termination event and resume execution capability, even if
     * JavaScript frames remain on the stack.
     *
     * This method can be used by any thread even if that thread has not
     * acquired the V8 lock with a Locker object.
     *
     * Returns false if Isolate was already destroyed.
     */
    public open fun cancelTerminateExecution(): Boolean =
        if (this.value.isolate.isNull()) {
            false
        } else {
            v8IsolateCancelTerminateExecution((this.value.isolate).asConstPtr())
            true
        }

    /**
     * Is V8 terminating JavaScript execution.
     *
     * Returns true if JavaScript execution is currently terminating
     * because of a call to TerminateExecution.  In that case there are
     * still JavaScript frames on the stack and the termination
     * exception is still active.
     *
     * Returns false if Isolate was already destroyed.
     */
    public open fun isExecutionTerminating(): Boolean =
        if (this.value.isolate.isNull()) {
            false
        } else {
            v8IsolateIsExecutionTerminating((this.value.isolate).asConstPtr())
        }

    // Clippy warns that this method is dereferencing a raw pointer, but it is
    // not: https://github.com/rust-lang/rust-clippy/issues/3045

    /**
     * Request V8 to interrupt long running JavaScript code and invoke
     * the given |callback| passing the given |data| to it. After |callback|
     * returns control will be returned to the JavaScript code.
     * There may be a number of interrupt requests in flight.
     * Can be called from another thread without acquiring a |Locker|.
     * Registered |callback| must not reenter interrupted Isolate.
     *
     * Returns false if Isolate was already destroyed.
     */
    public open fun requestInterrupt(callback: InterruptCallback, data: MutPtr): Boolean =
        if (this.value.isolate.isNull()) {
            false
        } else {
            v8IsolateRequestInterrupt((this.value.isolate).asConstPtr(), callback, data)
            true
        }

    public companion object {
        public fun new(isolate: Isolate): IsolateHandle = IsolateHandle(isolate.getAnnexArc())
    }
}

/**
 * Same as Isolate but gets disposed when it goes out of scope.
 */
public open class OwnedIsolate internal constructor(
    cxxIsolateCtorArg: NonNull,
) : AsMut<Isolate>, AsRef<Isolate>, AutoCloseable {
    public var cxxIsolate: NonNull = cxxIsolateCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        run {
            val snapshotCreator = this.getAnnexMut().maybeSnapshotCreator.take()
            check(snapshotCreator == null) { "If isolate was created using v8::Isolate::snapshot_creator, you should use v8::OwnedIsolate::create_blob before dropping an isolate." }
            // Safety: We need to check `this == Isolate.GetCurrent()` before calling exit()
            check(eq(this.cxxIsolate.asMut(), (v8IsolateGetCurrent()).asConstPtr())) { "v8::OwnedIsolate instances must be dropped in the reverse order of creation. They are entered upon creation and exited upon being dropped." }
            // self.disposeScopeRoot();
            this.exit()
            this.disposeAnnex()
            Platform.notifyIsolateShutdown(getCurrentPlatform(), this)
            this.dispose()
        }
    }

    /**
     * Creates a snapshot data blob.
     * This must not be called from within a handle scope.
     *
     * # Panics
     *
     * Panics if the isolate was not created using [Isolate.snapshotCreator]
     */
    public open fun createBlob(functionCodeHandling: FunctionCodeHandling): StartupData? {
        val snapshotCreator = this.getAnnexMut().maybeSnapshotCreator.take()!!
        // createParamAllocations is needed during CreateBlob
        // so v8 can read external references
        // The isolate is owned by the snapshot creator; we need to forget it
        // here as the snapshot creator will drop it when running the destructor.
        forget(this)
        return snapshotCreator.createBlob(functionCodeHandling)
    }

    public open fun deref(): Isolate = transmuteWithLayouts<NonNull, Isolate>(this.cxxIsolate, UnresolvedTypeLayout<NonNull>(), UnresolvedTypeLayout<Isolate>())

    public open fun derefMut(): Isolate = transmuteWithLayouts<NonNull, RustMutableReference<Isolate>>(this.cxxIsolate, UnresolvedTypeLayout<NonNull>(), UnresolvedTypeLayout<RustMutableReference<Isolate>>())

    public open fun asMut(): RustMutableReference<Isolate> = this

    public open fun asRef(): Isolate = Isolate.fromRawRef(this.cxxIsolate)

    public companion object {
        public operator fun invoke(
            cxxIsolate: NonNull,
        ): OwnedIsolate = OwnedIsolate(
            cxxIsolateCtorArg = cxxIsolate,
        )

        public fun new(cxxIsolate: MutPtr): OwnedIsolate {
            val isolate = OwnedIsolate.newAlreadyEntered(cxxIsolate)
            run {
                isolate.enter()
            }
            return isolate
        }

        public fun newAlreadyEntered(cxxIsolate: MutPtr): OwnedIsolate {
            val cxxIsolate1 = NonNull.new(cxxIsolate)!!
            val ownedIsolate: OwnedIsolate = OwnedIsolate(cxxIsolate = cxxIsolate1)
            // ownedIsolate.initScopeRoot();
            return ownedIsolate
        }
    }
}

/**
 * Collection of V8 heap information.
 *
 * Instances of this class can be passed to v8.Isolate.GetHeapStatistics to
 * get heap statistics from V8.
 */
public open class HeapStatistics(
    public var value: V8HeapStatistics,
) {
    public var field0: V8HeapStatistics
        get() = value
        set(v) {
            value = v
        }

    public open fun totalHeapSize(): Int = this.value.totalHeapSize

    public open fun totalHeapSizeExecutable(): Int = this.value.totalHeapSizeExecutable

    public open fun totalPhysicalSize(): Int = this.value.totalPhysicalSize

    public open fun totalAvailableSize(): Int = this.value.totalAvailableSize

    public open fun totalGlobalHandlesSize(): Int = this.value.totalGlobalHandlesSize

    public open fun usedGlobalHandlesSize(): Int = this.value.usedGlobalHandlesSize

    public open fun usedHeapSize(): Int = this.value.usedHeapSize

    public open fun heapSizeLimit(): Int = this.value.heapSizeLimit

    public open fun mallocedMemory(): Int = this.value.mallocedMemory

    public open fun externalMemory(): Int = this.value.externalMemory

    public open fun peakMallocedMemory(): Int = this.value.peakMallocedMemory

    public open fun numberOfNativeContexts(): Int = this.value.numberOfNativeContexts

    public open fun numberOfDetachedContexts(): Int = this.value.numberOfDetachedContexts

    /**
     * Returns a 0/1 boolean, which signifies whether the V8 overwrite heap
     * garbage with a bit pattern.
     */
    public open fun doesZapGarbage(): Boolean = this.value.doesZapGarbage

    public companion object
}

public open class HeapSpaceStatistics(
    public var value: V8HeapSpaceStatistics,
) {
    public var field0: V8HeapSpaceStatistics
        get() = value
        set(v) {
            value = v
        }

    public open fun spaceName(): CStr = CStr.fromPtr(this.value.spaceName)

    public open fun spaceSize(): Int = this.value.spaceSize

    public open fun spaceUsedSize(): Int = this.value.spaceUsedSize

    public open fun spaceAvailableSize(): Int = this.value.spaceAvailableSize

    public open fun physicalSpaceSize(): Int = this.value.physicalSpaceSize

    public companion object
}

public open class HeapCodeStatistics(
    public var value: V8HeapCodeStatistics,
) {
    public var field0: V8HeapCodeStatistics
        get() = value
        set(v) {
            value = v
        }

    public open fun codeAndMetadataSize(): Int = this.value.codeAndMetadataSize

    public open fun bytecodeAndMetadataSize(): Int = this.value.bytecodeAndMetadataSize

    public open fun externalScriptSourceSize(): Int = this.value.externalScriptSourceSize

    public open fun cpuProfilerMetadataSize(): Int = this.value.cpuProfilerMetadataSize

    public companion object
}

// Windows x64 ABI: MaybeLocal<Value> returned on the stack.
public fun mapFnFromMappingPrepareStackTraceCallback(): PrepareStackTraceCallback {
    val f =
        { retPtr, context, error, sites ->
            val scope = pin(CallbackScope.new(context))
            var scope1: PinnedRef<CallbackScope> = scope.init()
            val r = (F.get())(scope1, error, sites)
            write(retPtr, constPtrFromRustCast(r))
            retPtr
        }
    return f.toCFn()
}

/**
 * A special hasher that is optimized for hashing `std.any.TypeId` values.
 * `TypeId` values are actually 64-bit values which themselves come out of some
 * hash function, so it's unnecessary to shuffle their bits any further.
 */
public open class TypeIdHasher(
    public var state: ULong?,
) {
    public open fun clone(): TypeIdHasher = TypeIdHasher(state)

    public open fun write(bytes: List<UByte>) {
        error("TypeIdHasher::write() called unexpectedly")
    }

    public open fun writeU64(value: ULong) {
        // The internal hash function of TypeId only takes the bottom 64-bits, even on versions
        // of Rust that use a 128-bit TypeId.
        val prevState = this.state.replace(value)
        check(prevState == null)
    }

    public open fun finish(): ULong = this.state!!

    public companion object
}

/**
 * Factory for instances of `TypeIdHasher`. This is the type that one would
 * pass to the constructor of some map/set type in order to make it use
 * `TypeIdHasher` instead of the default hasher implementation.
 */
public open class BuildTypeIdHasher : BuildHasher<TypeIdHasher> {
    public open fun clone(): BuildTypeIdHasher = BuildTypeIdHasher()

    public open fun buildHasher(): TypeIdHasher = TypeIdHasher.default()

    public companion object {
        public fun typeLayout(): TypeLayout<BuildTypeIdHasher> =
            object : TypeLayout<BuildTypeIdHasher> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 0L
                override fun readNative(addr: Long): BuildTypeIdHasher =
                    BuildTypeIdHasher()
                override fun writeNative(addr: Long, value: BuildTypeIdHasher) {
                }
                override fun readBytes(buf: ByteArray, offset: Int): BuildTypeIdHasher =
                    BuildTypeIdHasher()
                override fun writeBytes(buf: ByteArray, offset: Int, value: BuildTypeIdHasher) {
                }
            }
    }
}

public open class RawSlot internal constructor(
    dataCtorArg: RawSlotData,
    public var dtor: RawSlotDtor?,
) : AutoCloseable {
    public var data: RawSlotData = dataCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    // SAFETY: a valid value of type `T` must haven been stored in the slot
    // earlier. There is no verification that the type param provided by the
    // caller is correct.
    public open fun <T> borrow(typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): T =
        if (RawSlot.needsBox<T>()) {
            (typeLayoutT).readNative(((constPtrFromRustCast(this.data.asPtr()))).rawAddress)
        } else {
            (typeLayoutT).readNative(((constPtrFromRustCast(this.data.asPtr()))).rawAddress)
        }

    // Safety: see [RawSlot.borrow].
    public open fun <T> borrowMut(typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): T =
        if (RawSlot.needsBox<T>()) {
            RustMutableReference(MutPtr(((mutPtrFromRustCast(this.data.asMutPtr()))).rawAddress), typeLayoutT)
        } else {
            RustMutableReference(MutPtr(((mutPtrFromRustCast(this.data.asMutPtr()))).rawAddress), typeLayoutT)
        }

    // Safety: see [RawSlot.borrow].
    public open fun <T> intoInner(typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): T =
        run {
            val value =
                if (RawSlot.needsBox<T>()) {
                    read((mutPtrFromRustCast(this.data.asPtr())).asConstPtr(), typeLayoutT = typeLayoutT)
                } else {
                    read((mutPtrFromRustCast(this.data.asPtr())).asConstPtr(), typeLayoutT = typeLayoutT)
                }
            forget(this)
            value
        }

    public open fun drop() {
        when (val matchVal = this.dtor) {
            null -> {}
            else -> {
                val dtor = matchVal
                dtor(this.data)
            }
        }
    }

    public companion object {
        public operator fun invoke(
            data: RawSlotData,
            dtor: RawSlotDtor?,
        ): RawSlot = RawSlot(
            dataCtorArg = data,
            dtor = dtor,
        )

        public fun <T> new(value: T): RawSlot =
            if (RawSlot.needsBox<T>()) {
                RawSlot.newInternal(value)
            } else {
                RawSlot.newInternal(value)
            }

        public fun <T> needsBox(typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): Boolean = sizeOf<T>(typeLayoutT = typeLayoutT) > sizeOf<RawSlotData>(typeLayoutT = UnresolvedTypeLayout<MaybeUninit<Int>>()) || alignOf<T>(typeLayoutT = typeLayoutT) > alignOf<RawSlotData>(typeLayoutT = UnresolvedTypeLayout<MaybeUninit<Int>>())

        public fun <B> newInternal(value: B, typeLayoutB: TypeLayout<B> = UnresolvedTypeLayout()): RawSlot {
            check(!RawSlot.needsBox<B>())
            val selfRef = RawSlot(data = MaybeUninit.zeroed(UnresolvedTypeLayout<RawSlotData>()), dtor = null)
            run {
                write(mutPtrFromRustCast(selfRef.data.asMutPtr()), value, typeLayoutT = typeLayoutB)
            }
            if (true) {
                selfRef.dtor.replace({ RawSlot.dropInternal<B>(it) })
            }
            return selfRef
        }

        // SAFETY: a valid value of type `T` or `Holder<T>` must be stored in the slot.
        public fun <B> dropInternal(data: RawSlotData) {
            check(!RawSlot.needsBox<B>())
            run {
                dropInPlace(mutPtrFromRustCast(data.asMutPtr()))
            }
        }
    }
}

public typealias RawSlotData = MaybeUninit<Int>

public fun interface RawSlotDtor {
    public operator fun invoke(arg0: RawSlotData)
}
