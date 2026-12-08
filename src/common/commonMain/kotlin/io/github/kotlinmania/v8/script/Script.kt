// port-lint: source script.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.script

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Data
import io.github.kotlinmania.v8.Script
import io.github.kotlinmania.v8.UnboundScript
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

/**
 * The origin, within a file, of a script.
 */
public open class ScriptOrigin(
    public var field0: UByteArray,
    public var field1: Unit,
) {
    /**
     * The origin, within a file, of a script.
     */
    public open fun scriptId(): Int = v8ScriptOriginScriptId(constPtrFromRustCast(this))

    public open fun resourceName(): Local<Value>? =
        run {
            val ptr = v8ScriptOriginResourceName(this)
            Local.fromRaw(ptr)
        }

    public open fun sourceMapUrl(): Local<Value>? =
        run {
            val ptr = v8ScriptOriginSourceMapUrl(this)
            Local.fromRaw(ptr)
        }

    public companion object {
        public fun new(scope: PinScope, resourceName: Local<Value>, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: Local<Value>?, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: Local<Data>?): ScriptOrigin =
            run {
                val localStorageL120C6 = AddressableLocal(MaybeUninit.uninit(UnresolvedTypeLayout<ScriptOrigin>()), UnresolvedTypeLayout<Any?>())
                val buf by localStorageL120C6
                v8ScriptOriginConstruct(RustMutableReference(localStorageL120C6.asMutPtr(), localStorageL120C6.layout), resourceName, resourceLineOffset, resourceColumnOffset, resourceIsSharedCrossOrigin, scriptId, (sourceMapUrl?.let({ l -> constPtrFromRustCast(l) }) ?: nullVal()), resourceIsOpaque, isWasm, isModule, (hostDefinedOptions?.let({ l -> constPtrFromRustCast(l) }) ?: nullVal()))
                buf.assumeInit()
            }
    }
}

public expect fun v8ScriptCompile(context: ConstPtr, source: ConstPtr, origin: ConstPtr): ConstPtr

public expect fun v8ScriptGetUnboundScript(script: ConstPtr): ConstPtr

public expect fun v8ScriptRun(script: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ScriptOriginConstruct(buf: MutPtr, resourceName: ConstPtr, resourceLineOffset: Int, resourceColumnOffset: Int, resourceIsSharedCrossOrigin: Boolean, scriptId: Int, sourceMapUrl: ConstPtr, resourceIsOpaque: Boolean, isWasm: Boolean, isModule: Boolean, hostDefinedOptions: ConstPtr)

public expect fun v8ScriptOriginScriptId(origin: ConstPtr): Int

public expect fun v8ScriptOriginResourceName(origin: ConstPtr): ConstPtr

public expect fun v8ScriptOriginSourceMapUrl(origin: ConstPtr): ConstPtr

/**
 * A shorthand for ScriptCompiler.Compile().
 */
public fun Script.Companion.compile(scope: PinScope, source: Local<String>, origin: ScriptOrigin?): Local<Script>? =
    scope.castLocal({ sd ->
        v8ScriptCompile(sd.getCurrentContext(), source, (origin?.let({ r -> constPtrFromRustCast(r) }) ?: nullVal()))
    })

/**
 * Returns the corresponding context-unbound script.
 */
public fun Script.getUnboundScript(scope: PinScope): Local<UnboundScript> = scope.castLocal({ v8ScriptGetUnboundScript(this) }).unwrap()

/**
 * Runs the script returning the resulting value. It will be run in the
 * context in which it was created (ScriptCompiler.CompileBound or
 * UnboundScript.BindToCurrentContext()).
 */
public fun Script.run(scope: PinScope): Local<Value>? = scope.castLocal({ sd -> v8ScriptRun(this, sd.getCurrentContext()) })
