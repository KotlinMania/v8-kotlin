// port-lint: source property_attribute.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ops.bit.BitOr
import io.github.kotlinmania.rustlang.core.ptr.writeBytes

public typealias Output = Any

public open class PropertyAttribute(
    public var value: UInt,
) : BitOr<PropertyAttribute, PropertyAttribute> {
    public var field0: UInt
        get() = value
        set(v) {
            value = v
        }

    /**
     * Test if no property attributes are set.
     */
    public open fun isNone(): Boolean = this == PropertyAttribute.NONE

    /**
     * Test if the read-only property attribute is set.
     */
    public open fun isReadOnly(): Boolean = this.has(PropertyAttribute.READ_ONLY)

    /**
     * Test if the non-enumerable property attribute is set.
     */
    public open fun isDontEnum(): Boolean = this.has(PropertyAttribute.DONT_ENUM)

    /**
     * Test if the non-configurable property attribute is set.
     */
    public open fun isDontDelete(): Boolean = this.has(PropertyAttribute.DONT_DELETE)

    public open fun has(that: PropertyAttribute): Boolean {
        val lhs = this.value
        val rhs = that.value
        return 0u != lhs and rhs
    }

    public open fun asU32(): UInt {
        val bits = this.value
        return bits
    }

    public override fun bitor(destructuredArg0: PropertyAttribute): PropertyAttribute {
        val rhs = destructuredArg0.value
        val lhs = this.value
        return PropertyAttribute(lhs or rhs)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<PropertyAttribute> =
            object : TypeLayout<PropertyAttribute> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 4L
                override fun readNative(addr: Long): PropertyAttribute =
                    PropertyAttribute(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: PropertyAttribute) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): PropertyAttribute =
                    PropertyAttribute(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: PropertyAttribute) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.value)
                }
            }

        /**
         * No property attributes.
         */
        public val NONE: PropertyAttribute = PropertyAttribute(0)

        /**
         * Not writable. Corresponds to
         * `Object.defineProperty(o, "p", ( writable: false ))`.
         */
        public val READ_ONLY: PropertyAttribute = PropertyAttribute(1 shl 0)

        /**
         * Not enumerable. Corresponds to
         * `Object.defineProperty(o, "p", ( enumerable: false ))`.
         */
        public val DONT_ENUM: PropertyAttribute = PropertyAttribute(1 shl 1)

        /**
         * Not configurable. Corresponds to
         * `Object.defineProperty(o, "p", ( configurable: false ))`.
         */
        public val DONT_DELETE: PropertyAttribute = PropertyAttribute(1 shl 2)

        // Identical to @derive(Default) but arguably clearer when made explicit.
        public fun default(): PropertyAttribute = PropertyAttribute.NONE
    }
}
