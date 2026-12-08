// port-lint: source script_compiler.rs
package io.github.kotlinmania.v8.scriptcompiler

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.v8.Function
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.Module
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.Script
import io.github.kotlinmania.v8.UnboundScript
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.script.ScriptOrigin
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun v8ScriptCompilerSourceConstruct(buf: MutPtr, sourceString: ConstPtr, origin: ConstPtr, cachedData: MutPtr)

public expect fun v8ScriptCompilerSourceDestruct(thisRef: MutPtr)

public expect fun v8ScriptCompilerSourceGetCachedData(thisRef: ConstPtr): ConstPtr

public expect fun v8ScriptCompilerCachedDataNew(data: ConstPtr, length: Int): MutPtr

public expect fun v8ScriptCompilerCachedDataDelete(thisRef: MutPtr)

public expect fun v8ScriptCompilerCompileModule(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr

public expect fun v8ScriptCompilerCompile(context: ConstPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr

public expect fun v8ScriptCompilerCompileFunction(context: ConstPtr, source: MutPtr, argumentsCount: ULong, arguments: ConstPtr, contextExtensionsCount: ULong, contextExtensions: ConstPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr

public expect fun v8ScriptCompilerCompileUnboundScript(isolate: MutPtr, source: MutPtr, options: CompileOptions, noCacheReason: NoCacheReason): ConstPtr

public expect fun v8ScriptCompilerCachedDataVersionTag(): UInt

/**
 * Source code which can then be compiled to a UnboundScript or Script.
 */
public open class Source(
    public var sourceString: Int,
    public var resourceName: Int,
    public var resourceLineOffset: Int,
    public var resourceColumnOffset: Int,
    public var resourceOptions: Int,
    public var sourceMapUrl: Int,
    public var hostDefinedOptions: Int,
    public var cachedData: Int,
    public var consumeCacheTask: Int,
    public var compileHintCallback: Int,
    public var compileHintCallbackData: Int,
    public var compilationDetails: IntArray,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun getCachedData(): CachedData? =
        run {
            val cachedData = v8ScriptCompilerSourceGetCachedData(this)
            if (cachedData.isNull()) {
                null
            } else {
                (UnresolvedTypeLayout<CachedData>()).readNative((cachedData).rawAddress)
            }
        }

    public open fun drop() {
        v8ScriptCompilerSourceDestruct(this)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<Source> =
            object : TypeLayout<Source> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 56L
                override fun readNative(addr: Long): Source =
                    Source(
                        (PrimitiveLayouts.USIZE32).readNative(addr),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 20L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 24L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 28L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 32L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 36L),
                        (PrimitiveLayouts.USIZE32).readNative(addr + 40L),
                        (PrimitiveArrayLayouts.intArray(3)).readNative(addr + 44L),
                    )
                override fun writeNative(addr: Long, value: Source) {
                    (PrimitiveLayouts.USIZE32).writeNative(addr, value.sourceString)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 4L, value.resourceName)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.resourceLineOffset)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.resourceColumnOffset)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.resourceOptions)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 20L, value.sourceMapUrl)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 24L, value.hostDefinedOptions)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 28L, value.cachedData)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 32L, value.consumeCacheTask)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 36L, value.compileHintCallback)
                    (PrimitiveLayouts.USIZE32).writeNative(addr + 40L, value.compileHintCallbackData)
                    (PrimitiveArrayLayouts.intArray(3)).writeNative(addr + 44L, value.compilationDetails)
                }
                override fun readBytes(buf: ByteArray, offset: Int): Source =
                    Source(
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 4),
                        (PrimitiveLayouts.I32).readBytes(buf, offset + 8),
                        (PrimitiveLayouts.I32).readBytes(buf, offset + 12),
                        (PrimitiveLayouts.I32).readBytes(buf, offset + 16),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 20),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 24),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 28),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 32),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 36),
                        (PrimitiveLayouts.USIZE32).readBytes(buf, offset + 40),
                        (PrimitiveArrayLayouts.intArray(3)).readBytes(buf, offset + 44),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: Source) {
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset, value.sourceString)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 4, value.resourceName)
                    (PrimitiveLayouts.I32).writeBytes(buf, offset + 8, value.resourceLineOffset)
                    (PrimitiveLayouts.I32).writeBytes(buf, offset + 12, value.resourceColumnOffset)
                    (PrimitiveLayouts.I32).writeBytes(buf, offset + 16, value.resourceOptions)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 20, value.sourceMapUrl)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 24, value.hostDefinedOptions)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 28, value.cachedData)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 32, value.consumeCacheTask)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 36, value.compileHintCallback)
                    (PrimitiveLayouts.USIZE32).writeBytes(buf, offset + 40, value.compileHintCallbackData)
                    (PrimitiveArrayLayouts.intArray(3)).writeBytes(buf, offset + 44, value.compilationDetails)
                }
            }

        public fun new(sourceString: Local<String>, origin: ScriptOrigin?): Source {
            val localStorageL151C4 = AddressableLocal(MaybeUninit.uninit(Source.typeLayout()), UnresolvedTypeLayout<Any?>())
            val buf by localStorageL151C4
            return run {
                v8ScriptCompilerSourceConstruct(RustMutableReference(localStorageL151C4.asMutPtr(), localStorageL151C4.layout), sourceString, run { val optRecv0 = origin; val optDefault0 = ConstPtr(0L); if (optRecv0 != null) optRecv0.let({ x -> constPtrFromRustCast(x) }) else optDefault0 }, MutPtr(0L))
                buf.assumeInit()
            }
        }

        public fun newWithCachedData(sourceString: Local<String>, origin: ScriptOrigin?, cachedData: UniqueRef<CachedData>): Source {
            val localStorageL169C4 = AddressableLocal(MaybeUninit.uninit(Source.typeLayout()), UnresolvedTypeLayout<Any?>())
            val buf by localStorageL169C4
            return run {
                v8ScriptCompilerSourceConstruct(RustMutableReference(localStorageL169C4.asMutPtr(), localStorageL169C4.layout), sourceString, run { val optRecv1 = origin; val optDefault1 = ConstPtr(0L); if (optRecv1 != null) optRecv1.let({ x -> constPtrFromRustCast(x) }) else optDefault1 }, cachedData.intoRaw())
                buf.assumeInit()
            }
        }
    }
}

