// port-lint: tests tests/test_api.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.testapi

import io.github.kotlinmania.rustlang.alloc.alloc.Global
import io.github.kotlinmania.rustlang.alloc.borrow.Cow
import io.github.kotlinmania.rustlang.core.alloc.layout.Layout
import io.github.kotlinmania.rustlang.core.cell.Cell
import io.github.kotlinmania.rustlang.core.cell.RefCell
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.cmp.max
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.intrinsics.kmFabsf64
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.linearMutSliceView
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.byteOffset
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.constptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asMut
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.byteOffset
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.read
import io.github.kotlinmania.rustlang.core.ptr.mutptr.replace
import io.github.kotlinmania.rustlang.core.ptr.mutptr.write
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.ptr.sliceFromRawPartsMut
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicBool
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering
import io.github.kotlinmania.rustlang.core.sync.atomic.asPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchAdd
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchSub
import io.github.kotlinmania.rustlang.core.sync.atomic.intoInner
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.rustlang.core.sync.atomic.store
import io.github.kotlinmania.rustlang.std.sync.lazylock.LazyLock
import io.github.kotlinmania.rustlang.std.sync.nonpoison.mutex.Mutex
import io.github.kotlinmania.rustlang.std.sync.nonpoison.rwlock.RwLock
import io.github.kotlinmania.rustlang.std.sync.nonpoison.rwlock.RwLockReadGuard
import io.github.kotlinmania.rustlang.std.sync.nonpoison.rwlock.RwLockWriteGuard
import io.github.kotlinmania.rustlang.std.sync.once.Once
import io.github.kotlinmania.v8.testapientropysource.CALLS

public var PROCESS_LOCK: RwLock<Unit> = RwLock.new(Unit)

/**
 * Set up global state for a test that can run in parallel with other tests.
 */
public fun parallelTest(): SetupGuard<RwLockReadGuard<Unit>> {
    initializeOnce()
    return SetupGuard.new(PROCESS_LOCK.read().unwrap())
}

/**
 * Set up global state for a test that must be the only test running.
 */
public fun sequentialTest(): SetupGuard<RwLockWriteGuard<Unit>> {
    initializeOnce()
    return SetupGuard.new(PROCESS_LOCK.write().unwrap())
}

public fun initializeOnce() {
    val START: Once = Once.new()
    START.callOnce({
        check(setCommonData77(includeAligned(Align16, "../third_party/icu/common/icudtl.dat")).isOk())
        V8.setFlagsFromString("--no_freeze_flags_after_init --expose_gc --harmony-shadow-realm --allow_natives_syntax --turbo_fast_api_calls --js-source-phase-imports")
        V8.initializePlatform(newUnprotectedDefaultPlatform(0, false).makeShared())
        V8.initialize()
        fun onError(file: String, line: Int, message: String) {
            error("# FATAL in $file:$line\n# $message")
        }
        V8.setFatalErrorHandler(onError)
    })
}

public open class SetupGuard<G>(
    public var inner: G,
) {
    public companion object {
        public fun <G> typeLayout(typeLayoutG: TypeLayout<G>): TypeLayout<SetupGuard<G>> =
            object : TypeLayout<SetupGuard<G>> {
                override val alignBytes: Long = listOf(1L, typeLayoutG.alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(typeLayoutG.sizeBytes, alignBytes)
                override fun readNative(addr: Long): SetupGuard<G> =
                    SetupGuard(
                        (typeLayoutG).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: SetupGuard<G>) {
                    (typeLayoutG).writeNative(addr, value.inner)
                }
                override fun readBytes(buf: ByteArray, offset: Int): SetupGuard<G> =
                    SetupGuard(
                        (typeLayoutG).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: SetupGuard<G>) {
                    (typeLayoutG).writeBytes(buf, offset, value.inner)
                }
            }

        public fun <G> new(inner: G): SetupGuard<G> = SetupGuard(inner = inner)
    }
}

public fun eval(scope: PinScope, code: String): Local<Value>? {
    val scope1 = pin(EscapableHandleScope.new(scope))
    val scope2 = scope1.init()
    val source = String.new(scope2, code).unwrap()
    val script = Script.compile(scope2, source, null).unwrap()
    val r = script.run(scope2)
    return r.map({ v -> scope2.escape(v) })
}

public fun unexpectedModuleResolveCallback(context: Local<Context>, specifier: Local<String>, importAttributes: Local<FixedArray>, referrer: Local<Module>): Local<Module>? {
    error("unreachable")
}

public fun fnCallbackExternal(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    check(args.length() == 0)
    val data = args.data()
    val external = Local.tryFrom(data).unwrap()
    val data1 = linearSliceView(mutPtrFromRustCast(external.value()), 5, PrimitiveLayouts.U8)
    check(listOf(0, 1, 2, 3, 4) == data1)
    val s = String.new(scope, "Hello callback!").unwrap()
    check(rv.get(scope).isUndefined())
    rv.set(s.into())
}

public fun fnCallback(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    check(args.length() == 0)
    val s = String.new(scope, "Hello callback!").unwrap()
    check(rv.get(scope).isUndefined())
    rv.set(s.into())
}

public fun fnCallbackNew(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    check(args.length() == 0)
    check(args.newTarget().isObject())
    check(args.isConstructCall())
    val recv = args.thisRef()
    val key = String.new(scope, "works").unwrap()
    val value = Boolean.new(scope, true)
    check(recv.set(scope, key.into(), value.into()).unwrap())
    check(rv.get(scope).isUndefined())
    rv.set(recv.into())
}

public fun fnCallback2(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    check(args.length() == 2)
    val arg1Val = String.new(scope, "arg1").unwrap()
    val arg1 = args.get(0)
    check(arg1.isString())
    check(arg1.strictEquals(arg1Val.into()))
    val arg2Val = Integer.new(scope, 2)
    val arg2 = args.get(1)
    check(arg2.isNumber())
    check(arg2.strictEquals(arg2Val.into()))
    val s = String.new(scope, "Hello callback!").unwrap()
    check(rv.get(scope).isUndefined())
    rv.set(s.into())
}

public fun fortytwoCallback(arg0: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    rv.setInt32(42)
}

public fun dataIsTrueCallback(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    val data = args.data()
    check(data.isTrue())
}

public fun nestedBuilder(scope: PinScope, args: FunctionCallbackArguments, arg2: ReturnValue<Value>) {
    val arg0 = args.get(0)
    Function.builder({}).data(arg0).build(scope)
}

public fun promiseRejectCallback(msg: PromiseRejectMessage) {
    callbackScope(scope, msg)
    val event = msg.getEvent()
    check(event == PromiseRejectEvent.PromiseRejectWithNoHandler)
    val promise = msg.getPromise()
    check(promise.state() == PromiseState.Rejected)
    val value = msg.getValue().unwrap()
    run {
        scope(scope, scope)
        val valueStr = value.toRustStringLossy(scope)
        check(valueStr == "promise rejected".toString())
    }
}

public fun mockScriptOrigin(scope: PinScope, resourceName: String): ScriptOrigin {
    val resourceName = String.new(scope, resourceName).unwrap()
    val resourceLineOffset = 0
    val resourceColumnOffset = 0
    val resourceIsSharedCrossOrigin = true
    val scriptId = 123
    val sourceMapUrl = String.new(scope, "source_map_url").unwrap()
    val resourceIsOpaque = true
    val isWasm = false
    val isModule = true
    return ScriptOrigin.new(scope, resourceName.into(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.into(), resourceIsOpaque, isWasm, isModule, null)
}

public fun mockSource(scope: PinScope, resourceName: String, source: String): Source {
    val sourceStr = String.new(scope, source).unwrap()
    val scriptOrigin = mockScriptOrigin(scope, resourceName)
    return Source.new(sourceStr, scriptOrigin)
}

// Clippy thinks the return value doesn't need to be an Option, it's unaware
// of the mapping that MapFnFrom<F> does for ResolveModuleCallback.
public fun compileSpecifierAsModuleResolveCallback(context: Local<Context>, specifier: Local<String>, importAttributes: Local<FixedArray>, referrer: Local<Module>): Local<Module>? {
    callbackScope(scope, context)
    val origin = mockScriptOrigin(scope, "module.js")
    val source = Source.new(specifier, origin)
    val module = compileModule(scope, source).unwrap()
    return module
}

public open class ClientCounterState(
    public var countRunMessageLoopOnPause: Int,
    public var countQuitMessageLoopOnPause: Int,
    public var countRunIfWaitingForDebugger: Int,
    public var countGenerateUniqueId: Long,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<ClientCounterState> =
            object : TypeLayout<ClientCounterState> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 24L
                override fun readNative(addr: Long): ClientCounterState =
                    ClientCounterState(
                        (PrimitiveLayouts.USIZE32).readNative(addr),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 4L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                    )
                override fun writeNative(addr: Long, value: ClientCounterState) {
                    (PrimitiveLayouts.USIZE32).writeNative(addr, value.countRunMessageLoopOnPause)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 4L, value.countQuitMessageLoopOnPause)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 8L, value.countRunIfWaitingForDebugger)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.countGenerateUniqueId)
                }
                override fun readBytes(buf: ByteArray, offset: Int): ClientCounterState =
                    ClientCounterState(
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 4),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 8),
                        (PrimitiveLayouts.I64).readBytes(buf, offset + 16),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: ClientCounterState) {
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset, value.countRunMessageLoopOnPause)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 4, value.countQuitMessageLoopOnPause)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 8, value.countRunIfWaitingForDebugger)
                    (PrimitiveLayouts.I64).writeBytes(buf, offset + 16, value.countGenerateUniqueId)
                }
            }

        public fun new(): ClientCounterState = ClientCounterState(countRunMessageLoopOnPause = 0, countQuitMessageLoopOnPause = 0, countRunIfWaitingForDebugger = 0, countGenerateUniqueId = 0L)
    }
}

public open class ClientCounter internal constructor(
    stateCtorArg: RefCell<ClientCounterState>,
) : V8InspectorClientImpl {
    public var state: RefCell<ClientCounterState> = stateCtorArg
        internal set

    public open fun clone(): ClientCounter = ClientCounter(state)

    public open fun runMessageLoopOnPause(contextGroupId: Int) {
        check(contextGroupId == 1)
        this.state.borrowMut().countRunMessageLoopOnPause += 1
    }

    public open fun quitMessageLoopOnPause() {
        this.state.borrowMut().countQuitMessageLoopOnPause += 1
    }

    public open fun runIfWaitingForDebugger(contextGroupId: Int) {
        check(contextGroupId == 1)
        this.state.borrowMut().countRunMessageLoopOnPause += 1
    }

    public open fun generateUniqueId(): Long {
        this.state.borrowMut().countGenerateUniqueId += 1
        return this.state.borrow().countGenerateUniqueId
    }

    public companion object {
        public operator fun invoke(
            state: RefCell<ClientCounterState>,
        ): ClientCounter = ClientCounter(
            stateCtorArg = state,
        )

        public fun new(): ClientCounter = ClientCounter(state = RefCell.new(ClientCounterState.new()))
    }
}

public open class ChannelCounterState(
    public var countSendResponse: Int,
    public var countSendNotification: Int,
    public var notifications: List<String>,
    public var countFlushProtocolNotifications: Int,
) {
    public companion object {
        public fun new(): ChannelCounterState = ChannelCounterState(countSendResponse = 0, countSendNotification = 0, notifications = mutableListOf(), countFlushProtocolNotifications = 0)
    }
}

public open class ChannelCounter internal constructor(
    stateCtorArg: RefCell<ChannelCounterState>,
) : ChannelImpl {
    public var state: RefCell<ChannelCounterState> = stateCtorArg
        internal set

    public open fun clone(): ChannelCounter = ChannelCounter(state)

    public open fun sendResponse(callId: Int, message: UniquePtr<StringBuffer>) {
        println("send_response call_id $callId message ${message.unwrap().string()}")
        this.state.borrowMut().countSendResponse += 1
    }

    public open fun sendNotification(message: UniquePtr<StringBuffer>) {
        val msg = message.unwrap().string().toString()
        println("send_notification message $msg")
        this.state.borrowMut().use { state ->
            state.countSendNotification += 1
            state.notifications.add(msg)
        }
    }

    public open fun flushProtocolNotifications() {
        this.state.borrowMut().countFlushProtocolNotifications += 1
    }

    public companion object {
        public operator fun invoke(
            state: RefCell<ChannelCounterState>,
        ): ChannelCounter = ChannelCounter(
            stateCtorArg = state,
        )

        public fun new(): ChannelCounter = ChannelCounter(state = RefCell.new(ChannelCounterState.new()))
    }
}

public open class TestHeapLimitState(
    public var nearHeapLimitCallbackCalls: ULong,
) {
    public companion object {
        public fun typeLayout(): TypeLayout<TestHeapLimitState> =
            object : TypeLayout<TestHeapLimitState> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): TestHeapLimitState =
                    TestHeapLimitState(
                        (PrimitiveLayouts.U64).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: TestHeapLimitState) {
                    (PrimitiveLayouts.U64).writeNative(addr, value.nearHeapLimitCallbackCalls)
                }
                override fun readBytes(buf: ByteArray, offset: Int): TestHeapLimitState =
                    TestHeapLimitState(
                        (PrimitiveLayouts.U64).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: TestHeapLimitState) {
                    (PrimitiveLayouts.U64).writeBytes(buf, offset, value.nearHeapLimitCallbackCalls)
                }
            }
    }
}

public fun heapLimitCallback(data: MutPtr, currentHeapLimit: Int, initialHeapLimit: Int): Int {
    val state = RustMutableReference(MutPtr(((MutPtr(data.rawAddress, data.rawMeta))).rawAddress), TestHeapLimitState.typeLayout())
    state.nearHeapLimitCallbackCalls += 1uL
    return currentHeapLimit * 2
    // Avoid V8 OOM.
}

// Clippy thinks the return value doesn't need to be an Option, it's unaware
// of the mapping that MapFnFrom<F> does for ResolveModuleCallback.
public fun syntheticEvaluationSteps(context: Local<Context>, module: Local<Module>): Local<Value>? {
    callbackScope(scope, context)
    var set =
        { name, value ->
            val name1 = String.new(scope, name).unwrap()
            val value1 = Number.new(scope, value).into()
            module.setSyntheticModuleExport(scope, name1, value1).unwrap()
        }
    set("a", 1.0)
    set("b", 2.0)
    run {
        val scope = pin(TryCatch.new(scope))
        val scope1 = scope.init()
        val name = String.new(scope1, "does not exist").unwrap()
        val value = undefined(scope1).into()
        check(module.setSyntheticModuleExport(scope1, name, value) == null)
        check(scope1.hasCaught())
        scope1.reset()
    }
    return undefined(scope).into()
}

// SerDes testing
public typealias ArrayBuffers = List<SharedRef<BackingStore>>

public open class Custom1Value internal constructor(
    arrayBuffersCtorArg: RefCell<ArrayBuffers>,
) : ValueSerializerImpl, ValueDeserializerImpl {
    public var arrayBuffers: RefCell<ArrayBuffers> = arrayBuffersCtorArg
        internal set

    public open fun throwDataCloneError(scope: PinScope, message: Local<String>) {
        val error = Exception.error(scope, message)
        scope.throwException(error)
    }

    public open fun getSharedArrayBufferId(scope: PinScope, sharedArrayBuffer: Local<SharedArrayBuffer>): UInt? {
        this.arrayBuffers.borrowMut().push(SharedArrayBuffer.getBackingStore(sharedArrayBuffer))
        return (this.arrayBuffers.borrow().len().toUInt()) - 1u
    }

    public open fun writeHostObject(scope: PinScope, obj: Local<Object>, valueSerializer: ValueSerializerHelper): Boolean? {
        val key = String.new(scope, "hostObject").unwrap()
        val value = obj.get(scope, key.into())!!.uint32Value(scope).unwrap()
        valueSerializer.writeUint32(value)
        return true
    }

    public open fun getSharedArrayBufferFromId(scope: PinScope, transferId: UInt): Local<SharedArrayBuffer>? {
        val backingStore = this.arrayBuffers.borrow().get(transferId.toInt())!!.clone()
        return SharedArrayBuffer.withBackingStore(scope, backingStore)
    }

    public open fun readHostObject(scope: PinScope, valueDeserializer: ValueDeserializerHelper): Local<Object>? {
        val localStorageL8297C4 = AddressableLocal(0, PrimitiveLayouts.I32)
        val value by localStorageL8297C4
        valueDeserializer.readUint32(RustMutableReference(localStorageL8297C4.asMutPtr(), localStorageL8297C4.layout))
        val template = ObjectTemplate.new(scope)
        template.setInternalFieldCount(1)
        val hostObject = template.newInstance(scope).unwrap()
        val key = String.new(scope, "readHostObject").unwrap()
        val value1 = Integer.newFromUnsigned(scope, value)
        hostObject.set(scope, key.into(), value1.into())
        return hostObject
    }

    public companion object {
        public operator fun invoke(
            arrayBuffers: RefCell<ArrayBuffers>,
        ): Custom1Value = Custom1Value(
            arrayBuffersCtorArg = arrayBuffers,
        )

        public fun serializer(scope: PinScope, arrayBuffers: ArrayBuffers): ValueSerializer {
            val arrayBuffers1 = RefCell.new(arrayBuffers)
            return ValueSerializer.new(scope, Custom1Value(arrayBuffers = arrayBuffers1))
        }

        public fun deserializer(scope: PinScope, data: List<UByte>, arrayBuffers: ArrayBuffers): ValueDeserializer {
            val arrayBuffers1 = RefCell.new(arrayBuffers)
            return ValueDeserializer.new(scope, Custom1Value(arrayBuffers = arrayBuffers1), data)
        }
    }
}

public open class Custom2Value : ValueSerializerImpl {
    public open fun throwDataCloneError(scope: PinScope, message: Local<String>) {
        tcScope(scope, scope)
        val error = Exception.error(scope, message)
        scope.throwException(error)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<Custom2Value> =
            object : TypeLayout<Custom2Value> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 0L
                override fun readNative(addr: Long): Custom2Value =
                    Custom2Value()
                override fun writeNative(addr: Long, value: Custom2Value) {
                }
                override fun readBytes(buf: ByteArray, offset: Int): Custom2Value =
                    Custom2Value()
                override fun writeBytes(buf: ByteArray, offset: Int, value: Custom2Value) {
                }
            }

        public fun serializer(scope: PinScope): ValueSerializer = ValueSerializer.new(scope, Custom2Value())
    }
}

public open class Custom3Value : ValueSerializerImpl, ValueDeserializerImpl {
    public open fun throwDataCloneError(scope: PinScope, message: Local<String>) {
        val error = Exception.error(scope, message)
        scope.throwException(error)
    }

    public open fun hasCustomHostObject(isolate: Isolate): Boolean = true

    public open fun isHostObject(scope: PinScope, obj: Local<Object>): Boolean? {
        val key = String.new(scope, "hostObject").unwrap()
        return obj.hasOwnProperty(scope, key.into())
    }

    public open fun writeHostObject(scope: PinScope, obj: Local<Object>, valueSerializer: ValueSerializerHelper): Boolean? {
        val key = String.new(scope, "hostObject").unwrap()
        val value = obj.get(scope, key.into())!!.uint32Value(scope).unwrap()
        valueSerializer.writeUint32(value)
        return true
    }

    public open fun readHostObject(scope: PinScope, valueDeserializer: ValueDeserializerHelper): Local<Object>? {
        val localStorageL8709C4 = AddressableLocal(0, PrimitiveLayouts.I32)
        val value by localStorageL8709C4
        valueDeserializer.readUint32(RustMutableReference(localStorageL8709C4.asMutPtr(), localStorageL8709C4.layout))
        val hostObject = Object.new(scope)
        val key = String.new(scope, "readHostObject").unwrap()
        val value1 = Integer.newFromUnsigned(scope, value)
        hostObject.set(scope, key.into(), value1.into())
        return hostObject
    }

    public companion object {
        public fun typeLayout(): TypeLayout<Custom3Value> =
            object : TypeLayout<Custom3Value> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 0L
                override fun readNative(addr: Long): Custom3Value =
                    Custom3Value()
                override fun writeNative(addr: Long, value: Custom3Value) {
                }
                override fun readBytes(buf: ByteArray, offset: Int): Custom3Value =
                    Custom3Value()
                override fun writeBytes(buf: ByteArray, offset: Int, value: Custom3Value) {
                }
            }

        public fun serializer(scope: PinScope): ValueSerializer = ValueSerializer.new(scope, Custom3Value())

        public fun deserializer(scope: PinScope, data: List<UByte>): ValueDeserializer = ValueDeserializer.new(scope, Custom3Value(), data)
    }
}

public fun createModule(scope: PinScope<Context>, source: String, codeCache: UniqueRef<CachedData>?, options: CompileOptions): Local<Module> {
    val source1 = String.new(scope, source).unwrap()
    val resourceName = String.new(scope, "<resource>").unwrap()
    val scriptOrigin = ScriptOrigin.new(scope, resourceName.into(), 0, 0, false, 0, null, false, false, true, null)
    val hasCache = codeCache != null
    var source2 =
        when (codeCache) {
            null -> Source.new(source1, scriptOrigin)
            else -> {
                val x = codeCache
                Source.newWithCachedData(source1, scriptOrigin, x)
            }
        }
    val module = compileModule2(scope, source2, options, NoCacheReason.NoReason).unwrap()
    val codeCache1 = source2.getCachedData()
    check(codeCache1 != null == hasCache)
    if (codeCache1 != null) {
        val codeCache2 = codeCache1
        check(!codeCache2.rejected())
    }
    return module
}

public fun createUnboundModuleScript(scope: PinScope<Context>, source: String, codeCache: UniqueRef<CachedData>?): Local<UnboundModuleScript> {
    val module = createModule(scope, source, codeCache, CompileOptions.NoCompileOptions)
    return module.getUnboundModuleScript(scope)
}

public var EXAMPLE_STRING: OneByteConst = String.createExternalOnebyteConst("const static".encodeToByteArray())

