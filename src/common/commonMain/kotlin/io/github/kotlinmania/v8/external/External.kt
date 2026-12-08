// port-lint: source external.rs
package io.github.kotlinmania.v8.external

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.External
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8ExternalNew(isolate: MutPtr, value: MutPtr): ConstPtr

public expect fun v8ExternalValue(thisRef: ConstPtr): MutPtr

public fun External.Companion.new(scope: PinScope<Unit>, value: MutPtr): Local<External> = scope.castLocal({ sd -> v8ExternalNew(sd.getIsolatePtr(), value) }).unwrap()

public fun External.value(): MutPtr = v8ExternalValue(this)
