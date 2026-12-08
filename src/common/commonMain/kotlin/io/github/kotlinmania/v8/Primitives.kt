// port-lint: source primitives.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate

public expect fun v8Null(isolate: MutPtr): ConstPtr

public expect fun v8Undefined(isolate: MutPtr): ConstPtr

public expect fun v8BooleanNew(isolate: MutPtr, value: Boolean): ConstPtr

public fun nullVal(scope: Isolate): Local<Primitive> = Local.fromRawUnchecked(v8Null(scope.asRef().asRealPtr()))

public fun undefined(scope: Isolate): Local<Primitive> = Local.fromRawUnchecked(v8Undefined(scope.asRef().asRealPtr()))

public fun Boolean.Companion.new(scope: Isolate, value: Boolean): Local<Boolean> = Local.fromRawUnchecked(v8BooleanNew(scope.asRef().asRealPtr(), value))
