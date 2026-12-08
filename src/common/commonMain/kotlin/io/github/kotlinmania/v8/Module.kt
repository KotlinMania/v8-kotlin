// port-lint: source module.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.num.nonzero.NonZeroI32
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.mapFnTo

public fun interface FnCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<String>, arg2: Local<FixedArray>, arg3: Local<Module>): ResolveModuleCallbackRet
}

public fun interface FnCallback1 {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Module>): SyntheticModuleEvaluationStepsRet
}

// System V ABI

/**
 * Called during Module.instantiateModule. Provided with arguments:
 * (context, specifier, importAttributes, referrer). Return None on error.
 *
 * Note: this callback has an unusual signature due to ABI incompatibilities
 * between Rust and C++. However end users can implement the callback as
 * follows; it'll be automatically converted.
 *
 * ```rust,ignore
 *   fn myResolveCallback<a>(
 *      context: v8.Local<s, v8.Context>,
 *      specifier: v8.Local<s, v8.String>,
 *      importAttributes: v8.Local<s, v8.FixedArray>,
 *      referrer: v8.Local<s, v8.Module>,
 *   ) -> Option<v8.Local<s, v8.Module>> {
 *      // ...
 *      Some(resolvedModule)
 *   }
 * ```
 */
public open class ResolveModuleCallbackRet internal constructor(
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
        public fun typeLayout(): TypeLayout<ResolveModuleCallbackRet> =
            object : TypeLayout<ResolveModuleCallbackRet> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): ResolveModuleCallbackRet =
                    ResolveModuleCallbackRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: ResolveModuleCallbackRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): ResolveModuleCallbackRet =
                    ResolveModuleCallbackRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: ResolveModuleCallbackRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: ConstPtr,
        ): ResolveModuleCallbackRet = ResolveModuleCallbackRet(
            valueCtorArg = value,
        )
    }
}

public fun interface ResolveModuleCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<String>, arg2: Local<FixedArray>, arg3: Local<Module>): ResolveModuleCallbackRet
}

public fun mapFnFromMappingResolveModuleCallback(): ResolveModuleCallback {
    val f =
        { context, specifier, importAttributes, referrer ->
            ResolveModuleCallbackRet((F.get())(context, specifier, importAttributes, referrer).map({ r ->
                r
            }).unwrapOr(ConstPtr(0L)))
        }
    return f.toCFn()
}

// System V ABI.
public open class SyntheticModuleEvaluationStepsRet internal constructor(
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
        public fun typeLayout(): TypeLayout<SyntheticModuleEvaluationStepsRet> =
            object : TypeLayout<SyntheticModuleEvaluationStepsRet> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): SyntheticModuleEvaluationStepsRet =
                    SyntheticModuleEvaluationStepsRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: SyntheticModuleEvaluationStepsRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): SyntheticModuleEvaluationStepsRet =
                    SyntheticModuleEvaluationStepsRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: SyntheticModuleEvaluationStepsRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: ConstPtr,
        ): SyntheticModuleEvaluationStepsRet = SyntheticModuleEvaluationStepsRet(
            valueCtorArg = value,
        )
    }
}

public fun interface SyntheticModuleEvaluationSteps {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<Module>): SyntheticModuleEvaluationStepsRet
}

public fun mapFnFromMappingSyntheticModuleEvaluationSteps(): SyntheticModuleEvaluationSteps {
    val f =
        { context, module ->
            SyntheticModuleEvaluationStepsRet((F.get())(context, module).mapOr(ConstPtr(0L), { r ->
                r
            }))
        }
    return f.toCFn()
}

// System V ABI
public open class ResolveSourceCallbackRet internal constructor(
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
        public fun typeLayout(): TypeLayout<ResolveSourceCallbackRet> =
            object : TypeLayout<ResolveSourceCallbackRet> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): ResolveSourceCallbackRet =
                    ResolveSourceCallbackRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: ResolveSourceCallbackRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): ResolveSourceCallbackRet =
                    ResolveSourceCallbackRet(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: ResolveSourceCallbackRet) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: ConstPtr,
        ): ResolveSourceCallbackRet = ResolveSourceCallbackRet(
            valueCtorArg = value,
        )
    }
}

public fun interface ResolveSourceCallback {
    public operator fun invoke(arg0: Local<Context>, arg1: Local<String>, arg2: Local<FixedArray>, arg3: Local<Module>): ResolveSourceCallbackRet
}

public fun mapFnFromMappingResolveSourceCallback(): ResolveSourceCallback {
    val f =
        { context, specifier, importAttributes, referrer ->
            ResolveSourceCallbackRet((F.get())(context, specifier, importAttributes, referrer).map({ r ->
                r
            }).unwrapOr(ConstPtr(0L)))
        }
    return f.toCFn()
}

