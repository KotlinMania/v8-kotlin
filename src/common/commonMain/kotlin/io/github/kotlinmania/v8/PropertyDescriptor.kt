// port-lint: source property_descriptor.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.v8.handle.Local

public expect fun v8PropertyDescriptorConstruct(out: MutPtr)

public expect fun v8PropertyDescriptorConstructValue(thisRef: ConstPtr, value: ConstPtr)

public expect fun v8PropertyDescriptorConstructValueWritable(thisRef: ConstPtr, value: ConstPtr, writable: Boolean)

public expect fun v8PropertyDescriptorConstructGetSet(thisRef: ConstPtr, get: ConstPtr, set: ConstPtr)

public expect fun v8PropertyDescriptorDestruct(thisRef: MutPtr)

public expect fun v8PropertyDescriptorConfigurable(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorEnumerable(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorWritable(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorValue(thisRef: ConstPtr): ConstPtr

public expect fun v8PropertyDescriptorGet(thisRef: ConstPtr): ConstPtr

public expect fun v8PropertyDescriptorSet(thisRef: ConstPtr): ConstPtr

public expect fun v8PropertyDescriptorHasConfigurable(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorHasEnumerable(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorHasWritable(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorHasValue(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorHasGet(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorHasSet(thisRef: ConstPtr): Boolean

public expect fun v8PropertyDescriptorSetEnumerable(thisRef: MutPtr, enumerable: Boolean)

public expect fun v8PropertyDescriptorSetConfigurable(thisRef: MutPtr, configurable: Boolean)

public open class PropertyDescriptor internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<IntArray> = UnresolvedTypeLayout(),
) {
    public var field0: IntArray
        get() = value
        set(v) {
            value = v
        }

    public var value: IntArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: IntArray, fieldLayout: TypeLayout<IntArray> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<PropertyDescriptor> = TransparentTypeLayout(fieldLayout, { ptr, layout -> PropertyDescriptor(ptr, layout) }, { it.value })

    public open fun configurable(): Boolean = v8PropertyDescriptorConfigurable(this)

    public open fun enumerable(): Boolean = v8PropertyDescriptorEnumerable(this)

    public open fun writable(): Boolean = v8PropertyDescriptorWritable(this)

    public open fun value(): Local<Value> = Local.fromRaw(v8PropertyDescriptorValue(this)).unwrap()

    public open fun get(): Local<Value> = Local.fromRaw(v8PropertyDescriptorGet(this)).unwrap()

    public open fun set(): Local<Value> = Local.fromRaw(v8PropertyDescriptorSet(this)).unwrap()

    public open fun hasConfigurable(): Boolean = v8PropertyDescriptorHasConfigurable(this)

    public open fun hasEnumerable(): Boolean = v8PropertyDescriptorHasEnumerable(this)

    public open fun hasWritable(): Boolean = v8PropertyDescriptorHasWritable(this)

    public open fun hasValue(): Boolean = v8PropertyDescriptorHasValue(this)

    public open fun hasGet(): Boolean = v8PropertyDescriptorHasGet(this)

    public open fun hasSet(): Boolean = v8PropertyDescriptorHasSet(this)

    public open fun setEnumerable(enumerable: Boolean) {
        v8PropertyDescriptorSetEnumerable(this, enumerable)
    }

    public open fun setConfigurable(configurable: Boolean) {
        v8PropertyDescriptorSetConfigurable(this, configurable)
    }

    public open fun drop() {
        v8PropertyDescriptorDestruct(this)
    }

    public companion object {
        public operator fun invoke(value: IntArray, fieldLayout: TypeLayout<IntArray> = UnresolvedTypeLayout()): PropertyDescriptor = PropertyDescriptor(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<IntArray> = UnresolvedTypeLayout()): PropertyDescriptor = PropertyDescriptor(fieldStorage, fieldLayout)

        public fun default(): PropertyDescriptor = PropertyDescriptor.new()

        public fun new(): PropertyDescriptor {
            val thisRef = MaybeUninit.uninit(UnresolvedTypeLayout<PropertyDescriptor>())
            return run {
                v8PropertyDescriptorConstruct(thisRef.asMutPtr())
                thisRef.assumeInit()
            }
        }

        public fun newFromValue(value: Local<Value>): PropertyDescriptor {
            val thisRef = MaybeUninit.uninit(UnresolvedTypeLayout<PropertyDescriptor>())
            return run {
                v8PropertyDescriptorConstructValue(thisRef.asMutPtr(), value)
                thisRef.assumeInit()
            }
        }

        public fun newFromValueWritable(value: Local<Value>, writable: Boolean): PropertyDescriptor {
            val thisRef = MaybeUninit.uninit(UnresolvedTypeLayout<PropertyDescriptor>())
            return run {
                v8PropertyDescriptorConstructValueWritable(thisRef.asMutPtr(), value, writable)
                thisRef.assumeInit()
            }
        }

        public fun newFromGetSet(get: Local<Value>, set: Local<Value>): PropertyDescriptor {
            val thisRef = MaybeUninit.uninit(UnresolvedTypeLayout<PropertyDescriptor>())
            return run {
                v8PropertyDescriptorConstructGetSet(thisRef.asMutPtr(), get, set)
                thisRef.assumeInit()
            }
        }
    }
}
