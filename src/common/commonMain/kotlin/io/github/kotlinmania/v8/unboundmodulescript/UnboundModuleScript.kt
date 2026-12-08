// port-lint: source unbound_module_script.rs
package io.github.kotlinmania.v8.unboundmodulescript

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.UnboundModuleScript
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.scriptcompiler.BufferPolicy
import io.github.kotlinmania.v8.scriptcompiler.CachedData
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun v8UnboundModuleScriptCreateCodeCache(script: ConstPtr): MutPtr

public expect fun v8UnboundModuleScriptGetSourceMappingUrl(script: ConstPtr): ConstPtr

public expect fun v8UnboundModuleScriptGetSourceUrl(script: ConstPtr): ConstPtr

/**
 * Creates and returns code cache for the specified unboundModuleScript.
 * This will return nullptr if the script cannot be serialized. The
 * CachedData returned by this function should be owned by the caller.
 */
public fun UnboundModuleScript.createCodeCache(): UniqueRef<CachedData>? {
    val codeCache = UniqueRef.tryFromRaw(v8UnboundModuleScriptCreateCodeCache(this))
    if (codeCache != null) {
        val codeCache1 = codeCache
        check(codeCache1.bufferPolicy() == BufferPolicy.BufferOwned)
    }
    return codeCache
}

public fun UnboundModuleScript.getSourceMappingUrl(scope: PinScope): Local<Value> = scope.castLocal({ v8UnboundModuleScriptGetSourceMappingUrl(this) }).unwrap()

public fun UnboundModuleScript.getSourceUrl(scope: PinScope): Local<Value> = scope.castLocal({ v8UnboundModuleScriptGetSourceUrl(this) }).unwrap()