/**
 * Compilation data that the embedder can cache and pass back to speed up future
 * compilations. The data is produced if the CompilerOptions passed to the compilation
 * functions in ScriptCompiler contains produceDataToCache = true. The data to cache
 * can then can be retrieved from UnboundScript.
 */
public open class CachedData internal constructor(
    dataCtorArg: ConstPtr,
    public var length: Int,
    public var rejected: Boolean,
    public var bufferPolicy: BufferPolicy,
    public var phantom: Unit,
) : AutoCloseable {
    public var data: ConstPtr = dataCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        run {
            v8ScriptCompilerCachedDataDelete(this)
        }
    }

    public open fun bufferPolicy(): BufferPolicy = this.bufferPolicy

    public open fun rejected(): Boolean = this.rejected

    public open fun deref(): List<UByte> = linearSliceView(this.data, (this.length).toInt(), PrimitiveLayouts.U8)

    public companion object {
        public operator fun invoke(
            data: ConstPtr,
            length: Int,
            rejected: Boolean,
            bufferPolicy: BufferPolicy,
            phantom: Unit,
        ): CachedData = CachedData(
            dataCtorArg = data,
            length = length,
            rejected = rejected,
            bufferPolicy = bufferPolicy,
            phantom = phantom,
        )

        public fun new(data: List<UByte>): UniqueRef<CachedData> {
            val cachedData = UniqueRef.fromRaw(v8ScriptCompilerCachedDataNew(data.asPtr(), data.size))
            check(cachedData.bufferPolicy() == BufferPolicy.BufferNotOwned)
            return cachedData
        }
    }
}

