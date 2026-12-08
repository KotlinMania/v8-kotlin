// port-lint: source typed_array.rs
package io.github.kotlinmania.v8.typedarray

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.TypedArray
import io.github.kotlinmania.v8.support.SizeT
import io.github.kotlinmania.v8.v8TypedArrayKMaxByteLength

public expect fun v8TypedArrayLength(thisRef: ConstPtr): SizeT

/**
 * The largest supported typed array byte size. Each subclass defines a
 * type-specific maxLength for the maximum length that can be passed to new.
 */
public val MAX_BYTE_LENGTH: Int = v8TypedArrayKMaxByteLength

/**
 * Number of elements in this typed array
 * (e.g. for Int16Array, |ByteLength|/2).
 */
public fun TypedArray.length(): Int = (v8TypedArrayLength(this)).toInt()
