// port-lint: source private.rs
package io.github.kotlinmania.v8.priv

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Private
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8PrivateNew(isolate: MutPtr, name: ConstPtr): ConstPtr

public expect fun v8PrivateForApi(isolate: MutPtr, name: ConstPtr): ConstPtr

public expect fun v8PrivateName(thisRef: ConstPtr): ConstPtr

/**
 * Create a private symbol. If name is not empty, it will be the description.
 */
public fun Private.Companion.new(scope: PinScope<Unit>, name: Local<String>?): Local<Private> =
    (scope.castLocal({ sd ->
        v8PrivateNew(sd.getIsolatePtr(), (name?.let({ v -> v }) ?: nullVal()))
    }))!!

/**
 * Retrieve a global private symbol. If a symbol with this name has not
 * been retrieved in the same isolate before, it is created.
 * Note that private symbols created this way are never collected, so
 * they should only be used for statically fixed properties.
 * Also, there is only one global name space for the names used as keys.
 * To minimize the potential for clashes, use qualified names as keys,
 * e.g., "Class#property".
 */
public fun Private.Companion.forApi(scope: PinScope<Unit>, name: Local<String>?): Local<Private> =
    (scope.castLocal({ sd ->
        v8PrivateForApi(sd.getIsolatePtr(), (name?.let({ v -> v }) ?: nullVal()))
    }))!!

/**
 * Returns the print name string of the private symbol, or undefined if none.
 */
public fun Private.name(scope: PinScope<Unit>): Local<Value> = scope.castLocal({ v8PrivateName(this) }).unwrap()