public sealed class BufferPolicy(
    public val value: Int,
) {
    public data object BufferNotOwned : BufferPolicy(0)
    public data object BufferOwned : BufferPolicy(BufferNotOwned.value + 1)

    public fun rustEquals(other: BufferPolicy): Boolean = this == other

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
 * The reason for which we are not requesting or providing a code cache.
 */
public sealed class NoCacheReason(
    public val value: Int,
) {
    public data object NoReason : NoCacheReason(0)
    public data object BecauseCachingDisabled : NoCacheReason(NoReason.value + 1)
    public data object BecauseNoResource : NoCacheReason(BecauseCachingDisabled.value + 1)
    public data object BecauseInlineScript : NoCacheReason(BecauseNoResource.value + 1)
    public data object BecauseModule : NoCacheReason(BecauseInlineScript.value + 1)
    public data object BecauseStreamingSource : NoCacheReason(BecauseModule.value + 1)
    public data object BecauseInspector : NoCacheReason(BecauseStreamingSource.value + 1)
    public data object BecauseScriptTooSmall : NoCacheReason(BecauseInspector.value + 1)
    public data object BecauseCacheTooCold : NoCacheReason(BecauseScriptTooSmall.value + 1)
    public data object BecauseV8Extension : NoCacheReason(BecauseCacheTooCold.value + 1)
    public data object BecauseExtensionModule : NoCacheReason(BecauseV8Extension.value + 1)
    public data object BecausePacScript : NoCacheReason(BecauseExtensionModule.value + 1)
    public data object BecauseInDocumentWrite : NoCacheReason(BecausePacScript.value + 1)
    public data object BecauseResourceWithNoCacheHandler : NoCacheReason(BecauseInDocumentWrite.value + 1)
    public data object BecauseDeferredProduceCodeCache : NoCacheReason(BecauseResourceWithNoCacheHandler.value + 1)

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
 * Compile an ES module, returning a Module that encapsulates the compiled
 * code.
 *
 * Corresponds to the ParseModule abstract operation in the ECMAScript
 * specification.
 */
public fun compileModule(scope: PinScope, source: Source): Local<Module>? = compileModule2(scope, source, CompileOptions.NoCompileOptions, NoCacheReason.NoReason)

/**
 * Same as compileModule with more options.
 */
public fun compileModule2(scope: PinScope, source: Source, options: CompileOptions, noCacheReason: NoCacheReason): Local<Module>? =
    scope.castLocal({ sd ->
        v8ScriptCompilerCompileModule(sd.getIsolatePtr(), source, options, noCacheReason)
    })

public fun compile(scope: PinScope, source: Source, options: CompileOptions, noCacheReason: NoCacheReason): Local<Script>? =
    scope.castLocal({ sd ->
        v8ScriptCompilerCompile(sd.getCurrentContext(), source, options, noCacheReason)
    })

public fun compileFunction(scope: PinScope, source: Source, arguments: List<Local<String>>, contextExtensions: List<Local<Object>>, options: CompileOptions, noCacheReason: NoCacheReason): Local<Function>? {
    val arguments1 = Local.sliceIntoRaw(arguments)
    val contextExtensions1 = Local.sliceIntoRaw(contextExtensions)
    return scope.castLocal({ sd ->
        v8ScriptCompilerCompileFunction(sd.getCurrentContext(), source, arguments1.len().toULong(), arguments1.asPtr(), contextExtensions1.len().toULong(), contextExtensions1.asPtr(), options, noCacheReason)
    })
}

public fun compileUnboundScript(scope: PinScope, source: Source, options: CompileOptions, noCacheReason: NoCacheReason): Local<UnboundScript>? =
    scope.castLocal({ sd ->
        v8ScriptCompilerCompileUnboundScript(sd.getIsolatePtr(), source, options, noCacheReason)
    })

/**
 * Return a version tag for CachedData for the current V8 version & flags.
 *
 * This value is meant only for determining whether a previously generated
 * CachedData instance is still valid; the tag has no other meaing.
 *
 * Background: The data carried by CachedData may depend on the exact V8
 * version number or current compiler flags. This means that when persisting
 * CachedData, the embedder must take care to not pass in data from another V8
 * version, or the same version with different features enabled.
 *
 * The easiest way to do so is to clear the embedder's cache on any such
 * change.
 *
 * Alternatively, this tag can be stored alongside the cached data and compared
 * when it is being used.
 */
public fun cachedDataVersionTag(): UInt = v8ScriptCompilerCachedDataVersionTag()