public expect fun v8ModuleGetStatus(thisRef: ConstPtr): ModuleStatus

public expect fun v8ModuleGetException(thisRef: ConstPtr): ConstPtr

public expect fun v8ModuleGetModuleRequests(thisRef: ConstPtr): ConstPtr

public expect fun v8ModuleSourceOffsetToLocation(thisRef: ConstPtr, offset: Int, out: MutPtr)

public expect fun v8ModuleGetModuleNamespace(thisRef: ConstPtr): ConstPtr

public expect fun v8ModuleGetIdentityHash(thisRef: ConstPtr): Int

public expect fun v8ModuleScriptId(thisRef: ConstPtr): Int

public expect fun v8ModuleInstantiateModule(thisRef: ConstPtr, context: ConstPtr, cb: ResolveModuleCallback, sourceCallback: ResolveSourceCallback?): MaybeBool

public expect fun v8ModuleEvaluate(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ModuleIsGraphAsync(thisRef: ConstPtr): Boolean

public expect fun v8ModuleIsSourceTextModule(thisRef: ConstPtr): Boolean

public expect fun v8ModuleIsSyntheticModule(thisRef: ConstPtr): Boolean

public expect fun v8ModuleCreateSyntheticModule(isolate: ConstPtr, moduleName: ConstPtr, exportNamesLen: ULong, exportNamesRaw: ConstPtr, evaluationSteps: SyntheticModuleEvaluationSteps): ConstPtr

public expect fun v8ModuleSetSyntheticModuleExport(thisRef: ConstPtr, isolate: ConstPtr, exportName: ConstPtr, exportValue: ConstPtr): MaybeBool

public expect fun v8ModuleGetUnboundModuleScript(thisRef: ConstPtr): ConstPtr

public expect fun v8LocationGetLineNumber(thisRef: ConstPtr): Int

public expect fun v8LocationGetColumnNumber(thisRef: ConstPtr): Int

public expect fun v8ModuleRequestGetSpecifier(thisRef: ConstPtr): ConstPtr

public expect fun v8ModuleRequestGetPhase(thisRef: ConstPtr): ModuleImportPhase

public expect fun v8ModuleRequestGetSourceOffset(thisRef: ConstPtr): Int

public expect fun v8ModuleRequestGetImportAttributes(thisRef: ConstPtr): ConstPtr

public expect fun v8ModuleGetStalledTopLevelAwaitMessage(thisRef: ConstPtr, isolate: ConstPtr, outVec: MutPtr, vecLen: ULong): ULong

public open class StalledTopLevelAwaitMessage internal constructor(
    moduleCtorArg: ConstPtr,
    messageCtorArg: ConstPtr,
) {
    public var module: ConstPtr = moduleCtorArg
        internal set

    public var message: ConstPtr = messageCtorArg
        internal set

    public companion object {
        public fun typeLayout(): TypeLayout<StalledTopLevelAwaitMessage> =
            object : TypeLayout<StalledTopLevelAwaitMessage> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L
                override fun readNative(addr: Long): StalledTopLevelAwaitMessage =
                    StalledTopLevelAwaitMessage(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 8L),
                    )
                override fun writeNative(addr: Long, value: StalledTopLevelAwaitMessage) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.module)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 8L, value.message)
                }
                override fun readBytes(buf: ByteArray, offset: Int): StalledTopLevelAwaitMessage =
                    StalledTopLevelAwaitMessage(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset + 8),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: StalledTopLevelAwaitMessage) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.module)
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset + 8, value.message)
                }
            }

        public operator fun invoke(
            module: ConstPtr,
            message: ConstPtr,
        ): StalledTopLevelAwaitMessage = StalledTopLevelAwaitMessage(
            moduleCtorArg = module,
            messageCtorArg = message,
        )
    }
}

/**
 * A location in JavaScript source.
 */
