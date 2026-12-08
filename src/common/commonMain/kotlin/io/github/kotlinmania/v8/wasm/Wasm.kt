// port-lint: source wasm.rs
package io.github.kotlinmania.v8.wasm

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.ConstMemorySpanT
import io.github.kotlinmania.v8.FunctionCallbackArguments
import io.github.kotlinmania.v8.FunctionCallbackInfo
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.WasmMemoryObject
import io.github.kotlinmania.v8.WasmModuleObject
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.scope.callbackScope
import io.github.kotlinmania.v8.scope.scope
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.mapFnTo

public fun interface FnCallback {
    public operator fun invoke(arg0: MutPtr, arg1: ConstPtr, arg2: ConstPtr)
}

public fun interface FnCallback1 {
    public operator fun invoke(arg0: MutPtr)
}

public fun interface FnCallback2 {
    public operator fun invoke(arg0: MutPtr, arg1: MutPtr)
}

public fun interface FnCallback3 {
    public operator fun invoke(arg0: ConstPtr)
}

// Type-erased std.sharedPtr<v8.WasmStreaming>. Assumes it's safe
// to move around (no backlinks). Not generally true for sharedPtrs
// but it is in this case - other sharedPtrs that point to the same
// v8.WasmStreaming exist but are managed by V8 and don't leak out.
//
// We don't use support.SharedPtr because it only allows
// immutable borrows and derefs to avoid aliasing but that's not
// a problem here, only a single instance outside V8 exists.
//
// Note: uses *mut u8 rather than e.g. Int to enforce !Send and !Sync.
public open class WasmStreamingSharedPtr internal constructor(
    valueCtorArg: List<MutPtr>,
) {
    public var value: List<MutPtr> = valueCtorArg
        internal set

    public var field0: List<MutPtr>
        get() = value
        set(v) {
            value = v
        }

    public companion object {
        public fun typeLayout(): TypeLayout<WasmStreamingSharedPtr> =
            object : TypeLayout<WasmStreamingSharedPtr> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L
                override fun readNative(addr: Long): WasmStreamingSharedPtr =
                    WasmStreamingSharedPtr(
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 2)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: WasmStreamingSharedPtr) {
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 2)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): WasmStreamingSharedPtr =
                    WasmStreamingSharedPtr(
                        (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 2)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: WasmStreamingSharedPtr) {
                    (fixedListTypeLayout(PrimitiveLayouts.mutPtrLayout(64), 2)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: List<MutPtr>,
        ): WasmStreamingSharedPtr = WasmStreamingSharedPtr(
            valueCtorArg = value,
        )
    }
}

/**
 * The V8 interface for WebAssembly streaming compilation.
 * When streaming compilation is initiated, V8 passes a [Self]
 * object to the embedder such that the embedder can pass the
 * input bytes for streaming compilation to V8.
 */
public open class WasmStreaming(
    public var value: WasmStreamingSharedPtr,
) : AutoCloseable {
    public var field0: WasmStreamingSharedPtr
        get() = value
        set(v) {
            value = v
        }

    public val hasCompiledModuleBytes: Boolean = false

    override fun close() {
        this.drop()
    }

    /**
     * Pass a new chunk of bytes to WebAssembly streaming compilation.
     */
    public open fun onBytesReceived(data: List<UByte>) {
        run {
            v8WasmStreamingOnBytesReceived(this.value, data.asPtr(), data.size.toULong())
        }
    }

    /**
     * Abort streaming compilation. If (exception) has a value, then the promise
     * associated with streaming compilation is rejected with that value. If
     * (exception) does not have value, the promise does not get rejected.
     */
    public open fun abort(exception: Local<Value>?) {
        val exception1 = run { val optRecv0 = exception; val optDefault0 = ConstPtr(0L); if (optRecv0 != null) optRecv0.let({ v -> constPtrFromRustCast(v) }) else optDefault0 }
        v8WasmStreamingAbort(this.value, exception1)
    }

    /**
     * Sets the UTF-8 encoded source URL for the `Script` object. This must be
     * called before [Self.finish].
     */
    public open fun setUrl(url: String) {
        // Although not documented, V8 requires the url to be null terminated.
        // See https://chromium-review.googlesource.com/c/v8/v8/+/3289148.
        val nullTerminatedUrl = "$url\u0000"
        run {
            v8WasmStreamingSetUrl(this.value, constPtrFromRustCast(nullTerminatedUrl.asPtr()), url.length.toULong())
        }
    }

    public open fun drop() {
        v8WasmStreamingSharedPtrDestruct(this.value)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<WasmStreaming> =
            object : TypeLayout<WasmStreaming> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L
                override fun readNative(addr: Long): WasmStreaming =
                    WasmStreaming(
                        (WasmStreamingSharedPtr.typeLayout()).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: WasmStreaming) {
                    (WasmStreamingSharedPtr.typeLayout()).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): WasmStreaming =
                    WasmStreaming(
                        (WasmStreamingSharedPtr.typeLayout()).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: WasmStreaming) {
                    (WasmStreamingSharedPtr.typeLayout()).writeBytes(buf, offset, value.value)
                }
            }
    }
}

