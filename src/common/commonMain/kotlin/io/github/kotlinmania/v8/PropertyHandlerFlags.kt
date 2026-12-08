// port-lint: source property_handler_flags.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ops.bit.BitOr
import io.github.kotlinmania.rustlang.core.ptr.writeBytes

public typealias Output = Any

// Copyright 2019-2021 the Deno authors. All rights reserved. MIT license.
public open class PropertyHandlerFlags(
    public var value: UInt,
) : BitOr<PropertyHandlerFlags, PropertyHandlerFlags> {
    public var field0: UInt
        get() = value
        set(v) {
            value = v
        }

    /**
     * Test if no property handler flags are set.
     */
    public open fun isNone(): Boolean = this == PropertyHandlerFlags.NONE

    /**
     * Test if the non-masking property handler flag is set.
     */
    public open fun isNonMasking(): Boolean = this.has(PropertyHandlerFlags.NON_MASKING)

    /**
     * Test if the only-intercept-strings property handler flag is set.
     */
    public open fun isOnlyInterceptStrings(): Boolean = this.has(PropertyHandlerFlags.ONLY_INTERCEPT_STRINGS)

    /**
     * Test if the has-no-side-effect property handler flag is set.
     */
    public open fun isHasNoSideEffect(): Boolean = this.has(PropertyHandlerFlags.HAS_NO_SIDE_EFFECT)

    public open fun has(that: PropertyHandlerFlags): Boolean {
        val lhs = this.value
        val rhs = that.value
        return 0u != lhs and rhs
    }

    public override fun bitor(destructuredArg0: PropertyHandlerFlags): PropertyHandlerFlags {
        val rhs = destructuredArg0.value
        val lhs = this.value
        return PropertyHandlerFlags(lhs or rhs)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<PropertyHandlerFlags> =
            object : TypeLayout<PropertyHandlerFlags> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 4L
                override fun readNative(addr: Long): PropertyHandlerFlags =
                    PropertyHandlerFlags(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: PropertyHandlerFlags) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): PropertyHandlerFlags =
                    PropertyHandlerFlags(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: PropertyHandlerFlags) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.value)
                }
            }

        /**
         * None.
         */
        public val NONE: PropertyHandlerFlags = PropertyHandlerFlags(0)

        /**
         * Will not call into interceptor for properties on the receiver or prototype
         * chain, i.e., only call into interceptor for properties that do not exist.
         * Currently only valid for named interceptors.
         */
        public val NON_MASKING: PropertyHandlerFlags = PropertyHandlerFlags(1 shl 0)

        /**
         * Will not call into interceptor for symbol lookup.  Only meaningful for
         * named interceptors.
         */
        public val ONLY_INTERCEPT_STRINGS: PropertyHandlerFlags = PropertyHandlerFlags(1 shl 1)

        /**
         * The getter, query, enumerator callbacks do not produce side effects.
         */
        public val HAS_NO_SIDE_EFFECT: PropertyHandlerFlags = PropertyHandlerFlags(1 shl 2)

        // Identical to @derive(Default) but arguably clearer when made explicit.
        public fun default(): PropertyHandlerFlags = PropertyHandlerFlags.NONE
    }
}
