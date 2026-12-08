// port-lint: source fixed_array.rs
package io.github.kotlinmania.v8.fixedarray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.Data
import io.github.kotlinmania.v8.FixedArray
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8FixedArrayLength(thisRef: ConstPtr): Int

public expect fun v8FixedArrayGet(thisRef: ConstPtr, index: Int): ConstPtr

public fun FixedArray.length(): Int = v8FixedArrayLength(this)

public fun FixedArray.get(scope: PinScope, index: Int): Local<Data>? {
    if (index >= this.length()) {
        return null
    }
    return scope.castLocal({ v8FixedArrayGet(this, index) })
}
