// port-lint: source date.rs
package io.github.kotlinmania.v8.date

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.Date
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8DateNew(context: ConstPtr, value: Double): ConstPtr

public expect fun v8DateValueOf(thisRef: ConstPtr): Double

/**
 * An instance of the built-in Date constructor (ECMA-262, 15.9).
 */
public fun Date.Companion.new(scope: PinScope, value: Double): Local<Date>? = scope.castLocal({ sd -> v8DateNew(sd.getCurrentContext(), value) })

/**
 * A specialization of Value.NumberValue that is more efficient
 * because we know the structure of this object.
 */
public fun Date.valueOf(): Double = v8DateValueOf(this)
