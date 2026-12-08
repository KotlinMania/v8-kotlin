// port-lint: source property_filter.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ops.bit.BitOr
import io.github.kotlinmania.rustlang.core.ptr.writeBytes

public typealias Output = Any

public open class PropertyFilter(
    public var value: UInt,
) : BitOr<PropertyFilter, PropertyFilter> {
    public var field0: UInt
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): PropertyFilter = PropertyFilter(value)

    /**
     * Test if all property filters are set.
     */
    public open fun isAllProperties(): Boolean = this == PropertyFilter.ALL_PROPERTIES

    /**
     * Test if the only-writable property filter is set.
     */
    public open fun isOnlyWritable(): Boolean = this.has(PropertyFilter.ONLY_WRITABLE)

    /**
     * Test if the only-enumerable property filter is set.
     */
    public open fun isOnlyEnumerable(): Boolean = this.has(PropertyFilter.ONLY_ENUMERABLE)

    /**
     * Test if the only-configurable property filter is set.
     */
    public open fun isOnlyConfigurable(): Boolean = this.has(PropertyFilter.ONLY_CONFIGURABLE)

    /**
     * Test if the skip-strings property filter is set.
     */
    public open fun isSkipStrings(): Boolean = this.has(PropertyFilter.SKIP_STRINGS)

    /**
     * Test if the skip-symbols property filter is set.
     */
    public open fun isSkipSymbols(): Boolean = this.has(PropertyFilter.SKIP_SYMBOLS)

    public open fun has(that: PropertyFilter): Boolean {
        val lhs = this.value
        val rhs = that.value
        return 0u != lhs and rhs
    }

    public override fun bitor(destructuredArg0: PropertyFilter): PropertyFilter {
        val rhs = destructuredArg0.value
        val lhs = this.value
        return PropertyFilter(lhs or rhs)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<PropertyFilter> =
            object : TypeLayout<PropertyFilter> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 4L
                override fun readNative(addr: Long): PropertyFilter =
                    PropertyFilter(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: PropertyFilter) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): PropertyFilter =
                    PropertyFilter(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: PropertyFilter) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.value)
                }
            }

        public val ALL_PROPERTIES: PropertyFilter = PropertyFilter(0)

        public val ONLY_WRITABLE: PropertyFilter = PropertyFilter(1 shl 0)

        public val ONLY_ENUMERABLE: PropertyFilter = PropertyFilter(1 shl 1)

        public val ONLY_CONFIGURABLE: PropertyFilter = PropertyFilter(1 shl 2)

        public val SKIP_STRINGS: PropertyFilter = PropertyFilter(1 shl 3)

        public val SKIP_SYMBOLS: PropertyFilter = PropertyFilter(1 shl 4)

        // Identical to @derive(Default) but arguably clearer when made explicit.
        public fun default(): PropertyFilter = PropertyFilter.ALL_PROPERTIES
    }
}
