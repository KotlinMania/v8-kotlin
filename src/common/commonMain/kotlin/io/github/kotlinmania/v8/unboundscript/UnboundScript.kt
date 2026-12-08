// port-lint: source unbound_script.rs
package io.github.kotlinmania.v8.unboundscript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Script
import io.github.kotlinmania.v8.UnboundScript
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.scriptcompiler.BufferPolicy
import io.github.kotlinmania.v8.scriptcompiler.CachedData
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun v8UnboundScriptBindToCurrentContext(script: ConstPtr): ConstPtr

public expect fun v8UnboundScriptCreateCodeCache(script: ConstPtr): MutPtr

public expect fun v8UnboundScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr

public expect fun v8UnboundScriptGetSourceUrl(script: ConstPtr): ConstPtr

/**
 * Binds the script to the currently entered context.
 */
public fun UnboundScript.bindToCurrentContext(scope: PinScope): Local<Script> = scope.castLocal({ v8UnboundScriptBindToCurrentContext(this) }).unwrap()

/**
 * Creates and returns code cache for the specified unboundScript.
 * This will return nullptr if the script cannot be serialized. The
 * CachedData returned by this function should be owned by the caller.
 */
public fun UnboundScript.createCodeCache(): UniqueRef<CachedData>? {
    val codeCache = UniqueRef.tryFromRaw(v8UnboundScriptCreateCodeCache(this))
    if (codeCache != null) {
        val codeCache1 = codeCache
        check(codeCache1.bufferPolicy() == BufferPolicy.BufferOwned)
    }
    return codeCache
}

public fun UnboundScript.getSourceMappingUrl(scope: PinScope): Local<Value> = scope.castLocal({ v8UnboundScriptGetSourceMappingUrl(this) }).unwrap()

public fun UnboundScript.getSourceUrl(scope: PinScope): Local<Value> = scope.castLocal({ v8UnboundScriptGetSourceUrl(this) }).unwrap()
