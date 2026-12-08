// port-lint: source primitive_array.rs
package io.github.kotlinmania.v8.primitivearray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.Primitive
import io.github.kotlinmania.v8.PrimitiveArray
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8PrimitiveArrayNew(isolate: MutPtr, length: Int): ConstPtr

public expect fun v8PrimitiveArrayLength(thisRef: ConstPtr): Int

public expect fun v8PrimitiveArraySet(thisRef: ConstPtr, isolate: MutPtr, index: Int, item: ConstPtr)

public expect fun v8PrimitiveArrayGet(thisRef: ConstPtr, isolate: MutPtr, index: Int): ConstPtr

public fun PrimitiveArray.Companion.new(scope: PinScope, length: Int): Local<PrimitiveArray> =
    scope.castLocal({ sd ->
        v8PrimitiveArrayNew(sd.getIsolatePtr(), length)
    }).unwrap()

public fun PrimitiveArray.length(): Int = v8PrimitiveArrayLength(this)

public fun PrimitiveArray.set(scope: PinScope, index: Int, item: Local<Primitive>) {
    run {
        v8PrimitiveArraySet(this, scope.getIsolatePtr(), index, item)
    }
}

public fun PrimitiveArray.get(scope: PinScope, index: Int): Local<Primitive> =
    scope.castLocal({ sd ->
        v8PrimitiveArrayGet(this, sd.getIsolatePtr(), index)
    }).unwrap()
