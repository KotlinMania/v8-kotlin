// port-lint: source name.rs
package io.github.kotlinmania.v8.name

import io.github.kotlinmania.rustlang.core.num.nonzero.NonZeroI32
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.Name

public expect fun v8NameGetIdentityHash(thisRef: ConstPtr): Int

/**
 * Returns the V8 hash value for this value. The current implementation
 * uses a hidden property to store the identity hash.
 *
 * The return value will never be 0. Also, it is not guaranteed to be
 * unique.
 */
public fun Name.getIdentityHash(): NonZeroI32 = NonZeroI32.newUnchecked(v8NameGetIdentityHash(this))