public open class Location(
    public var value: IntArray,
) {
    public var field0: IntArray
        get() = value
        set(v) {
            value = v
        }

    public open fun getLineNumber(): Int = v8LocationGetLineNumber(this)

    public open fun getColumnNumber(): Int = v8LocationGetColumnNumber(this)

    public companion object {
        public fun typeLayout(): TypeLayout<Location> =
            object : TypeLayout<Location> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): Location =
                    Location(
                        (PrimitiveArrayLayouts.intArray(2)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: Location) {
                    (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): Location =
                    Location(
                        (PrimitiveArrayLayouts.intArray(2)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: Location) {
                    (PrimitiveArrayLayouts.intArray(2)).writeBytes(buf, offset, value.value)
                }
            }
    }
}

/**
 * The different states a module can be in.
 *
 * This corresponds to the states used in ECMAScript except that "evaluated"
 * is split into kEvaluated and kErrored, indicating success and failure,
 * respectively.
 */
public sealed class ModuleStatus {
    public data object Uninstantiated : ModuleStatus()
    public data object Instantiating : ModuleStatus()
    public data object Instantiated : ModuleStatus()
    public data object Evaluating : ModuleStatus()
    public data object Evaluated : ModuleStatus()
    public data object Errored : ModuleStatus()

    public fun rustEquals(other: ModuleStatus): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Uninstantiated -> 0
        Instantiating -> 1
        Instantiated -> 2
        Evaluating -> 3
        Evaluated -> 4
        Errored -> 5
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
 * Returns the module's current status.
 */
public fun Module.getStatus(): ModuleStatus = v8ModuleGetStatus(this)

/**
 * For a module in kErrored status, this returns the corresponding exception.
 */
public fun Module.getException(): Local<Value> {
    // Note: the returned value is not actually stored in a HandleScope,
    // therefore we don't need a scope object here.
    return Local.fromRaw(v8ModuleGetException(this)).unwrap()
}

/**
 * Returns the ModuleRequests for this module.
 */
public fun Module.getModuleRequests(): Local<FixedArray> = Local.fromRaw(v8ModuleGetModuleRequests(this)).unwrap()

/**
 * For the given source text offset in this module, returns the corresponding
 * Location with line and column numbers.
 */
public fun Module.sourceOffsetToLocation(offset: Int): Location {
    val out = MaybeUninit.uninit(Location.typeLayout())
    return run {
        v8ModuleSourceOffsetToLocation(this, offset, out.asMutPtr())
        out.assumeInit()
    }
}

/**
 * Returns the V8 hash value for this value. The current implementation
 * uses a hidden property to store the identity hash.
 *
 * The return value will never be 0. Also, it is not guaranteed to be
 * unique.
 */
public fun Module.getIdentityHash(): NonZeroI32 = NonZeroI32.newUnchecked(v8ModuleGetIdentityHash(this))

/**
 * Returns the underlying script's id.
 *
 * The module must be a SourceTextModule and must not have an Errored status.
 */
public fun Module.scriptId(): Int? {
    if (!this.isSourceTextModule()) {
        return null
    }
    if (this.getStatus() == ModuleStatus.Errored) {
        return null
    }
    return v8ModuleScriptId(this)
}

/**
 * Returns the namespace object of this module.
 *
 * The module's status must be at least kInstantiated.
 */
public fun Module.getModuleNamespace(): Local<Value> {
    // Note: the returned value is not actually stored in a HandleScope,
    // therefore we don't need a scope object here.
    return Local.fromRaw(v8ModuleGetModuleNamespace(this)).unwrap()
}

/**
 * Instantiates the module and its dependencies.
 *
 * Returns an empty Maybe<bool> if an exception occurred during
 * instantiation. (In the case where the callback throws an exception, that
 * exception is propagated.)
 */
public fun Module.instantiateModule(scope: PinScope, callback: MapFnTo<ResolveModuleCallback, DefaultTag>): Boolean? = v8ModuleInstantiateModule(this, scope.getCurrentContext(), callback.mapFnTo(), null).into()

/**
 * Instantiates the module and its dependencies.
 *
 * Returns an empty Maybe<bool> if an exception occurred during
 * instantiation. (In the case where the callback throws an exception, that
 * exception is propagated.)
 */
public fun Module.instantiateModule2(scope: PinScope, callback: MapFnTo<ResolveModuleCallback, DefaultTag>, sourceCallback: MapFnTo<ResolveSourceCallback, DefaultTag>): Boolean? = v8ModuleInstantiateModule(this, scope.getCurrentContext(), callback.mapFnTo(), sourceCallback.mapFnTo()).into()

/**
 * Evaluates the module and its dependencies.
 *
 * If status is kInstantiated, run the module's code. On success, set status
 * to kEvaluated and return the completion value; on failure, set status to
 * kErrored and propagate the thrown exception (which is then also available
 * via |GetException|).
 */
public fun Module.evaluate(scope: PinScope): Local<Value>? = scope.castLocal({ sd -> v8ModuleEvaluate(this, sd.getCurrentContext()) })

/**
 * Returns whether this module or any of its requested modules is async,
 * i.e. contains top-level await.
 *
 * The module's status must be at least kInstantiated.
 */
public fun Module.isGraphAsync(): Boolean = v8ModuleIsGraphAsync(this)

/**
 * Returns whether the module is a SourceTextModule.
 */
public fun Module.isSourceTextModule(): Boolean = v8ModuleIsSourceTextModule(this)

/**
 * Returns whether the module is a SyntheticModule.
 */
public fun Module.isSyntheticModule(): Boolean = v8ModuleIsSyntheticModule(this)

/**
 * Creates a new SyntheticModule with the specified export names, where
 * evaluationSteps will be executed upon module evaluation.
 * exportNames must not contain duplicates.
 * moduleName is used solely for logging/debugging and doesn't affect module
 * behavior.
 */
public fun Module.Companion.createSyntheticModule(scope: PinScope, moduleName: Local<String>, exportNames: List<Local<String>>, evaluationSteps: MapFnTo<SyntheticModuleEvaluationSteps, DefaultTag>): Local<Module> {
    val exportNames1 = Local.sliceIntoRaw(exportNames)
    val exportNamesLen = exportNames1.len()
    val exportNames2 = exportNames1.asPtr()
    return scope.castLocal({ sd ->
        v8ModuleCreateSyntheticModule(sd.getIsolatePtr(), moduleName, exportNamesLen.toULong(), exportNames2, evaluationSteps.mapFnTo())
    }).unwrap()
}

/**
 * Set this module's exported value for the name exportName to the specified
 * exportValue. This method must be called only on Modules created via
 * createSyntheticModule.  An error will be thrown if exportName is not one
 * of the exportNames that were passed in that createSyntheticModule call.
 * Returns Some(true) on success, None if an error was thrown.
 */
public fun Module.setSyntheticModuleExport(scope: PinScope, exportName: Local<String>, exportValue: Local<Value>): Boolean? = v8ModuleSetSyntheticModuleExport(this, scope.getIsolatePtr(), exportName, exportValue).into()

public fun Module.getUnboundModuleScript(scope: PinScope): Local<UnboundModuleScript> = scope.castLocal({ v8ModuleGetUnboundModuleScript(this) }).unwrap()

/**
 * Search the modules requested directly or indirectly by the module for
 * any top-level await that has not yet resolved. If there is any, the
 * returned vector contains a tuple of the unresolved module and a message
 * with the pending top-level await.
 * An embedder may call this before exiting to improve error messages.
 */
public fun Module.getStalledTopLevelAwaitMessage(scope: PinScope<Unit>): List<Pair<Local<Module>, Local<Message>>> {
    val outVec: List<StalledTopLevelAwaitMessage> = ArrayList(16)
    for (i in 0 until 16) {
        outVec.add(StalledTopLevelAwaitMessage(module = ConstPtr(0L), message = ConstPtr(0L)))
    }
    val returnedLen = v8ModuleGetStalledTopLevelAwaitMessage(this, scope.getIsolatePtr(), outVec.asMutPtr(), outVec.size.toULong())
    val retVec = ArrayList<Pair<Local<Module>, Local<Message>>>(returnedLen)
    for (item in ArrayDeque(outVec).take(returnedLen)) {
        run {
            retVec.add(Pair(Local.fromRaw(item.module).unwrap(), Local.fromRaw(item.message).unwrap()))
        }
    }
    return retVec
}

/**
 * Returns the module specifier for this ModuleRequest.
 */
public fun ModuleRequest.getSpecifier(): Local<String> = Local.fromRaw(v8ModuleRequestGetSpecifier(this)).unwrap()

/**
 * Returns the module import phase for this ModuleRequest.
 */
public fun ModuleRequest.getPhase(): ModuleImportPhase = v8ModuleRequestGetPhase(this)

/**
 * Returns the source code offset of this module request.
 * Use Module.sourceOffsetToLocation to convert this to line/column numbers.
 */
public fun ModuleRequest.getSourceOffset(): Int = v8ModuleRequestGetSourceOffset(this)

/**
 * Contains the import attributes for this request in the form:
 * [key1, value1, sourceOffset1, key2, value2, sourceOffset2, ...].
 * The keys and values are of type v8.String, and the source offsets are of
 * type Int32. Use Module.sourceOffsetToLocation to convert the source
 * offsets to Locations with line/column numbers.
 *
 * All assertions present in the module request will be supplied in this
 * list, regardless of whether they are supported by the host. Per
 * https://tc39.es/proposal-import-assertions/#sec-hostgetsupportedimportassertions,
 * hosts are expected to ignore assertions that they do not support (as
 * opposed to, for example, triggering an error if an unsupported assertion is
 * present).
 */
public fun ModuleRequest.getImportAttributes(): Local<FixedArray> = Local.fromRaw(v8ModuleRequestGetImportAttributes(this)).unwrap()
