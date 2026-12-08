// port-lint: source script_or_module.rs
package io.github.kotlinmania.v8.scriptormodule

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Data
import io.github.kotlinmania.v8.ScriptOrModule
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local

public expect fun v8ScriptOrModuleGetResourceName(thisRef: ConstPtr): ConstPtr

public expect fun v8ScriptOrModuleHostDefinedOptions(thisRef: ConstPtr): ConstPtr

/**
 * The name that was passed by the embedder as ResourceName to the
 * ScriptOrigin. This can be either a v8.String or v8.Undefined.
 */
public fun ScriptOrModule.getResourceName(): Local<Value> {
    // Note: the C++ `v8.ScriptOrModule.GetResourceName()` does not actually
    // return a local handle, but rather a handle whose scope is bound to
    // the related `ScriptOrModule` object.
    return run {
        val ptr = v8ScriptOrModuleGetResourceName(this)
        Local.fromRaw(ptr).unwrap()
    }
}

/**
 * The options that were passed by the embedder as HostDefinedOptions to the
 * ScriptOrigin.
 */
public fun ScriptOrModule.hostDefinedOptions(): Local<Data> {
    // Note: the C++ `v8.ScriptOrModule.HostDefinedOptions()` does not
    // actually return a local handle, but rather a handle whose scope is
    // bound to the related `ScriptOrModule` object.
    return run {
        val ptr = v8ScriptOrModuleHostDefinedOptions(this)
        Local.fromRaw(ptr).unwrap()
    }
}