public class TestApiTests {
    @kotlin.test.Test
    public fun handleScopeNested() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope1, isolate)
            run {
                scope(scope2, scope1)
            }
        }
    }

    @kotlin.test.Test
    public fun handleScopeNumbers() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope1, isolate)
            val l1 = Integer.new(scope1, -123)
            val l2 = Integer.newFromUnsigned(scope1, 456)
            run {
                scope(scope, scope1)
                val l3 = Number.new(scope, 78.9)
                val l4 = l1.cast()
                val l5 = l2.cast()
                check(l1.value() == -123)
                check(l2.value() == 456)
                check(l3.value() == 78.9)
                check(l4.value() == -123)
                check(l5.value() == 456)
                check(Number.value(l1) == -123.0)
                check(Number.value(l2) == 456.0)
            }
        }
    }

    @kotlin.test.Test
    public fun globalHandles() {
        val isolate = Isolate.new(Unit)
        val g1: Global<String>
        val g2: Global<Integer>? = null
        val g3: Global<Integer>
        val g4: Global<Integer>
        var g5: Global<Integer>? = null
        val g6: Any?
        run {
            scope(scope, isolate)
            val l1 = String.new(scope, "bla").unwrap()
            val l2 = Integer.new(scope, 123)
            g1 = Global.new(scope, l1)
            g2.replace(Global.new(scope, l2))
            g3 = Global.new(scope, g2!!)
            g4 = Global.new(scope, l2)
            val l5 = Integer.new(scope, 100)
            g5.replace(Global.new(scope, l5))
            g6 = g1.clone()
        }
        run {
            scope(scope, isolate)
            check(g1.open(scope).toRustStringLossy(scope) == "bla")
            check(g2!!.open(scope).value() == 123)
            check(g3.open(scope).value() == 123)
            check(g4.open(scope).value() == 123)
            run {
                val num = g5!!.open(scope)
                check(num.value() == 100)
            }
            g5.also { g5 = null }
            check(g6 == g1)
            check(g6.open(scope).toRustStringLossy(scope) == "bla")
        }
        run {
            val g1Ptr = g1.clone().intoRaw()
            val g1Reconstructed = Global.fromRaw(isolate, g1Ptr)
            check(g1 == g1Reconstructed)
        }
    }

    @kotlin.test.Test
    public fun globalFromIntoRaw() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val (raw1, weak1) = run {
            scope(scope, scope)
            val local = Object.new(scope)
            val global = Global.new(scope, local)
            val weak = Weak.new(scope, global)
            val raw = global.intoRaw()
            Pair(raw, weak)
        }
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(!weak1.isEmpty())
        run {
            val reconstructed = Global.fromRaw(scope, raw1)
            val globalFromWeak = weak1.toGlobal(scope).unwrap()
            check(globalFromWeak == reconstructed)
        }
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(weak1.isEmpty())
    }

    @kotlin.test.Test
    public fun localHandleDeref() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val key = String.new(scope, "key").unwrap()
        val obj: Local<Object> = Object.new(scope)
        obj.get(scope, key.into())
        run {
            obj.get(scope, key.into())
            obj.open(scope).get(scope, key.into())
        }
    }

    @kotlin.test.Test
    public fun globalHandleDrop() {
        // Global `g1` will be dropped _after_ the Isolate has been disposed.
        val g1: Global<String>
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val l1 = String.new(scope, "foo").unwrap()
        g1 = Global.new(scope, l1)
        // Global `g2` will be dropped _before_ the Isolate has been disposed.
    }

    @kotlin.test.Test
    public fun testString() {
        val isolate = Isolate.new(Unit)
        run {
            // Ensure that a Latin-1 string correctly round-trips
            scope(scope, isolate)
            val reference = " "
            check(2 == reference.len())
            val local = String.new(scope, reference).unwrap()
            check(1 == local.length())
            check(2 == local.utf8Length(scope))
            // Should round-trip to UTF-8
            check(2 == local.toRustStringLossy(scope).len())
            val buf: List<MaybeUninit<UByte>> = listOf()
            check(2 == local.toRustCowLossy(scope, buf).len())
            val buf1 = run { val repeatElem0 = MaybeUninit.uninit(PrimitiveLayouts.U8); MutableList(10) { repeatElem0 } }
            check(2 == local.toRustCowLossy(scope, buf1).len())
        }
        run {
            scope(scope, isolate)
            val reference1 = "Hello 🦕 world!"
            val local1 = String.new(scope, reference1).unwrap()
            check(15 == local1.length())
            check(17 == local1.utf8Length(scope))
            check(reference1 == local1.toRustStringLossy(scope))
            val vec = MutableList(17) { 0 }
            val processedCharacters = 0
            check(17 == local1.writeUtf8V2(scope, vec, WriteFlags.empty(), processedCharacters))
            check(15 == processedCharacters)
            val u16Buffer = UShortArray(16) { 0u.toUShort() }
            local1.writeV2(scope, 0, u16Buffer, WriteFlags.empty())
            check((reference1).toString() == String.fromUtf16(((u16Buffer).sliceArray(0 until 15))).unwrap())
        }
        run {
            scope(scope, isolate)
            val local2 = String.empty(scope)
            check(0 == local2.length())
            check(0 == local2.utf8Length(scope))
            check("" == local2.toRustStringLossy(scope))
        }
        run {
            scope(scope, isolate)
            val local3 = String.newFromUtf8(scope, "".encodeToByteArray(), NewStringType.Normal).unwrap()
            check(0 == local3.length())
            check(0 == local3.utf8Length(scope))
            check("" == local3.toRustStringLossy(scope))
        }
        run {
            scope(scope, isolate)
            val local4 = String.newFromOneByte(scope, "foo".encodeToByteArray(), NewStringType.Normal).unwrap()
            check(3 == local4.length())
            check(3 == local4.utf8Length(scope))
            val buffer = UByteArray(3) { 0u.toUByte() }
            local4.writeOneByteV2(scope, 0, buffer, WriteFlags.empty())
            check("foo".encodeToByteArray() == buffer)
            check("foo" == local4.toRustStringLossy(scope))
        }
        run {
            scope(scope, isolate)
            val local5 = String.newFromTwoByte(scope, listOf(0xD83E, 0xDD95), NewStringType.Normal).unwrap()
            check(2 == local5.length())
            check(4 == local5.utf8Length(scope))
            check("🦕" == local5.toRustStringLossy(scope))
        }
        run {
            scope(scope, isolate)
            val buffer1 = ArrayList(String.MAX_LENGTH)
            for (unused in 0 until buffer1.capacity() / 4) {
                // U+10348 in UTF-8
                buffer1.add(0xF0u.toUByte())
                buffer1.add(0x90u.toUByte())
                buffer1.add(0x8Du.toUByte())
                buffer1.add(0x88u.toUByte())
            }
            val local6 = String.newFromUtf8(scope, buffer1, NewStringType.Normal).unwrap()
            // U+10348 is 2 UTF-16 code units, which is the unit of v8.String.length().
            check(String.MAX_LENGTH / 2 == local6.length())
            check(buffer1.asSlice() == local6.toRustStringLossy(scope).encodeToByteArray().map { it.toUByte() })
            val tooLong = ArrayList(String.MAX_LENGTH + 4)
            for (unused1 in 0 until tooLong.capacity() / 4) {
                // U+10348 in UTF-8
                tooLong.add(0xF0u.toUByte())
                tooLong.add(0x90u.toUByte())
                tooLong.add(0x8Du.toUByte())
                tooLong.add(0x88u.toUByte())
            }
            val none = String.newFromUtf8(scope, tooLong, NewStringType.Normal)
            check(none == null)
        }
        run {
            scope(scope, isolate)
            val invalidSequenceIdentifier = String.newFromUtf8(scope, listOf(0xa0, 0xa1), NewStringType.Normal)
            check(invalidSequenceIdentifier != null)
            val invalidSequenceIdentifier1 = invalidSequenceIdentifier.unwrap()
            check(invalidSequenceIdentifier1.length() == 2)
            val invalid3OctetSequence = String.newFromUtf8(scope, listOf(0xe2, 0x28, 0xa1), NewStringType.Normal)
            check(invalid3OctetSequence != null)
            val invalid3OctetSequence1 = invalid3OctetSequence.unwrap()
            check(invalid3OctetSequence1.length() == 3)
            val invalid3OctetSequence2 = String.newFromUtf8(scope, listOf(0xe2, 0x82, 0x28), NewStringType.Normal)
            check(invalid3OctetSequence2 != null)
            val invalid3OctetSequence3 = invalid3OctetSequence2.unwrap()
            check(invalid3OctetSequence3.length() == 2)
            val invalid4OctetSequence = String.newFromUtf8(scope, listOf(0xf0, 0x28, 0x8c, 0xbc), NewStringType.Normal)
            check(invalid4OctetSequence != null)
            val invalid4OctetSequence1 = invalid4OctetSequence.unwrap()
            check(invalid4OctetSequence1.length() == 4)
            val invalid4OctetSequence2 = String.newFromUtf8(scope, listOf(0xf0, 0x90, 0x28, 0xbc), NewStringType.Normal)
            check(invalid4OctetSequence2 != null)
            val invalid4OctetSequence3 = invalid4OctetSequence2.unwrap()
            check(invalid4OctetSequence3.length() == 3)
            val invalid4OctetSequence4 = String.newFromUtf8(scope, listOf(0xf0, 0x28, 0x8c, 0x28), NewStringType.Normal)
            check(invalid4OctetSequence4 != null)
            val invalid4OctetSequence5 = invalid4OctetSequence4.unwrap()
            check(invalid4OctetSequence5.length() == 4)
            val valid5OctetSequence = String.newFromUtf8(scope, listOf(0xf8, 0xa1, 0xa1, 0xa1, 0xa1), NewStringType.Normal)
            check(valid5OctetSequence != null)
            val invalid4OctetSequence6 = valid5OctetSequence.unwrap()
            check(invalid4OctetSequence6.length() == 5)
            val valid6OctetSequence = String.newFromUtf8(scope, listOf(0xfc, 0xa1, 0xa1, 0xa1, 0xa1, 0xa1), NewStringType.Normal)
            check(valid6OctetSequence != null)
            val invalid4OctetSequence7 = valid6OctetSequence.unwrap()
            check(invalid4OctetSequence7.length() == 6)
        }
        run {
            scope(scope, isolate)
            val s = "Lorem ipsum dolor sit amet. Qui inventore debitis et voluptas cupiditate qui recusandae molestias et ullam possimus"
            val oneByte = String.newFromOneByte(scope, s.encodeToByteArray().map { it.toUByte() }, NewStringType.Normal).unwrap()
            // Does not fit
            val buffer2 = run { val repeatElem1 = MaybeUninit.uninit(PrimitiveLayouts.U8); MutableList(10) { repeatElem1 } }
            val cow = oneByte.toRustCowLossy(scope, buffer2)
            check(when (cow) {
                is Cow.Owned<*, *> -> true
                else -> false
            })
            check(s == cow)
            // Fits
            val buffer3 = run { val repeatElem2 = MaybeUninit.uninit(PrimitiveLayouts.U8); MutableList(1000) { repeatElem2 } }
            val cow1 = oneByte.toRustCowLossy(scope, buffer3)
            check(when (cow1) {
                is Cow.Borrowed<*, *> -> true
                else -> false
            })
            check(s == cow1)
            val s1 = "🦕 Lorem ipsum dolor sit amet. Qui inventore debitis et voluptas cupiditate qui recusandae molestias et ullam possimus"
            val twoBytes = String.newFromUtf8(scope, s1.encodeToByteArray().map { it.toUByte() }, NewStringType.Normal).unwrap()
            // Does not fit
            val buffer4 = run { val repeatElem3 = MaybeUninit.uninit(PrimitiveLayouts.U8); MutableList(10) { repeatElem3 } }
            val cow2 = twoBytes.toRustCowLossy(scope, buffer4)
            check(when (cow2) {
                is Cow.Owned<*, *> -> true
                else -> false
            })
            check(s1 == cow2)
            // Fits
            val buffer5 = run { val repeatElem4 = MaybeUninit.uninit(PrimitiveLayouts.U8); MutableList(1000) { repeatElem4 } }
            val cow3 = twoBytes.toRustCowLossy(scope, buffer5)
            check(when (cow3) {
                is Cow.Borrowed<*, *> -> true
                else -> false
            })
            check(s1 == cow3)
        }
    }

    @kotlin.test.Test
    public fun escapableHandleScope() {
        val isolate = Isolate.new(Unit)
        run {
            scope(handleScope, isolate)
            val context = Context.new(handleScope, Unit)
            val contextScope = ContextScope.new(handleScope, context)
            // After dropping EscapableHandleScope, we should be able to
            // read escaped values.
            val number1 = run {
                val escapableScope = pin(EscapableHandleScope.new(contextScope))
                val escapableScope1 = escapableScope.init()
                val number = Number.new(escapableScope1, 78.9)
                escapableScope1.escape(number)
            }
            check(number1.value() == 78.9)
            val string1 = run {
                val escapableScope2 = pin(EscapableHandleScope.new(contextScope))
                val escapableScope3 = escapableScope2.init()
                val string = String.new(escapableScope3, "Hello 🦕 world!").unwrap()
                escapableScope3.escape(string)
            }
            check("Hello 🦕 world!" == string1.toRustStringLossy(contextScope))
            val string3 = run {
                val escapableScope4 = pin(EscapableHandleScope.new(contextScope))
                val escapableScope5 = escapableScope4.init()
                val nestedStrVal = run {
                    val nestedEscapableScope = pin(EscapableHandleScope.new(escapableScope5))
                    val nestedEscapableScope1 = nestedEscapableScope.init()
                    val string2 = String.new(nestedEscapableScope1, "Hello 🦕 world!").unwrap()
                    nestedEscapableScope1.escape(string2)
                }
                escapableScope5.escape(nestedStrVal)
            }
            check("Hello 🦕 world!" == string3.toRustStringLossy(contextScope))
        }
    }

    @kotlin.test.Test
    public fun escapableHandleScopeCanEscapeOnlyOnce() {
        val panic = kotlin.test.assertFails(block = fun() {
            val isolate = Isolate.new(Unit)
            scope(scope1, isolate)
            val context = Context.new(scope1, Unit)
            val scope1 = ContextScope.new(scope1, context)
            val scope = pin(EscapableHandleScope.new(scope1))
            val scope1 = scope.init()
            val local1 = Integer.new(scope1, -123)
            val escaped1 = scope1.escape(local1)
            check(escaped1 == local1)
            val local2 = Integer.new(scope1, 456)
            val escaped2 = scope1.escape(local2)
            check(escaped2 == local2)
        })
        kotlin.test.assertTrue(panic.message?.contains("EscapableHandleScope::escape() called twice") == true)
    }

    @kotlin.test.Test
    public fun contextScope() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context1 = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context1)
        check(scope.getCurrentContext() == context1)
        check(scope.getEnteredOrMicrotaskContext() == context1)
        run {
            val context2 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context2)
            check(scope1.getCurrentContext() == context2)
            check(scope1.getEnteredOrMicrotaskContext() == context2)
        }
        check(scope.getCurrentContext() == context1)
        check(scope.getEnteredOrMicrotaskContext() == context1)
    }

    @kotlin.test.Test
    public fun microtasks() {
        val isolate = Isolate.new(Unit)
        check(isolate.getMicrotasksPolicy() == MicrotasksPolicy.Auto)
        isolate.setMicrotasksPolicy(MicrotasksPolicy.Explicit)
        check(isolate.getMicrotasksPolicy() == MicrotasksPolicy.Explicit)
        isolate.performMicrotaskCheckpoint()
        run {
            val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val function =
                Function.new(scope, {
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }).unwrap()
            scope.enqueueMicrotask(function)
            // Flushes the microtasks queue unless the policy is set to explicit.
            eval(scope, "").unwrap()
            check(CALL_COUNT.load(Ordering.SeqCst) == 0)
            scope.performMicrotaskCheckpoint()
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
            scope.setMicrotasksPolicy(MicrotasksPolicy.Auto)
            check(scope.getMicrotasksPolicy() == MicrotasksPolicy.Auto)
            scope.enqueueMicrotask(function)
            eval(scope, "").unwrap()
            check(CALL_COUNT.load(Ordering.SeqCst) == 2)
        }
    }

    @kotlin.test.Test
    public fun isolateDropOrder() {
        val panic = kotlin.test.assertFails(block = fun() {
            val isolate1 = Isolate.new(Unit)
            val isolate2 = Isolate.new(Unit)
            (isolate1).let { }
            (isolate2).let { }
        })
        kotlin.test.assertTrue(panic.message?.contains("v8::OwnedIsolate instances must be dropped in the reverse order of creation. They are entered upon creation and exited upon being dropped.") == true)
    }

    @kotlin.test.Test
    public fun handlesFromIsolate() {
        val isolate = Isolate.new(Unit)
        nullVal(isolate)
        undefined(isolate)
        Boolean.new(isolate, true)
    }

    @kotlin.test.Test
    public fun dataView() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val ab = ArrayBuffer.new(scope, 42)
            val dv = DataView.new(scope, ab, 0, 42)
            check(dv.isDataView())
        }
    }

    @kotlin.test.Test
    public fun arrayBuffer() {
        val isolate = Isolate.new(Unit)
        run {
            // SAFETY: Manually deallocating memory once V8 calls the
            // deleter callback.
            fun backingStoreDeleterCallback(data: MutPtr, byteLength: Int, deleterData: MutPtr) {
                val slice = linearSliceView(ConstPtr(data.rawAddress, data.rawMeta), byteLength.toInt(), PrimitiveLayouts.U8)
                check(slice == listOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9))
                check(byteLength == 10)
                check(deleterData == MutPtr(0L))
                val layout = Layout.new<UByteArray>(typeLayoutT = PrimitiveArrayLayouts.uByteArray((10).toInt()))
                dealloc(MutPtr(data.rawAddress, data.rawMeta), layout)
            }
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val ab = ArrayBuffer.new(scope, 42)
            check(42 == ab.byteLength())
            check(!ab.wasDetached())
            check(ab.isDetachable())
            check(ab.detach(null).unwrap())
            check(0 == ab.byteLength())
            check(ab.wasDetached())
            check(ab.detach(null).unwrap())
            // Calling it twice should be a no-op.
            // detecting if it was detached on a zero-length ArrayBuffer should work
            val emptyAb = ArrayBuffer.new(scope, 0)
            check(!emptyAb.wasDetached())
            check(emptyAb.detach(null).unwrap())
            check(emptyAb.wasDetached())
            val bs = ArrayBuffer.newBackingStore(scope, 84)
            check(84 == bs.byteLength())
            check(!bs.isShared())
            // SAFETY: Manually allocating memory so that it will be only
            // deleted when V8 calls deleter callback.
            val data =
                run {
                    val layout = Layout.new<UByteArray>(typeLayoutT = PrimitiveArrayLayouts.uByteArray((10).toInt()))
                    val ptr = alloc(layout)
                    (mutPtrFromRustCast(ptr)).write(listOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9), PrimitiveArrayLayouts.uByteArray((10).toInt()))
                    mutPtrFromRustCast(ptr)
                }
            val uniqueBs = ArrayBuffer.newBackingStoreFromPtr(data, 10, ::backingStoreDeleterCallback, MutPtr(0L))
            check(10 == uniqueBs.byteLength())
            check(!uniqueBs.isShared())
            check(uniqueBs[0].get() == 0)
            check(uniqueBs[9].get() == 9)
            // From Holder<[u8]>
            val data1: List<UByte> = mutableListOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9).intoBoxedSlice()
            val uniqueBs1 = ArrayBuffer.newBackingStoreFromBoxedSlice(data1)
            check(10 == uniqueBs1.byteLength())
            check(!uniqueBs1.isShared())
            check(uniqueBs1[0].get() == 0)
            check(uniqueBs1[9].get() == 9)
            val sharedBs1 = uniqueBs1.makeShared()
            check(10 == sharedBs1.byteLength())
            check(!sharedBs1.isShared())
            check(sharedBs1[0].get() == 0)
            check(sharedBs1[9].get() == 9)
            val ab1 = ArrayBuffer.withBackingStore(scope, sharedBs1)
            val sharedBs2 = ab1.getBackingStore()
            check(10 == sharedBs2.byteLength())
            check(sharedBs2[0].get() == 0)
            check(sharedBs2[9].get() == 9)
            // From Vec<u8>
            val data2 = mutableListOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)
            val uniqueBs2 = ArrayBuffer.newBackingStoreFromVec(data2)
            check(10 == uniqueBs2.byteLength())
            check(!uniqueBs2.isShared())
            check(uniqueBs2[0].get() == 0)
            check(uniqueBs2[9].get() == 9)
            val sharedBs11 = uniqueBs2.makeShared()
            check(10 == sharedBs11.byteLength())
            check(!sharedBs11.isShared())
            check(sharedBs11[0].get() == 0)
            check(sharedBs11[9].get() == 9)
            val ab2 = ArrayBuffer.withBackingStore(scope, sharedBs11)
            val sharedBs21 = ab2.getBackingStore()
            check(10 == sharedBs21.byteLength())
            check(sharedBs21[0].get() == 0)
            check(sharedBs21[9].get() == 9)
            // Empty
            val ab3 = ArrayBuffer.new(scope, 0)
            check(0 == ab3.byteLength())
            check(!ab3.getBackingStore().isShared())
            // Empty but from vec
            val ab4 = ArrayBuffer.withBackingStore(scope, ArrayBuffer.newBackingStoreFromBytes(mutableListOf()).makeShared())
            check(0 == ab4.byteLength())
            check(!ab4.getBackingStore().isShared())
            // Empty but from vec with a huge capacity
            val v: List<UByte> = ArrayList(10000000)
            v.addAll(listOf(1, 2, 3, 4))
            val ab5 = ArrayBuffer.withBackingStore(scope, ArrayBuffer.newBackingStoreFromBytes(v).makeShared())
            // Allocate a completely unused buffer overtop of the old allocation
            val v2: List<UByte> = ArrayList(10000000)
            v2.addAll(listOf(10, 20, 30, 40))
            // Make sure the the arraybuffer didn't get stomped
            check(4 == ab5.byteLength())
            check(1 == ab5.getBackingStore()[0].get())
            check(2 == ab5.getBackingStore()[1].get())
            check(3 == ab5.getBackingStore()[2].get())
            check(4 == ab5.getBackingStore()[3].get())
            check(!ab5.getBackingStore().isShared())
            (v2).let { }
            // From a bytes.BytesMut
            val data3 = BytesMut.new()
            data3.extendFromSlice(List(16) { 100 })
            data3[0] = 1
            val uniqueBs3 = ArrayBuffer.newBackingStoreFromBytes(data3)
            check(uniqueBs3.first()!!.get() == 1)
            check(uniqueBs3.get(15)!!.get() == 100)
            val ab6 = ArrayBuffer.withBackingStore(scope, uniqueBs3.makeShared())
            check(ab6.byteLength() == 16)
            check(ab6.getBackingStore().first()!!.get() == 1)
        }
    }

    @kotlin.test.Test
    public fun backingStoreSegfault() {
        val arrayBufferAllocator = newDefaultAllocator().makeShared()
        val sharedBs1 = run {
            arrayBufferAllocator.assertUseCountEq(1)
            val params = Isolate.createParams().arrayBufferAllocator(arrayBufferAllocator.clone())
            arrayBufferAllocator.assertUseCountEq(2)
            val isolate = Isolate.new(params)
            arrayBufferAllocator.assertUseCountEq(2)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val ab = ArrayBuffer.new(scope, 10)
            val sharedBs = ab.getBackingStore()
            arrayBufferAllocator.assertUseCountEq(3)
            sharedBs
        }
        sharedBs1.assertUseCountEq(1)
        arrayBufferAllocator.assertUseCountEq(2)
        (arrayBufferAllocator).let { }
        (sharedBs1).let { }
        // Error occurred here.
    }

    @kotlin.test.Test
    public fun sharedArrayBufferAllocator() {
        // v8 sandbox requires Platform to be initialized even for default allocator
        val alloc1 = newDefaultAllocator().makeShared()
        alloc1.assertUseCountEq(1)
        val alloc2 = alloc1.clone()
        alloc1.assertUseCountEq(2)
        alloc2.assertUseCountEq(2)
        val alloc21 = SharedPtr.from(alloc2)
        alloc1.assertUseCountEq(2)
        alloc21.assertUseCountEq(2)
        (alloc1).let { }
        alloc21.assertUseCountEq(1)
        alloc21.take()
        alloc21.assertUseCountEq(0)
    }

    @kotlin.test.Test
    public fun arrayBufferWithSharedBackingStore() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val ab1 = ArrayBuffer.new(scope, 42)
            check(42 == ab1.byteLength())
            val bs1 = ab1.getBackingStore()
            check(ab1.byteLength() == bs1.byteLength())
            bs1.assertUseCountEq(2)
            val bs2 = ab1.getBackingStore()
            check(ab1.byteLength() == bs2.byteLength())
            bs1.assertUseCountEq(3)
            bs2.assertUseCountEq(3)
            val bs3 = ab1.getBackingStore()
            check(ab1.byteLength() == bs3.byteLength())
            bs1.assertUseCountEq(4)
            bs2.assertUseCountEq(4)
            bs3.assertUseCountEq(4)
            (bs2).let { }
            bs1.assertUseCountEq(3)
            bs3.assertUseCountEq(3)
            (bs1).let { }
            bs3.assertUseCountEq(2)
            val ab2 = ArrayBuffer.withBackingStore(scope, bs3)
            check(ab1.byteLength() == ab2.byteLength())
            bs3.assertUseCountEq(3)
            val bs4 = ab2.getBackingStore()
            check(ab1.byteLength() == bs4.byteLength())
            bs3.assertUseCountEq(4)
            bs4.assertUseCountEq(4)
            val bs5 = bs4.clone()
            bs3.assertUseCountEq(5)
            bs4.assertUseCountEq(5)
            bs5.assertUseCountEq(5)
            (bs3).let { }
            bs4.assertUseCountEq(4)
            bs5.assertUseCountEq(4)
            (bs4).let { }
            bs5.assertUseCountEq(3)
        }
    }

    @kotlin.test.Test
    public fun derefEmptyBackingStore() {
        // Test that the slice that results from derefing a backing store is not
        // backed by a null pointer, since that would be UB.
        val isolate = Isolate.new(Unit)
        val backingStore = ArrayBuffer.newBackingStore(isolate, 0)
        val slice: List<Cell<UByte>> = backingStore
        check(!slice.asPtr().isNull())
    }

    @kotlin.test.Test
    public fun tryCatch() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            run {
                // Error thrown - should be caught.
                tcScope(tc, scope)
                val result = eval(tc, "throw new Error('foo')")
                check(result == null)
                check(tc.hasCaught())
                check(tc.exception() != null)
                check(tc.stackTrace() != null)
                check(tc.message() != null)
                check(tc.message().unwrap().get(tc).toRustStringLossy(tc) == "Uncaught Error: foo")
            }
            run {
                // No error thrown.
                tcScope(tc, scope)
                val result1 = eval(tc, "1 + 1")
                check(result1 != null)
                check(!tc.hasCaught())
                check(tc.exception() == null)
                check(tc.stackTrace() == null)
                check(tc.message() == null)
                check(tc.rethrow() == null)
            }
            run {
                // Rethrow and reset.
                tcScope(tc1, scope)
                run {
                    tcScope(tc2, tc1)
                    eval(tc2, "throw 'bar'")
                    check(tc2.hasCaught())
                    check(tc2.rethrow() != null)
                    tc2.reset()
                    // Reset does not clear exception on rethrow.
                    // https://chromium-review.googlesource.com/c/v8/v8/+/5050065
                    check(tc2.hasCaught())
                }
                check(tc1.hasCaught())
            }
        }
    }

    @kotlin.test.Test
    public fun tryCatchCaughtLifetime() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val (caughtExc1, caughtMsg1) = run {
            tcScope(tc, scope)
            // Throw exception.
            val msg = String.new(tc, "DANG!").unwrap()
            val exc = Exception.typeError(tc, msg)
            tc.throwException(exc)
            // Catch exception.
            val caughtExc = tc.exception().unwrap()
            val caughtMsg = tc.message().unwrap()
            // Move `caughtExc` and `caughtMsg` out of the extent of the TryCatch,
            // but still within the extent of the enclosing HandleScope.
            Pair(caughtExc, caughtMsg)
        }
        // This should not crash.
        check(caughtExc1.toRustStringLossy(scope).contains("DANG"))
        check(caughtMsg1.get(scope).toRustStringLossy(scope).contains("DANG"))
    }

    @kotlin.test.Test
    public fun throwException() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            run {
                tcScope(tc, scope)
                val exception = String.new(tc, "boom").unwrap()
                tc.throwException(exception.into())
                check(tc.hasCaught())
                check(tc.exception().unwrap().strictEquals(String.new(tc, "boom").unwrap().into()))
            }
        }
    }

    @kotlin.test.Test
    public fun isolateTerminationMethods() {
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        fun callback(isolate: UnsafeRawIsolatePtr, data: MutPtr) {
            check(data == MutPtr(0L))
            CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
        }
        val isolate = Isolate.new(Unit)
        val handle = isolate.threadSafeHandle()
        (isolate).let { }
        check(!handle.terminateExecution())
        check(!handle.cancelTerminateExecution())
        check(!handle.isExecutionTerminating())
        check(!handle.requestInterrupt(::callback, MutPtr(0L)))
        check(CALL_COUNT.load(Ordering.SeqCst) == 0)
    }

    @kotlin.test.Test
    public fun threadSafeHandleDropAfterIsolate() {
        // Check that handle is Send and Sync.
        fun <S> f(arg0: S) {}
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        fun callback(isolate: UnsafeRawIsolatePtr, data: MutPtr) {
            check(data == MutPtr(0L))
            CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
        }
        val isolate = Isolate.new(Unit)
        val handle = isolate.threadSafeHandle()
        // We can call it twice.
        val handle = isolate.threadSafeHandle()
        f(handle)
        // All methods on IsolateHandle should return false after the isolate is
        // dropped.
        (isolate).let { }
        check(!handle.terminateExecution())
        check(!handle.cancelTerminateExecution())
        check(!handle.isExecutionTerminating())
        check(!handle.requestInterrupt(::callback, MutPtr(0L)))
        check(CALL_COUNT.load(Ordering.SeqCst) == 0)
    }

    // QEMU doesn't like when we spawn threads
    // This works just fine on real hardware
    @kotlin.test.Test
    public fun terminateExecution() {
        val isolate = Isolate.new(Unit)
        val (tx, rx) = channel<Boolean>()
        val handle = isolate.threadSafeHandle()
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val t =
            spawn({
                // allow deno to boot and run
                sleep(Duration.fromMillis(300))
                handle.terminateExecution()
                // allow shutdown
                sleep(Duration.fromMillis(200))
                // unless reported otherwise the test should fail after this point
                tx.send(false).ok()
            })
        // Run an infinite loop, which should be terminated.
        val source = String.new(scope, "for(;;) {}").unwrap()
        val r = Script.compile(scope, source, null)
        val script = r.unwrap()
        val result = script.run(scope)
        check(result == null)
        // Note assertEq(e.toString(), "Uncaught Error: execution terminated")
        val msg = rx.recv().expect("execution should be terminated")
        check(!msg)
        // Make sure the isolate unusable again.
        eval(scope, "1+1").expect("execution should be possible again")
        t.join().expect("join t")
    }

    // Note(ry) This test should use threads
    @kotlin.test.Test
    public fun requestInterruptSmallScripts() {
        val isolate = Isolate.new(Unit)
        val handle = isolate.threadSafeHandle()
        run {
            val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
            fun callback(isolate1: UnsafeRawIsolatePtr, data: MutPtr) {
                val isolate2 = Isolate.refFromRawIsolatePtr(isolate1)
                check(isolate2.getSlot<String>() == "hello".into())
                check(data == MutPtr(0L))
                CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
            }
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            scope.setSlot<String>("hello".into())
            handle.requestInterrupt(::callback, MutPtr(0L))
            eval(scope, "(function(x){return x;})(1);")
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
        }
    }

    @kotlin.test.Test
    public fun addMessageListener() {
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        val SOURCE: String = "throw 'foo'"
        fun checkMessage0(message: Local<Message>, exception: Local<Value>) {
            val scope = pin(CallbackScope.new(message))
            val scope1 = scope.init()
            scope(scope1, scope1)
            val messageStr = message.get(scope1)
            check(messageStr.toRustStringLossy(scope1) == "Uncaught foo")
            check(1 == message.getLineNumber(scope1))
            check(message.getScriptResourceName(scope1) != null)
            check(message.getSourceLine(scope1) != null)
            check(message.getStartPosition() == 0)
            check(message.getEndPosition() == 1)
            check(message.getWasmFunctionIndex() == -1)
            check(message.errorLevel() >= 0)
            check(message.getStartColumn() == 0)
            check(message.getEndColumn() == 1)
            check(!message.isSharedCrossOrigin())
            check(!message.isOpaque())
            val stackTrace = message.getStackTrace(scope1).unwrap()
            check(1 == stackTrace.getFrameCount())
            val frame = stackTrace.getFrame(scope1, 0).unwrap()
            check(1 == frame.getLineNumber())
            check(1 == frame.getColumn())
            // Note: V8 flags like --exposeExternalizeString and --exposeGc install
            // scripts of their own and therefore affect the script id that we get.
            check(4 == frame.getScriptId())
            check(frame.getScriptName(scope1) == null)
            check(frame.getScriptNameOrSourceUrl(scope1) == null)
            check(frame.getScriptSource(scope1).unwrap() == String.new(scope1, SOURCE).unwrap())
            check(frame.getScriptSourceMappingUrl(scope1) == null)
            check(frame.getFunctionName(scope1) == null)
            check(!frame.isEval())
            check(!frame.isConstructor())
            check(!frame.isWasm())
            check(frame.isUserJavascript())
            CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
        }
        val isolate = Isolate.new(Unit)
        isolate.setCaptureStackTraceForUncaughtExceptions(true, 32)
        isolate.addMessageListener(::checkMessage0)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, SOURCE).unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            check(script.run(scope) == null)
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
        }
    }

    @kotlin.test.Test
    public fun setHostInitializeImportMetaObjectCallback() {
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        fun callback(context: Local<Context>, module: Local<Module>, meta: Local<Object>) {
            CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
            callbackScope(scope, context)
            scope(scope, scope)
            val key = String.new(scope, "foo").unwrap()
            val value = String.new(scope, "bar").unwrap()
            meta.createDataProperty(scope, key.into(), value.into())
        }
        val isolate = Isolate.new(Unit)
        isolate.setHostInitializeImportMetaObjectCallback(::callback)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = mockSource(scope, "google.com", "if (import.meta.foo != 'bar') throw 'bad'")
            val module = compileModule(scope, source).unwrap()
            val result = module.instantiateModule(scope, ::unexpectedModuleResolveCallback)
            check(result != null)
            module.evaluate(scope).unwrap()
            check(ModuleStatus.Evaluated == module.getStatus())
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
        }
    }

    @kotlin.test.Test
    public fun scriptCompileAndRun() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "'Hello ' + 13 + 'th planet'").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            source.toRustStringLossy(scope)
            val result = script.run(scope).unwrap()
            check(result.toRustStringLossy(scope) == "Hello 13th planet")
        }
    }

    @kotlin.test.Test
    public fun scriptOrigin() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "1+2").unwrap()
            source.toRustStringLossy(scope)
        }
    }

    @kotlin.test.Test
    public fun getVersion() {
        check(V8.getVersion() == VERSION_STRING)
        check(V8.getVersion().len() > 3)
    }

    @kotlin.test.Test
    public fun setFlagsFromCommandLine() {
        val r = V8.setFlagsFromCommandLine(mutableListOf("binaryname".toString(), "--log-colour".toString(), "--should-be-ignored".toString()))
        check(r == mutableListOf("binaryname".toString(), "--should-be-ignored".toString()))
    }

    @kotlin.test.Test
    public fun inspectorStringView() {
        val chars = "Hello world!".encodeToByteArray()
        val view = StringView.from(chars)
        check(chars.size == view.intoIter().len())
        check(chars.size == view.len())
        for ((c1, c2) in (chars.iter().copied().map(UShort::from).zip(view))) {
            check(c1 == c2)
        }
    }

    @kotlin.test.Test
    public fun inspectorStringBuffer() {
        val chars = "Hello Venus!".encodeToByteArray()
        var buf = run {
            val srcView = StringView.from(chars)
            StringBuffer.create(srcView)
        }
        val view = buf.asMut().unwrap().string()
        check(chars.size == view.intoIter().len())
        check(chars.size == view.len())
        for ((c1, c2) in (chars.iter().copied().map(UShort::from).zip(view))) {
            check(c1 == c2)
        }
    }

    @kotlin.test.Test
    public fun testPrimitives() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val nullVal = nullVal(scope)
            check(!nullVal.isUndefined())
            check(nullVal.isNull())
            check(nullVal.isNullOrUndefined())
            val undefined = undefined(scope)
            check(undefined.isUndefined())
            check(!undefined.isNull())
            check(undefined.isNullOrUndefined())
            val trueVal = Boolean.new(scope, true)
            check(trueVal.isTrue())
            check(!trueVal.isUndefined())
            check(!trueVal.isNull())
            check(!trueVal.isNullOrUndefined())
            val falseVal = Boolean.new(scope, false)
            check(falseVal.isFalse())
            check(!falseVal.isUndefined())
            check(!falseVal.isNull())
            check(!falseVal.isNullOrUndefined())
        }
    }

    @kotlin.test.Test
    public fun exception() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val msgIn = String.new(scope, "This is a test error").unwrap()
        val exception = Exception.error(scope, msgIn)
        val exception = Exception.typeError(scope, msgIn)
        val actualMsgOut = Exception.createMessage(scope, exception).get(scope)
        val expectedMsgOut = String.new(scope, "Uncaught TypeError: This is a test error").unwrap()
        check(actualMsgOut.strictEquals(expectedMsgOut.into()))
        check(Exception.getStackTrace(scope, exception) == null)
        check(Exception.captureStackTrace(scope.getCurrentContext(), exception.tryInto().unwrap()) != null)
    }

    @kotlin.test.Test
    public fun createMessageArgumentLifetimes() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val createMessage =
                Function.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                    val message = Exception.createMessage(scope1, args.get(0))
                    val messageStr = message.get(scope1)
                    rv.set(messageStr.into())
                }).unwrap()
            val receiver = context.global(scope)
            val messageStr = String.new(scope, "mishap").unwrap()
            val exception = Exception.typeError(scope, messageStr)
            val actual = createMessage.call(scope, receiver.into(), listOf(exception)).unwrap()
            val expected = String.new(scope, "Uncaught TypeError: mishap").unwrap()
            check(actual.strictEquals(expected.into()))
        }
    }

    @kotlin.test.Test
    public fun json() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val jsonString = String.new(scope, "{\"a\": 1, \"b\": 2}").unwrap()
            val maybeValue = parse(scope, jsonString)
            check(maybeValue != null)
            val value = maybeValue.unwrap()
            val maybeStringified = stringify(scope, value)
            check(maybeStringified != null)
            val stringified = maybeStringified.unwrap()
            val rustStr = stringified.toRustStringLossy(scope)
            check("{\"a\":1,\"b\":2}".toString() == rustStr)
        }
    }

    @kotlin.test.Test
    public fun noInternalField() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val obj = Object.new(scope)
            val value = Integer.new(scope, 42).into()
            check(0 == obj.internalFieldCount())
            for (index in listOf(0, 1, 1337)) {
                check(obj.getInternalField(scope, index) == null)
                check(!obj.setInternalField(index, value))
                check(obj.getInternalField(scope, index) == null)
            }
        }
    }

    @kotlin.test.Test
    public fun objectTemplate() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val objectTempl = ObjectTemplate.new(scope)
            val functionTempl = FunctionTemplate.new(scope, ::fortytwoCallback)
            val name = String.new(scope, "f").unwrap()
            val attr = PropertyAttribute.READ_ONLY or PropertyAttribute.DONT_ENUM or PropertyAttribute.DONT_DELETE
            objectTempl.setInternalFieldCount(1)
            objectTempl.setWithAttr(name.into(), functionTempl.into(), attr)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val obj = objectTempl.newInstance(scope).unwrap()
            check(!obj.isNullOrUndefined())
            check(1 == obj.internalFieldCount())
            val data = obj.getInternalField(scope, 0).unwrap()
            check(data.isValue())
            val value: Local<Value> = data.tryInto().unwrap()
            check(value.isUndefined())
            val fortytwo: Local<Value> = Integer.new(scope, 42).into()
            check(obj.setInternalField(0, fortytwo.into()))
            val data1 = obj.getInternalField(scope, 0).unwrap()
            check(data1.isValue())
            val value1: Local<Value> = data1.tryInto().unwrap()
            check(value1.sameValue(fortytwo))
            val name1 = String.new(scope, "g").unwrap()
            context.global(scope).defineOwnProperty(scope, name1.into(), obj.into(), PropertyAttribute.DONT_ENUM)
            val source = "\n      {\n        const d = Object.getOwnPropertyDescriptor(globalThis, \"g\");\n        [d.configurable, d.enumerable, d.writable].toString()\n      }\n    "
            val actual = eval(scope, source).unwrap()
            val expected = String.new(scope, "true,false,true").unwrap()
            check(expected.strictEquals(actual))
            val actual1 = eval(scope, "g.f()").unwrap()
            val expected1 = Integer.new(scope, 42)
            check(expected1.strictEquals(actual1))
            val source1 = "\n      {\n        const d = Object.getOwnPropertyDescriptor(g, \"f\");\n        [d.configurable, d.enumerable, d.writable].toString()\n      }\n    "
            val actual2 = eval(scope, source1).unwrap()
            val expected2 = String.new(scope, "false,false,false").unwrap()
            check(expected2.strictEquals(actual2))
        }
    }

    @kotlin.test.Test
    public fun objectTemplateFromFunctionTemplate() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val functionTempl = FunctionTemplate.new(scope, ::fortytwoCallback)
            val expectedClassName = String.new(scope, "fortytwo").unwrap()
            functionTempl.setClassName(expectedClassName)
            val objectTempl = ObjectTemplate.newFromTemplate(scope, functionTempl)
            check(0 == objectTempl.internalFieldCount())
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val obj = objectTempl.newInstance(scope).unwrap()
            check(!obj.isNullOrUndefined())
            val name = String.new(scope, "g").unwrap()
            context.global(scope).set(scope, name.into(), obj.into())
            val actualClassName = eval(scope, "g.constructor.name").unwrap()
            check(expectedClassName.strictEquals(actualClassName))
        }
    }

    @kotlin.test.Test
    public fun objectTemplateImmutableProto() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val objectTempl = ObjectTemplate.new(scope)
            objectTempl.setImmutableProto()
            val context = Context.new(scope, Unit.copy(globalTemplate = objectTempl))
            val scope = ContextScope.new(scope, context)
            val source = "\n      {\n        let r = 0;\n\n        try {\n          Object.setPrototypeOf(globalThis, {});\n        } catch {\n          r = 42;\n        }\n\n        String(r);\n      }\n    "
            val actual = eval(scope, source).unwrap()
            val expected = String.new(scope, "42").unwrap()
            check(actual == expected)
        }
    }

    @kotlin.test.Test
    public fun functionTemplateSignature() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val templ0 = FunctionTemplate.new(scope, ::fortytwoCallback)
            val signature = Signature.new(scope, templ0)
            val templ1 = FunctionTemplate.builder(::fortytwoCallback).signature(signature).build(scope)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            tcScope(scope, scope)
            val global = context.global(scope)
            val name = String.new(scope, "C").unwrap()
            val value = templ0.getFunction(scope).unwrap()
            global.set(scope, name.into(), value.into()).unwrap()
            val name1 = String.new(scope, "f").unwrap()
            val value1 = templ1.getFunction(scope).unwrap()
            global.set(scope, name1.into(), value1.into()).unwrap()
            check(eval(scope, "f.call(new C)") != null)
            check(eval(scope, "f.call(new Object)") == null)
            check(scope.hasCaught())
            check(scope.exception().unwrap().toRustStringLossy(scope).contains("Illegal invocation"))
        }
    }

    @kotlin.test.Test
    public fun functionTemplatePrototype() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            tcScope(scope, scope)
            val functionTempl = FunctionTemplate.new(scope, ::fortytwoCallback)
            val prototypeTempl = functionTempl.prototypeTemplate(scope)
            val amountName = String.new(scope, "amount").unwrap()
            val value = Number.new(scope, 1.0)
            val secondValue = Number.new(scope, 2.0)
            val thirdValue = Number.new(scope, 3.0)
            prototypeTempl.set(amountName.into(), value.into())
            val function = functionTempl.getFunction(scope).unwrap()
            function.newInstance(scope, listOf())
            val object1 = function.newInstance(scope, listOf()).unwrap()
            check(!object1.isNullOrUndefined())
            val name = String.new(scope, "ob1").unwrap()
            context.global(scope).set(scope, name.into(), object1.into())
            val actualAmount = eval(scope, "ob1.amount").unwrap().toNumber(scope).unwrap()
            dbg("{}", actualAmount.numberValue(scope).unwrap())
            check(value.eq(actualAmount))
            val object2 = function.newInstance(scope, listOf()).unwrap()
            check(!object2.isNullOrUndefined())
            val name1 = String.new(scope, "ob2").unwrap()
            context.global(scope).set(scope, name1.into(), object2.into())
            val actualAmount1 = eval(scope, "ob2.amount").unwrap().toNumber(scope).unwrap()
            dbg("{}", actualAmount1.numberValue(scope).unwrap())
            check(value.eq(actualAmount1))
            eval(scope, "ob1.amount = 2").unwrap()
            val actualAmount2 = eval(scope, "ob1.amount").unwrap().toNumber(scope).unwrap()
            dbg("{}", actualAmount2.numberValue(scope).unwrap())
            check(secondValue.eq(actualAmount2))
            // We need to get the prototype of the object to change it, it is not the same object as the prototype template!
            object2.getPrototype(scope).unwrap().toObject(scope).unwrap().set(scope, amountName.into(), thirdValue.into())
            val actualAmount3 = eval(scope, "ob1.amount").unwrap().toNumber(scope).unwrap()
            dbg("{}", actualAmount3.numberValue(scope).unwrap())
            check(secondValue.eq(actualAmount3))
            val actualAmount4 = eval(scope, "ob2.amount").unwrap().toNumber(scope).unwrap()
            dbg("{}", actualAmount4.numberValue(scope).unwrap())
            check(thirdValue.eq(actualAmount4))
        }
    }

    @kotlin.test.Test
    public fun functionTemplateIntrinsicDataProperty() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val functionTempl = FunctionTemplate.new(scope, ::fortytwoCallback)
            val propName = String.new(scope, "prototype").unwrap()
            val intrinsicErrorPrototypeInterfaceTemplate = FunctionTemplate.builder(::fortytwoCallback).constructorBehavior(ConstructorBehavior.Throw).build(scope)
            intrinsicErrorPrototypeInterfaceTemplate.setIntrinsicDataProperty(propName.into(), Intrinsic.ErrorPrototype, PropertyAttribute.NONE)
            functionTempl.inherit(intrinsicErrorPrototypeInterfaceTemplate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val function = functionTempl.getFunction(scope).unwrap()
            val object1 = function.newInstance(scope, listOf()).unwrap()
            val errorPrototype = run {
                val message = String.empty(scope)
                Exception.error(scope, message).toObject(scope).unwrap().getPrototype(scope).unwrap()
            }
            val object1Prototype = object1.getPrototype(scope).unwrap()
            val object1PrototypeParent = object1Prototype.toObject(scope).andThen({ o -> o.getPrototype(scope) }).unwrap()
            check(object1PrototypeParent == errorPrototype)
        }
    }

    @kotlin.test.Test
    public fun instanceTemplateWithInternalField() {
        fun constructorCallback(scope: PinScope, args: FunctionCallbackArguments, retval: ReturnValue<Value>) {
            val thisRef = args.thisRef()
            check(args.data().isUndefined())
            check(thisRef.setInternalField(0, Integer.new(scope, 42).into()))
            retval.set(thisRef.into())
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val functionTempl = FunctionTemplate.new(scope, ::constructorCallback)
        val instanceTempl = functionTempl.instanceTemplate(scope)
        instanceTempl.setInternalFieldCount(1)
        val name = String.new(scope, "WithInternalField").unwrap()
        val value = functionTempl.getFunction(scope).unwrap()
        context.global(scope).set(scope, name.into(), value.into())
        val newInstance = eval(scope, "new WithInternalField()").unwrap()
        val internalFieldData = newInstance.toObject(scope).unwrap().getInternalField(scope, 0).unwrap()
        val internalField: Local<Value> = internalFieldData.tryInto().unwrap()
        check(internalField.integerValue(scope).unwrap() == 42)
    }

    @kotlin.test.Test
    public fun objectTemplateSetAccessor() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            fun propertySetter(scope1: PinScope, args: FunctionCallbackArguments, arg2: ReturnValue<Value>) {
                val thisRef = args.thisRef()
                check(args.data().isUndefined())
                val ret = Integer.new(scope1, 69)
                check(thisRef.setInternalField(0, ret.into()))
            }
            val getter =
                { scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val internalField = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                    rv.set(internalField)
                }
            val setter =
                { scope1: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    check(value.isInt32())
                    check(thisRef.setInternalField(0, value.into()))
                }
            val getterWithData =
                { scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val thisRef = args.holder()
                    check(args.data().isString())
                    check(!args.shouldThrowOnError())
                    check(args.data().toRustStringLossy(scope1) == "data")
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val internalField = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                    rv.set(internalField)
                }
            val setterWithData =
                { scope1: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    val thisRef = args.holder()
                    check(args.data().isString())
                    check(!args.shouldThrowOnError())
                    check(args.data().toRustStringLossy(scope1) == "data")
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    check(value.isInt32())
                    check(thisRef.setInternalField(0, value.into()))
                }
            val key = String.new(scope, "key").unwrap()
            val name = String.new(scope, "obj").unwrap()
            // Lone getter
            val templ = ObjectTemplate.new(scope)
            templ.setInternalFieldCount(1)
            templ.setAccessor(key.into(), getter)
            val obj = templ.newInstance(scope).unwrap()
            val int = Integer.new(scope, 42)
            obj.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj.into())
            check(eval(scope, "obj.key").unwrap().strictEquals(int.into()))
            // Getter + setter
            val templ1 = ObjectTemplate.new(scope)
            templ1.setInternalFieldCount(1)
            templ1.setAccessorWithSetter(key.into(), getter, setter)
            val obj1 = templ1.newInstance(scope).unwrap()
            obj1.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj1.into())
            val newInt = Integer.new(scope, 9)
            eval(scope, "obj.key = 9")
            val internalField: Local<Value> = obj1.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField.strictEquals(newInt.into()))
            // Falls back on standard setter
            check(eval(scope, "obj.key2 = null; obj.key2").unwrap().isNull())
            // Getter + setter + data
            val templ2 = ObjectTemplate.new(scope)
            templ2.setInternalFieldCount(1)
            val data = String.new(scope, "data").unwrap()
            templ2.setAccessorWithConfiguration(key.into(), AccessorConfiguration.new(getterWithData).setter(setterWithData).data(data.into()))
            val obj2 = templ2.newInstance(scope).unwrap()
            obj2.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj2.into())
            val newInt1 = Integer.new(scope, 9)
            eval(scope, "obj.key = 9")
            val internalField1: Local<Value> = obj2.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField1.strictEquals(newInt1.into()))
            // Falls back on standard setter
            check(eval(scope, "obj.key2 = null; obj.key2").unwrap().isNull())
            // Accessor property
            val getter1 = FunctionTemplate.new(scope, ::fortytwoCallback)
            val setter1 = FunctionTemplate.new(scope, ::propertySetter)
            val templ3 = ObjectTemplate.new(scope)
            templ3.setInternalFieldCount(1)
            // Getter
            val key1 = String.new(scope, "key1").unwrap()
            templ3.setAccessorProperty(key1.into(), getter1, null, PropertyAttribute.default())
            // Setter
            val key2 = String.new(scope, "key2").unwrap()
            templ3.setAccessorProperty(key2.into(), null, setter1, PropertyAttribute.default())
            val obj3 = templ3.newInstance(scope).unwrap()
            val int1 = Integer.new(scope, 42)
            obj3.setInternalField(0, int1.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj3.into())
            check(eval(scope, "obj.key1").unwrap().strictEquals(int1.into()))
            check(eval(scope, "obj.key2 = 123; obj.key2").unwrap().isUndefined())
        }
    }

    @kotlin.test.Test
    public fun objectTemplateSetNamedPropertyHandler() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val getter =
                closure5@{ scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val fallthroughKey = String.new(scope1, "fallthrough").unwrap()
                    if (key.strictEquals(fallthroughKey.into())) {
                        return@closure5 Intercepted::kNo
                    }
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val internalField = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                    rv.set(internalField)
                    Intercepted::kYes
                }
            val setter =
                closure6@{ scope1: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    val fallthroughKey = String.new(scope1, "fallthrough").unwrap()
                    if (key.strictEquals(fallthroughKey.into())) {
                        return@closure6 Intercepted::kNo
                    }
                    val panicOnGet = String.new(scope1, "panicOnGet").unwrap()
                    if (key.strictEquals(panicOnGet.into())) {
                        return@closure6 Intercepted::kNo
                    }
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    check(value.isInt32())
                    check(thisRef.setInternalField(0, value.into()))
                    rv.setBool(true)
                    Intercepted::kYes
                }
            val query =
                closure7@{ scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Integer> ->
                    val fallthroughKey = String.new(scope1, "fallthrough").unwrap()
                    if (key.strictEquals(fallthroughKey.into())) {
                        return@closure7 Intercepted::kNo
                    }
                    val panicOnGet = String.new(scope1, "panicOnGet").unwrap()
                    if (key.strictEquals(panicOnGet.into())) {
                        return@closure7 Intercepted::kNo
                    }
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    // PropertyAttribute.ReadOnly
                    rv.setInt32(1)
                    val expectedValue = Integer.new(scope1, 42)
                    val internalField: Local<Value> = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                    check(internalField.strictEquals(expectedValue.into()))
                    Intercepted::kYes
                }
            val deleter =
                closure8@{ scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Boolean> ->
                    val fallthroughKey = String.new(scope1, "fallthrough").unwrap()
                    if (key.strictEquals(fallthroughKey.into())) {
                        return@closure8 Intercepted::kNo
                    }
                    val thisRef = args.holder()
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    check(thisRef.setInternalField(0, undefined(scope1).into()))
                    rv.setBool(true)
                    Intercepted::kYes
                }
            val enumerator =
                { scope1: PinScope, args: PropertyCallbackArguments, rv: ReturnValue<Array> ->
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    // Validate is the current object.
                    val expectedValue = Integer.new(scope1, 42)
                    val internalField: Local<Value> = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                    check(internalField.strictEquals(expectedValue.into()))
                    val key: Local<Name> = String.new(scope1, "key").unwrap().into()
                    val result = Array.newWithElements(scope1, listOf(key.into()))
                    rv.set(result)
                }
            val definer =
                closure9@{ scope1: PinScope, key: Local<Name>, desc: PropertyDescriptor, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    val fallthroughKey = String.new(scope1, "fallthrough").unwrap()
                    if (key.strictEquals(fallthroughKey.into())) {
                        return@closure9 Intercepted::kNo
                    }
                    val thisRef = args.holder()
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    check(desc.hasEnumerable())
                    check(desc.hasConfigurable())
                    check(desc.hasWritable())
                    check(desc.hasValue())
                    check(!desc.hasGet())
                    check(!desc.hasSet())
                    check(desc.enumerable())
                    check(desc.configurable())
                    check(desc.writable())
                    val value = desc.value()
                    check(value.isInt32())
                    check(thisRef.setInternalField(0, value.into()))
                    rv.setBool(true)
                    Intercepted::kYes
                }
            val descriptor =
                closure10@{ scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val fallthroughKey = String.new(scope1, "fallthrough").unwrap()
                    if (key.strictEquals(fallthroughKey.into())) {
                        return@closure10 Intercepted::kNo
                    }
                    val thisRef = args.holder()
                    val expectedKey = String.new(scope1, "key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val descriptor = Object.new(scope1)
                    val valueKey = String.new(scope1, "value").unwrap()
                    val data = thisRef.getInternalField(scope1, 0).unwrap()
                    val value = data.tryInto().unwrap()
                    descriptor.set(scope1, valueKey.into(), value)
                    val enumerableKey = String.new(scope1, "enumerable").unwrap()
                    val enumerable = Boolean.new(scope1, true)
                    descriptor.set(scope1, enumerableKey.into(), enumerable.into())
                    val configurableKey = String.new(scope1, "configurable").unwrap()
                    val configurable = Boolean.new(scope1, true)
                    descriptor.set(scope1, configurableKey.into(), configurable.into())
                    val writableKey = String.new(scope1, "writable").unwrap()
                    val writable = Boolean.new(scope1, true)
                    descriptor.set(scope1, writableKey.into(), writable.into())
                    rv.set(descriptor.into())
                    Intercepted::kYes
                }
            val name = String.new(scope, "obj").unwrap()
            // Lone getter
            val templ = ObjectTemplate.new(scope)
            templ.setInternalFieldCount(1)
            templ.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().getter(getter))
            val obj = templ.newInstance(scope).unwrap()
            val int = Integer.new(scope, 42)
            obj.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj.into())
            check(eval(scope, "obj.key").unwrap().strictEquals(int.into()))
            check(eval(scope, "obj.fallthrough").unwrap().isUndefined())
            check(eval(scope, "obj.fallthrough = 'a'; obj.fallthrough").unwrap().isString())
            val internalField: Local<Value> = obj.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField.strictEquals(int.into()))
            // Getter + setter + deleter
            val templ1 = ObjectTemplate.new(scope)
            templ1.setInternalFieldCount(1)
            templ1.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().getter(getter).setter(setter).deleter(deleter))
            val obj1 = templ1.newInstance(scope).unwrap()
            obj1.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj1.into())
            val newInt = Integer.new(scope, 9)
            eval(scope, "obj.key = 9")
            val internalField1: Local<Value> = obj1.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField1.strictEquals(newInt.into()))
            check(eval(scope, "delete obj.key").unwrap().booleanValue(scope))
            val internalField2: Local<Value> = obj1.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField2.isUndefined())
            check(eval(scope, "delete obj.key").unwrap().booleanValue(scope))
            check(eval(scope, "obj.fallthrough = 'a'; obj.fallthrough").unwrap().isString())
            val internalField3: Local<Value> = obj1.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField3.isUndefined())
            check(eval(scope, "delete obj.fallthrough").unwrap().booleanValue(scope))
            check(eval(scope, "obj.fallthrough").unwrap().isUndefined())
            // query descriptor
            val templ2 = ObjectTemplate.new(scope)
            templ2.setInternalFieldCount(1)
            templ2.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().query(query))
            val obj2 = templ2.newInstance(scope).unwrap()
            obj2.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj2.into())
            check(eval(scope, "'key' in obj").unwrap().booleanValue(scope))
            check(!eval(scope, "'fallthrough' in obj").unwrap().booleanValue(scope))
            eval(scope, "obj.fallthrough = 'a'").unwrap()
            check(eval(scope, "'fallthrough' in obj").unwrap().booleanValue(scope))
            // enumerator
            val templ3 = ObjectTemplate.new(scope)
            templ3.setInternalFieldCount(1)
            templ3.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().enumerator(enumerator))
            val obj3 = templ3.newInstance(scope).unwrap()
            obj3.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj3.into())
            val arr = eval(scope, "Object.keys(obj)").unwrap().cast()
            check(arr.length() == 1)
            val index = Integer.new(scope, 0)
            val result = arr.get(scope, index.into())!!
            val expected = String.new(scope, "key").unwrap()
            check(expected.strictEquals(result))
            eval(scope, "obj.fallthrough = 'a'").unwrap()
            val arr1 = eval(scope, "Object.keys(obj)").unwrap().cast()
            check(arr1.length() == 2)
            // definer
            val templ4 = ObjectTemplate.new(scope)
            templ4.setInternalFieldCount(1)
            templ4.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().definer(definer))
            val obj4 = templ4.newInstance(scope).unwrap()
            obj4.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj4.into())
            eval(scope, "Object.defineProperty(obj, 'key', { value: 9, enumerable: true, configurable: true, writable: true })").unwrap()
            val internalField4: Local<Value> = obj4.getInternalField(scope, 0).unwrap().tryInto().unwrap()
            check(internalField4.strictEquals(newInt.into()))
            check(eval(scope, "Object.defineProperty(obj, 'fallthrough', { value: 'a' }); obj.fallthrough").unwrap().isString())
            // descriptor
            val templ5 = ObjectTemplate.new(scope)
            templ5.setInternalFieldCount(1)
            templ5.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().descriptor(descriptor))
            val obj5 = templ5.newInstance(scope).unwrap()
            obj5.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj5.into())
            val desc = eval(scope, "Object.getOwnPropertyDescriptor(obj, 'key')").unwrap().toObject(scope).unwrap()
            val expectedValue = Integer.new(scope, 42)
            val valueKey = String.new(scope, "value").unwrap().into()
            check(desc.get(scope, valueKey)!!.strictEquals(expectedValue.into()))
            val enumerableKey = String.new(scope, "enumerable").unwrap().into()
            check(desc.get(scope, enumerableKey)!!.booleanValue(scope))
            val configurableKey = String.new(scope, "configurable").unwrap().into()
            check(desc.get(scope, configurableKey)!!.booleanValue(scope))
            val writableKey = String.new(scope, "writable").unwrap().into()
            check(desc.get(scope, writableKey)!!.booleanValue(scope))
            check(eval(scope, "Object.getOwnPropertyDescriptor(obj, 'fallthrough')").unwrap().isUndefined())
            // Getter + Setter + Query + NON_MASKING
            val templ6 = ObjectTemplate.new(scope)
            templ6.setInternalFieldCount(1)
            templ6.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().getter(getter).setter(setter).query(query).flags(PropertyHandlerFlags.NON_MASKING))
            val obj6 = templ6.newInstance(scope).unwrap()
            obj6.setInternalField(0, int.into())
            scope.getCurrentContext().global(scope).set(scope, name.into(), obj6.into())
            check(!eval(scope, "'panicOnGet' in obj").unwrap().booleanValue(scope))
            eval(scope, "obj.panicOnGet = 'x'").unwrap()
            check(eval(scope, "'panicOnGet' in obj").unwrap().booleanValue(scope))
            check(eval(scope, "obj.panicOnGet").unwrap().isString())
            // Test `v8.NamedPropertyHandlerConfiguration.* _raw()` methods
            run {
                val templ7 = ObjectTemplate.new(scope)
                templ7.setInternalFieldCount(1)
                templ7.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().getterRaw(getter.mapFnTo()).setterRaw(setter.mapFnTo()).queryRaw(query.mapFnTo()).flags(PropertyHandlerFlags.NON_MASKING))
                val obj7 = templ7.newInstance(scope).unwrap()
                obj7.setInternalField(0, int.into())
                scope.getCurrentContext().global(scope).set(scope, name.into(), obj7.into())
                check(!eval(scope, "'panicOnGet' in obj").unwrap().booleanValue(scope))
                eval(scope, "obj.panicOnGet = 'x'").unwrap()
                check(eval(scope, "'panicOnGet' in obj").unwrap().booleanValue(scope))
                check(eval(scope, "obj.panicOnGet").unwrap().isString())
            }
        }
    }

    @kotlin.test.Test
    public fun objectTemplateSetIndexedPropertyHandler() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val getter =
            { scope1: PinScope, index: UInt, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                val thisRef = args.holder()
                check(args.holder() == thisRef)
                check(args.data().isUndefined())
                check(!args.shouldThrowOnError())
                val expectedIndex = 37
                check(index.eq(expectedIndex))
                val internalField = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                rv.set(internalField)
                Intercepted::kYes
            }
        val setter =
            { scope: PinScope, index: UInt, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                val thisRef = args.holder()
                check(args.data().isUndefined())
                check(!args.shouldThrowOnError())
                check(index == 37)
                check(value.isInt32())
                check(thisRef.setInternalField(0, value.into()))
                rv.setBool(true)
                Intercepted::kYes
            }
        val query =
            closure11@{ scope: PinScope, index: UInt, args: PropertyCallbackArguments, rv: ReturnValue<Integer> ->
                if (index == 12) {
                    return@closure11 Intercepted::kNo
                }
                check(index == 37)
                // PropertyAttribute.ReadOnly
                rv.setInt32(1)
                Intercepted::kYes
            }
        val deleter =
            { scope: PinScope, index: UInt, args: PropertyCallbackArguments, rv: ReturnValue<Boolean> ->
                check(index == 37)
                rv.setBool(false)
                Intercepted::kYes
            }
        val enumerator =
            { scope1: PinScope, args: PropertyCallbackArguments, rv: ReturnValue<Array> ->
                val thisRef = args.holder()
                check(args.data().isUndefined())
                check(!args.shouldThrowOnError())
                // Validate is the current object.
                val expectedValue = Integer.new(scope1, 42)
                val internalField: Local<Value> = thisRef.getInternalField(scope1, 0).unwrap().tryInto().unwrap()
                check(internalField.strictEquals(expectedValue.into()))
                val key = Integer.new(scope1, 37)
                val result = Array.newWithElements(scope1, listOf(key.into()))
                rv.set(result)
            }
        val definer =
            { scope: PinScope, index: UInt, desc: PropertyDescriptor, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                val thisRef = args.holder()
                check(index == 37)
                check(!desc.hasEnumerable())
                check(!desc.hasConfigurable())
                check(!desc.hasWritable())
                check(desc.hasValue())
                check(!desc.hasGet())
                check(!desc.hasSet())
                val value = desc.value()
                thisRef.setInternalField(0, value.into())
                rv.setBool(true)
                Intercepted::kYes
            }
        val descriptor =
            { scope1: PinScope, index: UInt, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                val thisRef = args.holder()
                check(index == 37)
                val descriptor = Object.new(scope1)
                val valueKey = String.new(scope1, "value").unwrap()
                val data = thisRef.getInternalField(scope1, 0).unwrap()
                val value = data.tryInto().unwrap()
                descriptor.set(scope1, valueKey.into(), value)
                val enumerableKey = String.new(scope1, "enumerable").unwrap()
                val enumerable = Boolean.new(scope1, true)
                descriptor.set(scope1, enumerableKey.into(), enumerable.into())
                val configurableKey = String.new(scope1, "configurable").unwrap()
                val configurable = Boolean.new(scope1, true)
                descriptor.set(scope1, configurableKey.into(), configurable.into())
                val writableKey = String.new(scope1, "writable").unwrap()
                val writable = Boolean.new(scope1, true)
                descriptor.set(scope1, writableKey.into(), writable.into())
                rv.set(descriptor.into())
                Intercepted::kYes
            }
        val name = String.new(scope, "obj").unwrap()
        // Lone getter
        val templ = ObjectTemplate.new(scope)
        templ.setInternalFieldCount(1)
        templ.setIndexedPropertyHandler(IndexedPropertyHandlerConfiguration.new().getter(getter))
        val obj = templ.newInstance(scope).unwrap()
        val int = Integer.new(scope, 42)
        obj.setInternalField(0, int.into())
        scope.getCurrentContext().global(scope).set(scope, name.into(), obj.into())
        check(eval(scope, "obj[37]").unwrap().strictEquals(int.into()))
        // Getter + setter + deleter
        val templ1 = ObjectTemplate.new(scope)
        templ1.setInternalFieldCount(1)
        templ1.setIndexedPropertyHandler(IndexedPropertyHandlerConfiguration.new().getter(getter).setter(setter).deleter(deleter))
        val obj1 = templ1.newInstance(scope).unwrap()
        obj1.setInternalField(0, int.into())
        scope.getCurrentContext().global(scope).set(scope, name.into(), obj1.into())
        val newInt = Integer.new(scope, 9)
        eval(scope, "obj[37] = 9")
        val internalField: Local<Value> = obj1.getInternalField(scope, 0).unwrap().tryInto().unwrap()
        check(internalField.strictEquals(newInt.into()))
        check(!eval(scope, "delete obj[37]").unwrap().booleanValue(scope))
        // Query
        val templ2 = ObjectTemplate.new(scope)
        templ2.setInternalFieldCount(1)
        templ2.setIndexedPropertyHandler(IndexedPropertyHandlerConfiguration.new().query(query))
        val obj2 = templ2.newInstance(scope).unwrap()
        obj2.setInternalField(0, int.into())
        scope.getCurrentContext().global(scope).set(scope, name.into(), obj2.into())
        check(eval(scope, "'37' in obj").unwrap().booleanValue(scope))
        // Enumerator
        val templ3 = ObjectTemplate.new(scope)
        templ3.setInternalFieldCount(1)
        templ3.setIndexedPropertyHandler(IndexedPropertyHandlerConfiguration.new().getter(getter).enumerator(enumerator))
        val obj3 = templ3.newInstance(scope).unwrap()
        obj3.setInternalField(0, int.into())
        scope.getCurrentContext().global(scope).set(scope, name.into(), obj3.into())
        val value = eval(scope, "\n    let value = -1;\n    for (const i in obj) {\n      value = obj[i];\n   }\n   value\n   ").unwrap()
        check(value.strictEquals(int.into()))
        // Definer
        val templ4 = ObjectTemplate.new(scope)
        templ4.setInternalFieldCount(1)
        templ4.setIndexedPropertyHandler(IndexedPropertyHandlerConfiguration.new().definer(definer))
        val obj4 = templ4.newInstance(scope).unwrap()
        obj4.setInternalField(0, int.into())
        scope.getCurrentContext().global(scope).set(scope, name.into(), obj4.into())
        eval(scope, "Object.defineProperty(obj, 37, { value: 9 })").unwrap()
        val internalField1: Local<Value> = obj4.getInternalField(scope, 0).unwrap().tryInto().unwrap()
        check(internalField1.strictEquals(newInt.into()))
        // Descriptor
        val templ5 = ObjectTemplate.new(scope)
        templ5.setInternalFieldCount(1)
        templ5.setIndexedPropertyHandler(IndexedPropertyHandlerConfiguration.new().descriptor(descriptor))
        val obj5 = templ5.newInstance(scope).unwrap()
        obj5.setInternalField(0, int.into())
        scope.getCurrentContext().global(scope).set(scope, name.into(), obj5.into())
        val desc = eval(scope, "Object.getOwnPropertyDescriptor(obj, 37)").unwrap().toObject(scope).unwrap()
        val valueKey = String.new(scope, "value").unwrap().into()
        check(desc.get(scope, valueKey)!!.strictEquals(int.into()))
        val enumerableKey = String.new(scope, "enumerable").unwrap().into()
        check(desc.get(scope, enumerableKey)!!.booleanValue(scope))
        val configurableKey = String.new(scope, "configurable").unwrap().into()
        check(desc.get(scope, configurableKey)!!.booleanValue(scope))
        val writableKey = String.new(scope, "writable").unwrap().into()
        check(desc.get(scope, writableKey)!!.booleanValue(scope))
    }

    @kotlin.test.Test
    public fun obj() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val nullVal: Local<Value> = nullVal(scope).into()
            val n1: Local<Name> = String.new(scope, "a").unwrap().into()
            val n2: Local<Name> = String.new(scope, "b").unwrap().into()
            val p = String.new(scope, "p").unwrap().into()
            val v1: Local<Value> = Number.new(scope, 1.0).into()
            val v2: Local<Value> = Number.new(scope, 2.0).into()
            val obj = Object.withPrototypeAndProperties(scope, nullVal, listOf(n1, n2), listOf(v1, v2))
            check(!obj.isNullOrUndefined())
            val lhs = obj.getCreationContext(scope).unwrap().global(scope)
            val rhs = context.global(scope)
            check(lhs.strictEquals(rhs.into()))
            val obj = Object.new(scope)
            check(!obj.isNullOrUndefined())
            val id = obj.getIdentityHash()
            check(id.get().toUInt() == obj.getHash())
            check(id.get().toUInt() != Object.new(scope).getHash())
            check(obj.has(scope, n1.into()).unwrap())
            check(obj.hasOwnProperty(scope, n1).unwrap())
            val nUnused = String.new(scope, "unused").unwrap()
            check(!obj.has(scope, nUnused.into()).unwrap())
            check(!obj.hasOwnProperty(scope, nUnused.into()).unwrap())
            check(obj.delete(scope, n1.into()).unwrap())
            check(!obj.has(scope, n1.into()).unwrap())
            check(!obj.hasOwnProperty(scope, n1).unwrap())
            val global = context.global(scope)
            val objectString = String.new(scope, "o").unwrap().into()
            global.set(scope, objectString, obj.into())
            check(eval(scope, "Object.isExtensible(o)").unwrap().isTrue())
            check(eval(scope, "Object.isSealed(o)").unwrap().isFalse())
            check(eval(scope, "Object.isFrozen(o)").unwrap().isFalse())
            check(obj.setIntegrityLevel(scope, IntegrityLevel.Sealed).unwrap())
            check(eval(scope, "Object.isExtensible(o)").unwrap().isFalse())
            check(eval(scope, "Object.isSealed(o)").unwrap().isTrue())
            check(eval(scope, "Object.isFrozen(o)").unwrap().isFalse())
            // Creating new properties is not allowed anymore
            eval(scope, "o.p = true").unwrap()
            check(!obj.has(scope, p).unwrap())
            // Deleting properties is not allowed anymore
            eval(scope, "delete o.b").unwrap()
            check(obj.has(scope, n2.into()).unwrap())
            // But we can still write new values.
            check(eval(scope, "o.b = true; o.b").unwrap().isTrue())
            check(obj.setIntegrityLevel(scope, IntegrityLevel.Frozen).unwrap())
            check(eval(scope, "Object.isExtensible(o)").unwrap().isFalse())
            check(eval(scope, "Object.isSealed(o)").unwrap().isTrue())
            check(eval(scope, "Object.isFrozen(o)").unwrap().isTrue())
            // Creating new properties is not allowed anymore
            eval(scope, "o.p = true").unwrap()
            check(!obj.has(scope, p).unwrap())
            // Deleting properties is not allowed anymore
            eval(scope, "delete o.b").unwrap()
            check(obj.has(scope, n2.into()).unwrap())
            // And we can also not write new values
            check(eval(scope, "o.b = false; o.b").unwrap().isTrue())
        }
    }

    @kotlin.test.Test
    public fun map() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val map = Map.new(scope)
            check(map.size() == 0)
            val undefined = undefined(scope).into()
            run {
                val key = Object.new(scope).into()
                val value = Integer.new(scope, 1337).into()
                check(map.has(scope, key) == false)
                check(map.get(scope, key) == undefined)
                check(map.set(scope, key, value) == map)
                check(map.has(scope, key) == true)
                check(map.size() == 1)
                check(map.get(scope, key) == value)
            }
            map.clear()
            check(map.size() == 0)
            run {
                val key1 = String.new(scope, "key").unwrap().into()
                val value1 = Integer.new(scope, 42).into()
                check(map.delete(scope, key1) == false)
                map.set(scope, key1, value1)
                check(map.size() == 1)
                check(map.delete(scope, key1) == true)
                check(map.size() == 0)
            }
        }
    }

    @kotlin.test.Test
    public fun set() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val set = Set.new(scope)
            check(set.size() == 0)
            run {
                val key = Object.new(scope).into()
                check(set.has(scope, key) == false)
                check(set.add(scope, key) == set)
                check(set.has(scope, key) == true)
                check(set.size() == 1)
            }
            set.clear()
            check(set.size() == 0)
            run {
                val key1 = String.new(scope, "key").unwrap().into()
                check(set.delete(scope, key1) == false)
                set.add(scope, key1)
                check(set.size() == 1)
                check(set.delete(scope, key1) == true)
                check(set.size() == 0)
            }
        }
    }

    @kotlin.test.Test
    public fun array() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val s1 = String.new(scope, "a").unwrap()
            val s2 = String.new(scope, "b").unwrap()
            val array = Array.new(scope, 2)
            check(array.length() == 2)
            val lhs = array.getCreationContext(scope).unwrap().global(scope)
            val rhs = context.global(scope)
            check(lhs.strictEquals(rhs.into()))
            array.setIndex(scope, 0, s1.into())
            array.setIndex(scope, 1, s2.into())
            val maybeV1 = array.getIndex(scope, 0)
            check(maybeV1 != null)
            check(maybeV1.unwrap().sameValue(s1.into()))
            val maybeV2 = array.getIndex(scope, 1)
            check(maybeV2 != null)
            check(maybeV2.unwrap().sameValue(s2.into()))
            val array1 = Array.newWithElements(scope, listOf())
            check(array1.length() == 0)
            val array2 = Array.newWithElements(scope, listOf(s1.into(), s2.into()))
            check(array2.length() == 2)
            val maybeV11 = array2.getIndex(scope, 0)
            check(maybeV11 != null)
            check(maybeV11.unwrap().sameValue(s1.into()))
            val maybeV21 = array2.getIndex(scope, 1)
            check(maybeV21 != null)
            check(maybeV21.unwrap().sameValue(s2.into()))
            check(array2.hasIndex(scope, 1).unwrap())
            check(array2.deleteIndex(scope, 1).unwrap())
            check(!array2.hasIndex(scope, 1).unwrap())
        }
    }

    @kotlin.test.Test
    public fun createDataProperty() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            eval(scope, "var a = {};")
            val key = String.new(scope, "a").unwrap()
            val obj = context.global(scope).get(scope, key.into())!!
            check(obj.isObject())
            val obj1 = obj.toObject(scope).unwrap()
            val key1 = String.new(scope, "foo").unwrap()
            val value = String.new(scope, "bar").unwrap()
            check(obj1.createDataProperty(scope, key1.into(), value.into()).unwrap())
            val actual = obj1.get(scope, key1.into())!!
            check(value.strictEquals(actual))
            val key2 = String.new(scope, "foo2").unwrap()
            check(obj1.set(scope, key2.into(), value.into()).unwrap())
            val actual1 = obj1.get(scope, key2.into())!!
            check(value.strictEquals(actual1))
        }
    }

    @kotlin.test.Test
    public fun objectSetAccessor() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
            val getter =
                { scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "getter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val s = String.new(scope1, "hello").unwrap()
                    check(rv.get(scope1).isUndefined())
                    rv.set(s.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val obj = Object.new(scope)
            val getterKey = String.new(scope, "getter_key").unwrap()
            obj.setAccessor(scope, getterKey.into(), getter)
            val intKey = String.new(scope, "int_key").unwrap()
            val intValue = Integer.new(scope, 42)
            obj.set(scope, intKey.into(), intValue.into())
            val objName = String.new(scope, "obj").unwrap()
            context.global(scope).set(scope, objName.into(), obj.into())
            val actual = eval(scope, "obj.getter_key").unwrap()
            val expected = String.new(scope, "hello").unwrap()
            check(actual.strictEquals(expected.into()))
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
        }
    }

    @kotlin.test.Test
    public fun objectSetAccessorWithSetter() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
            val getter =
                { scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "getter_setter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val s = String.new(scope1, "hello").unwrap()
                    check(rv.get(scope1).isUndefined())
                    rv.set(s.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val setter =
                { scope1: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    println("setter called")
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "getter_setter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val newValue = Local.tryFrom(value).unwrap()
                    thisRef.set(scope1, intKey.into(), newValue.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val obj = Object.new(scope)
            val getterSetterKey = String.new(scope, "getter_setter_key").unwrap()
            obj.setAccessorWithSetter(scope, getterSetterKey.into(), getter, setter)
            val intKey = String.new(scope, "int_key").unwrap()
            val intValue = Integer.new(scope, 42)
            obj.set(scope, intKey.into(), intValue.into())
            val objName = String.new(scope, "obj").unwrap()
            context.global(scope).set(scope, objName.into(), obj.into())
            val actual = eval(scope, "obj.getter_setter_key").unwrap()
            val expected = String.new(scope, "hello").unwrap()
            check(actual.strictEquals(expected.into()))
            eval(scope, "obj.getter_setter_key = 123").unwrap()
            check(obj.get(scope, intKey.into())!!.toInteger(scope).unwrap().value() == 123)
            check(CALL_COUNT.load(Ordering.SeqCst) == 2)
        }
    }

    @kotlin.test.Test
    public fun objectSetAccessorWithSetterWithProperty() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
            val getter =
                { scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "getter_setter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val s = String.new(scope1, "hello").unwrap()
                    check(rv.get(scope1).isUndefined())
                    rv.set(s.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val setter =
                { scope1: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    println("setter called")
                    val thisRef = args.holder()
                    check(args.data().isUndefined())
                    check(!args.shouldThrowOnError())
                    val expectedKey = String.new(scope1, "getter_setter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val newValue = Local.tryFrom(value).unwrap()
                    thisRef.set(scope1, intKey.into(), newValue.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val obj = Object.new(scope)
            val getterSetterKey = String.new(scope, "getter_setter_key").unwrap()
            obj.setAccessorWithConfiguration(scope, getterSetterKey.into(), AccessorConfiguration.new(getter).setter(setter).propertyAttribute(PropertyAttribute.READ_ONLY))
            val intKey = String.new(scope, "int_key").unwrap()
            val intValue = Integer.new(scope, 42)
            obj.set(scope, intKey.into(), intValue.into())
            val objName = String.new(scope, "obj").unwrap()
            context.global(scope).set(scope, objName.into(), obj.into())
            val actual = eval(scope, "obj.getter_setter_key").unwrap()
            val expected = String.new(scope, "hello").unwrap()
            check(actual.strictEquals(expected.into()))
            eval(scope, "obj.getter_setter_key = 123").unwrap()
            check(obj.get(scope, intKey.into())!!.toInteger(scope).unwrap().value() == 42)
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
        }
    }

    @kotlin.test.Test
    public fun objectSetAccessorWithData() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
            val getter =
                { scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                    val thisRef = args.holder()
                    check(args.data().isString())
                    check(!args.shouldThrowOnError())
                    val data = String.new(scope1, "data").unwrap()
                    check(data.strictEquals(args.data()))
                    val expectedKey = String.new(scope1, "getter_setter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val s = String.new(scope1, "hello").unwrap()
                    check(rv.get(scope1).isUndefined())
                    rv.set(s.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val setter =
                { scope1: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit> ->
                    println("setter called")
                    val thisRef = args.holder()
                    check(args.data().isString())
                    check(!args.shouldThrowOnError())
                    val data = String.new(scope1, "data").unwrap()
                    check(data.strictEquals(args.data()))
                    val expectedKey = String.new(scope1, "getter_setter_key").unwrap()
                    check(key.strictEquals(expectedKey.into()))
                    val intKey = String.new(scope1, "int_key").unwrap()
                    val intValue = thisRef.get(scope1, intKey.into())!!
                    val intValue1 = Local.tryFrom(intValue).unwrap()
                    check(intValue1.value() == 42)
                    val newValue = Local.tryFrom(value).unwrap()
                    thisRef.set(scope1, intKey.into(), newValue.into())
                    CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            val obj = Object.new(scope)
            val getterSetterKey = String.new(scope, "getter_setter_key").unwrap()
            val data = String.new(scope, "data").unwrap()
            obj.setAccessorWithConfiguration(scope, getterSetterKey.into(), AccessorConfiguration.new(getter).setter(setter).data(data.into()))
            val intKey = String.new(scope, "int_key").unwrap()
            val intValue = Integer.new(scope, 42)
            obj.set(scope, intKey.into(), intValue.into())
            val objName = String.new(scope, "obj").unwrap()
            context.global(scope).set(scope, objName.into(), obj.into())
            val actual = eval(scope, "obj.getter_setter_key").unwrap()
            val expected = String.new(scope, "hello").unwrap()
            check(actual.strictEquals(expected.into()))
            eval(scope, "obj.getter_setter_key = 123").unwrap()
            check(obj.get(scope, intKey.into())!!.toInteger(scope).unwrap().value() == 123)
            check(CALL_COUNT.load(Ordering.SeqCst) == 2)
        }
    }

    @kotlin.test.Test
    public fun promiseResolved() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val maybeResolver = PromiseResolver.new(scope)
            check(maybeResolver != null)
            val resolver = maybeResolver.unwrap()
            val promise = resolver.getPromise(scope)
            check(!promise.hasHandler())
            check(promise.state() == PromiseState.Pending)
            val value = String.new(scope, "test").unwrap()
            resolver.resolve(scope, value.into())
            check(promise.state() == PromiseState.Fulfilled)
            val result = promise.result(scope)
            check(result.toRustStringLossy(scope) == "test".toString())
            // Resolve again with different value, since promise is already in
            // `Fulfilled` state it should be ignored.
            val value1 = String.new(scope, "test2").unwrap()
            resolver.resolve(scope, value1.into())
            val result1 = promise.result(scope)
            check(result1.toRustStringLossy(scope) == "test".toString())
        }
    }

    @kotlin.test.Test
    public fun promiseRejected() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val maybeResolver = PromiseResolver.new(scope)
            check(maybeResolver != null)
            val resolver = maybeResolver.unwrap()
            val promise = resolver.getPromise(scope)
            check(!promise.hasHandler())
            check(promise.state() == PromiseState.Pending)
            val value = String.new(scope, "test").unwrap()
            val rejected = resolver.reject(scope, value.into())
            check(rejected.unwrap())
            check(promise.state() == PromiseState.Rejected)
            val result = promise.result(scope)
            check(result.toRustStringLossy(scope) == "test".toString())
            // Reject again with different value, since promise is already in `Rejected`
            // state it should be ignored.
            val value1 = String.new(scope, "test2").unwrap()
            resolver.reject(scope, value1.into())
            val result1 = promise.result(scope)
            check(result1.toRustStringLossy(scope) == "test".toString())
        }
    }

    @kotlin.test.Test
    public fun proxy() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val target = Object.new(scope)
            val handler = Object.new(scope)
            val maybeProxy = Proxy.new(scope, target, handler)
            check(maybeProxy != null)
            val proxy = maybeProxy.unwrap()
            check(target == proxy.getTarget(scope))
            check(handler == proxy.getHandler(scope))
            check(!proxy.isRevoked())
            proxy.revoke()
            check(proxy.isRevoked())
        }
    }

    @kotlin.test.Test
    public fun functionBuilderRaw() {
        val isolate = Isolate.new(Unit)
        run {
            fun callback(info: ConstPtr) {
                val info1 = (UnresolvedTypeLayout<FunctionCallbackInfo>()).readNative((info).rawAddress)
                callbackScope(scope, info1)
                val args = FunctionCallbackArguments.fromFunctionCallbackInfo(info1)
                check(args.length() == 1)
                check(args.get(0).isString())
                val rv = ReturnValue.fromFunctionCallbackInfo(info1)
                rv.set(String.new(scope, "Hello from function!").unwrap().into())
            }
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val global = context.global(scope)
            val recv: Local<Value> = global.into()
            val func = Function.newRaw(scope, ::callback).unwrap()
            val arg0 = String.new(scope, "Hello").unwrap()
            val value = func.call(scope, recv, listOf(arg0.into())).unwrap()
            check(value.isString())
            check(value.toRustStringLossy(scope) == "Hello from function!")
        }
    }

    @kotlin.test.Test
    public fun returnValue() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val global = context.global(scope)
            val recv: Local<Value> = global.into()
            // setBool
            run {
                val template =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setBool(false)
                    })
                val function = template.getFunction(scope).expect("Unable to create function")
                val value = function.call(scope, recv, listOf()).expect("Function call failed")
                check(value.isBoolean())
                check(!value.isTrue())
            }
            // setInt32
            run {
                val template1 =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setInt32(69)
                    })
                val function1 = template1.getFunction(scope).expect("Unable to create function")
                val value1 = function1.call(scope, recv, listOf()).expect("Function call failed")
                check(value1.isInt32())
                check(value1.int32Value(scope).unwrap() == 69)
            }
            // setUint32
            run {
                val template2 =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setUint32(69)
                    })
                val function2 = template2.getFunction(scope).expect("Unable to create function")
                val value2 = function2.call(scope, recv, listOf()).expect("Function call failed")
                check(value2.isUint32())
                check(value2.uint32Value(scope).unwrap() == 69)
            }
            // setNull
            run {
                val template3 =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setNull()
                    })
                val function3 = template3.getFunction(scope).expect("Unable to create function")
                val value3 = function3.call(scope, recv, listOf()).expect("Function call failed")
                check(value3.isNull())
            }
            // setUndefined
            run {
                val template4 =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setUndefined()
                    })
                val function4 = template4.getFunction(scope).expect("Unable to create function")
                val value4 = function4.call(scope, recv, listOf()).expect("Function call failed")
                check(value4.isUndefined())
            }
            // setDouble
            run {
                val template5 =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setDouble(69.420)
                    })
                val function5 = template5.getFunction(scope).expect("Unable to create function")
                val value5 = function5.call(scope, recv, listOf()).expect("Function call failed")
                check(value5.isNumber())
                check(value5.numberValue(scope).unwrap() == 69.420)
            }
            // setEmptyString
            run {
                val template6 =
                    FunctionTemplate.new(scope, { scope1: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value> ->
                        check(args.length() == 0)
                        check(rv.get(scope1).isUndefined())
                        rv.setEmptyString()
                    })
                val function6 = template6.getFunction(scope).expect("Unable to create function")
                val value6 = function6.call(scope, recv, listOf()).expect("Function call failed")
                check(value6.isString())
                check(value6.toRustStringLossy(scope) == "")
            }
        }
    }

    @kotlin.test.Test
    public fun function() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val global = context.global(scope)
            val recv: Local<Value> = global.into()
            // Just check that this compiles.
            Function.builder(::nestedBuilder)
            // create function using template
            val fnTemplate = FunctionTemplate.new(scope, ::fnCallback)
            val function = fnTemplate.getFunction(scope).expect("Unable to create function")
            val lhs = function.getCreationContext(scope).unwrap().global(scope)
            val rhs = context.global(scope)
            check(lhs.strictEquals(rhs.into()))
            val value = function.call(scope, recv, listOf()).expect("Function call failed")
            val valueStr = value.toString(scope).unwrap()
            val rustStr = valueStr.toRustStringLossy(scope)
            check(rustStr == "Hello callback!".toString())
            // create function using template from a raw ptr
            val fnTemplate1 = FunctionTemplate.newRaw(scope, ::fnCallback.mapFnTo())
            val function1 = fnTemplate1.getFunction(scope).expect("Unable to create function")
            val lhs1 = function1.getCreationContext(scope).unwrap().global(scope)
            val rhs1 = context.global(scope)
            check(lhs1.strictEquals(rhs1.into()))
            val value1 = function1.call(scope, recv, listOf()).expect("Function call failed")
            val valueStr1 = value1.toString(scope).unwrap()
            val rustStr1 = valueStr1.toRustStringLossy(scope)
            check(rustStr1 == "Hello callback!".toString())
            // create function without a template
            val function2 = Function.new(scope, ::fnCallback2).expect("Unable to create function")
            val arg1 = String.new(scope, "arg1").unwrap()
            val arg2 = Integer.new(scope, 2)
            val value2 = function2.call(scope, recv, listOf(arg1.into(), arg2.into())).unwrap()
            val valueStr2 = value2.toString(scope).unwrap()
            val rustStr2 = valueStr2.toRustStringLossy(scope)
            check(rustStr2 == "Hello callback!".toString())
            // create function without a template from a raw ptr
            val function3 = Function.newRaw(scope, ::fnCallback2.mapFnTo()).expect("Unable to create function")
            val arg11 = String.new(scope, "arg1").unwrap()
            val arg21 = Integer.new(scope, 2)
            val value3 = function3.call(scope, recv, listOf(arg11.into(), arg21.into())).unwrap()
            val valueStr3 = value3.toString(scope).unwrap()
            val rustStr3 = valueStr3.toRustStringLossy(scope)
            check(rustStr3 == "Hello callback!".toString())
            // create a function with associated data
            val trueData = Boolean.new(scope, true)
            val function4 = Function.builder(::dataIsTrueCallback).data(trueData.into()).build(scope).expect("Unable to create function with data")
            val value4 = function4.call(scope, recv, listOf()).expect("Function call failed")
            check(value4.isUndefined())
            // create a function with associated data from a raw ptr
            val trueData1 = Boolean.new(scope, true)
            val function5 = Function.builderRaw(::dataIsTrueCallback.mapFnTo()).data(trueData1.into()).build(scope).expect("Unable to create function with data")
            val value5 = function5.call(scope, recv, listOf()).expect("Function call failed")
            check(value5.isUndefined())
            // create a prototype-less function that throws on new
            val function6 = Function.builder(::fnCallback).length(42).constructorBehavior(ConstructorBehavior.Throw).build(scope).unwrap()
            val name = String.new(scope, "f").unwrap()
            global.set(scope, name.into(), function6.into()).unwrap()
            val result = eval(scope, "f.length").unwrap()
            check(42 == result.integerValue(scope).unwrap())
            val result1 = eval(scope, "f.prototype").unwrap()
            check(result1.isUndefined())
            check(eval(scope, "new f()") == null)
            // throws
            val function7 = Function.builder(::fnCallbackNew).build(scope).unwrap()
            val name1 = String.new(scope, "f2").unwrap()
            global.set(scope, name1.into(), function7.into()).unwrap()
            val f2: Local<Object> = eval(scope, "new f2()").unwrap().tryInto().unwrap()
            val key = String.new(scope, "works").unwrap()
            val value6 = f2.get(scope, key.into())!!
            check(value6.isBoolean())
            check(value6.booleanValue(scope))
        }
        run {
            val rootScope = pin(HandleScope.new(isolate))
            val rootScope1 = rootScope.init()
            val context1 = Context.new(rootScope1, Unit)
            val scope1 = ContextScope.new(rootScope1, context1)
            val function8: Local<Function> = eval(scope1, "function a() { return 1; }; a").unwrap().tryInto().unwrap()
            val recv1 = undefined(scope1).into()
            val ret = function8.callWithContext(scope1, context1, recv1, listOf()).unwrap()
            val integer: Local<Integer> = ret.tryInto().unwrap()
            val scope2 = ContextScope.new(scope1, context1)
            check(integer.int32Value(scope2).unwrap() == 1)
        }
    }

    @kotlin.test.Test
    public fun functionColumnAndLineNumbers() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = mockSource(scope, "google.com", "export function f(a, b) {\n  return a;\n}\n\nexport function anotherFunctionG(a, b) {\n  return b;\n}")
            val module = compileModule(scope, source).unwrap()
            val result = module.instantiateModule(scope, ::unexpectedModuleResolveCallback)
            check(result != null)
            module.evaluate(scope).unwrap()
            check(ModuleStatus.Evaluated == module.getStatus())
            val namespace = module.getModuleNamespace()
            check(namespace.isModuleNamespaceObject())
            val namespaceObj = namespace.toObject(scope).unwrap()
            val fStr = String.new(scope, "f").unwrap()
            val fFunctionObj: Local<Function> = namespaceObj.get(scope, fStr.into())!!.tryInto().unwrap()
            // The column number is zero-indexed and indicates the position of the end of the name.
            check(fFunctionObj.getScriptColumnNumber() == 17)
            // The line number is zero-indexed as well.
            check(fFunctionObj.getScriptLineNumber() == 0)
            val gStr = String.new(scope, "anotherFunctionG").unwrap()
            val gFunctionObj: Local<Function> = namespaceObj.get(scope, gStr.into())!!.tryInto().unwrap()
            check(gFunctionObj.getScriptColumnNumber() == 32)
            check(gFunctionObj.getScriptLineNumber() == 4)
            val fnTemplate = FunctionTemplate.new(scope, ::fnCallback)
            val function = fnTemplate.getFunction(scope).expect("Unable to create function")
            check(function.getScriptColumnNumber() == null)
            check(function.getScriptLineNumber() == null)
        }
    }

    @kotlin.test.Test
    public fun functionScriptOriginAndId() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        var numCases = 10
        var prevId = null
        while (numCases > 0) {
            val resourceName = "google.com/$numCases"
            val source = mockSource(scope, resourceName, "export function f(a, b) {\n          return a;\n        }\n\n        export function anotherFunctionG(a, b) {\n          return b;\n        }")
            val module = compileModule(scope, source).unwrap()
            val result = module.instantiateModule(scope, ::unexpectedModuleResolveCallback)
            check(result != null)
            module.evaluate(scope).unwrap()
            check(ModuleStatus.Evaluated == module.getStatus())
            val namespace = module.getModuleNamespace()
            check(namespace.isModuleNamespaceObject())
            val namespaceObj = namespace.toObject(scope).unwrap()
            val fStr = String.new(scope, "f").unwrap()
            val fFunctionObj: Local<Function> = namespaceObj.get(scope, fStr.into())!!.tryInto().unwrap()
            // Modules with different resource names will have incrementing script IDs
            // but the script ID of the first module is a V8 internal, so should not
            // be depended on.
            // See https://groups.google.com/g/v8-users/c/iEfceRohiy8 for more discussion.
            val scriptId = fFunctionObj.scriptId()
            check(fFunctionObj.scriptId() > 0)
            if (prevId != null) {
                val id = prevId
                check(scriptId == id + 1)
                check(scriptId == fFunctionObj.getScriptOrigin().scriptId())
            }
            prevId = scriptId
            // Verify source map URL matches
            check("source_map_url" == fFunctionObj.getScriptOrigin().sourceMapUrl().unwrap().toRustStringLossy(scope))
            // Verify resource name matches in script origin
            val resourceNameVal = fFunctionObj.getScriptOrigin().resourceName()
            check(resourceNameVal != null)
            check(resourceNameVal.unwrap().toRustStringLossy(scope) == resourceName)
            numCases -= 1
        }
    }

    @kotlin.test.Test
    public fun constructor() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val global = context.global(scope)
            val arrayName = String.new(scope, "Array").unwrap()
            val arrayConstructor = global.get(scope, arrayName.into())!!
            val arrayConstructor1 = Local.tryFrom(arrayConstructor).unwrap()
            val array = arrayConstructor1.newInstance(scope, listOf()).unwrap()
            Local.tryFrom(array).unwrap()
        }
    }

    @kotlin.test.Test
    public fun setPromiseRejectCallback() {
        val isolate = Isolate.new(Unit)
        isolate.setPromiseRejectCallback(::promiseRejectCallback)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val resolver = PromiseResolver.new(scope).unwrap()
            val value = String.new(scope, "promise rejected").unwrap()
            resolver.reject(scope, value.into())
        }
    }

    @kotlin.test.Test
    public fun promiseRejectCallbackNoValue() {
        fun promiseRejectCallback(m: PromiseRejectMessage) {
            val value = m.getValue()
            when (m.getEvent()) {
                PromiseHandlerAddedAfterReject -> check(value == null)
                PromiseRejectWithNoHandler -> check(value != null)
                else -> error("unreachable")
            }
        }
        val isolate = Isolate.new(Unit)
        isolate.setPromiseRejectCallback(::promiseRejectCallback)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = "\n      function kaboom(resolve, reject) {\n        throw new Error(\"kaboom\");\n      }\n      new Promise(kaboom).then(_ => {});\n    "
            eval(scope, source).unwrap()
        }
    }

    @kotlin.test.Test
    public fun promiseHook() {
        fun hook(type: PromiseHookType, promise: Local<Promise>, parent: Local<Value>) {
            // Check that PromiseHookType implements Clone and PartialEq.
            type.clone() == PromiseHookType.Init
            callbackScope(scope, promise)
            val context = promise.getCreationContext(scope).unwrap()
            val scope = ContextScope.new(scope, context)
            val global = context.global(scope)
            val name = String.new(scope, "hook").unwrap()
            val func = global.get(scope, name.into())!!
            val func1 = Local.tryFrom(func).unwrap()
            val args = listOf(Integer.new(scope, type.toInt()).into(), promise.into())
            func1.call(scope, global.into(), args).unwrap()
        }
        val isolate = Isolate.new(Unit)
        isolate.setPromiseHook(::hook)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = "\n      var promises = new Set();\n      function hook(type, promise) {\n        if (type === /* Init    */ 0) promises.add(promise);\n        if (type === /* Resolve */ 1) promises.delete(promise);\n      }\n      function expect(expected, actual = promises.size) {\n        if (actual !== expected) throw `expected \${expected}, actual \${actual}`;\n      }\n      expect(0);\n      new Promise(resolve => {\n        expect(1);\n        resolve();\n        expect(0);\n      });\n      expect(0);\n      new Promise(() => {});\n      expect(1);\n      promises.values().next().value\n    "
            val promise = eval(scope, source).unwrap()
            val promise1 = Local.tryFrom(promise).unwrap()
            check(!promise1.hasHandler())
            check(promise1.state() == PromiseState.Pending)
        }
    }

    @kotlin.test.Test
    public fun contextGetExtrasBindingObject() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val extrasBinding = context.getExtrasBindingObject(scope)
            check(extrasBinding.isObject())
            // Disabled for now because patch doesn't apply cleanly on v8 12.0
            // // Verify that Deno specific APIs are available on the extras object.
            // for builtinName in &["fromUtf8", "toUtf8", "isOneByte"] (
            // let name = v8.String.new(scope, builtinName).unwrap();
            // let value = extrasBinding.get(scope, name.into()).unwrap();
            // assert(value.isFunction());
            // )
        }
    }

    @kotlin.test.Test
    public fun contextPromiseHooks() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val initHook = Local.tryFrom(eval(scope, "\n      globalThis.promises = new Set();\n      function initHook(promise) {\n        promises.add(promise);\n      }\n      initHook;\n    ").unwrap()).unwrap()
            val beforeHook = Local.tryFrom(eval(scope, "\n      globalThis.promiseStack = [];\n      function beforeHook(promise) {\n        promiseStack.push(promise);\n      }\n      beforeHook;\n    ").unwrap()).unwrap()
            val afterHook = Local.tryFrom(eval(scope, "\n      function afterHook(promise) {\n        const it = promiseStack.pop();\n        if (it !== promise) throw new Error(\"unexpected promise\");\n      }\n      afterHook;\n    ").unwrap()).unwrap()
            val resolveHook = Local.tryFrom(eval(scope, "\n      function resolveHook(promise) {\n        promises.delete(promise);\n      }\n      resolveHook;\n    ").unwrap()).unwrap()
            scope.setPromiseHooks(initHook, beforeHook, afterHook, resolveHook)
            val source = "\n      function expect(expected, actual = promises.size) {\n        if (actual !== expected) throw `expected \${expected}, actual \${actual}`;\n      }\n      expect(0);\n      var p = new Promise(resolve => {\n        expect(1);\n        resolve();\n        expect(0);\n      });\n      expect(0);\n      new Promise(() => {});\n      expect(1);\n\n      expect(0, promiseStack.length);\n      p.then(() => {\n        expect(1, promiseStack.length);\n      });\n      promises.values().next().value\n    "
            val promise = eval(scope, source).unwrap()
            val promise1 = Local.tryFrom(promise).unwrap()
            check(!promise1.hasHandler())
            check(promise1.state() == PromiseState.Pending)
            scope.performMicrotaskCheckpoint()
            eval(scope, "\n      expect(0, promiseStack.length);\n    ").unwrap()
        }
    }

    @kotlin.test.Test
    public fun contextPromiseHooksPartial() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val initHook = Local.tryFrom(eval(scope, "\n      globalThis.promises = new Set();\n      function initHook(promise) {\n        promises.add(promise);\n      }\n      initHook;\n    ").unwrap()).unwrap()
            val beforeHook = Local.tryFrom(eval(scope, "\n      globalThis.promiseStack = [];\n      function beforeHook(promise) {\n        promiseStack.push(promise);\n      }\n      beforeHook;\n    ").unwrap()).unwrap()
            scope.setPromiseHooks(initHook, beforeHook, null, null)
            val source = "\n      function expect(expected, actual = promises.size) {\n        if (actual !== expected) throw `expected \${expected}, actual \${actual}`;\n      }\n      expect(0);\n      var p = new Promise(resolve => {\n        expect(1);\n        resolve();\n        expect(1);\n      });\n      expect(1);\n      new Promise(() => {});\n      expect(2);\n\n      expect(0, promiseStack.length);\n      p.then(() => {\n        expect(1, promiseStack.length);\n      });\n      promises.values().next().value\n    "
            val promise = eval(scope, source).unwrap()
            val promise1 = Local.tryFrom(promise).unwrap()
            check(promise1.hasHandler())
            check(promise1.state() == PromiseState.Fulfilled)
            scope.performMicrotaskCheckpoint()
            eval(scope, "\n      expect(1, promiseStack.length);\n    ").unwrap()
        }
    }

    @kotlin.test.Test
    public fun securityToken() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            // Define a variable in the parent context
            val global1 = run {
                val global = context.global(scope)
                val variableKey = String.new(scope, "variable").unwrap()
                val variableValue = String.new(scope, "value").unwrap()
                global.set(scope, variableKey.into(), variableValue.into())
                Global.new(scope, global)
            }
            // This code will try to access the variable defined in the parent context
            val source = "\n      if (variable !== 'value') {\n        throw new Error('Expected variable to be value');\n      }\n    "
            val templ = ObjectTemplate.new(scope)
            val global2 = Local.new(scope, global1)
            templ.setNamedPropertyHandler(NamedPropertyHandlerConfiguration.new().getter({ scope1: PinScope, key: Local<Name>, args: PropertyCallbackArguments, rv: ReturnValue<Value> ->
                val obj = Local.tryFrom(args.data()).unwrap()
                when (val matchVal = obj.get(scope1, key.into())) {
                    null -> {
                        Intercepted::kNo
                    }
                    else -> {
                        val value = matchVal
                        rv.set(value)
                        Intercepted::kYes
                    }
                }
            }).data(global2.into()))
            // Creates a child context
            run {
                val securityToken = context.getSecurityToken(scope)
                val childContext = Context.new(scope, Unit.copy(globalTemplate = templ))
                // Without the security context, the variable can not be shared
                childContext.setSecurityToken(securityToken)
                val childScope = ContextScope.new(scope, childContext)
                tcScope(tryCatch, childScope)
                val result = eval(::tryCatch, source)
                check(!::tryCatch.hasCaught())
                check(result.unwrap().isUndefined())
            }
            // Runs the same code but without the security token, it should fail
            run {
                val childContext1 = Context.new(scope, Unit.copy(globalTemplate = templ))
                val childScope1 = ContextScope.new(scope, childContext1)
                tcScope(tryCatch, childScope1)
                val result1 = eval(::tryCatch, source)
                check(::tryCatch.hasCaught())
                val exc = ::tryCatch.exception().unwrap()
                val exc1 = exc.toString(::tryCatch).unwrap()
                val exc2 = exc1.toRustStringLossy(::tryCatch)
                check(exc2.contains("no access"))
                check(result1 == null)
            }
        }
    }

    @kotlin.test.Test
    public fun contextWithObjectTemplate() {
        val CALLS: Mutex<List<String>> = Mutex.new(mutableListOf())
        fun definer(scope: PinScope, key: Local<Name>, descriptor: PropertyDescriptor, args: PropertyCallbackArguments, rv: ReturnValue<Unit>): Intercepted {
            CALLS.lock().unwrap().push("definer".toString())
            return Intercepted::kNo
        }
        fun setter(scope: PinScope, key: Local<Name>, value: Local<Value>, args: PropertyCallbackArguments, rv: ReturnValue<Unit>): Intercepted {
            CALLS.lock().unwrap().push("setter".toString())
            return Intercepted::kNo
        }
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val objectTemplate = ObjectTemplate.new(scope)
            var config = NamedPropertyHandlerConfiguration.new().flags(PropertyHandlerFlags.NON_MASKING or PropertyHandlerFlags.HAS_NO_SIDE_EFFECT)
            config = config.definerRaw(::definer.mapFnTo())
            config = config.setterRaw(::setter.mapFnTo())
            objectTemplate.setNamedPropertyHandler(config)
            val context = Context.new(scope, Unit.copy(globalTemplate = objectTemplate))
            val scope = ContextScope.new(scope, context)
            eval(scope, "Object.defineProperty(globalThis, 'key', { value: 9, enumerable: true, configurable: true, writable: true })").unwrap()
            val callsSet = CALLS.lock().unwrap().clone().intoIter().toMutableSet()
            check(callsSet.contains("setter"))
            check(callsSet.contains("definer"))
        }
    }

    @kotlin.test.Test
    public fun allowCodeGenerationFromStrings() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            // The code generation is allowed by default
            check(context.isCodeGenerationFromStringsAllowed())
            // This code will try to use generation from strings
            val source = "\n     eval(\"const i = 1; i\")\n    "
            run {
                val scope = ContextScope.new(scope, context)
                tcScope(tryCatch, scope)
                val result = eval(::tryCatch, source).unwrap()
                val expected = Integer.new(::tryCatch, 1)
                check(expected.strictEquals(result))
                check(!::tryCatch.hasCaught())
            }
            context.setAllowGenerationFromStrings(false)
            check(!context.isCodeGenerationFromStringsAllowed())
            run {
                val scope1 = ContextScope.new(scope, context)
                tcScope(tryCatch, scope1)
                val result1 = eval(::tryCatch, source)
                check(::tryCatch.hasCaught())
                val exc = ::tryCatch.exception().unwrap()
                val exc1 = exc.toString(::tryCatch).unwrap()
                val exc2 = exc1.toRustStringLossy(::tryCatch)
                check(exc2.contains("Code generation from strings disallowed for this context"))
                check(result1 == null)
            }
        }
    }

    @kotlin.test.Test
    public fun allowAtomicsWait() {
        val isolate = Isolate.new(Unit)
        for (allow in booleanArrayOf(false, true, false)) {
            val allow1 = allow
            isolate.setAllowAtomicsWait(allow1)
            run {
                scope(scope, isolate)
                val context = Context.new(scope, Unit)
                val scope = ContextScope.new(scope, context)
                val source = "\n        const b = new SharedArrayBuffer(4);\n        const a = new Int32Array(b);\n        \"timed-out\" === Atomics.wait(a, 0, 0, 1);\n      "
                tcScope(tryCatch, scope)
                val result = eval(::tryCatch, source)
                if (allow1) {
                    check(!::tryCatch.hasCaught())
                    check(result.unwrap().isTrue())
                } else {
                    check(::tryCatch.hasCaught())
                    val exc = ::tryCatch.exception().unwrap()
                    val exc1 = exc.toString(::tryCatch).unwrap()
                    val exc2 = exc1.toRustStringLossy(::tryCatch)
                    check(exc2.contains("Atomics.wait cannot be called in this context"))
                }
            }
        }
    }

    @kotlin.test.Test
    public fun dateTimeConfigurationChangeNotification() {
        val isolate = Isolate.new(Unit)
        isolate.dateTimeConfigurationChangeNotification(TimeZoneDetection.Skip)
        isolate.dateTimeConfigurationChangeNotification(TimeZoneDetection.Redetect)
    }

    @kotlin.test.Test
    public fun scriptCompilerSource() {
        val isolate = Isolate.new(Unit)
        isolate.setPromiseRejectCallback(::promiseRejectCallback)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = "1+2"
            val scriptOrigin = mockScriptOrigin(scope, "foo.js")
            val source1 = Source.new(String.new(scope, source).unwrap(), scriptOrigin)
            check(source1.getCachedData() == null)
            val result = compileModule(scope, source1)
            check(result != null)
        }
    }

    @kotlin.test.Test
    public fun moduleInstantiationFailures1() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val sourceText = String.new(scope, "import './foo.js';\nexport {} from './bar.js';").unwrap()
            val origin = mockScriptOrigin(scope, "foo.js")
            val source = Source.new(sourceText, origin)
            val module = compileModule(scope, source).unwrap()
            check(ModuleStatus.Uninstantiated == module.getStatus())
            val moduleRequests = module.getModuleRequests()
            check(2 == moduleRequests.length())
            check(module.scriptId() != null)
            val mr1 = Local.tryFrom(moduleRequests.get(scope, 0)!!).unwrap()
            check("./foo.js" == mr1.getSpecifier().toRustStringLossy(scope))
            check(ModuleImportPhase::kEvaluation == mr1.getPhase())
            val loc = module.sourceOffsetToLocation(mr1.getSourceOffset())
            check(0 == loc.getLineNumber())
            check(7 == loc.getColumnNumber())
            check(0 == mr1.getImportAttributes().length())
            val mr2 = Local.tryFrom(moduleRequests.get(scope, 1)!!).unwrap()
            check("./bar.js" == mr2.getSpecifier().toRustStringLossy(scope))
            check(ModuleImportPhase::kEvaluation == mr1.getPhase())
            val loc1 = module.sourceOffsetToLocation(mr2.getSourceOffset())
            check(1 == loc1.getLineNumber())
            check(15 == loc1.getColumnNumber())
            check(0 == mr2.getImportAttributes().length())
            // Instantiation should fail.
            run {
                fun resolveCallback(context1: Local<Context>, specifier: Local<String>, importAttributes: Local<FixedArray>, referrer: Local<Module>): Local<Module>? {
                    callbackScope(scope, context1)
                    scope(scope, scope)
                    val e = String.new(scope, "boom").unwrap()
                    scope.throwException(e.into())
                    return null
                }
                tcScope(tc, scope)
                val result = module.instantiateModule(tc, ::resolveCallback)
                check(result == null)
                check(tc.hasCaught())
                check(tc.exception().unwrap().strictEquals(String.new(tc, "boom").unwrap().into()))
                check(ModuleStatus.Uninstantiated == module.getStatus())
            }
        }
    }

    @kotlin.test.Test
    public fun moduleEvaluation() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val sourceText = String.new(scope, "import 'Object.expando = 5';\nimport 'Object.expando *= 2';").unwrap()
            val origin = mockScriptOrigin(scope, "foo.js")
            val source = Source.new(sourceText, origin)
            val module = compileModule(scope, source).unwrap()
            check(module.scriptId() != null)
            check(module.isSourceTextModule())
            check(!module.isSyntheticModule())
            check(ModuleStatus.Uninstantiated == module.getStatus())
            module.hash(DefaultHasher.new())
            // Should not crash.
            val result = module.instantiateModule(scope, ::compileSpecifierAsModuleResolveCallback)
            check(result.unwrap())
            check(ModuleStatus.Instantiated == module.getStatus())
            val result1 = module.evaluate(scope)
            check(result1 != null)
            check(ModuleStatus.Evaluated == module.getStatus())
            val result2 = eval(scope, "Object.expando").unwrap()
            check(result2.isNumber())
            val expected = Number.new(scope, 10.0)
            check(result2.strictEquals(expected.into()))
        }
    }

    @kotlin.test.Test
    public fun moduleStalledTopLevelAwait() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val sourceText = String.new(scope, "await new Promise((_resolve, _reject) => {});").unwrap()
            val origin = mockScriptOrigin(scope, "foo.js")
            val source = Source.new(sourceText, origin)
            val module = compileModule(scope, source).unwrap()
            check(module.scriptId() != null)
            check(module.isSourceTextModule())
            check(!module.isSyntheticModule())
            check(ModuleStatus.Uninstantiated == module.getStatus())
            module.hash(DefaultHasher.new())
            // Should not crash.
            val result = module.instantiateModule(scope, ::compileSpecifierAsModuleResolveCallback)
            check(result.unwrap())
            check(ModuleStatus.Instantiated == module.getStatus())
            check(module.isGraphAsync())
            val result1 = module.evaluate(scope)
            check(result1 != null)
            check(ModuleStatus.Evaluated == module.getStatus())
            val promise: Local<Promise> = result1.unwrap().tryInto().unwrap()
            scope.performMicrotaskCheckpoint()
            check(promise.state() == PromiseState.Pending)
            val stalled = module.getStalledTopLevelAwaitMessage(scope)
            check(stalled.len() == 1)
            val (module, message) = stalled[0]
            val messageStr = message.get(scope)
            check(messageStr.toRustStringLossy(scope) == "Top-level await promise never resolved")
            check(1 == message.getLineNumber(scope))
            check(message.getScriptResourceName(scope).unwrap().toRustStringLossy(scope) == "foo.js")
            check(message.getSourceLine(scope).unwrap().toRustStringLossy(scope) == "await new Promise((_resolve, _reject) => {});")
        }
    }

    @kotlin.test.Test
    public fun importAttributes() {
        // Clippy thinks the return value doesn't need to be an Option, it's unaware
        // of the mapping that MapFnFrom<F> does for ResolveModuleCallback.
        fun moduleResolveCallback(context: Local<Context>, specifier: Local<String>, importAttributes: Local<FixedArray>, referrer: Local<Module>): Local<Module>? {
            callbackScope(scope, context)
            // "type" keyword, value and source offset of assertion
            check(importAttributes.length() == 3)
            val assert1 = importAttributes.get(scope, 0)!!
            val assert1Val = Local.tryFrom(assert1).unwrap()
            check(assert1Val.toRustStringLossy(scope) == "type")
            val assert2 = importAttributes.get(scope, 1)!!
            val assert2Val = Local.tryFrom(assert2).unwrap()
            check(assert2Val.toRustStringLossy(scope) == "json")
            val assert3 = importAttributes.get(scope, 2)!!
            val assert3Val = Local.tryFrom(assert3).unwrap()
            check(assert3Val.toRustStringLossy(scope) == "25")
            val origin = mockScriptOrigin(scope, "module.js")
            val src = String.new(scope, "export const a = 'a';").unwrap()
            val source = Source.new(src, origin)
            val module = compileModule(scope, source).unwrap()
            return module
        }
        fun dynamicImportCb(scope: PinScope, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importAttributes: Local<FixedArray>): Local<Promise>? {
            // "type" keyword, value
            check(importAttributes.length() == 2)
            val assert1 = importAttributes.get(scope, 0)!!
            val assert1Val = Local.tryFrom(assert1).unwrap()
            check(assert1Val.toRustStringLossy(scope) == "type")
            val assert2 = importAttributes.get(scope, 1)!!
            val assert2Val = Local.tryFrom(assert2).unwrap()
            check(assert2Val.toRustStringLossy(scope) == "json")
            return null
        }
        val isolate = Isolate.new(Unit)
        isolate.setHostImportModuleDynamicallyCallback(::dynamicImportCb)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val sourceText = String.new(scope, "import 'foo.json' with { type: \"json\" };\nimport('foo.json', { with: { type: 'json' } });").unwrap()
            val origin = mockScriptOrigin(scope, "foo.js")
            val source = Source.new(sourceText, origin)
            val module = compileModule(scope, source).unwrap()
            check(module.scriptId() != null)
            check(module.isSourceTextModule())
            check(!module.isSyntheticModule())
            check(ModuleStatus.Uninstantiated == module.getStatus())
            module.hash(DefaultHasher.new())
            // Should not crash.
            val result = module.instantiateModule(scope, ::moduleResolveCallback)
            check(result.unwrap())
            check(ModuleStatus.Instantiated == module.getStatus())
        }
    }

    @kotlin.test.Test
    public fun primitiveArray() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val length = 3
            val array = PrimitiveArray.new(scope, length)
            check(length == array.length())
            for (i in 0 until length) {
                val item = array.get(scope, i)
                check(item.isUndefined())
            }
            val string = String.new(scope, "test").unwrap()
            array.set(scope, 1, string.into())
            check(array.get(scope, 0).isUndefined())
            check(array.get(scope, 1).isString())
            val num = Number.new(scope, 0.42)
            array.set(scope, 2, num.into())
            check(array.get(scope, 0).isUndefined())
            check(array.get(scope, 1).isString())
            check(array.get(scope, 2).isNumber())
        }
    }

    @kotlin.test.Test
    public fun equality() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            check(String.new(scope, "a").unwrap().strictEquals(String.new(scope, "a").unwrap().into()))
            check(!String.new(scope, "a").unwrap().strictEquals(String.new(scope, "b").unwrap().into()))
            check(String.new(scope, "a").unwrap().sameValue(String.new(scope, "a").unwrap().into()))
            check(!String.new(scope, "a").unwrap().sameValue(String.new(scope, "b").unwrap().into()))
        }
    }

    @kotlin.test.Test
    public fun equalityEdgeCases() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val posZero = eval(scope, "0").unwrap()
        val negZero = eval(scope, "-0").unwrap()
        val nan = eval(scope, "NaN").unwrap()
        check(posZero == posZero)
        check(posZero.sameValue(posZero))
        check(posZero.sameValueZero(posZero))
        check(posZero.strictEquals(posZero))
        check(posZero.getHash() == posZero.getHash())
        check(negZero == negZero)
        check(negZero.sameValue(negZero))
        check(negZero.sameValueZero(negZero))
        check(negZero.strictEquals(negZero))
        check(negZero.getHash() == negZero.getHash())
        check(posZero == negZero)
        check(!posZero.sameValue(negZero))
        check(posZero.sameValueZero(negZero))
        check(posZero.strictEquals(negZero))
        check(posZero.getHash() == negZero.getHash())
        check(negZero == posZero)
        check(!negZero.sameValue(posZero))
        check(negZero.sameValueZero(posZero))
        check(negZero.strictEquals(posZero))
        check(negZero.getHash() == posZero.getHash())
        check(nan == nan)
        check(nan.sameValue(nan))
        check(nan.sameValueZero(nan))
        check(!nan.strictEquals(nan))
        check(nan.getHash() == nan.getHash())
        check(nan != posZero)
        check(!nan.sameValue(posZero))
        check(!nan.sameValueZero(posZero))
        check(!nan.strictEquals(posZero))
        check(negZero != nan)
        check(!negZero.sameValue(nan))
        check(!negZero.sameValueZero(nan))
        check(!negZero.strictEquals(nan))
    }

    @kotlin.test.Test
    public fun getHash() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Note: the set with hashes and the collition counter is used below in both
        // the `primitives` and the `objects` section.
        val hashes = mutableSetOf()
        var collisionCount = 0
        var getPrimitives =
            {
                eval(scope, "[\n        undefined,\n        null,\n        false,\n        true,\n        0,\n        123,\n        12345e67,\n        123456789012345678901234567890123456789012345678901234567890n,\n        NaN,\n        -Infinity,\n        \"\",\n        \"hello metaverse!\",\n        Symbol.isConcatSpreadable\n      ]").unwrap().tryInto().unwrap()
            }
        val primitives1 = getPrimitives()
        val primitives2 = getPrimitives()
        val len = primitives1.length()
        check(len > 10)
        check(len == primitives2.length())
        var nameCount = 0
        for (i in 0 until len) {
            val pri1 = primitives1.getIndex(scope, i).unwrap()
            val pri2 = primitives2.getIndex(scope, i).unwrap()
            val hash = pri1.getHash()
            check(hash == pri2.getHash())
            when (val matchVal = Local.tryFrom(pri1)) {
                is Result.Ok<*, *> -> {
                    val name = matchVal.okValue()
                    check(hash == name.getIdentityHash().get().toUInt())
                    nameCount += 1
                }
                else -> {}
            }
            if (!hashes.add(hash)) {
                collisionCount += 1
            }
            val map = Once(Pair(Global.new(scope, pri1), i)).collect<HashMap>()
            check(map[pri2] == i)
        }
        check(nameCount == 3)
        check(collisionCount <= 2)
        for (unused in 0 until 1) {
            val objects: Local<Array> = eval(scope, "[\n        [1, 2, 3],\n        (function() { return arguments; })(1, 2, 3),\n        { a: 1, b: 2, c: 3 },\n        Object.create(null),\n        new Map([[null, 1], [\"2\", 3n]]),\n        new Set(),\n        function f() {},\n        function* f() {},\n        async function f() {},\n        async function* f() {},\n        foo => foo,\n        async bar => bar,\n        class Custom extends Object { method(p) { return -p; } },\n        new class MyString extends String { constructor() { super(\"yeaeaeah\"); } },\n        (() => { try { not_defined } catch(e) { return e; } })()\n      ]").unwrap().tryInto().unwrap()
            val len1 = objects.length()
            check(len1 > 10)
            for (i1 in 0 until len1) {
                val value = objects.getIndex(scope, i1).unwrap()
                val hash1 = value.getHash()
                val obj = Local.tryFrom(value).unwrap()
                check(hash1 == obj.getIdentityHash().get().toUInt())
                if (!hashes.add(hash1)) {
                    collisionCount += 1
                }
                val map1 = Once(Pair(Global.new(scope, obj), i1)).collect<HashMap>()
                check(map1[obj] == i1)
            }
            check(collisionCount <= 2)
        }
        // Note: add tests for `External` and for types that are not derived from
        // `v8.Value`, like `Module`, `Function / ObjectTemplate` etc.
    }

    @kotlin.test.Test
    public fun arrayBufferView() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "new Uint8Array(new Uint8Array([22,22,23,23,23,23]).buffer, 2, 4)").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            source.toRustStringLossy(scope)
            val result: Local<ArrayBufferView> = script.run(scope).unwrap().tryInto().unwrap()
            check(result.byteLength() == 4)
            check(result.byteOffset() == 2)
            val dest = MutableList(4) { 0 }
            val copyBytes = result.copyContents(dest)
            check(copyBytes == 4)
            check(dest == listOf(23, 23, 23, 23))
            val slice = linearSliceView(constPtrFromRustCast(result.data()), result.byteLength().toInt(), PrimitiveLayouts.U8)
            check(dest == slice)
            val maybeAb = result.buffer(scope)
            check(maybeAb != null)
            val ab = maybeAb.unwrap()
            check(ab.byteLength() == 6)
            check(result.getBackingStore().unwrap().data() == ab.getBackingStore().data())
        }
    }

    @kotlin.test.Test
    public fun continuationPreservedEmbedderData() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val data = scope.getContinuationPreservedEmbedderData()
            check(data.isUndefined())
            val value = String.new(scope, "hello").unwrap()
            scope.setContinuationPreservedEmbedderData(value.into())
            val data1 = scope.getContinuationPreservedEmbedderData()
            check(data1.isString())
            check(data1.toRustStringLossy(scope) == "hello")
            eval(scope, "b = 2 + 3").unwrap()
            val data2 = scope.getContinuationPreservedEmbedderData()
            check(data2.isString())
            check(data2.toRustStringLossy(scope) == "hello")
        }
    }

    @kotlin.test.Test
    public fun snapshotCreator() {
        // First we create the snapshot, there is a single global variable `a` set to
        // the value 3.
        val isolateDataIndex: Any?
        val contextDataIndex: Any?
        val contextDataIndex2: Any?
        val startupData = run {
            val snapshotCreator = Isolate.snapshotCreator(null, null)
            run {
                scope(scope, snapshotCreator)
                val context = Context.new(scope, Unit)
                val scope = ContextScope.new(scope, context)
                eval(scope, "b = 2 + 3").unwrap()
                scope.setDefaultContext(context)
            }
            snapshotCreator.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        val startupData1 = run {
            val snapshotCreator1 = Isolate.snapshotCreatorFromExistingSnapshot(startupData, null, null)
            run {
                // Check that the SnapshotCreator isolate has been set up correctly.
                snapshotCreator1.threadSafeHandle()
                scope(scope, snapshotCreator1)
                val context1 = Context.new(scope, Unit)
                val scope1 = ContextScope.new(scope, context1)
                eval(scope1, "a = 1 + 2").unwrap()
                scope1.setDefaultContext(context1)
                val n1 = Number.new(scope1, 1.0)
                val n2 = Number.new(scope1, 2.0)
                val n3 = Number.new(scope1, 3.0)
                isolateDataIndex = scope1.addIsolateData(n1)
                contextDataIndex = scope1.addContextData(context1, n2)
                contextDataIndex2 = scope1.addContextData(context1, n3)
            }
            snapshotCreator1.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        check(!startupData1.isEmpty())
        // Now we try to load up the snapshot and check that `a` has the correct
        // value.
        run {
            val params = Isolate.createParams().snapshotBlob(startupData1)
            val isolate = Isolate.new(params)
            run {
                scope(scope, isolate)
                val context2 = Context.new(scope, Unit)
                val scope2 = ContextScope.new(scope, context2)
                val result = eval(scope2, "a === 3").unwrap()
                val trueVal = Boolean.new(scope2, true).into()
                check(result.sameValue(trueVal))
                val result1 = eval(scope2, "b === 5").unwrap()
                val trueVal1 = Boolean.new(scope2, true).into()
                check(result1.sameValue(trueVal1))
                val isolateData = scope2.getIsolateDataFromSnapshotOnce<Value>(isolateDataIndex)
                check(isolateData.unwrap() == Number.new(scope2, 1.0))
                val noDataErr = scope2.getIsolateDataFromSnapshotOnce<Value>(isolateDataIndex)
                check(when {
                    noDataErr is Result.Err<*, *> && noDataErr.errValue() is DataError.NoData -> {
                        val errValueVal = noDataErr.errValue()
                        true
                    }
                    else -> false
                })
                val contextData = scope2.getContextDataFromSnapshotOnce<Value>(contextDataIndex)
                check(contextData.unwrap() == Number.new(scope2, 2.0))
                val noDataErr1 = scope2.getContextDataFromSnapshotOnce<Value>(contextDataIndex)
                check(when {
                    noDataErr1 is Result.Err<*, *> && noDataErr1.errValue() is DataError.NoData -> {
                        val errValueVal1 = noDataErr1.errValue()
                        true
                    }
                    else -> false
                })
                val badTypeErr = scope2.getContextDataFromSnapshotOnce<Private>(contextDataIndex2)
                check(when {
                    badTypeErr is Result.Err<*, *> && badTypeErr.errValue() is DataError.BadType -> {
                        val errValueVal2 = badTypeErr.errValue()
                        true
                    }
                    else -> false
                })
                // Ensure we can compile a request for v8.Data
                scope2.getContextDataFromSnapshotOnce<Data>(contextDataIndex2)
            }
        }
    }

    @kotlin.test.Test
    public fun snapshotCreatorMultipleContexts() {
        val startupData = run {
            val snapshotCreator = Isolate.snapshotCreator(null, null)
            run {
                val scope = pin(HandleScope.new(snapshotCreator))
                val scope1 = scope.init()
                val context = Context.new(scope1, Unit)
                val scope2 = ContextScope.new(scope1, context)
                eval(scope2, "globalThis.__bootstrap = { defaultContextProp: 1};").unwrap()
                run {
                    val value = eval(scope2, "globalThis.__bootstrap.defaultContextProp").unwrap()
                    val oneVal = Number.new(scope2, 1.0).into()
                    check(value.sameValue(oneVal))
                }
                scope2.setDefaultContext(context)
            }
            run {
                scope(scope, snapshotCreator)
                val context1 = Context.new(scope, Unit)
                val scope3 = ContextScope.new(scope, context1)
                eval(scope3, "globalThis.__bootstrap = { context0Prop: 2 };").unwrap()
                run {
                    val value1 = eval(scope3, "globalThis.__bootstrap.context0Prop").unwrap()
                    val twoVal = Number.new(scope3, 2.0).into()
                    check(value1.sameValue(twoVal))
                }
                check(0 == scope3.addContext(context1))
            }
            snapshotCreator.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        val startupData1 = run {
            val snapshotCreator1 = Isolate.snapshotCreatorFromExistingSnapshot(startupData, null, null)
            run {
                scope(scope, snapshotCreator1)
                val context2 = Context.new(scope, Unit)
                val scope4 = ContextScope.new(scope, context2)
                run {
                    val value2 = eval(scope4, "globalThis.__bootstrap.defaultContextProp").unwrap()
                    val oneVal1 = Number.new(scope4, 1.0).into()
                    check(value2.sameValue(oneVal1))
                }
                run {
                    val value3 = eval(scope4, "globalThis.__bootstrap.context0Prop").unwrap()
                    check(value3.isUndefined())
                }
                run {
                    eval(scope4, "globalThis.__bootstrap.defaultContextProp2 = 3;").unwrap()
                    val value4 = eval(scope4, "globalThis.__bootstrap.defaultContextProp2").unwrap()
                    val threeVal = Number.new(scope4, 3.0).into()
                    check(value4.sameValue(threeVal))
                }
                scope4.setDefaultContext(context2)
            }
            run {
                scope(scope, snapshotCreator1)
                val context3 = Context.fromSnapshot(scope, 0, Unit).unwrap()
                val scope5 = ContextScope.new(scope, context3)
                run {
                    val value5 = eval(scope5, "globalThis.__bootstrap.defaultContextProp").unwrap()
                    check(value5.isUndefined())
                }
                run {
                    val value6 = eval(scope5, "globalThis.__bootstrap.context0Prop").unwrap()
                    val twoVal1 = Number.new(scope5, 2.0).into()
                    check(value6.sameValue(twoVal1))
                }
                run {
                    eval(scope5, "globalThis.__bootstrap.context0Prop2 = 4;").unwrap()
                    val value7 = eval(scope5, "globalThis.__bootstrap.context0Prop2").unwrap()
                    val fourVal = Number.new(scope5, 4.0).into()
                    check(value7.sameValue(fourVal))
                }
                check(scope5.addContext(context3) == 0)
            }
            snapshotCreator1.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        run {
            val params = Isolate.createParams().snapshotBlob(startupData1)
            val isolate = Isolate.new(params)
            run {
                scope(scope, isolate)
                val context4 = Context.new(scope, Unit)
                val scope6 = ContextScope.new(scope, context4)
                run {
                    val value8 = eval(scope6, "globalThis.__bootstrap.context0Prop").unwrap()
                    check(value8.isUndefined())
                }
                run {
                    val value9 = eval(scope6, "globalThis.__bootstrap.context0Prop2").unwrap()
                    check(value9.isUndefined())
                }
                run {
                    val value10 = eval(scope6, "globalThis.__bootstrap.defaultContextProp").unwrap()
                    val oneVal2 = Number.new(scope6, 1.0).into()
                    check(value10.sameValue(oneVal2))
                }
                run {
                    val value11 = eval(scope6, "globalThis.__bootstrap.defaultContextProp2").unwrap()
                    val threeVal1 = Number.new(scope6, 3.0).into()
                    check(value11.sameValue(threeVal1))
                }
            }
            run {
                scope(scope, isolate)
                val context5 = Context.fromSnapshot(scope, 0, Unit).unwrap()
                val scope7 = ContextScope.new(scope, context5)
                run {
                    val value12 = eval(scope7, "globalThis.__bootstrap.defaultContextProp").unwrap()
                    check(value12.isUndefined())
                }
                run {
                    val value13 = eval(scope7, "globalThis.__bootstrap.defaultContextProp2").unwrap()
                    check(value13.isUndefined())
                }
                run {
                    val value14 = eval(scope7, "globalThis.__bootstrap.context0Prop").unwrap()
                    val twoVal2 = Number.new(scope7, 2.0).into()
                    check(value14.sameValue(twoVal2))
                }
                run {
                    val value15 = eval(scope7, "globalThis.__bootstrap.context0Prop2").unwrap()
                    val fourVal1 = Number.new(scope7, 4.0).into()
                    check(value15.sameValue(fourVal1))
                }
            }
        }
    }

    @kotlin.test.Test
    public fun snapshotCreatorContextEmbedderData() {
        val startupData = run {
            val snapshotCreator = Isolate.snapshotCreator(null, null)
            run {
                val scope = pin(HandleScope.new(snapshotCreator))
                val scope1 = scope.init()
                val context = Context.new(scope1, Unit)
                val scope2 = ContextScope.new(scope1, context)
                val x = eval(scope2, "({ prop: 1 })").unwrap()
                context.setEmbedderData(0, x)
                run {
                    val value = context.getEmbedderData(scope2, 0).unwrap()
                    val key = String.new(scope2, "prop").unwrap()
                    val prop = value.cast().get(scope2, key.into())!!
                    val oneVal = Number.new(scope2, 1.0).into()
                    check(prop.sameValue(oneVal))
                }
                context.clearAllSlots()
                scope2.setDefaultContext(context)
            }
            snapshotCreator.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        val startupData1 = run {
            val snapshotCreator1 = Isolate.snapshotCreatorFromExistingSnapshot(startupData, null, null)
            run {
                scope(scope, snapshotCreator1)
                val context1 = Context.new(scope, Unit)
                val scope3 = ContextScope.new(scope, context1)
                run {
                    val value1 = context1.getEmbedderData(scope3, 0).unwrap()
                    val key1 = String.new(scope3, "prop").unwrap()
                    val prop1 = value1.cast().get(scope3, key1.into())!!
                    val oneVal1 = Number.new(scope3, 1.0).into()
                    check(prop1.sameValue(oneVal1))
                }
                run {
                    val x1 = String.new(scope3, "prop2").unwrap().into()
                    context1.setEmbedderData(2, x1)
                    val value2 = context1.getEmbedderData(scope3, 2).unwrap()
                    check(value2.sameValue(x1))
                }
                context1.clearAllSlots()
                scope3.setDefaultContext(context1)
            }
            snapshotCreator1.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        run {
            val params = Isolate.createParams().snapshotBlob(startupData1)
            val isolate = Isolate.new(params)
            run {
                scope(scope, isolate)
                val context2 = Context.new(scope, Unit)
                val scope4 = ContextScope.new(scope, context2)
                run {
                    val value3 = context2.getEmbedderData(scope4, 0).unwrap()
                    val key2 = String.new(scope4, "prop").unwrap()
                    val prop2 = value3.cast().get(scope4, key2.into())!!
                    val oneVal2 = Number.new(scope4, 1.0).into()
                    check(prop2.sameValue(oneVal2))
                }
                run {
                    val x2 = String.new(scope4, "prop2").unwrap().into()
                    val value4 = context2.getEmbedderData(scope4, 2).unwrap()
                    check(value4.sameValue(x2))
                }
            }
        }
    }

    @kotlin.test.Test
    public fun externalReferences() {
        // Allocate externals for the test.
        val externalPtr = mutPtrFromRustCast(Box.intoRaw(mutableListOf(0u.toUByte(), 1, 2, 3, 4).intoBoxedSlice()))
        // Push them to the external reference table.
        val refs = listOf(ExternalReference(function = ::fnCallback.mapFnTo()), ExternalReference(function = ::fnCallbackExternal.mapFnTo()), ExternalReference(pointer = externalPtr), ExternalReference(pointer = MutPtr(0L)))
        // Exercise the Debug impl
        println("$refs")
        // First we create the snapshot, there is a single global variable `a` set to
        // the value 3.
        val startupData = run {
            val snapshotCreator = Isolate.snapshotCreator(refs.toMutableList().into(), null)
            run {
                scope(scope, snapshotCreator)
                val context = Context.new(scope, Unit)
                val scope = ContextScope.new(scope, context)
                // create function using template
                val external = External.new(scope, externalPtr)
                val fnTemplate = FunctionTemplate.builder(::fnCallbackExternal).data(external.into()).build(scope)
                val function = fnTemplate.getFunction(scope).expect("Unable to create function")
                val global = context.global(scope)
                val key = String.new(scope, "F").unwrap()
                global.set(scope, key.into(), function.into())
                scope.setDefaultContext(context)
            }
            snapshotCreator.createBlob(FunctionCodeHandling.Clear).unwrap()
        }
        check(!startupData.isEmpty())
        // Now we try to load up the snapshot and check that `a` has the correct
        // value.
        run {
            val params = Isolate.createParams().snapshotBlob(startupData).externalReferences(refs.toMutableList().into())
            val isolate = Isolate.new(params)
            run {
                scope(scope, isolate)
                val context1 = Context.new(scope, Unit)
                val scope1 = ContextScope.new(scope, context1)
                val result = eval(scope1, "if(F() != 'wrong answer') throw 'boom1'")
                check(result == null)
                val result1 = eval(scope1, "if(F() != 'Hello callback!') throw 'boom2'")
                check(result1 != null)
            }
        }
    }

    @kotlin.test.Test
    public fun uint8Array() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "new Uint8Array([23,23,23,23])").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            source.toRustStringLossy(scope)
            val result: Local<ArrayBufferView> = script.run(scope).unwrap().tryInto().unwrap()
            check(result.byteLength() == 4)
            check(result.byteOffset() == 0)
            val dest = MutableList(4) { 0 }
            val copyBytes = result.copyContents(dest)
            check(copyBytes == 4)
            check(dest == listOf(23, 23, 23, 23))
            val maybeAb = result.buffer(scope)
            check(maybeAb != null)
            val ab = maybeAb.unwrap()
            val uint8Array = Uint8Array.new(scope, ab, 0, 0)
            check(uint8Array != null)
        }
    }

    // Note: previous versions of this test checked MAX_LENGTH as well however with sandbox,
    // this does not seem to be well defined anymore.
    @kotlin.test.Test
    public fun typedArrayConstructors() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val ab = ArrayBuffer.new(scope, 8)
        val t = Uint8Array.new(scope, ab, 0, 0).unwrap()
        check(t.isUint8Array())
        check(t.length() == 0)
        val t1 = Uint8ClampedArray.new(scope, ab, 0, 0).unwrap()
        check(t1.isUint8ClampedArray())
        check(t1.length() == 0)
        val t2 = Int8Array.new(scope, ab, 0, 0).unwrap()
        check(t2.isInt8Array())
        check(t2.length() == 0)
        val t3 = Uint16Array.new(scope, ab, 0, 0).unwrap()
        check(t3.isUint16Array())
        check(t3.length() == 0)
        val t4 = Int16Array.new(scope, ab, 0, 0).unwrap()
        check(t4.isInt16Array())
        check(t4.length() == 0)
        val t5 = Uint32Array.new(scope, ab, 0, 0).unwrap()
        check(t5.isUint32Array())
        check(t5.length() == 0)
        val t6 = Int32Array.new(scope, ab, 0, 0).unwrap()
        check(t6.isInt32Array())
        check(t6.length() == 0)
        val t7 = Float16Array.new(scope, ab, 0, 0).unwrap()
        check(t7.isFloat16Array())
        check(t7.length() == 0)
        val t8 = Float32Array.new(scope, ab, 0, 0).unwrap()
        check(t8.isFloat32Array())
        check(t8.length() == 0)
        val t9 = Float64Array.new(scope, ab, 0, 0).unwrap()
        check(t9.isFloat64Array())
        check(t9.length() == 0)
        val t10 = BigUint64Array.new(scope, ab, 0, 0).unwrap()
        check(t10.isBigUint64Array())
        check(t10.length() == 0)
        val t11 = BigInt64Array.new(scope, ab, 0, 0).unwrap()
        check(t11.isBigInt64Array())
        check(t11.length() == 0)
        // v8.ArrayBuffer.new raises a fatal if the length is > kMaxLength, so we test this behavior
        // through the JS side of things, where a non-fatal RangeError is thrown in such cases.
        run {
            tcScope(scope, scope)
            eval(scope, "new Uint8Array(${Uint8Array.MAX_LENGTH + 1})")
            // Array is too big (> maxLength) - expecting this threw a RangeError
            check(scope.hasCaught())
        }
    }

    @kotlin.test.Test
    public fun dynamicImport() {
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        fun dynamicImportCb(scope: PinScope, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importAttributes: Local<FixedArray>): Local<Promise>? {
            check(specifier.strictEquals(String.new(scope, "bar.js").unwrap().into()))
            val e = String.new(scope, "boom").unwrap()
            scope.throwException(e.into())
            CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
            return null
        }
        val isolate = Isolate.new(Unit)
        isolate.setHostImportModuleDynamicallyCallback(::dynamicImportCb)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val result = eval(scope, "(async function () {\nlet x = await import('bar.js');\n})();")
            check(result != null)
            check(CALL_COUNT.load(Ordering.SeqCst) == 1)
        }
    }

    @kotlin.test.Test
    public fun sharedArrayBuffer() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val sab = SharedArrayBuffer.new(scope, 16).unwrap()
            val sharedBs1 = sab.getBackingStore()
            sharedBs1[5].set(12)
            sharedBs1[12].set(52)
            val global = context.global(scope)
            val key = String.new(scope, "shared").unwrap()
            val r = global.createDataProperty(scope, key.into(), sab.into()).unwrap()
            check(r)
            val source = String.new(scope, "sharedBytes = new Uint8Array(shared);\n        sharedBytes[2] = 16;\n        sharedBytes[14] = 62;\n        sharedBytes[5] + sharedBytes[12]").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            val result: Local<Integer> = script.run(scope).unwrap().tryInto().unwrap()
            check(result.value() == 64)
            check(sharedBs1[2].get() == 16)
            check(sharedBs1[14].get() == 62)
            val data: List<UByte> = mutableListOf(0, 1, 2, 3, 4, 5, 6, 7, 8, 9).intoBoxedSlice()
            val bs = SharedArrayBuffer.newBackingStoreFromBoxedSlice(data)
            check(bs.byteLength() == 10)
            check(bs.isShared())
            val sharedBs2 = bs.makeShared()
            check(sharedBs2.byteLength() == 10)
            check(sharedBs2.isShared())
            val ab = SharedArrayBuffer.withBackingStore(scope, sharedBs2)
            val sharedBs3 = ab.getBackingStore()
            check(sharedBs3.byteLength() == 10)
            check(sharedBs3[0].get() == 0)
            check(sharedBs3[9].get() == 9)
            // Empty
            val ab1 = SharedArrayBuffer.new(scope, 0).unwrap()
            check(ab1.byteLength() == 0)
            check(ab1.getBackingStore().isShared())
        }
    }

    @kotlin.test.Test
    public fun typeofChecker() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val value1 = eval(scope, "").unwrap()
        val typeOf = value1.typeOf(scope)
        val value2 = eval(scope, "").unwrap()
        val typeOf2 = value2.typeOf(scope)
        check(typeOf == typeOf2)
        val value3 = eval(scope, "1").unwrap()
        val typeOf3 = value3.typeOf(scope)
        check(typeOf2 != typeOf3)
    }

    @kotlin.test.Test
    public fun valueChecker() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val value = eval(scope, "undefined").unwrap()
            check(value.isUndefined())
            check(value.isNullOrUndefined())
            check(value == value)
            check(value == Local.tryFrom(value).unwrap())
            check(value == undefined(scope))
            check(value != nullVal(scope))
            check(value != Boolean.new(scope, false))
            check(value != Integer.new(scope, 0))
            val value1 = eval(scope, "null").unwrap()
            check(value1.isNull())
            check(value1.isNullOrUndefined())
            check(value1 == value1)
            check(value1 == Local.tryFrom(value1).unwrap())
            check(value1 == nullVal(scope))
            check(value1 == Global.new(scope, value1))
            check(Global.new(scope, value1) == Global.new(scope, value1))
            check(Global.new(scope, value1) == nullVal(scope))
            check(value1 != undefined(scope))
            check(value1 != Boolean.new(scope, false))
            check(value1 != Integer.new(scope, 0))
            check(value1.toBoolean(scope) == Boolean.new(scope, false))
            check(!value1.booleanValue(scope))
            val value2 = eval(scope, "true").unwrap()
            check(value2.isBoolean())
            check(value2.isTrue())
            check(!value2.isFalse())
            check(value2 == value2)
            check(value2 == Local.tryFrom(value2).unwrap())
            check(value2 == Boolean.new(scope, true))
            check(value2 == Global.new(scope, value2))
            check(Global.new(scope, value2) == Global.new(scope, value2))
            check(Global.new(scope, value2) == eval(scope, "!false").unwrap())
            check(Global.new(scope, value2) != eval(scope, "1").unwrap())
            check(value2 != Boolean.new(scope, false))
            check(value2.booleanValue(scope))
            val value3 = eval(scope, "false").unwrap()
            check(value3.isBoolean())
            check(!value3.isTrue())
            check(value3.isFalse())
            check(value3 == value3)
            check(value3 == Local.tryFrom(value3).unwrap())
            check(value3 == Boolean.new(scope, false))
            check(value3 == Global.new(scope, value3))
            check(Global.new(scope, value3) == Global.new(scope, value3))
            check(Global.new(scope, value3) == eval(scope, "!true").unwrap())
            check(Global.new(scope, value3) != eval(scope, "0").unwrap())
            check(value3 != Boolean.new(scope, true))
            check(value3 != nullVal(scope))
            check(value3 != undefined(scope))
            check(value3 != Integer.new(scope, 0))
            check(!value3.booleanValue(scope))
            val value4 = eval(scope, "'name'").unwrap()
            check(value4.isName())
            check(value4.isString())
            check(value4 == value4)
            check(value4 == Local.tryFrom(value4).unwrap())
            check(value4 == String.new(scope, "name").unwrap())
            check(value4 != String.new(scope, "name\u0000").unwrap())
            check(value4 != Object.new(scope))
            check(value4.toBoolean(scope) == Boolean.new(scope, true))
            check(value4.booleanValue(scope))
            val value5 = eval(scope, "Symbol()").unwrap()
            check(value5.isName())
            check(value5.isSymbol())
            check(value5 == value5)
            check(value5 == Local.tryFrom(value5).unwrap())
            check(value5 == Global.new(scope, value5))
            check(Global.new(scope, value5) == Global.new(scope, value5))
            check(value5 != eval(scope, "Symbol()").unwrap())
            check(Global.new(scope, value5) != eval(scope, "Symbol()").unwrap())
            val value6 = eval(scope, "() => 0").unwrap()
            check(value6.isFunction())
            check(value6 == value6)
            check(value6 == Local.tryFrom(value6).unwrap())
            check(value6 == Global.new(scope, value6))
            check(Global.new(scope, value6) == Global.new(scope, value6))
            check(value6 != eval(scope, "() => 0").unwrap())
            check(Global.new(scope, value6) != eval(scope, "() => 0").unwrap())
            val value7 = eval(scope, "async () => 0").unwrap()
            check(value7.isAsyncFunction())
            check(value7 == value7)
            check(value7 == Local.tryFrom(value7).unwrap())
            check(Global.new(scope, value7) == Global.new(scope, value7))
            check(value7 != Object.new(scope))
            check(Global.new(scope, value7) != Object.new(scope))
            val value8 = eval(scope, "[]").unwrap()
            check(value8.isArray())
            check(value8 == value8)
            check(value8 == Local.tryFrom(value8).unwrap())
            check(value8 != Array.new(scope, 0))
            val value9 = eval(scope, "9007199254740995n").unwrap()
            check(value9.isBigInt())
            check(value9.toBigInt(scope) != null)
            check(value9 == value9)
            check(value9 == Local.tryFrom(value9).unwrap())
            check(value9 == eval(scope, "1801439850948199n * 5n").unwrap())
            check(value9 != eval(scope, "1801439850948199 * 5").unwrap())
            val detailString = value9.toDetailString(scope).unwrap()
            val detailString1 = detailString.toRustStringLossy(scope)
            check("9007199254740995" == detailString1)
            val value10 = eval(scope, "123").unwrap()
            check(value10.isNumber())
            check(value10.isInt32())
            check(value10.isUint32())
            check(value10 == value10)
            check(value10 == Local.tryFrom(value10).unwrap())
            check(value10 == Integer.new(scope, 123))
            check(value10 == Number.new(scope, 123.0))
            check(value10 == value10.toInt32(scope).unwrap())
            check(value10 != value10.toString(scope).unwrap())
            check(123 == value10.toUint32(scope).unwrap().value())
            check(123 == value10.toInt32(scope).unwrap().value())
            check(123 == value10.toInteger(scope).unwrap().value())
            check(123 == value10.integerValue(scope).unwrap())
            check(123 == value10.uint32Value(scope).unwrap())
            check(123 == value10.int32Value(scope).unwrap())
            val value11 = eval(scope, "12.3").unwrap()
            check(value11.isNumber())
            check(!value11.isInt32())
            check(!value11.isUint32())
            check(value11 == value11)
            check(value11 == Local.tryFrom(value11).unwrap())
            check(value11 == Number.new(scope, 12.3))
            check(value11 != value11.toInteger(scope).unwrap())
            check(12.3 - value11.numberValue(scope).unwrap() < 0.00001)
            val value12 = eval(scope, "-123").unwrap()
            check(value12.isNumber())
            check(value12.isInt32())
            check(!value12.isUint32())
            check(value12 == value12)
            check(value12 == Local.tryFrom(value12).unwrap())
            check(value12 == Integer.new(scope, -123))
            check(value12 == Number.new(scope, -123.0))
            check(value12 != String.new(scope, "-123").unwrap())
            check(value12 == Integer.newFromUnsigned(scope, (-123).toUInt()).toInt32(scope).unwrap())
            // The following test does not pass. This appears to be a V8 bug.
            // assert(value != value.toUint32(scope).unwrap());
            val value13 = eval(scope, "NaN").unwrap()
            check(value13.isNumber())
            check(!value13.isInt32())
            check(!value13.isUint32())
            check(!value13.strictEquals(value13))
            check(value13.toString(scope).unwrap() == String.new(scope, "NaN").unwrap())
            val value14 = eval(scope, "({})").unwrap()
            check(value14.isObject())
            check(value14 == value14)
            check(value14 == Local.tryFrom(value14).unwrap())
            check(value14 == Global.new(scope, value14))
            check(Global.new(scope, value14) == Global.new(scope, value14))
            check(value14 != Object.new(scope))
            check(Global.new(scope, value14) != Object.new(scope))
            val value15 = eval(scope, "new Date()").unwrap()
            check(value15.isDate())
            check(value15 == value15)
            check(value15 == Local.tryFrom(value15).unwrap())
            check(value15 != eval(scope, "new Date()").unwrap())
            val value16 = eval(scope, "(function(){return arguments})()").unwrap()
            check(value16.isArgumentsObject())
            check(value16 == value16)
            check(value16 == Local.tryFrom(value16).unwrap())
            check(value16 != Object.new(scope))
            val value17 = eval(scope, "new Promise(function(){})").unwrap()
            check(value17.isPromise())
            check(value17 == value17)
            check(value17 == Local.tryFrom(value17).unwrap())
            check(value17 != Object.new(scope))
            val value18 = eval(scope, "new Map()").unwrap()
            check(value18.isMap())
            check(value18 == value18)
            check(value18 == Local.tryFrom(value18).unwrap())
            check(value18 != Object.new(scope))
            val value19 = eval(scope, "new Set").unwrap()
            check(value19.isSet())
            check(value19 == value19)
            check(value19 == Local.tryFrom(value19).unwrap())
            check(value19 != Object.new(scope))
            val value20 = eval(scope, "new Map().entries()").unwrap()
            check(value20.isMapIterator())
            check(value20 == value20)
            check(value20 == Local.tryFrom(value20).unwrap())
            check(value20 != Object.new(scope))
            val value21 = eval(scope, "new Set().entries()").unwrap()
            check(value21.isSetIterator())
            check(value21 == value21)
            check(value21 == Local.tryFrom(value21).unwrap())
            check(value21 != Object.new(scope))
            val value22 = eval(scope, "\n    function* values() {\n      for (var i = 0; i < arguments.length; i++) {\n        yield arguments[i];\n      }\n    }\n    values(1, 2, 3)").unwrap()
            check(value22.isGeneratorObject())
            check(value22 == value22)
            check(value22 == Local.tryFrom(value22).unwrap())
            check(value22 != Object.new(scope))
            val value23 = eval(scope, "new WeakMap()").unwrap()
            check(value23.isWeakMap())
            check(value23 == value23)
            check(value23 == Local.tryFrom(value23).unwrap())
            check(value23 != Object.new(scope))
            val value24 = eval(scope, "new WeakSet()").unwrap()
            check(value24.isWeakSet())
            check(value24 == value24)
            check(value24 == Local.tryFrom(value24).unwrap())
            check(value24 != Object.new(scope))
            val value25 = eval(scope, "new ArrayBuffer(8)").unwrap()
            check(value25.isArrayBuffer())
            check(value25 == value25)
            check(value25 == Local.tryFrom(value25).unwrap())
            check(value25 != Object.new(scope))
            val value26 = eval(scope, "new Uint8Array([])").unwrap()
            check(value26.isUint8Array())
            check(value26.isArrayBufferView())
            check(value26.isTypedArray())
            check(value26 == value26)
            check(value26 == Local.tryFrom(value26).unwrap())
            check(value26 != Object.new(scope))
            val value27 = eval(scope, "new Uint8ClampedArray([])").unwrap()
            check(value27.isUint8ClampedArray())
            check(value27.isArrayBufferView())
            check(value27.isTypedArray())
            check(value27 == value27)
            check(value27 == Local.tryFrom(value27).unwrap())
            check(value27 != Object.new(scope))
            val value28 = eval(scope, "new Int8Array([])").unwrap()
            check(value28.isInt8Array())
            check(value28.isArrayBufferView())
            check(value28.isTypedArray())
            check(value28 == value28)
            check(value28 == Local.tryFrom(value28).unwrap())
            check(value28 != Object.new(scope))
            val value29 = eval(scope, "new Uint16Array([])").unwrap()
            check(value29.isUint16Array())
            check(value29.isArrayBufferView())
            check(value29.isTypedArray())
            check(value29 == value29)
            check(value29 == Local.tryFrom(value29).unwrap())
            check(value29 != Object.new(scope))
            val value30 = eval(scope, "new Int16Array([])").unwrap()
            check(value30.isInt16Array())
            check(value30.isArrayBufferView())
            check(value30.isTypedArray())
            check(value30 == value30)
            check(value30 == Local.tryFrom(value30).unwrap())
            check(value30 != Object.new(scope))
            val value31 = eval(scope, "new Uint32Array([])").unwrap()
            check(value31.isUint32Array())
            check(value31.isArrayBufferView())
            check(value31.isTypedArray())
            check(value31 == value31)
            check(value31 == Local.tryFrom(value31).unwrap())
            check(value31 != Object.new(scope))
            val value32 = eval(scope, "new Int32Array([])").unwrap()
            check(value32.isInt32Array())
            check(value32.isArrayBufferView())
            check(value32.isTypedArray())
            check(value32 == value32)
            check(value32 == Local.tryFrom(value32).unwrap())
            check(value32 != Object.new(scope))
            val value33 = eval(scope, "new Float32Array([])").unwrap()
            check(value33.isFloat32Array())
            check(value33.isArrayBufferView())
            check(value33.isTypedArray())
            check(value33 == value33)
            check(value33 == Local.tryFrom(value33).unwrap())
            check(value33 != Object.new(scope))
            val value34 = eval(scope, "new Float64Array([])").unwrap()
            check(value34.isFloat64Array())
            check(value34.isArrayBufferView())
            check(value34.isTypedArray())
            check(value34 == value34)
            check(value34 == Local.tryFrom(value34).unwrap())
            check(value34 != Object.new(scope))
            val value35 = eval(scope, "new BigInt64Array([])").unwrap()
            check(value35.isBigInt64Array())
            check(value35.isArrayBufferView())
            check(value35.isTypedArray())
            check(value35 == value35)
            check(value35 == Local.tryFrom(value35).unwrap())
            check(value35 != Object.new(scope))
            val value36 = eval(scope, "new BigUint64Array([])").unwrap()
            check(value36.isBigUint64Array())
            check(value36.isArrayBufferView())
            check(value36.isTypedArray())
            check(value36 == value36)
            check(value36 == Local.tryFrom(value36).unwrap())
            check(value36 != Object.new(scope))
            val value37 = eval(scope, "new SharedArrayBuffer(64)").unwrap()
            check(value37.isSharedArrayBuffer())
            check(value37 == value37)
            check(value37 == Local.tryFrom(value37).unwrap())
            check(value37 != Object.new(scope))
            val value38 = eval(scope, "new Proxy({},{})").unwrap()
            check(value38.isProxy())
            check(value38 == value38)
            check(value38 == Local.tryFrom(value38).unwrap())
            check(value38 != Object.new(scope))
            // Other checker, Just check if it can be called
            value38.isExternal()
            value38.isModuleNamespaceObject()
            value38.isWasmModuleObject()
        }
    }

    @kotlin.test.Test
    public fun tryFromData() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val moduleSource = mockSource(scope, "answer.js", "fail()")
        val functionCallback =
            {
                error("unreachable")
            }
        val functionTemplate = FunctionTemplate.new(scope, functionCallback)
        val d: Local<Data> = functionTemplate.into()
        check(d.isFunctionTemplate())
        check(!d.isModule())
        check(!d.isObjectTemplate())
        check(!d.isPrivate())
        check(!d.isValue())
        check(Local.tryFrom(d).unwrap() == functionTemplate)
        val module = compileModule(scope, moduleSource).unwrap()
        val d1: Local<Data> = module.into()
        check(!d1.isFunctionTemplate())
        check(d1.isModule())
        check(!d1.isObjectTemplate())
        check(!d1.isPrivate())
        check(!d1.isValue())
        check(Local.tryFrom(d1).unwrap() == module)
        val objectTemplate = ObjectTemplate.new(scope)
        val d2: Local<Data> = objectTemplate.into()
        check(!d2.isFunctionTemplate())
        check(!d2.isModule())
        check(d2.isObjectTemplate())
        check(!d2.isPrivate())
        check(!d2.isValue())
        check(Local.tryFrom(d2).unwrap() == objectTemplate)
        val p: Local<Data> = Private.new(scope, null).into()
        check(!p.isFunctionTemplate())
        check(!p.isModule())
        check(!p.isObjectTemplate())
        check(p.isPrivate())
        check(!p.isValue())
        val values: List<Local<Value>> = listOf(nullVal(scope).into(), undefined(scope).into(), BigInt.newFromU64(scope, 1337).into(), Boolean.new(scope, true).into(), Function.new(scope, functionCallback).unwrap().into(), Number.new(scope, 42.0).into(), Object.new(scope).into(), Symbol.new(scope, null).into(), String.new(scope, "hello").unwrap().into())
        for (v in values) {
            val d3: Local<Data> = v.into()
            check(!d3.isFunctionTemplate())
            check(!d3.isModule())
            check(!d3.isObjectTemplate())
            check(!d3.isPrivate())
            check(d3.isValue())
            check(Local.tryFrom(d3).unwrap() == v)
        }
    }

    @kotlin.test.Test
    public fun tryFromValue() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            run {
                val value: Local<Value> = undefined(scope).into()
                check(run {
                    val matchVal = Local.tryFrom(value)
                    when {
                        matchVal is Result.Err<*, *> && matchVal.errValue() is DataError.BadType && (matchVal.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal = matchVal.errValue()
                            val expected = (errValueVal as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal1 = Local.tryFrom(value)
                    when {
                        matchVal1 is Result.Err<*, *> && matchVal1.errValue() is DataError.BadType && (matchVal1.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal1 = matchVal1.errValue()
                            val expected1 = (errValueVal1 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
            }
            run {
                val value1: Local<Value> = Boolean.new(scope, true).into()
                val primitive = Local.tryFrom(value1).unwrap()
                check(run {
                    val matchVal2 = Local.tryFrom(value1)
                    when {
                        matchVal2 is Result.Err<*, *> && matchVal2.errValue() is DataError.BadType && (matchVal2.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal2 = matchVal2.errValue()
                            val expected2 = (errValueVal2 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal3 = Local.tryFrom(primitive)
                    when {
                        matchVal3 is Result.Err<*, *> && matchVal3.errValue() is DataError.BadType && (matchVal3.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal3 = matchVal3.errValue()
                            val expected3 = (errValueVal3 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
            }
            run {
                val value2: Local<Value> = Number.new(scope, -1234.0).into()
                val primitive1 = Local.tryFrom(value2).unwrap()
                val number = Local.tryFrom(value2).unwrap()
                val number = Local.tryFrom(primitive1).unwrap()
                val integer = Local.tryFrom(value2).unwrap()
                val integer = Local.tryFrom(number).unwrap()
                check(run {
                    val matchVal4 = Local.tryFrom(value2)
                    when {
                        matchVal4 is Result.Err<*, *> && matchVal4.errValue() is DataError.BadType && (matchVal4.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal4 = matchVal4.errValue()
                            val expected4 = (errValueVal4 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal5 = Local.tryFrom(primitive1)
                    when {
                        matchVal5 is Result.Err<*, *> && matchVal5.errValue() is DataError.BadType && (matchVal5.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal5 = matchVal5.errValue()
                            val expected5 = (errValueVal5 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal6 = Local.tryFrom(integer)
                    when {
                        matchVal6 is Result.Err<*, *> && matchVal6.errValue() is DataError.BadType && (matchVal6.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal6 = matchVal6.errValue()
                            val expected6 = (errValueVal6 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
            }
            run {
                val value3: Local<Value> = eval(scope, "(() => {})").unwrap()
                val obj = Local.tryFrom(value3).unwrap()
                check(run {
                    val matchVal7 = Local.tryFrom(value3)
                    when {
                        matchVal7 is Result.Err<*, *> && matchVal7.errValue() is DataError.BadType && (matchVal7.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal7 = matchVal7.errValue()
                            val expected7 = (errValueVal7 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal8 = Local.tryFrom(value3)
                    when {
                        matchVal8 is Result.Err<*, *> && matchVal8.errValue() is DataError.BadType && (matchVal8.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal8 = matchVal8.errValue()
                            val expected8 = (errValueVal8 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal9 = Local.tryFrom(value3)
                    when {
                        matchVal9 is Result.Err<*, *> && matchVal9.errValue() is DataError.BadType && (matchVal9.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal9 = matchVal9.errValue()
                            val expected9 = (errValueVal9 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal10 = Local.tryFrom(obj)
                    when {
                        matchVal10 is Result.Err<*, *> && matchVal10.errValue() is DataError.BadType && (matchVal10.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal10 = matchVal10.errValue()
                            val expected10 = (errValueVal10 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal11 = Local.tryFrom(value3)
                    when {
                        matchVal11 is Result.Err<*, *> && matchVal11.errValue() is DataError.BadType && (matchVal11.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal11 = matchVal11.errValue()
                            val expected11 = (errValueVal11 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
                check(run {
                    val matchVal12 = Local.tryFrom(obj)
                    when {
                        matchVal12 is Result.Err<*, *> && matchVal12.errValue() is DataError.BadType && (matchVal12.errValue() as DataError.BadType).expected == "Any" -> {
                            val errValueVal12 = matchVal12.errValue()
                            val expected12 = (errValueVal12 as DataError.BadType).expected
                            true
                        }
                        else -> false
                    }
                })
            }
        }
    }

    @kotlin.test.Test
    public fun inspectorCanDispatchMethod() {
        val message = "Runtime.enable"
        val message1 = message.intoBytes()
        val stringView = StringView.from(message1)
        check(V8InspectorSession.canDispatchMethod(stringView))
        val message2 = "Debugger.enable"
        val message3 = message2.intoBytes()
        val stringView1 = StringView.from(message3)
        check(V8InspectorSession.canDispatchMethod(stringView1))
        val message4 = "Profiler.enable"
        val message5 = message4.intoBytes()
        val stringView2 = StringView.from(message5)
        check(V8InspectorSession.canDispatchMethod(stringView2))
        val message6 = "HeapProfiler.enable"
        val message7 = message6.intoBytes()
        val stringView3 = StringView.from(message7)
        check(V8InspectorSession.canDispatchMethod(stringView3))
        val message8 = "Console.enable"
        val message9 = message8.intoBytes()
        val stringView4 = StringView.from(message9)
        check(V8InspectorSession.canDispatchMethod(stringView4))
        val message10 = "Schema.getDomains"
        val message11 = message10.intoBytes()
        val stringView5 = StringView.from(message11)
        check(V8InspectorSession.canDispatchMethod(stringView5))
        val message12 = "Foo.enable"
        val message13 = message12.intoBytes()
        val stringView6 = StringView.from(message13)
        check(!V8InspectorSession.canDispatchMethod(stringView6))
        val message14 = "Bar.enable"
        val message15 = message14.intoBytes()
        val stringView7 = StringView.from(message15)
        check(!V8InspectorSession.canDispatchMethod(stringView7))
    }

    @kotlin.test.Test
    public fun inspectorDispatchProtocolMessage() {
        val isolate = Isolate.new(Unit)
        val defaultClient = ClientCounter.new()
        val inspectorClient = V8InspectorClient.new(defaultClient.clone())
        val inspector = V8Inspector.create(isolate, inspectorClient)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val name = "".encodeToByteArray()
        val nameView = StringView.from(name)
        val auxData = StringView.from(name)
        inspector.contextCreated(context, 1, nameView, auxData)
        val counter = ChannelCounter.new()
        val state = "{}".encodeToByteArray()
        val stateView = StringView.from(state)
        val session = inspector.connect(1, Channel.new(counter.clone()), stateView, V8InspectorClientTrustLevel.Untrusted)
        val message = "{\"id\":1,\"method\":\"Network.enable\",\"params\":{\"maxPostDataSize\":65536}}"
        val message1 = message.intoBytes()
        val stringView = StringView.from(message1)
        session.dispatchProtocolMessage(stringView)
        counter.state.borrow().use { state1 ->
            check(state1.countSendResponse == 1)
            check(state1.countSendNotification == 0)
            check(state1.countFlushProtocolNotifications == 0)
            inspector.contextDestroyed(context)
        }
    }

    @kotlin.test.Test
    public fun inspectorExceptionThrown() {
        val isolate = Isolate.new(Unit)
        val defaultClient = ClientCounter.new()
        val inspectorClient = V8InspectorClient.new(defaultClient.clone())
        val inspector = V8Inspector.create(isolate, inspectorClient)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val name = "".encodeToByteArray()
        val nameView = StringView.from(name)
        val auxData = "".encodeToByteArray()
        val auxDataView = StringView.from(auxData)
        inspector.contextCreated(context, 1, nameView, auxDataView)
        val channel = ChannelCounter.new()
        val state = "{}".encodeToByteArray()
        val stateView = StringView.from(state)
        val session = inspector.connect(1, Channel.new(channel.clone()), stateView, V8InspectorClientTrustLevel.Untrusted)
        val message = "{\"id\":1,\"method\":\"Runtime.enable\"}"
        val message1 = message.intoBytes()
        val stringView = StringView.from(message1)
        session.dispatchProtocolMessage(stringView)
        run {
            channel.state.borrow().use { state1 ->
                check(state1.countSendResponse == 1)
                check(state1.countSendNotification == 1)
                check(state1.countFlushProtocolNotifications == 0)
            }
        }
        check(channel.state.borrow().countSendNotification == 2)
        val notification = channel.state.borrow().notifications.get(1)!!.clone()
        val expectedNotification = "{\"method\":\"Runtime.exceptionThrown\",\"params\":{\"timestamp\":0,\"exceptionDetails\":{\"exceptionId\":1,\"text\":\"test exception\",\"lineNumber\":0,\"columnNumber\":0,\"scriptId\":\"1\",\"url\":\"file://exception.js\",\"exception\":{\"type\":\"object\",\"subtype\":\"error\",\"className\":\"Error\",\"description\":\"Error: This is a test error\",\"objectId\":\"1.1.1\",\"preview\":{\"type\":\"object\",\"subtype\":\"error\",\"description\":\"Error: This is a test error\",\"overflow\":false,\"properties\":[{\"name\":\"stack\",\"type\":\"string\",\"value\":\"Error: This is a test error\"},{\"name\":\"message\",\"type\":\"string\",\"value\":\"This is a test error\"}]}},\"executionContextId\":1}}}"
        check(notification == expectedNotification)
    }

    @kotlin.test.Test
    public fun inspectorSchedulePauseOnNextStatement() {
        val isolate = Isolate.new(Unit)
        val client = ClientCounter.new()
        val inspectorClient = V8InspectorClient.new(client.clone())
        val inspector = V8Inspector.create(isolate, inspectorClient)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val channel = ChannelCounter.new()
        val state = "{}".encodeToByteArray()
        val stateView = StringView.from(state)
        val session = inspector.connect(1, Channel.new(channel.clone()), stateView, V8InspectorClientTrustLevel.FullyTrusted)
        val name = "".encodeToByteArray()
        val nameView = StringView.from(name)
        val auxData = StringView.from(name)
        inspector.contextCreated(context, 1, nameView, auxData)
        // In order for schedulePauseOnNextStatement to work, it seems you need
        // to first enable the debugger.
        val message = "{\"id\":1,\"method\":\"Debugger.enable\"}"
        val message1 = message.intoBytes()
        val message2 = StringView.from(message1)
        session.dispatchProtocolMessage(message2)
        // The following commented out block seems to act similarly to
        // schedulePauseOnNextStatement. I'm not sure if they have the exact same
        // effect tho.
        // let message = String.from(r#"("id":2,"method":"Debugger.pause")"#);
        // let message = &message.intoBytes()[..];
        // let message = StringView.from(message);
        // session.dispatchProtocolMessage(&message);
        val reason = "".encodeToByteArray()
        val reason1 = StringView.from(reason)
        val detail = "".encodeToByteArray()
        val detail1 = StringView.from(detail)
        session.schedulePauseOnNextStatement(reason1, detail1)
        run {
            channel.state.borrow().use { state1 ->
                check(state1.countSendResponse == 1)
                check(state1.countSendNotification == 0)
                check(state1.countFlushProtocolNotifications == 0)
                client.state.borrow().use { clientState ->
                    check(clientState.countRunMessageLoopOnPause == 0)
                    check(clientState.countQuitMessageLoopOnPause == 0)
                    check(clientState.countRunIfWaitingForDebugger == 0)
                }
            }
        }
        val r = eval(scope, "1+2").unwrap()
        check(r.isNumber())
        run {
            channel.state.borrow().use { state2 ->
                check(state2.countSendResponse == 1)
                check(state2.countSendNotification == 3)
                check(state2.countFlushProtocolNotifications == 1)
                client.state.borrow().use { clientState1 ->
                    check(clientState1.countRunMessageLoopOnPause == 1)
                    check(clientState1.countQuitMessageLoopOnPause == 0)
                    check(clientState1.countRunIfWaitingForDebugger == 0)
                    check(clientState1.countGenerateUniqueId != 0L)
                }
            }
        }
    }

    @kotlin.test.Test
    public fun inspectorConsoleApiMessage() {
        open class Client(
            public var messages: RefCell<List<String>>,
        ) : V8InspectorClientImpl {
            public open fun clone(): Client = Client(messages)

            public open fun new(): Client = Client(messages = RefCell.new(mutableListOf()))

            public open fun consoleApiMessage(contextGroupId: Int, level: Int, message: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
                this.messages.borrowMut().push(message.toString())
            }
        }
        val isolate = Isolate.new(Unit)
        val client = Client.new()
        val inspectorClient = V8InspectorClient.new(client.clone())
        val inspector = V8Inspector.create(isolate, inspectorClient)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val name = "".encodeToByteArray()
        val nameView = StringView.from(name)
        val auxData = "{\"isDefault\": true}".encodeToByteArray()
        val auxDataView = StringView.from(auxData)
        inspector.contextCreated(context, 1, nameView, auxDataView)
        val source = "\n    console.log(\"one\");\n    console.error(\"two\");\n    console.trace(\"three\");\n  "
        eval(scope, source).unwrap()
        check(client.messages.borrow().asSlice() == listOf("one", "two", "three"))
    }

    @kotlin.test.Test
    public fun contextFromObjectTemplate() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val objectTempl = ObjectTemplate.new(scope)
            val functionTempl = FunctionTemplate.new(scope, ::fortytwoCallback)
            val name = String.new(scope, "f").unwrap()
            objectTempl.set(name.into(), functionTempl.into())
            val context = Context.new(scope, Unit.copy(globalTemplate = objectTempl))
            val scope = ContextScope.new(scope, context)
            val actual = eval(scope, "f()").unwrap()
            val expected = Integer.new(scope, 42)
            check(expected.strictEquals(actual))
        }
    }

    @kotlin.test.Test
    public fun takeHeapSnapshot() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = "\n      {\n        class Eyecatcher {}\n        const eyecatchers = globalThis.eyecatchers = [];\n        for (let i = 0; i < 1e4; i++) eyecatchers.push(new Eyecatcher);\n      }\n    "
            eval(scope, source).unwrap()
            val vec = mutableListOf()
            scope.takeHeapSnapshot({ chunk ->
                vec.addAll(chunk)
                true
            })
            val s = String.fromUtf8(vec).unwrap()
            check(s.contains("Eyecatcher"))
        }
    }

    @kotlin.test.Test
    public fun getConstructorName() {
        fun checkCtorName(scope: PinScope, script: String, expectedName: String) {
            val value = eval(scope, script).unwrap()
            val obj: Local<Object> = value.tryInto().unwrap()
            check(obj.getConstructorName().toRustStringLossy(scope) == expectedName)
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val code = "\n  function Parent() {};\n  function Child() {};\n  Child.prototype = new Parent();\n  Child.prototype.constructor = Child;\n  var outer = { inner: (0, function() { }) };\n  var p = new Parent();\n  var c = new Child();\n  var x = new outer.inner();\n  var proto = Child.prototype;\n  "
        eval(scope, code).unwrap()
        checkCtorName(scope, "p", "Parent")
        checkCtorName(scope, "c", "Child")
        checkCtorName(scope, "x", "outer.inner")
        checkCtorName(scope, "proto", "Parent")
    }

    @kotlin.test.Test
    public fun getPropertyAttributes() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val obj = eval(scope, "({ a: 1 })").unwrap()
        val obj1 = obj.toObject(scope).unwrap()
        val key = String.new(scope, "a").unwrap()
        val attrs = obj1.getPropertyAttributes(scope, key.into()).unwrap()
        check(!attrs.isReadOnly())
        check(!attrs.isDontEnum())
        check(!attrs.isDontDelete())
        check(attrs == null)
        val realProp = obj1.getRealNamedProperty(scope, key.into()).unwrap()
        check(realProp.isNumber())
        val realPropAttrs = obj1.getRealNamedPropertyAttributes(scope, key.into()).unwrap()
        check(!realPropAttrs.isReadOnly())
        check(!realPropAttrs.isDontEnum())
        check(!realPropAttrs.isDontDelete())
        check(realPropAttrs == null)
        // doesn't exist
        val key1 = String.new(scope, "b").unwrap()
        val attrs1 = obj1.getPropertyAttributes(scope, key1.into()).unwrap()
        check(attrs1 == null)
        // exception
        val key2 = eval(scope, "({ toString() { throw 'foo' } })").unwrap()
        tcScope(tc, scope)
        check(obj1.getPropertyAttributes(tc, key2) == null)
        check(tc.hasCaught())
    }

    @kotlin.test.Test
    public fun getOwnPropertyDescriptor() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val obj = eval(scope, "({ a: 1 })").unwrap()
        val obj1 = obj.toObject(scope).unwrap()
        val key = String.new(scope, "a").unwrap()
        val desc = obj1.getOwnPropertyDescriptor(scope, key.into()).unwrap()
        val desc1 = desc.toObject(scope).unwrap()
        val valueKey = String.new(scope, "value").unwrap()
        val value = desc1.get(scope, valueKey.into())!!
        check(value.isNumber())
        val writableKey = String.new(scope, "writable").unwrap()
        val writable = desc1.get(scope, writableKey.into())!!
        check(writable.isBoolean())
        check(writable.booleanValue(scope))
        val enumerableKey = String.new(scope, "enumerable").unwrap()
        val enumerable = desc1.get(scope, enumerableKey.into())!!
        check(enumerable.isBoolean())
        check(enumerable.booleanValue(scope))
        val configurableKey = String.new(scope, "configurable").unwrap()
        val configurable = desc1.get(scope, configurableKey.into())!!
        check(configurable.isBoolean())
        val getKey = String.new(scope, "get").unwrap()
        val get = desc1.get(scope, getKey.into())!!
        check(get.isUndefined())
        val setKey = String.new(scope, "set").unwrap()
        val set = desc1.get(scope, setKey.into())!!
        check(set.isUndefined())
        // doesn't exist
        val bKey = String.new(scope, "b").unwrap()
        val desc2 = obj1.getOwnPropertyDescriptor(scope, bKey.into()).unwrap()
        check(desc2.isUndefined())
    }

    @kotlin.test.Test
    public fun previewEntries() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            val obj = eval(scope, "var set = new Set([1,2,3]); set.delete(1); set.keys()").unwrap()
            val obj1 = obj.toObject(scope).unwrap()
            val (preview, isKeyValue) = obj1.previewEntries(scope)
            val preview1 = preview.unwrap()
            check(!isKeyValue)
            check(preview1.length() == 2)
            check(preview1.getIndex(scope, 0).unwrap().numberValue(scope).unwrap() == 2.0)
            check(preview1.getIndex(scope, 1).unwrap().numberValue(scope).unwrap() == 3.0)
        }
        run {
            val obj2 = eval(scope, "var set = new Set([1,2,3]); set.delete(2); set.entries()").unwrap()
            val obj3 = obj2.toObject(scope).unwrap()
            val (preview2, isKeyValue1) = obj3.previewEntries(scope)
            val preview3 = preview2.unwrap()
            check(isKeyValue1)
            check(preview3.length() == 4)
            val first = preview3.getIndex(scope, 0).unwrap().numberValue(scope).unwrap()
            val second = preview3.getIndex(scope, 2).unwrap().numberValue(scope).unwrap()
            check(first == 1.0)
            check(second == 3.0)
            check(first == preview3.getIndex(scope, 1).unwrap().numberValue(scope).unwrap())
            check(second == preview3.getIndex(scope, 3).unwrap().numberValue(scope).unwrap())
        }
    }

    @kotlin.test.Test
    public fun testPrototypeApi() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val obj = Object.new(scope)
            val protoObj = Object.new(scope)
            val keyLocal: Local<Value> = String.new(scope, "test_proto_key").unwrap().into()
            val valueLocal: Local<Value> = String.new(scope, "test_proto_value").unwrap().into()
            protoObj.set(scope, keyLocal, valueLocal)
            obj.setPrototype(scope, protoObj.into())
            check(obj.getPrototype(scope).unwrap().sameValue(protoObj.into()))
            val subGotten = obj.get(scope, keyLocal)!!
            check(subGotten.isString())
            check(subGotten.toRustStringLossy(scope) == "test_proto_value")
        }
        run {
            scope(scope, isolate)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val obj1 = Object.new(scope1)
            val nullVal = nullVal(scope1)
            obj1.setPrototype(scope1, nullVal.into())
            check(obj1.getPrototype(scope1).unwrap().isNull())
        }
        run {
            scope(scope, isolate)
            val context2 = Context.new(scope, Unit)
            val scope2 = ContextScope.new(scope, context2)
            val value = eval(scope2, "({ __proto__: null })").unwrap()
            val obj2 = value.toObject(scope2).unwrap()
            check(obj2.getPrototype(scope2).unwrap().isNull())
        }
    }

    @kotlin.test.Test
    public fun testMapApi() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val value = eval(scope, "new Map([['r','s'],['v',8]])").unwrap()
            check(value.isMap())
            check(value == Local.tryFrom(value).unwrap())
            check(value != Object.new(scope))
            check(Local.tryFrom(value).unwrap().size() == 2)
            val map = Local.tryFrom(value).unwrap()
            check(map.size() == 2)
            val mapArray = map.asArray(scope)
            check(mapArray.length() == 4)
            check(mapArray.getIndex(scope, 0).unwrap() == String.new(scope, "r").unwrap())
            check(mapArray.getIndex(scope, 1).unwrap() == String.new(scope, "s").unwrap())
            check(mapArray.getIndex(scope, 2).unwrap() == String.new(scope, "v").unwrap())
            check(mapArray.getIndex(scope, 3).unwrap() == Number.new(scope, 8.0))
        }
    }

    @kotlin.test.Test
    public fun testObjectGetPropertyNames() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val jsTestStr: Local<Value> = String.new(scope, "test").unwrap().into()
        val jsProtoTestStr: Local<Value> = String.new(scope, "proto_test").unwrap().into()
        val jsTestSymbol: Local<Value> = eval(scope, "Symbol('test_symbol')").unwrap()
        val jsNull: Local<Value> = nullVal(scope).into()
        val jsSortFn: Local<Function> = eval(scope, "Array.prototype.sort").unwrap().tryInto().unwrap()
        run {
            val obj = Object.new(scope)
            obj.set(scope, jsTestStr, jsNull)
            val protoObj = Object.new(scope)
            protoObj.set(scope, jsProtoTestStr, jsNull)
            obj.setPrototype(scope, protoObj.into())
            val ownProps = obj.getOwnPropertyNames(scope, Unit).unwrap()
            check(ownProps.length() == 1)
            check(ownProps.getIndex(scope, 0).unwrap() == jsTestStr)
            val protoProps = protoObj.getOwnPropertyNames(scope, Unit).unwrap()
            check(protoProps.length() == 1)
            check(protoProps.getIndex(scope, 0).unwrap() == jsProtoTestStr)
            val allProps = obj.getPropertyNames(scope, Unit).unwrap()
            jsSortFn.call(scope, allProps.into(), listOf()).unwrap()
            check(allProps.length() == 2)
            check(allProps.getIndex(scope, 0).unwrap() == jsProtoTestStr)
            check(allProps.getIndex(scope, 1).unwrap() == jsTestStr)
        }
        run {
            val obj1 = Object.new(scope)
            obj1.set(scope, jsTestStr, jsNull)
            obj1.set(scope, jsTestSymbol, jsNull)
            val ownProps1 = obj1.getOwnPropertyNames(scope, Unit).unwrap()
            check(ownProps1.length() == 1)
            check(ownProps1.getIndex(scope, 0).unwrap() == jsTestStr)
        }
        run {
            val obj2 = Object.new(scope)
            obj2.set(scope, jsTestStr, jsNull)
            obj2.set(scope, jsTestSymbol, jsNull)
            val ownProps2 = obj2.getPropertyNames(scope, GetPropertyNamesArgs(mode = KeyCollectionMode.IncludePrototypes, propertyFilter = PropertyFilter.ONLY_ENUMERABLE or PropertyFilter.SKIP_SYMBOLS, indexFilter = IndexFilter.IncludeIndices, keyConversion = KeyConversionMode.KeepNumbers)).unwrap()
            check(ownProps2.length() == 1)
            check(ownProps2.getIndex(scope, 0).unwrap() == jsTestStr)
        }
        run {
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val value = eval(scope1, "({ 'a': 3, 2: 'b', '7': 'c' })").unwrap()
            val obj3 = value.toObject(scope1).unwrap()
            run {
                val ownProps3 = obj3.getOwnPropertyNames(scope1, Unit).unwrap()
                check(ownProps3.length() == 3)
                check(ownProps3.getIndex(scope1, 0).unwrap().isNumber())
                check(ownProps3.getIndex(scope1, 0).unwrap() == Integer.new(scope1, 2))
                check(ownProps3.getIndex(scope1, 1).unwrap().isNumber())
                check(ownProps3.getIndex(scope1, 1).unwrap() == Integer.new(scope1, 7))
                check(ownProps3.getIndex(scope1, 2).unwrap().isString())
                check(ownProps3.getIndex(scope1, 2).unwrap() == String.new(scope1, "a").unwrap())
            }
            run {
                val ownProps4 = obj3.getOwnPropertyNames(scope1, GetPropertyNamesArgsBuilder.new().keyConversion(KeyConversionMode.ConvertToString).build()).unwrap()
                check(ownProps4.length() == 3)
                check(ownProps4.getIndex(scope1, 0).unwrap().isString())
                check(ownProps4.getIndex(scope1, 0).unwrap() == String.new(scope1, "2").unwrap())
                check(ownProps4.getIndex(scope1, 1).unwrap().isString())
                check(ownProps4.getIndex(scope1, 1).unwrap() == String.new(scope1, "7").unwrap())
                check(ownProps4.getIndex(scope1, 2).unwrap().isString())
                check(ownProps4.getIndex(scope1, 2).unwrap() == String.new(scope1, "a").unwrap())
            }
            run {
                val ownProps5 = obj3.getPropertyNames(scope1, GetPropertyNamesArgsBuilder.new().keyConversion(KeyConversionMode.ConvertToString).build()).unwrap()
                check(ownProps5.length() == 3)
                check(ownProps5.getIndex(scope1, 0).unwrap().isString())
                check(ownProps5.getIndex(scope1, 0).unwrap() == String.new(scope1, "2").unwrap())
                check(ownProps5.getIndex(scope1, 1).unwrap().isString())
                check(ownProps5.getIndex(scope1, 1).unwrap() == String.new(scope1, "7").unwrap())
                check(ownProps5.getIndex(scope1, 2).unwrap().isString())
                check(ownProps5.getIndex(scope1, 2).unwrap() == String.new(scope1, "a").unwrap())
            }
        }
    }

    @kotlin.test.Test
    public fun moduleSnapshot() {
        val startupData = run {
            val snapshotCreator = Isolate.snapshotCreator(null, null)
            run {
                scope(scope, snapshotCreator)
                val context = Context.new(scope, Unit)
                val scope = ContextScope.new(scope, context)
                val sourceText = String.new(scope, "import 'globalThis.b = 42';\nglobalThis.a = 3").unwrap()
                val origin = mockScriptOrigin(scope, "foo.js")
                val source = Source.new(sourceText, origin)
                val module = compileModule(scope, source).unwrap()
                check(ModuleStatus.Uninstantiated == module.getStatus())
                val scriptId = module.scriptId()
                check(scriptId != null)
                val result = module.instantiateModule(scope, ::compileSpecifierAsModuleResolveCallback)
                check(result.unwrap())
                check(ModuleStatus.Instantiated == module.getStatus())
                check(scriptId == module.scriptId())
                val result1 = module.evaluate(scope)
                check(result1 != null)
                check(ModuleStatus.Evaluated == module.getStatus())
                check(scriptId == module.scriptId())
                scope.setDefaultContext(context)
            }
            snapshotCreator.createBlob(FunctionCodeHandling.Keep).unwrap()
        }
        check(!startupData.isEmpty())
        run {
            val params = Isolate.createParams().snapshotBlob(startupData)
            val isolate = Isolate.new(params)
            run {
                scope(scope, isolate)
                val context1 = Context.new(scope, Unit)
                val scope1 = ContextScope.new(scope, context1)
                val trueVal = Boolean.new(scope1, true).into()
                val result2 = eval(scope1, "a === 3").unwrap()
                check(result2.sameValue(trueVal))
                val result3 = eval(scope1, "b === 42").unwrap()
                check(result3.sameValue(trueVal))
            }
        }
    }

    // This test might fail due to a bug in V8. The upstream bug report is at
    // https://bugs.chromium.org/p/v8/issues/detail?id=10843.
    @kotlin.test.Test
    public fun heapLimits() {
        val params = CreateParams.default().heapLimits(0, 10 shl 20)
        // 10 MB.
        val isolate = Isolate.new(params)
        val localStorageL7647C2 = AddressableLocal(TestHeapLimitState.default(), UnresolvedTypeLayout<Any?>())
        var testState by localStorageL7647C2
        val statePtr = (MutPtr(localStorageL7647C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        isolate.addNearHeapLimitCallback(::heapLimitCallback, statePtr)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Allocate JavaScript arrays until V8 calls the near-heap-limit callback.
        // It takes about 50-200k iterations of this loop to get to that point.
        for (unused in 0 until 1000000) {
            eval(scope, "\n        \"hello 🦕 world\"\n          .repeat(10)\n          .split(\"🦕\")\n          .map((s) => s.repeat(100).split(\"o\"))\n        ").unwrap()
            if (testState!!.nearHeapLimitCallbackCalls > 0) {
                break
            }
        }
        check(1 == testState!!.nearHeapLimitCallbackCalls)
    }

    @kotlin.test.Test
    public fun resourceConstraints() {
        // Test setting and getting individual resource constraint values.
        val params = CreateParams.default().setMaxOldGenerationSizeInBytes(128 * 1024 * 1024).setMaxYoungGenerationSizeInBytes(16 * 1024 * 1024).setCodeRangeSizeInBytes(64 * 1024 * 1024).setInitialOldGenerationSizeInBytes(8 * 1024 * 1024).setInitialYoungGenerationSizeInBytes(2 * 1024 * 1024)
        check(params.maxOldGenerationSizeInBytes() == 128 * 1024 * 1024)
        check(params.maxYoungGenerationSizeInBytes() == 16 * 1024 * 1024)
        check(params.codeRangeSizeInBytes() == 64 * 1024 * 1024)
        check(params.initialOldGenerationSizeInBytes() == 8 * 1024 * 1024)
        check(params.initialYoungGenerationSizeInBytes() == 2 * 1024 * 1024)
        // Default stackLimit should be null.
        check(params.stackLimit().isNull())
        // Verify that an isolate can be created with these constraints.
        val isolate = Isolate.new(params)
        val s = isolate.getHeapStatistics()
        // The heap limit should reflect the configured max old generation size.
        // V8 may round or adjust the value, but it should be close.
        check(s.heapSizeLimit() > 0)
    }

    @kotlin.test.Test
    public fun resourceConstraintsNearHeapLimit() {
        // Use individual resource constraint setters to limit the old generation
        // to 8 MB (similar to heapLimits test but using the new API).
        val params = CreateParams.default().setMaxOldGenerationSizeInBytes(8 * 1024 * 1024)
        val isolate = Isolate.new(params)
        val localStorageL7725C2 = AddressableLocal(TestHeapLimitState.default(), UnresolvedTypeLayout<Any?>())
        var testState by localStorageL7725C2
        val statePtr = (MutPtr(localStorageL7725C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        isolate.addNearHeapLimitCallback(::heapLimitCallback, statePtr)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        for (unused in 0 until 1000000) {
            eval(scope, "\n        \"hello 🦕 world\"\n          .repeat(10)\n          .split(\"🦕\")\n          .map((s) => s.repeat(100).split(\"o\"))\n        ").unwrap()
            if (testState!!.nearHeapLimitCallbackCalls > 0) {
                break
            }
        }
        check(1 == testState!!.nearHeapLimitCallbackCalls)
    }

    // Same as heapLimits()
    @kotlin.test.Test
    public fun heapStatistics() {
        val params = CreateParams.default().heapLimits(0, 10 shl 20)
        // 10 MB.
        val isolate = Isolate.new(params)
        val s = isolate.getHeapStatistics()
        check(s.usedHeapSize() > 0)
        check(s.totalHeapSize() > 0)
        check(s.totalHeapSize() >= s.usedHeapSize())
        check(s.heapSizeLimit() > 0)
        check(s.heapSizeLimit() >= s.totalHeapSize())
        check(s.mallocedMemory() > 0)
        check(s.peakMallocedMemory() > 0)
        // This invariant broke somewhere between V8 versions 8.6.337 and 8.7.25.
        // Note(piscisaureus): re-enable this assertion when the underlying V8 bug is
        // fixed.
        // assert(s.peakMallocedMemory() >= s.mallocedMemory());
        check(s.usedGlobalHandlesSize() == 0)
        check(s.totalGlobalHandlesSize() == 0)
        check(s.numberOfNativeContexts() == 0)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val s1 = scope.getHeapStatistics()
        check(s1.usedGlobalHandlesSize() != 0)
        check(s1.totalGlobalHandlesSize() != 0)
        check(s1.numberOfNativeContexts() != 0)
    }

    @kotlin.test.Test
    public fun heapCodeStatistics() {
        val isolate = Isolate.new(Unit)
        // Before running any code, statistics should still be available.
        val s = isolate.getHeapCodeAndMetadataStatistics().expect("get_heap_code_and_metadata_statistics should succeed")
        // Before running any code, codeAndMetadataSize may or may not be > 0
        // depending on the platform and V8 version.
        // externalScriptSourceSize and cpuProfilerMetadataSize start at 0.
        check(s.externalScriptSourceSize() == 0)
        check(s.cpuProfilerMetadataSize() == 0)
        // Run some JS to generate bytecode.
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            eval(scope, "function foo() { return 1 + 2; } foo();").unwrap()
        }
        val s2 = isolate.getHeapCodeAndMetadataStatistics().expect("get_heap_code_and_metadata_statistics should succeed")
        // After compiling code, bytecodeAndMetadataSize should increase.
        check(s2.bytecodeAndMetadataSize() > 0)
        // codeAndMetadataSize tracks JIT-compiled code, which may be 0 if V8
        // only uses the interpreter for simple scripts.
        check(s2.codeAndMetadataSize() >= s.codeAndMetadataSize())
    }

    @kotlin.test.Test
    public fun lowMemoryNotification() {
        val isolate = Isolate.new(Unit)
        isolate.lowMemoryNotification()
    }

    @kotlin.test.Test
    public fun syntheticModule() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val exportNames = listOf(String.new(scope, "a").unwrap(), String.new(scope, "b").unwrap())
        val moduleName = String.new(scope, "synthetic module").unwrap()
        val module = Module.createSyntheticModule(scope, moduleName, exportNames, ::syntheticEvaluationSteps)
        check(!module.isSourceTextModule())
        check(module.isSyntheticModule())
        check(module.scriptId() == null)
        check(module.getStatus() == ModuleStatus.Uninstantiated)
        module.instantiateModule(scope, ::unexpectedModuleResolveCallback).unwrap()
        check(module.getStatus() == ModuleStatus.Instantiated)
        check(!module.isGraphAsync())
        module.evaluate(scope).unwrap()
        check(module.getStatus() == ModuleStatus.Evaluated)
        val ns = Local.tryFrom(module.getModuleNamespace()).unwrap()
        val check =
            { name, value ->
                val name1 = String.new(scope, name).unwrap().into()
                val value1 = Number.new(scope, value).into()
                check(ns.get(scope, name1)!!.strictEquals(value1))
            }
        check("a", 1.0)
        check("b", 2.0)
    }

    @kotlin.test.Test
    public fun staticSourcePhaseImport() {
        fun resolveSource(context: Local<Context>, specifier: Local<String>, importAttributes: Local<FixedArray>, referrer: Local<Module>): Local<Object>? {
            callbackScope(scope, context)
            val global = Rc.intoInner(context.removeSlot<Global<Object>>().unwrap()).unwrap()
            return Local.new(scope, global)
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val module = createModule(scope, "import source mod from 'z'; export default mod;", null, CompileOptions.NoCompileOptions)
        val obj = eval(scope, "new WebAssembly.Module(new Uint8Array([0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00]))").unwrap().cast()
        context.setSlot(Global.new(scope, obj))
        module.instantiateModule2(scope, ::unexpectedModuleResolveCallback, ::resolveSource).unwrap()
        module.evaluate(scope).unwrap()
        val ns = module.getModuleNamespace().cast()
        val default = String.new(scope, "default").unwrap()
        check(obj == ns.get(scope, default.into())!!)
    }

    @kotlin.test.Test
    public fun dynamicSourcePhaseImport() {
        fun dynamicImportCb(scope: PinScope, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, importAttributes: Local<FixedArray>): Local<Promise>? {
            error("unreachable")
        }
        fun dynamicImportPhaseCb(scope: PinScope, hostDefinedOptions: Local<Data>, resourceName: Local<Value>, specifier: Local<String>, phase: ModuleImportPhase, importAttributes: Local<FixedArray>): Local<Promise>? {
            check(phase == ModuleImportPhase::kSource)
            val resolver = PromiseResolver.new(scope).unwrap()
            val context = scope.getCurrentContext()
            val global = Rc.intoInner(context.removeSlot<Global<Object>>().unwrap()).unwrap()
            val obj = Local.new(scope, global)
            resolver.resolve(scope, obj.into())
            return resolver.getPromise(scope)
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val obj = eval(scope, "new WebAssembly.Module(new Uint8Array([0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00]))").unwrap().cast()
        context.setSlot(Global.new(scope, obj))
        scope.setHostImportModuleDynamicallyCallback(::dynamicImportCb)
        scope.setHostImportModuleWithPhaseDynamicallyCallback(::dynamicImportPhaseCb)
        val promise = eval(scope, "import.source('a')").unwrap().cast()
        println("${promise.result(scope).toRustStringLossy(scope)}")
        check(obj == promise.result(scope))
    }

    @kotlin.test.Test
    public fun date() {
        val time = 1291404900000.0
        // 2010-12-03 20:35:00 - Mees <3
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val date = Date.new(scope, time).unwrap()
        check(date.valueOf() == time)
        val key = String.new(scope, "d").unwrap()
        context.global(scope).set(scope, key.into(), date.into())
        val result = eval(scope, "d.toISOString()").unwrap()
        val result1 = result.toString(scope).unwrap()
        val result2 = result1.toRustStringLossy(scope)
        check(result2 == "2010-12-03T19:35:00.000Z")
        // V8 chops off fractions.
        val date1 = Date.new(scope, kotlin.math.PI).unwrap()
        check(date1.valueOf() == 3.0)
        check(date1.numberValue(scope).unwrap() == 3.0)
    }

    @kotlin.test.Test
    public fun symbol() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val desc = String.new(scope, "a description").unwrap()
        val s = Symbol.new(scope, null)
        check(s.description(scope) == undefined(scope))
        val s1 = Symbol.new(scope, desc)
        check(s1.description(scope) == desc)
        val sPub = Symbol.forKey(scope, desc)
        check(sPub.description(scope) == desc)
        check(sPub != s1)
        val sPub2 = Symbol.forKey(scope, desc)
        check(sPub2 != s1)
        check(sPub == sPub2)
        val sApi = Symbol.forApi(scope, desc)
        check(sApi.description(scope) == desc)
        check(sApi != s1)
        check(sApi != sPub)
        val sApi2 = Symbol.forApi(scope, desc)
        check(sApi2 != s1)
        check(sApi2 != sPub)
        check(sApi == sApi2)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val s2 = eval(scope, "Symbol.asyncIterator").unwrap()
        check(s2 == Symbol.getAsyncIterator(scope))
    }

    @kotlin.test.Test
    public fun private() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val p = Private.new(scope, null)
        check(p.name(scope) == undefined(scope))
        val name = String.new(scope, "a name").unwrap()
        val p1 = Private.new(scope, name)
        check(p1.name(scope) == name)
        val pApi = Private.forApi(scope, name)
        check(pApi.name(scope) == name)
        check(pApi != p1)
        val pApi2 = Private.forApi(scope, name)
        check(pApi2 != p1)
        check(pApi == pApi2)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val obj = Object.new(scope)
        val sentinel = Object.new(scope).into()
        check(!obj.hasPrivate(scope, p1).unwrap())
        check(obj.getPrivate(scope, p1).unwrap().isUndefined())
        // True indicates that the operation didn't throw an
        // exception, not that it found and deleted a key.
        check(obj.deletePrivate(scope, p1).unwrap())
        check(obj.setPrivate(scope, p1, sentinel).unwrap())
        check(obj.hasPrivate(scope, p1).unwrap())
        check(obj.getPrivate(scope, p1).unwrap().strictEquals(sentinel))
        check(obj.deletePrivate(scope, p1).unwrap())
        check(!obj.hasPrivate(scope, p1).unwrap())
        check(obj.getPrivate(scope, p1).unwrap().isUndefined())
    }

    @kotlin.test.Test
    public fun externalOnebyteString() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        // "hello©"
        // Note that we're specifically testing a byte array that is not ASCII nor
        // UTF-8, but is valid Latin-1. V8's one-byte strings accept Latin-1 and we
        // need to remember this detail: It is not safe to access one-byte strings as
        // UTF-8 strings.
        val input = ubyteArrayOf(104u.toUByte(), 101u.toUByte(), 108u.toUByte(), 108u.toUByte(), 111u.toUByte(), 0xA9u.toUByte())
        val s = String.newExternalOnebyte(scope, input).unwrap()
        check(s.isExternalOnebyte())
        check(s.utf8Length(scope) == 7)
        val oneByte = s.getExternalOnebyteStringResource().unwrap().asPtr()
        check(oneByte.length() == 6)
        check(oneByte.encodeToByteArray().map { it.toUByte() } == listOf(104u.toUByte(), 101u.toUByte(), 108u.toUByte(), 108u.toUByte(), 111u.toUByte(), 0xA9u.toUByte()))
    }

    @kotlin.test.Test
    public fun bigint() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val b = BigInt.newFromU64(scope, 1337)
        check(b.u64Value() == Pair(1337, true))
        val b1 = BigInt.newFromI64(scope, -1337)
        check(b1.i64Value() == Pair(-1337, true))
        val words = mutableListOf(10, 10)
        val b2 = BigInt.newFromWords(scope, false, words).unwrap()
        check(b2.i64Value() == Pair(10, false))
        val rawB = eval(scope, "184467440737095516170n").unwrap()
        check(b2 == rawB)
        val b3 = BigInt.newFromWords(scope, true, words).unwrap()
        check(b3.i64Value() == Pair(-10, false))
        val rawB1 = eval(scope, "-184467440737095516170n").unwrap()
        check(b3 == rawB1)
        val rawB2 = Local.tryFrom(rawB1).unwrap()
        val vec = MutableList((rawB2.wordCount()).toInt()) { 0 }
        check(rawB2.toWordsArray(vec) == Pair(true, listOf(10, 10)))
        val vec1 = MutableList(1) { 0 }
        check(rawB2.toWordsArray(vec1) == Pair(true, listOf(10)))
        val vec2 = mutableListOf(1337, 20)
        check(rawB2.toWordsArray(vec2) == Pair(true, listOf(10, 10)))
    }

    @kotlin.test.Test
    public fun valueSerializerAndDeserializer() {
        val arrayBuffers = mutableListOf()
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val buffer: Any?
        run {
            val valueSerializer = Custom1Value.serializer(scope, arrayBuffers)
            valueSerializer.writeHeader()
            valueSerializer.writeDouble(55.44)
            valueSerializer.writeUint32(22)
            buffer = valueSerializer.release()
            check(valueSerializer.release() == mutableListOf())
        }
        val double: Double = 0.0
        val int32: UInt = 0u
        run {
            val valueDeserializer = Custom1Value.deserializer(scope, buffer, arrayBuffers)
            check(valueDeserializer.readHeader(context) == true)
            check(valueDeserializer.readDouble(double))
            check(valueDeserializer.readUint32(int32))
            check(!valueDeserializer.readUint32(int32))
        }
        check(kmFabsf64((double - 55.44)) < 2.220446049250313E-16)
        check(int32 == 22u)
    }

    @kotlin.test.Test
    public fun valueSerializerAndDeserializerJsObjects() {
        val buffer: Any?
        val arrayBuffers = mutableListOf()
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val objects: Local<Value> = eval(scope, "[\n        undefined,\n        true,\n        false,\n        null,\n        33,\n        44.444,\n        99999.55434344,\n        \"test\",\n        new String(\"test\"),\n        [1, 2, 3],\n        {a: \"tt\", add: \"tsqqqss\"}\n      ]").unwrap()
            val valueSerializer = Custom1Value.serializer(scope, arrayBuffers)
            valueSerializer.writeHeader()
            check(valueSerializer.writeValue(context, objects) == true)
            buffer = valueSerializer.release()
        }
        run {
            val isolate1 = Isolate.new(Unit)
            scope(scope, isolate1)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val valueDeserializer = Custom1Value.deserializer(scope1, buffer, arrayBuffers)
            check(valueDeserializer.readHeader(context1) == true)
            val name = String.new(scope1, "objects").unwrap()
            val objects1: Local<Value> = valueDeserializer.readValue(context1).unwrap()
            (valueDeserializer).let { }
            context1.global(scope1).set(scope1, name.into(), objects1)
            val result: Local<Value> = eval(scope1, "\n      {\n        const compare = [\n          undefined,\n          true,\n          false,\n          null,\n          33,\n          44.444,\n          99999.55434344,\n          \"test\",\n          new String(\"test\"),\n          [1, 2, 3],\n          {a: \"tt\", add: \"tsqqqss\"}\n        ];\n        let equal = true;\n        function obj_isEquivalent(a, b) {\n          if (a == null) return b == null;\n          let aProps = Object.getOwnPropertyNames(a);\n          let bProps = Object.getOwnPropertyNames(b);\n          if (aProps.length != bProps.length) return false;\n          for (let i = 0; i < aProps.length; i++) {\n            let propName = aProps[i];\n            if (a[propName] !== b[propName]) return false;\n          }\n          return true;\n        }\n        function arr_isEquivalent(a, b) {\n          if (a.length != b.length) return false;\n          for (let i = 0; i < Math.max(a.length, b.length); i++) {\n              if (a[i] !== b[i]) return false;\n          }\n          return true;\n        }\n        objects.forEach(function (item, index) {\n          let other = compare[index];\n          if (Array.isArray(item)) {\n            equal = equal && arr_isEquivalent(item, other);\n          } else if (typeof item == 'object') {\n            equal = equal && obj_isEquivalent(item, other);\n          } else {\n            equal = equal && (item == objects[index]);\n          }\n        });\n        equal.toString()\n      }\n      ").unwrap()
            val expected = String.new(scope1, "true").unwrap()
            check(expected.strictEquals(result))
        }
    }

    @kotlin.test.Test
    public fun valueSerializerAndDeserializerArrayBuffers() {
        val buffer: Any?
        val arrayBuffers = mutableListOf()
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val objects: Local<Value> = eval(scope, "{\n      var sab = new SharedArrayBuffer(10);\n      var arr = new Int8Array(sab);\n      arr[3] = 4;\n      sab\n      }").unwrap()
            val valueSerializer = Custom1Value.serializer(scope, arrayBuffers)
            check(valueSerializer.writeValue(context, objects) == true)
            buffer = valueSerializer.release()
        }
        run {
            val isolate1 = Isolate.new(Unit)
            scope(scope, isolate1)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val valueDeserializer = Custom1Value.deserializer(scope1, buffer, arrayBuffers)
            val name = String.new(scope1, "objects").unwrap()
            val objects1: Local<Value> = valueDeserializer.readValue(context1).unwrap()
            (valueDeserializer).let { }
            context1.global(scope1).set(scope1, name.into(), objects1)
            val result: Local<Value> = eval(scope1, "\n      {\n        var arr = new Int8Array(objects);\n        arr.toString()\n      }\n      ").unwrap()
            val expected = String.new(scope1, "0,0,0,4,0,0,0,0,0,0").unwrap()
            check(expected.strictEquals(result))
        }
    }

    @kotlin.test.Test
    public fun valueSerializerAndDeserializerEmbedderHostObject() {
        val buffer: Any?
        val expected: UInt = 123u
        val arrayBuffers = mutableListOf()
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val template = ObjectTemplate.new(scope)
            template.setInternalFieldCount(1)
            val hostObject = template.newInstance(scope).unwrap()
            val key = String.new(scope, "hostObject").unwrap()
            val value = Integer.newFromUnsigned(scope, expected)
            hostObject.set(scope, key.into(), value.into())
            val valueSerializer = Custom1Value.serializer(scope, arrayBuffers)
            check(valueSerializer.writeValue(context, hostObject.into()) == true)
            buffer = valueSerializer.release()
        }
        run {
            val isolate1 = Isolate.new(Unit)
            scope(scope, isolate1)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val valueDeserializer = Custom1Value.deserializer(scope1, buffer, arrayBuffers)
            val hostObjectOut = valueDeserializer.readValue(context1).unwrap().toObject(scope1).unwrap()
            (valueDeserializer).let { }
            val key1 = String.new(scope1, "readHostObject").unwrap()
            val value1 = hostObjectOut.get(scope1, key1.into())!!.uint32Value(scope1).unwrap()
            check(value1 == expected)
        }
    }

    @kotlin.test.Test
    public fun valueSerializerNotImplemented() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        tcScope(scope, scope)
        val objects: Local<Value> = eval(scope, "{\n    var sab = new SharedArrayBuffer(10);\n    var arr = new Int8Array(sab);\n    arr[3] = 4;\n    sab\n    }").unwrap()
        val valueSerializer = Custom2Value.serializer(scope)
        check(valueSerializer.writeValue(context, objects) == null)
        check(scope.exception() != null)
        check(scope.stackTrace() != null)
        check(scope.message() != null)
        check(scope.message().unwrap().get(scope).toRustStringLossy(scope) == "Uncaught Error: #<SharedArrayBuffer> could not be cloned.")
    }

    @kotlin.test.Test
    public fun valueSerializerAndDeserializerCustomHostObject() {
        val buffer: Any?
        val expected: UInt = 123u
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val hostObject = Object.new(scope)
            val key = String.new(scope, "hostObject").unwrap()
            val value = Integer.newFromUnsigned(scope, expected)
            hostObject.set(scope, key.into(), value.into())
            val valueSerializer = Custom3Value.serializer(scope)
            check(valueSerializer.writeValue(context, hostObject.into()) == true)
            buffer = valueSerializer.release()
        }
        run {
            val isolate1 = Isolate.new(Unit)
            scope(scope, isolate1)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val valueDeserializer = Custom3Value.deserializer(scope1, buffer)
            val hostObjectOut = valueDeserializer.readValue(context1).unwrap().toObject(scope1).unwrap()
            (valueDeserializer).let { }
            val key1 = String.new(scope1, "readHostObject").unwrap()
            val hasProp = hostObjectOut.hasOwnProperty(scope1, key1.into()).unwrap()
            check(hasProp)
            val value1 = hostObjectOut.get(scope1, key1.into())!!.uint32Value(scope1).unwrap()
            check(value1 == expected)
        }
    }

    @kotlin.test.Test
    public fun memoryPressureNotification() {
        val isolate = Isolate.new(Unit)
        isolate.memoryPressureNotification(MemoryPressureLevel.Moderate)
        isolate.memoryPressureNotification(MemoryPressureLevel.Critical)
        isolate.memoryPressureNotification(MemoryPressureLevel.None)
    }

    @kotlin.test.Test
    public fun clearKeptObjects() {
        // This test is flaky when run in parallel because it might end up triggering a GC on
        // some other test's data
        val isolate = Isolate.new(Unit)
        isolate.setMicrotasksPolicy(MicrotasksPolicy.Explicit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val step1 = "\n    var weakrefs = [];\n    for (let i = 0; i < 424242; i++) weakrefs.push(new WeakRef({ i }));\n  "
        val step2 = "\n    if (weakrefs.some(w => !w.deref())) throw \"fail\";\n  "
        val step3 = "\n    if (weakrefs.every(w => w.deref())) throw \"fail\";\n  "
        eval(scope, step1).unwrap()
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        eval(scope, step2).unwrap()
        scope.clearKeptObjects()
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        eval(scope, step3).unwrap()
    }

    @kotlin.test.Test
    public fun wasmStreamingCallback() {
        threadLocal(WS, RefCell, Option, v8, WasmStreaming, false, RefCell, new, None)
        val callback =
            { scope: PinScope, url: Local<Value>, ws: WasmStreaming ->
                check("https://example.com" == url.toRustStringLossy(scope))
                WS.with({ slot -> check(slot.borrowMut().replace(ws) == null) })
            }
        val isolate = Isolate.new(CreateParams.default())
        isolate.setWasmStreamingCallback(callback)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val script = "\n    globalThis.result = null;\n    WebAssembly\n      .compileStreaming(\"https://example.com\")\n      .then(result => globalThis.result = result);\n  "
        eval(scope, script).unwrap()
        check(scope.hasPendingBackgroundTasks())
        val global = context.global(scope)
        val name = String.new(scope, "result").unwrap().into()
        check(global.get(scope, name)!!.isNull())
        val ws = WS.with({ slot -> slot.borrowMut().take()!! })
        check(global.get(scope, name)!!.isNull())
        // MVP of WASM modules: contains only the magic marker and the version (1).
        ws.onBytesReceived(listOf(0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00))
        check(global.get(scope, name)!!.isNull())
        ws.setUrl("https://example2.com")
        check(global.get(scope, name)!!.isNull())
        ws.finish()
        check(!scope.hasPendingBackgroundTasks())
        val result = global.get(scope, name)!!
        check(result.isWasmModuleObject())
        val wasmModuleObject: Local<WasmModuleObject> = result.tryInto().unwrap()
        val compiledWasmModule = wasmModuleObject.getCompiledModule()
        check(compiledWasmModule.sourceUrl() == "https://example2.com")
        val script1 = "\n    globalThis.result = null;\n    WebAssembly\n      .compileStreaming(\"https://example.com\")\n      .catch(result => globalThis.result = result);\n  "
        eval(scope, script1).unwrap()
        val ws1 = WS.with({ slot -> slot.borrowMut().take()!! })
        check(global.get(scope, name)!!.isNull())
        val exception = Object.new(scope).into()
        // Can be anything.
        ws1.abort(exception)
        // We did not set wasm resolve callback so V8 uses the default one that
        // runs microtasks automatically.
        while (Platform.pumpMessageLoop(V8.getCurrentPlatform(), scope, false)) {}
        check(global.get(scope, name)!!.strictEquals(exception))
    }

    @kotlin.test.Test
    public fun wasmModuleCompilation() {
        val isolate = Isolate.new(CreateParams.default())
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Start compilation.
        val compilation = WasmModuleCompilation.new()
        // MVP of WASM modules: magic marker + version 1.
        compilation.onBytesReceived(listOf(0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00))
        compilation.setUrl("https://example.com/test.wasm")
        // Finish compilation.
        val result: RefCell<Global<WasmModuleObject>?> = RefCell.new(null)
        val resultClone = result.clone()
        compilation.finish(scope, null, { isolate1, r -> when (r) { is Result.Ok<*, *> -> {
            val module = r.okValue()
            resultClone.borrowMut().replace(Global.new(isolate1, module))
        }; is Result.Err<*, *> -> {
            error("wasm compilation failed")
        } } })
        // Execute pending tasks.
        while (Platform.pumpMessageLoop(V8.getCurrentPlatform(), scope, false)) {}
        val globalModule = result.borrowMut().take()
        check(globalModule != null)
    }

    @kotlin.test.Test
    public fun wasmModuleCompilationAbort() {
        // Start compilation and abort it.
        val compilation = WasmModuleCompilation.new()
        compilation.onBytesReceived(listOf(0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00))
        compilation.abort()
    }

    @kotlin.test.Test
    public fun unboundScriptConversion() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val unboundScript = run {
            val esc = pin(EscapableHandleScope.new(scope))
            val esc1 = esc.init()
            val source = String.new(esc1, "'Hello ' + value\n//# sourceMappingURL=foo.js.map").unwrap()
            val script = Script.compile(esc1, source, null).unwrap()
            esc1.escape(script.getUnboundScript(esc1))
        }
        run {
            // Execute the script in another context.
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val globalObject = scope1.getCurrentContext().global(scope1)
            val key = String.new(scope1, "value").unwrap()
            val value = String.new(scope1, "world").unwrap()
            globalObject.set(scope1, key.into(), value.into())
            val script1 = unboundScript.bindToCurrentContext(scope1)
            val result = script1.run(scope1).unwrap()
            check(result.toRustStringLossy(scope1) == "Hello world")
        }
    }

    @kotlin.test.Test
    public fun getSourceMappingFromComment() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Note(bartlomieju): add a shorter version of `v8.ScriptOrigin`
        val resourceName = String.new(scope, "http://www.foo.com/foo.js").unwrap()
        val resourceLineOffset = 0
        val resourceColumnOffset = 0
        val resourceIsSharedCrossOrigin = false
        val scriptId = -1
        val resourceIsOpaque = false
        val isWasm = false
        val isModule = false
        val scriptOrigin = ScriptOrigin.new(scope, resourceName.into(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, null, resourceIsOpaque, isWasm, isModule, null)
        val code = String.new(scope, "var foo;\n//# sourceMappingURL=foo.js.map").unwrap()
        val source = Source.new(code, scriptOrigin)
        val script = compile(scope, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        val sourceMappingUrl = script.getUnboundScript(scope).getSourceMappingUrl(scope).toRustStringLossy(scope)
        check("foo.js.map" == sourceMappingUrl)
    }

    @kotlin.test.Test
    public fun originSourceMapOverridesSourceMappingUrlComment() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val expectedSourceMapUrl = "http://override/foo.js.map"
        // Note(bartlomieju): add a shorter version of `v8.ScriptOrigin`
        val resourceName = String.new(scope, "http://www.foo.com/foo.js").unwrap()
        val resourceLineOffset = 13
        val resourceColumnOffset = 0
        val resourceIsSharedCrossOrigin = false
        val scriptId = -1
        val sourceMapUrl = String.new(scope, expectedSourceMapUrl).unwrap()
        val resourceIsOpaque = false
        val isWasm = false
        val isModule = false
        val scriptOrigin = ScriptOrigin.new(scope, resourceName.into(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.into(), resourceIsOpaque, isWasm, isModule, null)
        val code = String.new(scope, "var foo;\n//# sourceMappingURL=foo.js.map").unwrap()
        val source = Source.new(code, scriptOrigin)
        val script = compile(scope, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        val sourceMappingUrl = script.getUnboundScript(scope).getSourceMappingUrl(scope).toRustStringLossy(scope)
        check(expectedSourceMapUrl == sourceMappingUrl)
    }

    @kotlin.test.Test
    public fun ignoreOriginSourceMapEmptyString() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Note(bartlomieju): add a shorter version of `v8.ScriptOrigin`
        val resourceName = String.new(scope, "http://www.foo.com/foo.js").unwrap()
        val resourceLineOffset = 0
        val resourceColumnOffset = 0
        val resourceIsSharedCrossOrigin = false
        val scriptId = -1
        val sourceMapUrl = String.new(scope, "").unwrap()
        val resourceIsOpaque = false
        val isWasm = false
        val isModule = false
        val scriptOrigin = ScriptOrigin.new(scope, resourceName.into(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.into(), resourceIsOpaque, isWasm, isModule, null)
        val code = String.new(scope, "var foo;\n//# sourceMappingURL=foo.js.map").unwrap()
        val source = Source.new(code, scriptOrigin)
        val script = compile(scope, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        val sourceMappingUrl = script.getUnboundScript(scope).getSourceMappingUrl(scope).toRustStringLossy(scope)
        check("foo.js.map" == sourceMappingUrl)
    }

    @kotlin.test.Test
    public fun noSourceMapComment() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Note(bartlomieju): add a shorter version of `v8.ScriptOrigin`
        val resourceName = String.new(scope, "http://www.foo.com/foo.js").unwrap()
        val resourceLineOffset = 0
        val resourceColumnOffset = 0
        val resourceIsSharedCrossOrigin = false
        val scriptId = -1
        val sourceMapUrl = undefined(scope)
        val resourceIsOpaque = false
        val isWasm = false
        val isModule = false
        val scriptOrigin = ScriptOrigin.new(scope, resourceName.into(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.into(), resourceIsOpaque, isWasm, isModule, null)
        val code = String.new(scope, "var foo;\n").unwrap()
        val source = Source.new(code, scriptOrigin)
        val script = compile(scope, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        val sourceMappingUrl = script.getUnboundScript(scope).getSourceMappingUrl(scope).toRustStringLossy(scope)
        check("undefined" == sourceMappingUrl)
    }

    @kotlin.test.Test
    public fun eptTortureTest() {
        val isolate = Isolate.new(Unit)
        // This should not OOM or crash when we run in a tight loop as the EPT should be subject
        // to GC.
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "\n        for(let i = 0; i < 100_000; i++) new ArrayBuffer(1024 * 1024);\n        \"OK\";\n      ").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            val result = script.run(scope).unwrap()
            check(result.toRustStringLossy(scope) == "OK")
        }
    }

    // We cannot run this test if sandboxing is enabled as rustAllocator
    // cannot be used with v8 sandbox.
    @kotlin.test.Test
    public fun runWithRustAllocator() {
        fun allocate(count: AtomicUsize, n: Int): MutPtr {
            count.fetchAdd(n, Ordering.SeqCst)
            return mutPtrFromRustCast(Box.intoRaw(MutableList(n) { 0u.toUByte() }.intoBoxedSlice()))
        }
        fun allocateUninitialized(count: AtomicUsize, n: Int): MutPtr {
            count.fetchAdd(n, Ordering.SeqCst)
            val store: List<MaybeUninit<UByte>> = ArrayList(n)
            store.setLen(n)
            return (mutPtrFromRustCast(Box.intoRaw(store.intoBoxedSlice()))).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        }
        fun free(count: AtomicUsize, data: MutPtr, n: Int) {
            count.fetchSub(n, Ordering.SeqCst)
            Box.fromRaw(sliceFromRawPartsMut(MutPtr(data.rawAddress, data.rawMeta), n))
        }
        fun drop(count: ConstPtr) {
            Arc.fromRaw(count)
        }
        val vtable: RustAllocatorVtable<AtomicUsize> = RustAllocatorVtable(allocate = ::allocate, allocateUninitialized = ::allocateUninitialized, free = ::free, drop = ::drop)
        val count = AtomicUsize.new(0)
        val createParams = CreateParams.default()
        check(!createParams.hasSetArrayBufferAllocator())
        val createParams1 = createParams.arrayBufferAllocator(newRustAllocator(Arc.intoRaw(count.clone()), vtable))
        check(createParams1.hasSetArrayBufferAllocator())
        val isolate = Isolate.new(createParams1)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "\n        for(let i = 0; i < 10; i++) new ArrayBuffer(1024 * i);\n        \"OK\";\n      ").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            val result = script.run(scope).unwrap()
            check(result.toRustStringLossy(scope) == "OK")
        }
        val stats = isolate.getHeapStatistics()
        val countLoaded = count.load(Ordering.SeqCst)
        check(countLoaded > 0)
        check(countLoaded <= stats.externalMemory())
        // Force a GC.
        isolate.lowMemoryNotification()
        val countLoaded1 = count.load(Ordering.SeqCst)
        check(countLoaded1 == 0)
        // This should not OOM or crash when we run in a tight loop as the EPT should be subject
        // to GC.
        run {
            scope(scope, isolate)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val source1 = String.new(scope1, "\n        for(let i = 0; i < 10_000; i++) new ArrayBuffer(10 * 1024 * 1024);\n        \"OK\";\n      ").unwrap()
            val script1 = Script.compile(scope1, source1, null).unwrap()
            val result1 = script1.run(scope1).unwrap()
            check(result1.toRustStringLossy(scope1) == "OK")
        }
    }

    // Same as heapLimits()
    @kotlin.test.Test
    public fun oomCallback() {
        fun oomHandler(arg0: ConstPtr, arg1: OomDetails) {
            error("unreachable")
        }
        val params = CreateParams.default().heapLimits(0, 1048576 * 8)
        val isolate = Isolate.new(params)
        isolate.setOomErrorHandler(::oomHandler)
        // Don't attempt to trigger the OOM callback since we don't have a safe way to
        // recover from it.
    }

    @kotlin.test.Test
    public fun prepareStackTraceCallback() {
        fun callback(scope: PinScope, error: Local<Value>, sites: Local<Array>): Local<Value> {
            val message = Exception.createMessage(scope, error)
            val actual = message.get(scope).toRustStringLossy(scope)
            check(actual == "Uncaught Error: boom")
            SITES.with({ slot ->
                var slot1 = slot.borrowMut()
                check(slot1 == null)
                slot1 = Global.new(scope, sites)
            })
            return Integer.new(scope, 42).into()
        }
        threadLocal(SITES, RefCell, Option, v8, Global, v8, Array, RefCell, new, None)
        val script = "\n    function g() { throw new Error(\"boom\") }\n    function f() { g() }\n    try {\n      f()\n    } catch (e) {\n      e.stack\n    }\n  "
        val isolate = Isolate.new(Unit)
        isolate.setPrepareStackTraceCallback(::callback)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        tcScope(scope, scope)
        val result = eval(scope, script).unwrap()
        check(42 == result.uint32Value(scope))
        val sites = SITES.with({ slot -> slot.borrowMut().take() }).unwrap()
        val sites1 = Local.new(scope, sites)
        check(3 == sites1.length())
        val scripts = listOf("\n      if (\"g\" !== site.getFunctionName()) throw \"fail\";\n      if (2 !== site.getLineNumber()) throw \"fail\";\n    ", "\n      if (\"f\" !== site.getFunctionName()) throw \"fail\";\n      if (3 !== site.getLineNumber()) throw \"fail\";\n    ", "\n      if (null !== site.getFunctionName()) throw \"fail\";\n      if (5 !== site.getLineNumber()) throw \"fail\";\n    ")
        val global = context.global(scope)
        val name = String.new(scope, "site").unwrap().into()
        for (i in 0 until 3) {
            val site = sites1.getIndex(scope, i).unwrap()
            global.set(scope, name, site).unwrap()
            val script1 = scripts[i.toInt()]
            val result1 = eval(scope, script1)
            check(result1 != null)
        }
    }

    @kotlin.test.Test
    public fun icuDate() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = "\n      (new Date(Date.UTC(2020, 5, 26, 7, 0, 0))).toLocaleString(\"de-DE\", {\n        weekday: \"long\",\n        year: \"numeric\",\n        month: \"long\",\n        day: \"numeric\",\n      });\n    "
            val value = eval(scope, source).unwrap()
            val dateDeVal = String.new(scope, "Freitag, 26. Juni 2020").unwrap()
            check(value.isString())
            check(value.strictEquals(dateDeVal.into()))
        }
    }

    @kotlin.test.Test
    public fun icuSetCommonDataFail() {
        check(setCommonData77(listOf(1, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0)).isErr())
    }

    @kotlin.test.Test
    public fun icuFormat() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = "\n      new Intl.NumberFormat(\"ja-JP\", { style: \"currency\", currency: \"JPY\" }).format(\n        1230000,\n      );\n    "
            val value = eval(scope, source).unwrap()
            val currencyJpyVal = String.new(scope, "￥1,230,000").unwrap()
            check(value.isString())
            check(value.strictEquals(currencyJpyVal.into()))
        }
    }

    @kotlin.test.Test
    public fun icuCollator() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val source = String.new(scope, "new Intl.Collator('en-US')").unwrap()
        val script = Script.compile(scope, source, null).unwrap()
        check(script.run(scope) != null)
    }

    @kotlin.test.Test
    public fun unboundModuleScriptConversion() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        createUnboundModuleScript(scope, "'Hello ' + value", null)
    }

    @kotlin.test.Test
    public fun cachedDataVersionTag() {
        // The value is unpredictable/unstable, as it is generated from a combined
        // hash of the V8 version number and select configuration flags. This test
        // asserts that it returns the same value twice in a row (the value ought to
        // be stable for a given v8 build), which also verifies the binding does not
        // result in a crash.
        check(cachedDataVersionTag() == cachedDataVersionTag())
    }

    @kotlin.test.Test
    public fun codeCache() {
        fun resolveCallback(context: Local<Context>, specifier: Local<String>, importAttributes: Local<FixedArray>, referrer: Local<Module>): Local<Module>? = null
        val CODE: String = "export const hello = 'world';"
        val codeCache = run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val unboundModuleScript = createUnboundModuleScript(scope, CODE, null)
            unboundModuleScript.createCodeCache().unwrap().toVec()
        }
        val isolate1 = Isolate.new(Unit)
        scope(scope, isolate1)
        val context1 = Context.new(scope, Unit)
        val scope1 = ContextScope.new(scope, context1)
        val module = createModule(scope1, CODE, CachedData.new(codeCache), CompileOptions.ConsumeCodeCache)
        val scope2 = pin(HandleScope.new(scope1))
        val scope3 = scope2.init()
        module.instantiateModule(scope3, ::resolveCallback).unwrap()
        module.evaluate(scope3).unwrap()
        val top = Local.tryFrom(module.getModuleNamespace()).unwrap()
        val key = String.new(scope3, "hello").unwrap()
        val value = Local.tryFrom(top.get(scope3, key.into())!!).unwrap()
        check(value.toRustStringLossy(scope3) == "world")
    }

    @kotlin.test.Test
    public fun functionCodeCache() {
        val CODE: String = "return word.split('').reverse().join('');"
        val codeCache = run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = Source.new(String.new(scope, CODE).unwrap(), null)
            val word = String.new(scope, "word").unwrap()
            val function = compileFunction(scope, source, listOf(word), listOf(), CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
            function.createCodeCache().unwrap()
        }
        val isolate1 = Isolate.new(Unit)
        scope(scope, isolate1)
        val context1 = Context.new(scope, Unit)
        val scope1 = ContextScope.new(scope, context1)
        val source1 = Source.newWithCachedData(String.new(scope1, CODE).unwrap(), null, codeCache)
        val word1 = String.new(scope1, "word").unwrap()
        val function1 = compileFunction(scope1, source1, listOf(word1), listOf(), CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        val input = String.new(scope1, "input").unwrap().into()
        val expected = String.new(scope1, "tupni").unwrap()
        val undefined = undefined(scope1).into()
        check(expected == function1.call(scope1, undefined, listOf(input)).unwrap())
    }

    @kotlin.test.Test
    public fun eagerCompileScript() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val code = String.new(scope, "1 + 1").unwrap()
        val source = Source.new(code, null)
        val script = compile(scope, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        val ret = script.run(scope).unwrap()
        check(ret.uint32Value(scope).unwrap() == 2)
    }

    @kotlin.test.Test
    public fun codeCacheScript() {
        val CODE: String = "1 + 1"
        val codeCache = run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val code = String.new(scope, CODE).unwrap()
            val source = Source.new(code, null)
            val script = compileUnboundScript(scope, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
            script.createCodeCache().unwrap().toVec()
        }
        val isolate1 = Isolate.new(Unit)
        scope(scope, isolate1)
        val context1 = Context.new(scope, Unit)
        val scope1 = ContextScope.new(scope, context1)
        val code1 = String.new(scope1, CODE).unwrap()
        val source1 = Source.newWithCachedData(code1, null, CachedData.new(codeCache))
        val script1 = compile(scope1, source1, CompileOptions.ConsumeCodeCache, NoCacheReason.NoReason).unwrap()
        val codeCache1 = source1.getCachedData()
        check(codeCache1 != null)
        check(!codeCache1.unwrap().rejected())
        val ret = script1.run(scope1).unwrap()
        check(ret.uint32Value(scope1).unwrap() == 2)
    }

    @kotlin.test.Test
    public fun compileFunction() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val x = Integer.new(scope, 42)
        val y = Integer.new(scope, 1337)
        val argument = String.new(scope, "x").unwrap()
        val extension = Object.new(scope)
        val name = String.new(scope, "y").unwrap()
        extension.set(scope, name.into(), y.into()).unwrap()
        val source = String.new(scope, "return x * y").unwrap()
        val source1 = Source.new(source, null)
        val function = compileFunction(scope, source1, listOf(argument), listOf(extension), CompileOptions.NoCompileOptions, NoCacheReason.NoReason).unwrap()
        val undefined = undefined(scope).into()
        val result = function.call(scope, undefined, listOf(x.into())).unwrap()
        check(result.isInt32())
        check(42 * 1337 == result.int32Value(scope).unwrap())
    }

    @kotlin.test.Test
    public fun externalStrings() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Parse JSON from an external string
        val jsonStatic = "{\"a\": 1, \"b\": 2}".encodeToByteArray()
        val jsonExternal = String.newExternalOnebyteStatic(scope, jsonStatic).unwrap()
        val maybeValue = parse(scope, jsonExternal)
        check(maybeValue != null)
        // Check length
        check(jsonExternal.length() == 16)
        // Externality checks
        check(jsonExternal.isExternal())
        check(jsonExternal.isExternalOnebyte())
        check(!jsonExternal.isExternalTwobyte())
        check(jsonExternal.isOnebyte())
        check(jsonExternal.containsOnlyOnebyte())
        // In & out
        val hello = String.newExternalOnebyteStatic(scope, "hello world".encodeToByteArray()).unwrap()
        val rustStr = hello.toRustStringLossy(scope)
        check(rustStr == "hello world")
        // Externality checks
        check(hello.isExternal())
        check(hello.isExternalOnebyte())
        check(!hello.isExternalTwobyte())
        check(hello.isOnebyte())
        check(hello.containsOnlyOnebyte())
        // Two-byte static
        val twoByte = String.newExternalTwobyteStatic(scope, listOf(0xDD95, 0x0020, 0xD83E, 0xDD95)).unwrap()
        val rustStr1 = twoByte.toRustStringLossy(scope)
        check(rustStr1 == "� 🦕")
        check(twoByte.length() == 4)
        // Externality checks
        check(twoByte.isExternal())
        check(!twoByte.isExternalOnebyte())
        check(twoByte.isExternalTwobyte())
        check(!twoByte.isOnebyte())
        check(!twoByte.containsOnlyOnebyte())
        // two-byte "internal" test
        val gradients = String.new(scope, "∇gradients").unwrap()
        check(!gradients.isExternal())
        check(!gradients.isExternalOnebyte())
        check(!gradients.isExternalTwobyte())
        check(!gradients.isOnebyte())
        check(!gradients.containsOnlyOnebyte())
        // one-byte "internal" test
        val latin1 = String.new(scope, "latin-1").unwrap()
        check(!latin1.isExternal())
        check(!latin1.isExternalOnebyte())
        check(!latin1.isExternalTwobyte())
        check(latin1.isOnebyte())
        check(latin1.containsOnlyOnebyte())
        // one-byte "const" test
        run {
            check(EXAMPLE_STRING.asBytes() == "const static".encodeToByteArray())
            val constRefString = String.newFromOnebyteConst(scope, EXAMPLE_STRING).unwrap()
            check(constRefString.isExternal())
            check(constRefString.isExternalOnebyte())
            check(!constRefString.isExternalTwobyte())
            check(constRefString.isOnebyte())
            check(constRefString.containsOnlyOnebyte())
            check(constRefString.strictEquals(String.new(scope, "const static").unwrap().into()))
        }
    }

    @kotlin.test.Test
    public fun counterLookupCallback() {
        open class Name(
            public var value: ConstPtr,
        ) {
            public var field0: ConstPtr
                get() = value
                set(v) {
                    value = v
                }
        }
        open class Count(
            public var value: MutPtr,
        ) {
            public var field0: MutPtr
                get() = value
                set(v) {
                    value = v
                }
        }
        val MAP: LazyLock<Mutex<MutableMap<Name, Count>>> = LazyLock.new(Arc::default)
        // |name| points to a static zero-terminated C string.
        fun callback(name: ConstPtr): MutPtr = MAP.lock().unwrap().entry(Name(name)).orInsertWith({ Count(Box.leak(0)) }).first
        val params = CreateParams.default().counterLookupCallback(::callback)
        val isolate = Isolate.new(params)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        eval(scope, "console.log(42);").unwrap()
        val count =
            MAP.lock().unwrap().iter().findMap({ (name, count) ->
                val name1 = CStr.fromPtr(name.first)
                // Note: counter names start with a "c:" prefix.
                if ("c:V8.CompilationCacheMisses" == name1.toStringLossy()) {
                    count.first
                } else {
                    null
                }
            }).unwrap()
        check(count != 0)
    }

    @kotlin.test.Test
    public fun compiledWasmModule() {
        val compiledModule = run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val wireBytes = listOf(0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00, 0x00, 0x07, 0x03, 0x66, 0x6F, 0x6F, 0x62, 0x61, 0x72)
            val module = WasmModuleObject.compile(scope, wireBytes).unwrap()
            module.getCompiledModule()
        }
        check(compiledModule.getWireBytesRef() == listOf(0x00, 0x61, 0x73, 0x6d, 0x01, 0x00, 0x00, 0x00, 0x00, 0x07, 0x03, 0x66, 0x6F, 0x6F, 0x62, 0x61, 0x72))
        check(compiledModule.sourceUrl() == "wasm://wasm/a1d4c596")
        run {
            val isolate1 = Isolate.new(Unit)
            scope(scope, isolate1)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val global = context1.global(scope1)
            val module1 = WasmModuleObject.fromCompiledModule(scope1, compiledModule).unwrap()
            val key = String.new(scope1, "module").unwrap().into()
            global.set(scope1, key, module1.into())
            val fooAb: Local<ArrayBuffer> = eval(scope1, "WebAssembly.Module.customSections(module, 'foo')[0]").unwrap().tryInto().unwrap()
            val fooBs = fooAb.getBackingStore()
            val fooSection = linearSliceView(mutPtrFromRustCast(fooBs.data().unwrap().asPtr()), fooBs.byteLength().toInt(), PrimitiveLayouts.U8)
            check(fooSection == "bar".encodeToByteArray())
        }
    }

    @kotlin.test.Test
    public fun functionNames() {
        // Rust function
        fun callback(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            rv.set(Integer.new(scope, 42).into())
        }
        // Setup isolate
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // named v8 function
        run {
            val key = String.new(scope, "magicFn").unwrap()
            val name = String.new(scope, "fooBar").unwrap()
            val tmpl = FunctionTemplate.new(scope, ::callback)
            val func = tmpl.getFunction(scope).unwrap()
            func.setName(name)
            val global = context.global(scope)
            global.set(scope, key.into(), func.into())
            val is42: Local<Boolean> = eval(scope, "magicFn() === 42").unwrap().tryInto().unwrap()
            check(is42.isTrue())
            val jsStr: Local<String> = eval(scope, "magicFn.toString()").unwrap().tryInto().unwrap()
            check(jsStr.toRustStringLossy(scope) == "function fooBar() { [native code] }")
            val v8Name = func.getName(scope)
            check(v8Name.toRustStringLossy(scope) == "fooBar")
        }
        // anon v8 function
        run {
            val key1 = String.new(scope, "anonFn").unwrap()
            val tmpl1 = FunctionTemplate.new(scope, ::callback)
            val func1 = tmpl1.getFunction(scope).unwrap()
            val global1 = context.global(scope)
            global1.set(scope, key1.into(), func1.into())
            val is421: Local<Boolean> = eval(scope, "anonFn() === 42").unwrap().tryInto().unwrap()
            check(is421.isTrue())
            val jsStr1: Local<String> = eval(scope, "anonFn.toString()").unwrap().tryInto().unwrap()
            check(jsStr1.toRustStringLossy(scope) == "function () { [native code] }")
            val v8Name1 = func1.getName(scope)
            check(v8Name1.toRustStringLossy(scope) == "")
        }
    }

    // https://github.com/denoland/rustyV8/issues/849
    @kotlin.test.Test
    public fun backingStoreFromEmptyBoxedSlice() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val store = ArrayBuffer.newBackingStoreFromBoxedSlice(listOf()).makeShared()
        ArrayBuffer.withBackingStore(scope2, store)
    }

    @kotlin.test.Test
    public fun backingStoreFromEmptyVec() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val store = ArrayBuffer.newBackingStoreFromVec(mutableListOf()).makeShared()
        ArrayBuffer.withBackingStore(scope2, store)
    }

    @kotlin.test.Test
    public fun backingStoreData() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val v = mutableListOf(1, 2, 3, 4, 5)
        val len = v.size
        val store = ArrayBuffer.newBackingStoreFromVec(v).makeShared()
        val buf = ArrayBuffer.withBackingStore(scope2, store)
        check(buf.byteLength() == len)
        check(buf.data() != null)
        check(linearMutSliceView(buf.data().unwrap().cast().asPtr(), len.toInt(), PrimitiveLayouts.U8) == listOf(1, 2, 3, 4, 5))
    }

    @kotlin.test.Test
    public fun backingStoreResizable() {
        val v = mutableListOf(1, 2, 3, 4, 5)
        val storeFixed = ArrayBuffer.newBackingStoreFromVec(v).makeShared()
        check(!storeFixed.isResizableByUserJavascript())
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val abVal = eval(scope2, "new ArrayBuffer(100, {maxByteLength: 200})").unwrap()
        check(abVal.isArrayBuffer())
        val ab = Local.tryFrom(abVal).unwrap()
        val storeResizable = ab.getBackingStore()
        check(storeResizable.isResizableByUserJavascript())
    }

    @kotlin.test.Test
    public fun currentStackTrace() {
        // A simple JS-facing function that returns its call depth, max of 5
        fun callDepth(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            val stack = StackTrace.currentStackTrace(scope, 5).unwrap()
            val count = stack.getFrameCount()
            rv.set(Integer.new(scope, count.toInt()).into())
        }
        // Setup isolate
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val key = String.new(scope, "callDepth").unwrap()
        val tmpl = FunctionTemplate.new(scope, ::callDepth)
        val func = tmpl.getFunction(scope).unwrap()
        val global = context.global(scope)
        global.set(scope, key.into(), func.into())
        val topLevel = eval(scope, "callDepth()").unwrap().uint32Value(scope).unwrap()
        check(topLevel == 1)
        val nested = eval(scope, "(_ => (_ => callDepth())())()").unwrap().uint32Value(scope).unwrap()
        check(nested == 3)
        val tooDeep = eval(scope, "(_ => (_ => (_ => (_ => (_ => (_ => (_ => callDepth())())())())())())())()").unwrap().uint32Value(scope).unwrap()
        check(tooDeep == 5)
    }

    @kotlin.test.Test
    public fun currentScriptNameOrSourceUrl() {
        val USED: AtomicBool = AtomicBool.new(false)
        fun analyzeScriptUrlInStack(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            val maybeName = StackTrace.currentScriptNameOrSourceUrl(scope)
            check(maybeName != null)
            USED.store(true, Ordering.Relaxed)
            check(maybeName.unwrap().toRustStringLossy(scope) == "foo.js")
        }
        // Setup isolate
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val key = String.new(scope, "analyzeScriptURLInStack").unwrap()
        val tmpl = FunctionTemplate.new(scope, ::analyzeScriptUrlInStack)
        val objTemplate = ObjectTemplate.new(scope)
        objTemplate.set(key.into(), tmpl.into())
        val context = Context.new(scope, Unit.copy(globalTemplate = objTemplate))
        val scope = ContextScope.new(scope, context)
        val src = "function foo() {\n    analyzeScriptURLInStack();\n  }\n  foo();"
        val resourceName = String.new(scope, "foo.js").unwrap()
        val resourceLineOffset = 4
        val resourceColumnOffset = 5
        val resourceIsSharedCrossOrigin = true
        val scriptId = 123
        val sourceMapUrl = String.new(scope, "source_map_url").unwrap()
        val resourceIsOpaque = true
        val isWasm = false
        val isModule = false
        val scriptOrigin = ScriptOrigin.new(scope, resourceName.into(), resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, sourceMapUrl.into(), resourceIsOpaque, isWasm, isModule, null)
        val source = String.new(scope, src).unwrap()
        val script = Script.compile(scope, source, scriptOrigin).unwrap()
        script.run(scope).unwrap()
        check(USED.load(Ordering.Relaxed))
    }

    @kotlin.test.Test
    public fun instanceOf() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val global = context.global(scope2)
        val arrayName = String.new(scope2, "Array").unwrap()
        val arrayConstructor = global.get(scope2, arrayName.into())!!
        val arrayConstructor1 = Local.tryFrom(arrayConstructor).unwrap()
        val array: Local<Value> = Array.newWithElements(scope2, listOf()).into()
        check(array.instanceOf(scope2, arrayConstructor1).unwrap())
    }

    @kotlin.test.Test
    public fun getDefaultLocale() {
        setDefaultLocale("nb_NO")
        val defaultLocale = getLanguageTag()
        check(defaultLocale == "nb-NO")
    }

    @kotlin.test.Test
    public fun weakHandle() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val weak1 = run {
            scope(scope, scope)
            val local = Object.new(scope)
            val weak = Weak.new(scope, local)
            check(!weak.isEmpty())
            check(weak == local)
            check(weak.toLocal(scope) == local)
            weak
        }
        scope(scope, scope)
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(weak1.isEmpty())
        check(weak1.toLocal(scope) == null)
    }

    @kotlin.test.Test
    public fun finalizers() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // The finalizer for a dropped Weak is never called.
        run {
            run {
                scope(scope, scope)
                val local = Object.new(scope)
                Weak.withFinalizer(scope, local, { error("unreachable") })
            }
            scope(scope, scope)
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        }
        val finalizerCalled = Cell.new(false)
        val weak1 = run {
            scope(scope, scope)
            val local1 = Object.new(scope)
            // We use a channel to send data into the finalizer without having to worry
            // about scopes.
            val (tx, rx) = syncChannel<Pair<Weak<Object, Global>, Cell<Boolean>>>(1)
            val weak =
                Weak.withFinalizer(scope, local1, {
                    val (weak, finalizerCalled1) = rx.tryRecv().unwrap()
                    finalizerCalled1.set(true)
                    check(weak.isEmpty())
                })
            tx.send(Pair(weak.clone(), finalizerCalled.clone())).unwrap()
            check(!weak.isEmpty())
            check(weak.deref() == local1)
            check(weak.toLocal(scope) == local1)
            weak
        }
        scope(scope, scope)
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(weak1.isEmpty())
        check(finalizerCalled.get())
    }

    @kotlin.test.Test
    public fun guaranteedFinalizers() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // The finalizer for a dropped Weak is never called.
        run {
            run {
                scope(scope, scope)
                val local = Object.new(scope)
                Weak.withGuaranteedFinalizer(scope, local, { error("unreachable") })
            }
            scope(scope, scope)
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        }
        val finalizerCalled = Cell.new(false)
        val weak1 = run {
            scope(scope, scope)
            val local1 = Object.new(scope)
            // We use a channel to send data into the finalizer without having to worry
            // about scopes.
            val (tx, rx) = syncChannel<Pair<Weak<Object, Global>, Cell<Boolean>>>(1)
            val weak =
                Weak.withGuaranteedFinalizer(scope, local1, {
                    val (weak, finalizerCalled1) = rx.tryRecv().unwrap()
                    finalizerCalled1.set(true)
                    check(weak.isEmpty())
                })
            tx.send(Pair(weak.clone(), finalizerCalled.clone())).unwrap()
            check(!weak.isEmpty())
            check(weak.deref() == local1)
            check(weak.toLocal(scope) == local1)
            weak
        }
        scope(scope, scope)
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(weak1.isEmpty())
        check(finalizerCalled.get())
    }

    @kotlin.test.Test
    public fun weakFromGlobal() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = run {
            scope(scope, scope)
            val obj = Object.new(scope)
            Global.new(scope, obj)
        }
        val weak = Weak.new(scope, global)
        check(!weak.isEmpty())
        check(weak.toGlobal(scope).unwrap() == global)
        (global).let { }
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(weak.isEmpty())
    }

    @kotlin.test.Test
    public fun weakFromIntoRaw() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val finalizerCalled = Cell.new(false)
        check(Weak.empty(scope).intoRaw() == null)
        check(Weak.fromRaw(scope, null).isEmpty())
        // regular back and forth
        run {
            finalizerCalled.take()
            val (weak11, weak21) = run {
                scope(scope, scope)
                val local = Object.new(scope)
                val weak = Weak.new(scope, local)
                val weakWithFinalizer =
                    Weak.withFinalizer(scope, local, run {
                        val finalizerCalled1 = finalizerCalled.clone()
                        {
                            finalizerCalled1.set(true)
                        }
                    })
                val raw1 = weak.intoRaw()
                val raw2 = weakWithFinalizer.intoRaw()
                check(raw1 != null)
                check(raw2 != null)
                val weak1 = Weak.fromRaw(scope, raw1)
                val weak2 = Weak.fromRaw(scope, raw2)
                check(weak1.toLocal(scope) == local)
                check(weak2.toLocal(scope) == local)
                check(!finalizerCalled.get())
                Pair(weak1, weak2)
            }
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
            check(weak11.isEmpty())
            check(weak21.isEmpty())
            check(finalizerCalled.get())
        }
        // intoRaw from a GC'd pointer
        run {
            val weak1 = run {
                scope(scope, scope)
                val local1 = Object.new(scope)
                Weak.new(scope, local1)
            }
            check(!weak1.isEmpty())
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
            check(weak1.isEmpty())
            check(weak1.intoRaw() == null)
        }
        // It's fine if there's a GC while the Weak is leaked.
        run {
            finalizerCalled.take()
            val (weak3, weakWithFinalizer2) = run {
                scope(scope, scope)
                val local2 = Object.new(scope)
                val weak2 = Weak.new(scope, local2)
                val weakWithFinalizer1 =
                    Weak.withFinalizer(scope, local2, run {
                        val finalizerCalled2 = finalizerCalled.clone()
                        {
                            finalizerCalled2.set(true)
                        }
                    })
                Pair(weak2, weakWithFinalizer1)
            }
            check(!weak3.isEmpty())
            check(!weakWithFinalizer2.isEmpty())
            check(!finalizerCalled.get())
            val raw11 = weak3.intoRaw()
            val raw21 = weakWithFinalizer2.intoRaw()
            check(raw11 != null)
            check(raw21 != null)
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
            check(finalizerCalled.get())
            val weak12 = Weak.fromRaw(scope, raw11)
            val weak22 = Weak.fromRaw(scope, raw21)
            check(weak12.isEmpty())
            check(weak22.isEmpty())
        }
        // Leaking a Weak will not crash the isolate.
        run {
            scope(scope, scope)
            val local3 = Object.new(scope)
            Weak.new(scope, local3).intoRaw()
            Weak.withFinalizer(scope, local3, {}).intoRaw()
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        }
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
    }

    @kotlin.test.Test
    public fun dropWeakFromRawInFinalizer() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val weakPtr = Cell.new(null)
        val finalized = Cell.new(false)
        run {
            scope(scope, scope)
            val local = Object.new(scope)
            val weak =
                Weak.withFinalizer(scope, local, run {
                    val weakPtr1 = weakPtr.clone()
                    val finalized1 = finalized.clone()
                    { isolate1 ->
                        val weakPtr2 = weakPtr1.get()!!
                        val weak: Weak<Object, Global> = Weak.fromRaw(isolate1, weakPtr2)
                        (weak).let { }
                        finalized1.set(true)
                    }
                })
            weakPtr.set(weak.intoRaw())
        }
        check(!finalized.get())
        scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
        check(finalized.get())
    }

    @kotlin.test.Test
    public fun finalizerOnKeptGlobal() {
        val global: Any?
        val weak1: Any?
        val weak2: Any?
        val regularFinalized = Cell.new(false)
        val guaranteedFinalized = Cell.new(false)
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val obj = Object.new(scope)
            global = Global.new(scope, obj)
            weak1 = Weak.withFinalizer(scope, obj, run {
                val finalized = regularFinalized.clone()
                { finalized.set(true) }
            })
            weak2 = Weak.withGuaranteedFinalizer(scope, obj, run {
                val guaranteedFinalized1 = guaranteedFinalized.clone()
                { guaranteedFinalized1.set(true) }
            })
        }
        check(weak1.isEmpty())
        check(weak2.isEmpty())
        check(!regularFinalized.get())
        check(guaranteedFinalized.get())
        (weak1).let { }
        (weak2).let { }
        (global).let { }
    }

    @kotlin.test.Test
    public fun isolateDataSlots() {
        val isolate = Isolate.new(Unit)
        check(isolate.getNumberOfDataSlots() == 2)
        val localStorageL10692C2 = AddressableLocal("Bla", UnresolvedTypeLayout<Any?>())
        var expected0 by localStorageL10692C2
        isolate.setData(0, ((ConstPtr(localStorageL10692C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        val localStorageL10695C2 = AddressableLocal(123.456, UnresolvedTypeLayout<Any?>())
        var expected1 by localStorageL10695C2
        isolate.setData(1, ((ConstPtr(localStorageL10695C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        val actual0 = mutPtrFromRustCast(isolate.getData(0))
        val actual01 = (UnresolvedTypeLayout<String>()).readNative((actual0).rawAddress)
        check(actual01 == expected0)
        val actual1 = mutPtrFromRustCast(isolate.getData(1))
        val actual11 = (PrimitiveLayouts.F64).readNative((actual1).rawAddress)
        check(actual11 == expected1)
    }

    @kotlin.test.Test
    public fun contextEmbedderData() {
        val isolate = Isolate.new(Unit)
        val globalContext: Any?
        val localStorageL10713C2 = AddressableLocal("Bla", UnresolvedTypeLayout<Any?>())
        var expected0 by localStorageL10713C2
        val localStorageL10714C2 = AddressableLocal(123.456, UnresolvedTypeLayout<Any?>())
        var expected1 by localStorageL10714C2
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            run {
                context.setAlignedPointerInEmbedderData(0, ((ConstPtr(localStorageL10713C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
                context.setAlignedPointerInEmbedderData(1, ((ConstPtr(localStorageL10714C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
            }
            globalContext = Global.new(scope, context)
        }
        run {
            scope(scope, isolate)
            val context1 = globalContext.open(scope)
            val actual0 = mutPtrFromRustCast(context1.getAlignedPointerFromEmbedderData(0))
            val actual01 = (UnresolvedTypeLayout<String>()).readNative((actual0).rawAddress)
            check(actual01 == expected0)
            val actual1 = mutPtrFromRustCast(context1.getAlignedPointerFromEmbedderData(1))
            val actual11 = (PrimitiveLayouts.F64).readNative((actual1).rawAddress)
            check(actual11 == expected1)
        }
    }

    @kotlin.test.Test
    public fun hostCreateShadowRealmContextCallback() {
        open class CheckData(
            public var callbackCalled: Boolean,
            public var mainContext: Global<Context>,
        )
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        run {
            tcScope(tcScope, scope)
            check(eval(tcScope, "new ShadowRealm()") == null)
            check(tcScope.hasCaught())
        }
        val mainContext = Global.new(scope, context)
        scope.setSlot(CheckData(callbackCalled = false, mainContext = mainContext))
        scope.setHostCreateShadowRealmContextCallback({ scope1 ->
            val mainContext1 = run {
                val data = scope1.getSlotMut<CheckData>().unwrap()
                data.callbackCalled = true
                data.mainContext.clone()
            }
            check(scope1.getCurrentContext() == mainContext1)
            // Can't return None without throwing.
            val message = String.new(scope1, "Unsupported").unwrap()
            val exception = Exception.typeError(scope1, message)
            scope1.throwException(exception)
            null
        })
        run {
            tcScope(tcScope, scope)
            check(eval(tcScope, "new ShadowRealm()") == null)
            check(tcScope.hasCaught())
            check(tcScope.getSlot<CheckData>().unwrap().callbackCalled)
        }
        scope.setHostCreateShadowRealmContextCallback({ scope1 ->
            val mainContext1 = run {
                val data = scope1.getSlotMut<CheckData>().unwrap()
                data.callbackCalled = true
                data.mainContext.clone()
            }
            check(scope1.getCurrentContext() == mainContext1)
            val newContext = Context.new(scope1, Default.default())
            run {
                val scope2 = ContextScope.new(scope1, newContext)
                val global = newContext.global(scope2)
                val key = String.new(scope2, "test").unwrap()
                val value = Integer.new(scope2, 42)
                global.set(scope2, key.into(), value.into()).unwrap()
            }
            newContext
        })
        val value = eval(scope, "new ShadowRealm().evaluate(`globalThis.test`)").unwrap()
        check(value.uint32Value(scope) == 42)
        check(scope.getSlot<CheckData>().unwrap().callbackCalled)
    }

    @kotlin.test.Test
    public fun testFastCalls() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, a: UInt, b: UInt, options: fastapi.FastApiCallbackOptions): UInt {
            WHO = "fast"
            return a + b
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint32.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.CallbackOptions.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO = "slow"
            val a = args.get(0).uint32Value(scope).unwrap()
            val b = args.get(1).uint32Value(scope).unwrap()
            rv.setUint32(a + b)
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n    function f(x, y) { return func(x, y); }\n    %PrepareFunctionForOptimization(f);\n    if (42 !== f(19, 23)) throw \"unexpected\";\n  "
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    if (42 !== f(19, 23)) throw \"unexpected\";\n  "
        eval(scope, source1).unwrap()
        check("fast" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsEmptyBuffer() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, buffer: Local<Value>) {
            check(WHO == "slow")
            run {
                WHO = "fast"
            }
            check(0 == buffer.cast().getContents(List((TYPED_ARRAY_MAX_SIZE_IN_HEAP).toInt()) { 0 }).len())
        }
        fun slowFn(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            run {
                WHO = "slow"
            }
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Void.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.V8Value.asInfo()), fastapi.Int64Representation.Number))
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n    function f(arr) { func(arr); }\n    %PrepareFunctionForOptimization(f);\n    f(new Uint8Array(0));\n    %OptimizeFunctionOnNextCall(f);\n    f(new Uint8Array(0));\n  "
        eval(scope, source).unwrap()
        check(WHO == "fast")
    }

    @kotlin.test.Test
    public fun testFastCallsSequence() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, a: UInt, b: UInt, array: Local<Array>): UInt {
            WHO = "fast"
            check(array.length() == 2)
            return a + b + array.length()
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint32.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.V8Value.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO = "slow"
            rv.set(Boolean.new(scope, false).into())
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f(x, y, data) { return func(x, y, data); }\n  %PrepareFunctionForOptimization(f);\n  const arr = [3, 4];\n  f(1, 2, arr);\n"
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    f(1, 2, arr);\n  "
        eval(scope, source1).unwrap()
        check("fast" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsArraybuffer() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, a: UInt, b: UInt, data: Local<Value>): UInt {
            WHO = "fast"
            val data1 = data.cast()
            val contents = data1.getContents(List((TYPED_ARRAY_MAX_SIZE_IN_HEAP).toInt()) { 0 })
            val (x, contents1, y) = contents.alignTo<UInt>()
            check(x.len() == 0)
            check(y.len() == 0)
            return a + b + contents1[0]
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint32.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.V8Value.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO = "slow"
            rv.set(Boolean.new(scope, false).into())
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f(x, y, data) { return func(x, y, data); }\n  %PrepareFunctionForOptimization(f);\n  const arr = new Uint32Array([3, 4]);\n  f(1, 2, arr);\n"
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    f(1, 2, arr);\n  "
        eval(scope, source1).unwrap()
        check("fast" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsTypedarray() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, data: Local<Value>): UInt {
            WHO = "fast"
            val data1 = data.cast()
            val contents = data1.getContents(List((TYPED_ARRAY_MAX_SIZE_IN_HEAP).toInt()) { 0 })
            val first = contents[0]
            val second = contents[1]
            val third = contents[2]
            check(first == 4)
            check(second == 5)
            check(third == 6)
            val sum = first + second + third
            return sum.into()
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint32.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.V8Value.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO = "slow"
            rv.set(Boolean.new(scope, false).into())
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f(data) { return func(data); }\n  %PrepareFunctionForOptimization(f);\n  const arr = new Uint8Array([4, 5, 6]);\n  f(arr);\n"
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    const result = f(arr);\n    if (result != 15) {\n      throw new Error(\"wrong result\");\n    }\n  "
        eval(scope, source1).unwrap()
        check("fast" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsReciever() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>): UInt =
            run {
                WHO = "fast"
                val embedderObj = recv.getAlignedPointerFromInternalField(0, 0)
                val i = (PrimitiveLayouts.U32).readNative(((constPtrFromRustCast(embedderObj))).rawAddress)
                check(i == 69u)
                i
            }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint32.asInfo(), listOf(fastapi.Type.V8Value.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO = "slow"
            rv.set(Boolean.new(scope, false).into())
        }
        val isolate = Isolate.new(CreateParams.default())
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val objectTemplate = ObjectTemplate.new(scope)
        check(objectTemplate.setInternalFieldCount(1))
        val obj = objectTemplate.newInstance(scope).unwrap()
        val embedderObj = Box.intoRaw(69u)
        obj.setAlignedPointerInInternalField(0, embedderObj, 0)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "method").unwrap()
        val value = template.getFunction(scope).unwrap()
        obj.set(scope, name.into(), value.into()).unwrap()
        val objStr = String.new(scope, "obj").unwrap()
        val global = context.global(scope)
        global.set(scope, objStr.into(), obj.into()).unwrap()
        val source = "\n  function f() { return obj.method(); }\n  %PrepareFunctionForOptimization(f);\n  f();\n"
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    f();\n  "
        eval(scope, source1).unwrap()
        check("fast" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsOverload() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, p0: UInt) {
            WHO = "fast_fn"
            check(p0 == 1u)
        }
        fun fastFn2(recv: Local<Object>, p0: UInt, p1: UInt) {
            WHO = "fast_fn2"
            check(p0 == 1u)
            check(p1 == 2u)
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Void.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint32.asInfo()), fastapi.Int64Representation.Number))
        val FAST_TEST2: fastapi.CFunction = fastapi.CFunction.new(::fastFn2, fastapi.CFunctionInfo.new(fastapi.Type.Void.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint32.asInfo(), fastapi.Type.Uint32.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO = "slow"
            rv.set(Boolean.new(scope, false).into())
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST, FAST_TEST2))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f1(p0) { return func(p0); }\n  function f2(p0, p1) { return func(p0, p1); }\n  %PrepareFunctionForOptimization(f1);\n  %PrepareFunctionForOptimization(f2);\n  f1(1);\n  f2(1, 2);\n"
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f1);\n    f1(1);\n  "
        eval(scope, source1).unwrap()
        check("fast_fn" == WHO)
        val source2 = "\n    %OptimizeFunctionOnNextCall(f2);\n    f2(1, 2);\n  "
        eval(scope, source2).unwrap()
        check("fast_fn2" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsCallbackOptionsData() {
        val DATA: Boolean = false
        fun fastFn(recv: Local<Object>, options: MutPtr) {
            val options1 = RustMutableReference(MutPtr((options).rawAddress), UnresolvedTypeLayout<fastapi.FastApiCallbackOptions>())
            if (!options1.data.isExternal()) {
                return
            }
            val data = Local.castUnchecked(options1.data)
            val data1 = RustMutableReference(MutPtr(((mutPtrFromRustCast(data.value()))).rawAddress), PrimitiveLayouts.BOOL)
            (data1).write(true)
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Void.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.CallbackOptions.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(arg0: PinScope, arg1: FunctionCallbackArguments, arg2: ReturnValue<Value>) {}
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val external = External.new(scope, mutPtrFromRustCast(addrOfMut(DATA)))
        val template = FunctionTemplate.builder(::slowFn).data(external.into()).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f() { return func(); }\n  %PrepareFunctionForOptimization(f);\n  f();\n"
        eval(scope, source).unwrap()
        check(DATA.inv())
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    f();\n  "
        eval(scope, source1).unwrap()
        check(DATA)
    }

    @kotlin.test.Test
    public fun testDetachKey() {
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        // Object detach key
        run {
            val detachKey = eval(scope, "({})").unwrap()
            check(detachKey.isObject())
            val buffer = ArrayBuffer.new(scope, 1024)
            buffer.setDetachKey(detachKey)
            check(buffer.isDetachable())
            check(buffer.detach(null) == null)
            check(!buffer.wasDetached())
            check(buffer.detach(detachKey) == true)
            check(buffer.wasDetached())
        }
        // External detach key
        run {
            val rustDetachKey = 42
            val v8DetachKey = External.new(scope, (mutPtrFromRustCast(rustDetachKey)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
            val buffer1 = ArrayBuffer.new(scope, 1024)
            buffer1.setDetachKey(v8DetachKey.into())
            check(buffer1.isDetachable())
            check(buffer1.detach(null) == null)
            check(!buffer1.wasDetached())
            check(buffer1.detach(v8DetachKey.into()) == true)
            check(buffer1.wasDetached())
        }
        // Undefined detach key
        run {
            val buffer2 = ArrayBuffer.new(scope, 1024)
            buffer2.setDetachKey(undefined(scope).into())
            check(buffer2.isDetachable())
            check(buffer2.detach(undefined(scope).into()) == true)
            check(buffer2.wasDetached())
        }
    }

    @kotlin.test.Test
    public fun testFastCallsOnebytestring() {
        var WHO: String = "none"
        fun fastFn(recv: Local<Object>, data: ConstPtr): UInt {
            WHO = "fast"
            val data1 = (UnresolvedTypeLayout<fastapi.FastApiOneByteString>()).readNative((data).rawAddress).asBytes()
            check("hello".encodeToByteArray() == data1)
            return data1.size.toUInt()
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint32.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.SeqOneByteString.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(arg0: PinScope, arg1: FunctionCallbackArguments, arg2: ReturnValue<Value>) {
            WHO = "slow"
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f(data) { return func(data); }\n  %PrepareFunctionForOptimization(f);\n  const str = \"hello\";\n  f(str);\n"
        eval(scope, source).unwrap()
        check("slow" == WHO)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    const result = f(str);\n    if (result != 5) {\n      throw new Error(\"wrong result\");\n    }\n  "
        eval(scope, source1).unwrap()
        check("fast" == WHO)
    }

    @kotlin.test.Test
    public fun testFastCallsI64representation() {
        var FAST_CALL_COUNT: UInt = 0u
        var SLOW_CALL_COUNT: UInt = 0u
        fun fastFn(recv: Local<Object>, a: ULong, b: ULong): ULong {
            FAST_CALL_COUNT += 1
            check(9007199254740991uL == a)
            check(646uL == b)
            return a * b
        }
        val FAST_TEST_NUMBER: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint64.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint64.asInfo(), fastapi.Type.Uint64.asInfo()), fastapi.Int64Representation.Number))
        val FAST_TEST_BIGINT: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Uint64.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Uint64.asInfo(), fastapi.Type.Uint64.asInfo()), fastapi.Int64Representation.BigInt))
        fun slowFn(arg0: PinScope, arg1: FunctionCallbackArguments, arg2: ReturnValue<Value>) {
            SLOW_CALL_COUNT += 1
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val templateNumber = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST_NUMBER))
        val templateBigint = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST_BIGINT))
        val nameNumber = String.new(scope, "func_number").unwrap()
        val nameBigint = String.new(scope, "func_bigint").unwrap()
        val valueNumber = templateNumber.getFunction(scope).unwrap()
        val valueBigint = templateBigint.getFunction(scope).unwrap()
        global.set(scope, nameNumber.into(), valueNumber.into()).unwrap()
        global.set(scope, nameBigint.into(), valueBigint.into()).unwrap()
        val source = "\n  function f(a, b) { return func_number(a, b); }\n  %PrepareFunctionForOptimization(f);\n  f(1, 2);\n"
        eval(scope, source).unwrap()
        check(1 == SLOW_CALL_COUNT)
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    {\n      const result = f(Number.MAX_SAFE_INTEGER, 646);\n      // Correct answer is 5818650718562680186: data is lost.\n      if (result != 5818650718562680000) {\n        throw new Error(`wrong number result: \${result}`);\n      }\n    }\n  "
        eval(scope, source1).unwrap()
        check(1 == FAST_CALL_COUNT)
        val source2 = "\n  function g(a, b) { return func_bigint(a, b); }\n  %PrepareFunctionForOptimization(g);\n  g(1n, 2n);\n"
        eval(scope, source2).unwrap()
        check(2 == SLOW_CALL_COUNT)
        val source3 = "\n    %OptimizeFunctionOnNextCall(g);\n    {\n      const result = g(BigInt(Number.MAX_SAFE_INTEGER), 646n);\n      if (result != 5818650718562680186n) {\n        throw new Error(`wrong bigint result: \${result}`);\n      }\n    }\n  "
        eval(scope, source3).unwrap()
        check(2 == FAST_CALL_COUNT)
    }

    @kotlin.test.Test
    public fun gcCallbacks() {
        open class GCCallbackState(
            public var prologueCalls: ULong,
            public var epilogueCalls: ULong,
        )
        fun prologue(isolate: UnsafeRawIsolatePtr, type: GCType, flags: GCCallbackFlags, data: MutPtr) {
            val state = RustMutableReference(MutPtr(((MutPtr(data.rawAddress, data.rawMeta))).rawAddress), GCCallbackState.typeLayout())
            state.prologueCalls += 1uL
        }
        fun epilogue(isolate: UnsafeRawIsolatePtr, type: GCType, flags: GCCallbackFlags, data: MutPtr) {
            val state = RustMutableReference(MutPtr(((MutPtr(data.rawAddress, data.rawMeta))).rawAddress), GCCallbackState.typeLayout())
            state.epilogueCalls += 1uL
        }
        val localStorageL11668C2 = AddressableLocal(GCCallbackState.default(), UnresolvedTypeLayout<Any?>())
        var state by localStorageL11668C2
        val statePtr = (MutPtr(localStorageL11668C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val isolate = Isolate.new(Unit)
        isolate.addGcPrologueCallback(::prologue, statePtr, GCType::kGCTypeAll)
        isolate.addGcEpilogueCallback(::epilogue, statePtr, GCType::kGCTypeAll)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
            check(state!!.prologueCalls == 1)
            check(state.prologueCalls == state.epilogueCalls)
        }
        isolate.removeGcPrologueCallback(::prologue, statePtr)
        isolate.removeGcEpilogueCallback(::epilogue, statePtr)
        run {
            scope(scope, isolate)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            scope1.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
            check(state.prologueCalls == 1)
            check(state.prologueCalls == state.epilogueCalls)
        }
    }

    @kotlin.test.Test
    public fun testFastCallsPointer() {
        val WHO: AtomicUsize = AtomicUsize.new(0)
        fun fastFn(recv: Local<Object>, data: MutPtr): MutPtr {
            // Assert before re-assigning WHO, as the reassignment will change the reference.
            check(eq((data).asConstPtr(), WHO.asPtr()))
            WHO.store(2, Ordering.Relaxed)
            return MutPtr(0L)
        }
        val FAST_TEST: fastapi.CFunction = fastapi.CFunction.new(::fastFn, fastapi.CFunctionInfo.new(fastapi.Type.Pointer.asInfo(), listOf(fastapi.Type.V8Value.asInfo(), fastapi.Type.Pointer.asInfo()), fastapi.Int64Representation.Number))
        fun slowFn(scope: PinScope, arg1: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            WHO.store(1, Ordering.Relaxed)
            rv.set(External.new(scope, WHO.asPtr()).into())
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val global = context.global(scope)
        val template = FunctionTemplate.builder(::slowFn).buildFast(scope, listOf(FAST_TEST))
        val name = String.new(scope, "func").unwrap()
        val value = template.getFunction(scope).unwrap()
        global.set(scope, name.into(), value.into()).unwrap()
        val source = "\n  function f(data) {\n    return func(data);\n  }\n  %PrepareFunctionForOptimization(f);\n  const external = f(null);\n  if (\n    typeof external !== \"object\" || external === null ||\n    Object.keys(external).length > 0 || Object.getPrototypeOf(external) !== null\n  ) {\n    throw new Error(\n      \"External pointer object should be an empty object with no properties and no prototype\",\n    );\n  }\n"
        eval(scope, source).unwrap()
        check(1 == WHO.load(Ordering.Relaxed))
        val source1 = "\n    %OptimizeFunctionOnNextCall(f);\n    const external_fast = f(external);\n    if (external_fast !== null) {\n      throw new Error(\"Null pointer external should be JS null\");\n    }\n  "
        eval(scope, source1).unwrap()
        check(2 == WHO.load(Ordering.Relaxed))
    }

    @kotlin.test.Test
    public fun objectDefineProperty() {
        val isolate = Isolate.new(Unit)
        run {
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val desc = PropertyDescriptor.new()
            desc.setConfigurable(true)
            desc.setEnumerable(false)
            val name = String.new(scope, "g").unwrap()
            context.global(scope).defineProperty(scope, name.into(), desc)
            val source = "\n      {\n        const d = Object.getOwnPropertyDescriptor(globalThis, \"g\");\n        [d.configurable, d.enumerable, d.writable].toString()\n      }\n    "
            val actual = eval(scope, source).unwrap()
            val expected = String.new(scope, "true,false,false").unwrap()
            check(expected.strictEquals(actual))
        }
        run {
            scope(scope, isolate)
            val context1 = Context.new(scope, Unit)
            val scope1 = ContextScope.new(scope, context1)
            val desc1 = PropertyDescriptor.newFromValueWritable(Integer.new(scope1, 42).into(), true)
            desc1.setConfigurable(true)
            desc1.setEnumerable(false)
            val name1 = String.new(scope1, "g").unwrap()
            context1.global(scope1).defineProperty(scope1, name1.into(), desc1)
            val source1 = "\n      {\n        const d = Object.getOwnPropertyDescriptor(globalThis, \"g\");\n        [d.configurable, d.enumerable, d.writable].toString()\n      }\n    "
            val actual1 = eval(scope1, source1).unwrap()
            val expected1 = String.new(scope1, "true,false,true").unwrap()
            check(expected1.strictEquals(actual1))
        }
        run {
            scope(scope, isolate)
            val context2 = Context.new(scope, Unit)
            val scope2 = ContextScope.new(scope, context2)
            val desc2 = PropertyDescriptor.newFromValue(Integer.new(scope2, 42).into())
            desc2.setConfigurable(true)
            desc2.setEnumerable(false)
            val name2 = String.new(scope2, "g").unwrap()
            context2.global(scope2).defineProperty(scope2, name2.into(), desc2)
            val source2 = "\n      {\n        const d = Object.getOwnPropertyDescriptor(globalThis, \"g\");\n        [d.configurable, d.enumerable, d.writable].toString()\n      }\n    "
            val actual2 = eval(scope2, source2).unwrap()
            val expected2 = String.new(scope2, "true,false,false").unwrap()
            check(expected2.strictEquals(actual2))
        }
    }

    // Regression test for https://github.com/denoland/deno/issues/19021
    @kotlin.test.Test
    public fun bubblingUpException() {
        fun boomFn(scope: PinScope, args: FunctionCallbackArguments, retval: ReturnValue<Value>) {
            val msg = String.new(scope, "boom").unwrap()
            val exception = Exception.typeError(scope, msg)
            scope.throwException(exception)
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val globalProxy = scope.getCurrentContext().global(scope)
        val identifier = String.new(scope, "boom").unwrap()
        val value = FunctionTemplate.new(scope, ::boomFn).getFunction(scope).unwrap()
        globalProxy.set(scope, identifier.into(), value.into())
        tcScope(scope, scope)
        // This fails in debug build, but passes in release build.
        check(!scope.hasCaught())
        check(scope.exception() == null)
    }

    // Regression test for https://github.com/denoland/deno/issues/19021
    @kotlin.test.Test
    public fun bubblingUpExceptionInFunctionCall() {
        fun boomFn(scope: PinScope, args: FunctionCallbackArguments, retval: ReturnValue<Value>) {
            val msg = String.new(scope, "boom").unwrap()
            val exception = Exception.typeError(scope, msg)
            scope.throwException(exception)
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val globalProxy = scope.getCurrentContext().global(scope)
        val identifier = String.new(scope, "boom").unwrap()
        val value = FunctionTemplate.new(scope, ::boomFn).getFunction(scope).unwrap()
        globalProxy.set(scope, identifier.into(), value.into())
        val code = "\n(function () {\n  return function callBoom() {\n    try {\n        boom()\n    } catch (e) {\n        //\n    }\n  }\n})();\n"
        val source = String.new(scope, code).unwrap()
        val script = Script.compile(scope, source, null).unwrap()
        tcScope(scope, scope)
        val callBoomFnVal = script.run(scope).unwrap()
        val callBoomFn = Local.tryFrom(callBoomFnVal).unwrap()
        val scope1 = pin(TryCatch.new(scope))
        val scope2 = scope1.init()
        val thisRef = undefined(scope2)
        val result = callBoomFn.call(scope2, thisRef.into(), listOf()).unwrap()
        check(result.isUndefined())
        // This fails in debug build, but passes in release build.
        check(!scope2.hasCaught())
        check(scope2.exception() == null)
    }

    // Regression test for https://github.com/denoland/rustyV8/issues/1226
    @kotlin.test.Test
    public fun exceptionThrownButContinuesExecution() {
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        fun callObjectProperty(scope: PinScope, value: Local<Value>, property: String): Local<Value>? {
            val obj: Local<Object> = value.tryInto().unwrap()
            val ident = String.new(scope, property).unwrap().into()
            val prop = obj.get(scope, ident)!!
            val func: Local<Function> = prop.tryInto().unwrap()
            val recv = scope.getCurrentContext().global(scope).into()
            return func.call(scope, recv, listOf())
        }
        fun printFn(scope: PinScope, args: FunctionCallbackArguments, retval: ReturnValue<Value>) {
            val localArg = args.get(0)
            CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
            val printStr =
                if (localArg.isString()) {
                    localArg.toRustStringLossy(scope)
                } else if (localArg.isObject()) {
                    val objRepr = callObjectProperty(scope, localArg, "repr")
                    if (objRepr == null) {
                        return
                    }
                    "[".toOwned() + objRepr!!.toRustStringLossy(scope) + "]"
                } else {
                    "Unknown type".toOwned()
                }
            println("$printStr")
        }
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val globalProxy = scope.getCurrentContext().global(scope)
        val identifier = String.new(scope, "print").unwrap()
        val value = FunctionTemplate.new(scope, ::printFn).getFunction(scope).unwrap()
        globalProxy.set(scope, identifier.into(), value.into())
        tcScope(scope, scope)
        check(CALL_COUNT.load(Ordering.SeqCst) == 2)
    }

    @kotlin.test.Test
    public fun disallowJavascriptExecutionScope() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        // We can run JS before the scope begins.
        check(eval(scope2, "42").unwrap().uint32Value(scope2) == 42)
        run {
            tcScope(tryCatch, scope2)
            run {
                val scope3 = pin(DisallowJavascriptExecutionScope.new(::tryCatch, OnFailure.ThrowOnFailure))
                val scope4 = scope3.init()
                check(eval(scope4, "42") == null)
            }
            check(::tryCatch.hasCaught())
            ::tryCatch.reset()
        }
        // And we can run JS after the scope ends.
        check(eval(scope2, "42").unwrap().uint32Value(scope2) == 42)
    }

    // Note: Test DisallowJavascriptExecutionScope with OnFailure.CrashOnFailure
    // and OnFailure.DumpOnFailure. @shouldPanic obviously doesn't work on
    // those.
    @kotlin.test.Test
    public fun allowJavascriptExecutionScope() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val disallowScope = pin(DisallowJavascriptExecutionScope.new(scope2, OnFailure.CrashOnFailure))
        val disallowScope1 = disallowScope.init()
        val allowScope = pin(AllowJavascriptExecutionScope.new(disallowScope1))
        val allowScope1 = allowScope.init()
        check(eval(allowScope1, "42").unwrap().uint32Value(allowScope1) == 42)
    }

    @kotlin.test.Test
    public fun allowScopeInReadHostObject() {
        // The scope that is passed to ValueDeserializerImpl.readHostObject is
        // internally a DisallowJavascriptExecutionScope, so an allow scope must be
        // created in order to run JS code in that callback.
        open class Serializer : ValueSerializerImpl {
            public open fun writeHostObject(scope: PinScope, obj: Local<Object>, valueSerializer: ValueSerializerHelper): Boolean? {
                // Doesn't look at the object or writes anything.
                return true
            }

            public open fun throwDataCloneError(scope: PinScope, message: Local<String>) {
                error("unsupported")
            }
        }
        open class Deserializer : ValueDeserializerImpl {
            public open fun readHostObject(scope: PinScope, valueDeserializer: ValueDeserializerHelper): Local<Object>? {
                val scope1 = pin(AllowJavascriptExecutionScope.new(scope))
                val scope2 = scope1.init()
                val value = eval(scope2, "{}").unwrap()
                val obj = Local.tryFrom(value).unwrap()
                return obj
            }
        }
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val serialized = run {
            val serializer = ValueSerializer.new(scope2, Serializer())
            serializer.writeValue(context, Object.new(scope2).into()).unwrap()
            serializer.release()
        }
        val deserializer = ValueDeserializer.new(scope2, Deserializer(), serialized)
        val value = deserializer.readValue(context).unwrap()
        check(value.isObject())
    }

    @kotlin.test.Test
    public fun microtaskQueue() {
        val CALL_COUNT: AtomicUsize = AtomicUsize.new(0)
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val queue = context.getMicrotaskQueue()
        val scope2 = ContextScope.new(scope1, context)
        val function =
            Function.new(scope2, {
                CALL_COUNT.fetchAdd(1, Ordering.SeqCst)
            }).unwrap()
        queue.enqueueMicrotask(scope2, function)
        // Flushes the microtasks queue.
        eval(scope2, "").unwrap()
        check(CALL_COUNT.load(Ordering.SeqCst) == 1)
    }

    @kotlin.test.Test
    public fun microtaskQueueNew() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val queue = MicrotaskQueue.new(scope1, MicrotasksPolicy.Auto)
        val context = Context.new(scope1, Unit)
        context.setMicrotaskQueue(queue.asRef())
        check(eq(context.getMicrotaskQueue(), queue.asRef()))
        // Note(bartlomieju): add more tests once we have Context.New() bindings
        // https://github.com/denoland/rustyV8/issues/1438
    }

    @kotlin.test.Test
    public fun clearSlotsAnnexUninitialized() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val localStorageL12230C2 = AddressableLocal(0, PrimitiveLayouts.I32)
        // This would increase slot count without initializing the annex.
        run {
            context.setAlignedPointerInEmbedderData(1, (ConstPtr(localStorageL12230C2.asMutPtr().rawAddress)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        }
        // This was trying to deallocate a garbage value when the annex was not
        // initialized.
        context.clearAllSlots()
    }

    @kotlin.test.Test
    public fun stringValueview() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        run {
            val oneByte = String.newFromOneByte(scope2, listOf(1, 2, 3), NewStringType.Normal).unwrap()
            val view = ValueView.new(scope2, oneByte)
            check(view.data() == ValueViewData.OneByte(listOf(1, 2, 3)))
        }
        run {
            val twoByte = String.newFromTwoByte(scope2, listOf(1, 0x1FF, 3), NewStringType.Normal).unwrap()
            val view1 = ValueView.new(scope2, twoByte)
            check(view1.data() == ValueViewData.TwoByte(listOf(1, 0x1FF, 3)))
        }
    }

    @kotlin.test.Test
    public fun hostDefinedOptions() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val test =
            Function.new(scope2, { scope3: PinScope ->
                val hostDefinedOptions = Local.castUnchecked(scope3.getCurrentHostDefinedOptions().unwrap())
                val value = hostDefinedOptions.get(scope3, 0)
                check(value == Number.new(scope3, 42.5))
            }).unwrap()
        val key = String.new(scope2, "test").unwrap()
        context.global(scope2).set(scope2, key.into(), test.into()).unwrap()
        val resourceName = String.new(scope2, "file.js").unwrap()
        val hostDefinedOptions = PrimitiveArray.new(scope2, 1)
        val value = Number.new(scope2, 42.5)
        hostDefinedOptions.set(scope2, 0, value.into())
        val origin = ScriptOrigin.new(scope2, resourceName.into(), 0, 0, false, 0, null, false, false, false, hostDefinedOptions.into())
        val code = String.new(scope2, "test()").unwrap()
        val source = Source.new(code, origin)
        val script = compile(scope2, source, CompileOptions.EagerCompile, NoCacheReason.NoReason).unwrap()
        script.run(scope2).unwrap()
    }

    @kotlin.test.Test
    public fun useCounterCallback() {
        val COUNT: AtomicUsize = AtomicUsize.new(0)
        fun callback(isolate: Isolate, feature: UseCounterFeature) {
            if (feature == UseCounterFeature::kStrictMode) {
                COUNT.fetchAdd(1, Ordering.Relaxed)
            }
        }
        val isolate = Isolate.new(Unit)
        isolate.setUseCounterCallback(::callback)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        eval(scope2, "'use strict'; 1 + 1")
        check(COUNT.load(Ordering.Relaxed) == 1)
    }

    @kotlin.test.Test
    public fun testEternals() {
        val eternal1 = Eternal.empty()
        run {
            val isolate = Isolate.new(Unit)
            val scope = pin(HandleScope.new(isolate))
            val scope1 = scope.init()
            val str1 = String.new(scope1, "hello").unwrap()
            check(eternal1.isEmpty())
            check(eternal1.get(scope1) == null)
            eternal1.set(scope1, str1)
            check(!eternal1.isEmpty())
            val str1Get = eternal1.get(scope1)!!
            check(str1 == str1Get)
            eternal1.clear()
            check(eternal1.isEmpty())
            check(eternal1.get(scope1) == null)
        }
        // Try all `standalone` methods after isolate has dropped.
        check(eternal1.isEmpty())
        eternal1.clear()
    }

    @kotlin.test.Test
    public fun testRegexp() {
        val isolate = Isolate.new(Unit)
        val scope = pin(HandleScope.new(isolate))
        val scope1 = scope.init()
        val context = Context.new(scope1, Unit)
        val scope2 = ContextScope.new(scope1, context)
        val pattern = String.new(scope2, "ab+c").unwrap()
        val regexp = RegExp.new(scope2, pattern, RegExpCreationFlags.empty()).unwrap()
        check(regexp.getSource(scope2).toRustStringLossy(scope2) == "ab+c")
        val subject = String.new(scope2, "abbbc").unwrap()
        val result = regexp.exec(scope2, subject).unwrap()
        val full = result.getIndex(scope2, 0).unwrap()
        check(full.toRustStringLossy(scope2) == "abbbc")
        val indexKey = String.new(scope2, "index").unwrap()
        val index = result.get(scope2, indexKey.into())!!
        check(index.numberValue(scope2).unwrap() == 0.0)
        val inputKey = String.new(scope2, "input").unwrap()
        val input = result.get(scope2, inputKey.into())!!
        check(input.toRustStringLossy(scope2) == "abbbc")
        val groupsKey = String.new(scope2, "groups").unwrap()
        val groups = result.get(scope2, groupsKey.into())!!
        check(groups.isUndefined())
    }
}