/**
 * (Finish) should be called after all received bytes where passed to
 * (OnBytesReceived) to tell V8 that there will be no more bytes. (Finish)
 * must not be called after (Abort) has been called already.
 * If (SetHasCompiledModuleBytes()) was called before, a (cachingCallback)
 * can be passed which can inspect the full received wire bytes and set cached
 * module bytes which will be deserialized then. This callback will happen
 * synchronously within this call; the callback is not stored.
 */
public fun WasmStreaming.finish() {
    v8WasmStreamingFinish(this.value, null)
}

/**
 * Mark that the embedder has (potentially) cached compiled module bytes (i.e.
 * a serialized (CompiledWasmModule)) that could match this streaming request.
 * This will cause V8 to skip streaming compilation.
 * The embedder should then pass a callback to the (Finish) method to pass the
 * serialized bytes, after potentially checking their validity against the
 * full received wire bytes.
 */
public fun WasmStreaming.setHasCompiledModuleBytes(): WasmStreaming =
    run {
        v8WasmStreamingSetHasCompiledModuleBytes(this.value)
        this
    }

/**
 * (Finish) should be called after all received bytes where passed to
 * (OnBytesReceived) to tell V8 that there will be no more bytes. (Finish)
 * must not be called after (Abort) has been called already.
 * If (SetHasCompiledModuleBytes()) was called before, a (cachingCallback)
 * can be passed which can inspect the full received wire bytes and set cached
 * module bytes which will be deserialized then. This callback will happen
 * synchronously within this call; the callback is not stored.
 */
public fun <F> WasmStreaming.finish(f: F) where F : MapFnTo<ModuleCachingCallback, DefaultTag> {
    v8WasmStreamingFinish(this.value, f.mapFnTo())
}

/**
 * Efficiently re-create a WasmModuleObject, without recompiling, from
 * a CompiledWasmModule.
 */
public fun WasmModuleObject.Companion.fromCompiledModule(scope: PinScope, compiledModule: CompiledWasmModule): Local<WasmModuleObject>? =
    scope.castLocal({ sd ->
        v8WasmModuleObjectFromCompiledModule(sd.getIsolatePtr(), (compiledModule.value).asConstPtr())
    })

/**
 * Get the compiled module for this module object. The compiled module can be
 * shared by several module objects.
 */
public fun WasmModuleObject.getCompiledModule(): CompiledWasmModule {
    val ptr = v8WasmModuleObjectGetCompiledModule(this)
    return CompiledWasmModule(ptr)
}

/**
 * Compile a Wasm module from the provided uncompiled bytes.
 */
public fun WasmModuleObject.Companion.compile(scope: PinScope, wireBytes: List<UByte>): Local<WasmModuleObject>? =
    scope.castLocal({ sd ->
        v8WasmModuleObjectCompile(sd.getIsolatePtr(), wireBytes.asPtr(), wireBytes.size.toULong())
    })

public open class ModuleCachingInterface(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    /**
     * Get the full wire bytes, to check against the cached version.
     */
    public open fun getWireBytes(): List<UByte> =
        run {
            val span = v8ModuleCachingInterfaceGetWireBytes(this)
            linearSliceView(span.data, span.size, PrimitiveLayouts.U8)
        }

    /**
     * Pass serialized (cached) compiled module bytes, to be deserialized and
     * used as the result of this streaming compilation.
     * The passed bytes will only be accessed inside this callback, i.e.
     * scope can end after the call.
     * The return value indicates whether V8 could use the passed bytes; (false)
     * would be returned on e.g. version mismatch.
     * This method can only be called once.
     */
    public open fun setCachedCompiledModuleBytes(bytes: List<UByte>): Boolean = v8ModuleCachingInterfaceSetCachedCompiledModuleBytes(this, ConstMemorySpanT(data = bytes.asPtr(), size = bytes.size))

    public companion object
}

