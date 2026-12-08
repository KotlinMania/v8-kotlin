// port-lint: source get_property_names_args_builder.rs
package io.github.kotlinmania.v8

import kotlin.experimental.or

public sealed class KeyConversionMode {
    /**
     * kConvertToString will convert integer indices to strings.
     */
    public data object ConvertToString : KeyConversionMode()
    /**
     * kKeepNumbers will return numbers for integer indices.
     */
    public data object KeepNumbers : KeyConversionMode()
    public data object NoNumbers : KeyConversionMode()

    private fun kmDiscriminant(): Int =
        when (this) {
        ConvertToString -> 0
        KeepNumbers -> 1
        NoNumbers -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

/**
 * Keys/Properties filter enums:
 *
 * KeyCollectionMode limits the range of collected properties. kOwnOnly limits
 * the collected properties to the given Object only. kIncludesPrototypes will
 * include all keys of the objects's prototype chain as well.
 */
public sealed class KeyCollectionMode {
    /**
     * OwnOnly limits the collected properties to the given Object only.
     */
    public data object OwnOnly : KeyCollectionMode()
    /**
     * kIncludesPrototypes will include all keys of the objects's prototype chain
     * as well.
     */
    public data object IncludePrototypes : KeyCollectionMode()

    private fun kmDiscriminant(): Int =
        when (this) {
        OwnOnly -> 0
        IncludePrototypes -> 1
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

public sealed class IndexFilter {
    /**
     * kIncludesIndices allows for integer indices to be collected.
     */
    public data object IncludeIndices : IndexFilter()
    /**
     * kSkipIndices will exclude integer indices from being collected.
     */
    public data object SkipIndices : IndexFilter()

    private fun kmDiscriminant(): Int =
        when (this) {
        IncludeIndices -> 0
        SkipIndices -> 1
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

public open class GetPropertyNamesArgs(
    public var mode: KeyCollectionMode,
    public var propertyFilter: PropertyFilter,
    public var indexFilter: IndexFilter,
    public var keyConversion: KeyConversionMode,
) {
    public companion object {
        public fun default(): GetPropertyNamesArgs = GetPropertyNamesArgs(mode = KeyCollectionMode.IncludePrototypes, propertyFilter = PropertyFilter.ONLY_ENUMERABLE or PropertyFilter.SKIP_SYMBOLS, indexFilter = IndexFilter.IncludeIndices, keyConversion = KeyConversionMode.KeepNumbers)
    }
}

public open class GetPropertyNamesArgsBuilder(
    public var mode: KeyCollectionMode,
    public var propertyFilter: PropertyFilter,
    public var indexFilter: IndexFilter,
    public var keyConversion: KeyConversionMode,
) {
    public open fun build(): GetPropertyNamesArgs = GetPropertyNamesArgs(mode = this.mode, propertyFilter = this.propertyFilter, indexFilter = this.indexFilter, keyConversion = this.keyConversion)

    public open fun mode(mode: KeyCollectionMode): GetPropertyNamesArgsBuilder {
        this.mode = mode
        return this
    }

    public open fun propertyFilter(propertyFilter: PropertyFilter): GetPropertyNamesArgsBuilder {
        this.propertyFilter = propertyFilter
        return this
    }

    public open fun indexFilter(indexFilter: IndexFilter): GetPropertyNamesArgsBuilder {
        this.indexFilter = indexFilter
        return this
    }

    public open fun keyConversion(keyConversion: KeyConversionMode): GetPropertyNamesArgsBuilder {
        this.keyConversion = keyConversion
        return this
    }

    public companion object {
        public fun default(): GetPropertyNamesArgsBuilder = GetPropertyNamesArgsBuilder.new()

        public fun new(): GetPropertyNamesArgsBuilder = GetPropertyNamesArgsBuilder(mode = KeyCollectionMode.IncludePrototypes, propertyFilter = PropertyFilter.ONLY_ENUMERABLE or PropertyFilter.SKIP_SYMBOLS, indexFilter = IndexFilter.IncludeIndices, keyConversion = KeyConversionMode.KeepNumbers)
    }
}