public fun interface ModuleCachingCallback {
    public operator fun invoke(arg0: MutPtr)
}

public fun mapFnFromMappingModuleCachingCallback(): ModuleCachingCallback {
    val f =
        { mci: MutPtr ->
            (F.get())(mci)
        }
    return f.toCFn()
}

// Type-erased v8.CompiledWasmModule. We need this because the C++
// v8.CompiledWasmModule must be destructed because its private fields hold
// pointers that must be freed, but v8.CompiledWasmModule itself doesn't have
// a destructor. Therefore, in order to avoid memory leaks, the Rust-side
// CompiledWasmModule must be a pointer to a C++ allocation of
// v8.CompiledWasmModule.
public open class InternalCompiledWasmModule(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

/**
 * Wrapper around a compiled WebAssembly module, which is potentially shared by
 * different WasmModuleObjects.
 */
public open class CompiledWasmModule internal constructor(
    valueCtorArg: MutPtr,
) : AutoCloseable {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    /**
     * Get the (wasm-encoded) wire bytes that were used to compile this module.
     */
    public open fun getWireBytesRef(): List<UByte> {
        val localStorageL253C4 = AddressableLocal(0, PrimitiveLayouts.ISIZE32)
        val len by localStorageL253C4
        return run {
            val ptr = v8CompiledWasmModuleGetWireBytesRef(this.value, RustMutableReference(localStorageL253C4.asMutPtr(), localStorageL253C4.layout))
            linearSliceView(ptr, len.tryInto().unwrap().toInt(), PrimitiveLayouts.U8)
        }
    }

    public open fun sourceUrl(): String {
        val localStorageL262C4 = AddressableLocal(0, PrimitiveLayouts.I32)
        val len by localStorageL262C4
        return run {
            val ptr = v8CompiledWasmModuleSourceUrl(this.value, RustMutableReference(localStorageL262C4.asMutPtr(), localStorageL262C4.layout))
            val bytes = linearSliceView(ptr, len.toInt(), PrimitiveLayouts.U8)
            String.fromUtf8Unchecked(bytes)
        }
    }

    // Note(andreubotella): Safety???

    public open fun drop() {
        v8CompiledWasmModuleDelete(this.value)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<CompiledWasmModule> =
            object : TypeLayout<CompiledWasmModule> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): CompiledWasmModule =
                    CompiledWasmModule(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: CompiledWasmModule) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): CompiledWasmModule =
                    CompiledWasmModule(
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: CompiledWasmModule) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: MutPtr,
        ): CompiledWasmModule = CompiledWasmModule(
            valueCtorArg = value,
        )
    }
}

// Type-erased v8.WasmModuleCompilation allocated on the C++ heap.
public open class InternalWasmModuleCompilation(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

/**
 * An interface for asynchronous WebAssembly module compilation, to be used
 * e.g. for implementing source phase imports.
 *
 * Note: This interface is experimental and can change or be removed without
 * notice.
 */
public open class WasmModuleCompilation internal constructor(
    valueCtorArg: MutPtr,
) : AutoCloseable {
    public var value: MutPtr = valueCtorArg
        internal set

    public var field0: MutPtr
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    // OnBytesReceived can be called from any thread per V8 documentation.

    /**
     * Pass a new chunk of bytes to WebAssembly compilation. The buffer is
     * owned by the caller and will not be accessed after this call returns.
     * Can be called from any thread.
     */
    public open fun onBytesReceived(data: List<UByte>) {
        run {
            v8WasmModuleCompilationOnBytesReceived(this.value, data.asPtr(), data.size.toULong())
        }
    }

    /**
     * Finish compilation. Must be called on the main thread after all bytes
     * were passed to [Self.onBytesReceived].
     *
     * The `resolutionCallback` will eventually be called with either the
     * compiled module or a compilation error. The callback receives `Isolate`
     * so that [Global] handles can be created from the [Local]
     * handles to persist them beyond the callback.
     *
     * Must not be called after [Self.abort].
     */
    public open fun finish(scope: PinScope, cachingCallback: ModuleCachingCallback?, resolutionCallback: (Isolate, Result<Local<WasmModuleObject>, Local<Value>>) -> Unit) {
        // Capture the isolate pointer in the closure so it doesn't need to be
        // threaded through C++.
        val isolatePtr = scope.getIsolatePtr()
        val wrapped =
            { module: ConstPtr, error: ConstPtr ->
                val isolate = Isolate.fromRawPtr(isolatePtr)
                if (!module.isNull()) {
                    resolutionCallback(isolate, Result.Ok(Local.fromRaw(module).unwrap()))
                } else {
                    resolutionCallback(isolate, Result.Err(Local.fromRaw(error).unwrap()))
                }
            }
        // Double-box with Option: the outer Holder gives us a thin pointer suitable
        // for void*. The Option allows the trampoline to .take() the closure
        // (FnOnce semantics) without freeing the outer allocation, which is
        // ref-counted by sharedPtr on the C++ side.
        val boxed: (ConstPtr, ConstPtr) -> Unit? = wrapped
        val data = mutPtrFromRustCast(Box.intoRaw(boxed))
        run {
            v8WasmModuleCompilationFinish(this.value, scope.getIsolatePtr(), cachingCallback, ::resolutionTrampoline, data, ::dropResolutionData)
        }
    }

    /**
     * Abort compilation. Can be called from any thread.
     * Must not be called repeatedly, or after [Self.finish].
     */
    public open fun abort() {
        v8WasmModuleCompilationAbort(this.value)
    }

    /**
     * Mark that the embedder has (potentially) cached compiled module bytes
     * (i.e. a serialized [CompiledWasmModule]) that could match this
     * compilation request. This will cause V8 to skip streaming compilation.
     * The embedder should then pass a caching callback to [Self.finish].
     */
    public open fun setHasCompiledModuleBytes() {
        run {
            v8WasmModuleCompilationSetHasCompiledModuleBytes(this.value)
        }
    }

    /**
     * Sets a callback which is called whenever a significant number of new
     * functions are ready for serialization.
     */
    public open fun setMoreFunctionsCanBeSerializedCallback(callback: (CompiledWasmModule) -> Unit) {
        val boxed: (CompiledWasmModule) -> Unit = callback
        val data = mutPtrFromRustCast(Box.intoRaw(boxed))
        run {
            v8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(this.value, ::serializationTrampoline, data, ::dropSerializationData)
        }
    }

    /**
     * Sets the UTF-8 encoded source URL for the `Script` object. This must
     * be called before [Self.finish].
     */
    public open fun setUrl(url: String) {
        // V8 requires the url to be null terminated.
        val nullTerminatedUrl = "$url\u0000"
        run {
            v8WasmModuleCompilationSetUrl(this.value, constPtrFromRustCast(nullTerminatedUrl.asPtr()), url.length.toULong())
        }
    }

    public open fun drop() {
        v8WasmModuleCompilationDelete(this.value)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<WasmModuleCompilation> =
            object : TypeLayout<WasmModuleCompilation> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): WasmModuleCompilation =
                    WasmModuleCompilation(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: WasmModuleCompilation) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): WasmModuleCompilation =
                    WasmModuleCompilation(
                        (PrimitiveLayouts.mutPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: WasmModuleCompilation) {
                    (PrimitiveLayouts.mutPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: MutPtr,
        ): WasmModuleCompilation = WasmModuleCompilation(
            valueCtorArg = value,
        )

        /**
         * Start an asynchronous module compilation. This can be called on any
         * thread.
         */
        public fun new(): WasmModuleCompilation = WasmModuleCompilation(v8WasmModuleCompilationNew())

        public fun default(): WasmModuleCompilation = WasmModuleCompilation.new()
    }
}

public fun resolutionTrampoline(data: MutPtr, module: ConstPtr, error: ConstPtr) {
    // Take the closure out of the Option without freeing the outer Holder.
    // The outer Holder is ref-counted by sharedPtr on the C++ side and will
    // be freed via dropResolutionData when the last copy is destroyed.
    val slot = RustMutableReference(MutPtr(((MutPtr(data.rawAddress, data.rawMeta))).rawAddress), UnresolvedTypeLayout<(ConstPtr, ConstPtr) -> Unit?>())
    val callback = (slot.also { slot = null })!!
    callback(module, error)
}

public fun dropResolutionData(data: MutPtr) {
    Box.fromRaw(MutPtr(data.rawAddress, data.rawMeta))
}

public fun serializationTrampoline(data: MutPtr, compiledModule: MutPtr) {
    val callback = (UnresolvedTypeLayout<(CompiledWasmModule) -> Unit>()).readNative(((ConstPtr(data.rawAddress, data.rawMeta))).rawAddress)
    callback(CompiledWasmModule(compiledModule))
}

public fun dropSerializationData(data: MutPtr) {
    Box.fromRaw(MutPtr(data.rawAddress, data.rawMeta))
}

/**
 * Returns underlying ArrayBuffer.
 */
public fun WasmMemoryObject.buffer(): Local<ArrayBuffer> = Local.fromRaw(v8WasmMemoryObjectBuffer(this)).unwrap()

public fun trampoline(): FnCallback3 {
    fun cFn(info: ConstPtr) {
        val info1 = (UnresolvedTypeLayout<FunctionCallbackInfo>()).readNative((info).rawAddress)
        callbackScope(scope, info1)
        val args = FunctionCallbackArguments.fromFunctionCallbackInfo(info1)
        val data = args.data()
        val zero = MutPtr(0L)
        val localStorageL516C4 = AddressableLocal(WasmStreamingSharedPtr(listOf(zero, zero)), WasmStreamingSharedPtr.typeLayout())
        val that by localStorageL516C4
        run {
            v8WasmStreamingUnpack(scope.getIsolatePtr(), data, RustMutableReference(localStorageL516C4.asMutPtr(), localStorageL516C4.layout))
        }
        val source = args.get(0)
        (F.get())(scope, source, WasmStreaming(that))
    }
    return cFn<(PinScope, Local<Value>, WasmStreaming) -> Unit>
}

public expect fun v8WasmStreamingUnpack(isolate: MutPtr, value: ConstPtr, that: MutPtr)

public expect fun v8WasmStreamingSharedPtrDestruct(thisRef: MutPtr)

public expect fun v8WasmStreamingSetHasCompiledModuleBytes(thisRef: MutPtr)

public expect fun v8WasmStreamingOnBytesReceived(thisRef: MutPtr, data: ConstPtr, len: ULong)

public expect fun v8WasmStreamingFinish(thisRef: MutPtr, callback: ModuleCachingCallback?)

public expect fun v8WasmStreamingAbort(thisRef: MutPtr, exception: ConstPtr)

public expect fun v8WasmStreamingSetUrl(thisRef: MutPtr, url: ConstPtr, len: ULong)

public expect fun v8ModuleCachingInterfaceGetWireBytes(iface: ConstPtr): ConstMemorySpanT

public expect fun v8ModuleCachingInterfaceSetCachedCompiledModuleBytes(iface: MutPtr, bytes: ConstMemorySpanT): Boolean

public expect fun v8WasmModuleObjectFromCompiledModule(isolate: MutPtr, compiledModule: ConstPtr): ConstPtr

public expect fun v8WasmModuleObjectGetCompiledModule(thisRef: ConstPtr): MutPtr

public expect fun v8WasmModuleObjectCompile(isolate: MutPtr, wireBytesData: ConstPtr, length: ULong): MutPtr

public expect fun v8CompiledWasmModuleGetWireBytesRef(thisRef: MutPtr, length: MutPtr): ConstPtr

public expect fun v8CompiledWasmModuleSourceUrl(thisRef: MutPtr, length: MutPtr): ConstPtr

public expect fun v8CompiledWasmModuleDelete(thisRef: MutPtr)

public expect fun v8WasmMemoryObjectBuffer(thisRef: ConstPtr): MutPtr

public expect fun v8WasmModuleCompilationNew(): MutPtr

public expect fun v8WasmModuleCompilationDelete(thisRef: MutPtr)

public expect fun v8WasmModuleCompilationOnBytesReceived(thisRef: MutPtr, bytes: ConstPtr, size: ULong)

public expect fun v8WasmModuleCompilationFinish(thisRef: MutPtr, isolate: MutPtr, cachingCallback: ModuleCachingCallback?, resolutionCallback: FnCallback, resolutionData: MutPtr, dropResolutionData: FnCallback1)

public expect fun v8WasmModuleCompilationAbort(thisRef: MutPtr)

public expect fun v8WasmModuleCompilationSetHasCompiledModuleBytes(thisRef: MutPtr)

public expect fun v8WasmModuleCompilationSetMoreFunctionsCanBeSerializedCallback(thisRef: MutPtr, callback: FnCallback2, data: MutPtr, dropData: FnCallback1)

public expect fun v8WasmModuleCompilationSetUrl(thisRef: MutPtr, url: ConstPtr, length: ULong)
