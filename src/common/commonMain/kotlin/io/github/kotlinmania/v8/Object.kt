// port-lint: source object.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.convert.num.tryFrom
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.num.nonzero.NonZeroI32
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.v8.cppgc.GarbageCollected
import io.github.kotlinmania.v8.cppgc.GetRustObj
import io.github.kotlinmania.v8.cppgc.UnsafePtr
import io.github.kotlinmania.v8.cppgc.getRustObj
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.Maybe
import io.github.kotlinmania.v8.support.MaybeBool

public expect fun v8ObjectNew(isolate: MutPtr): ConstPtr

public expect fun v8ObjectNewWithPrototypeAndProperties(isolate: MutPtr, prototypeOrNull: ConstPtr, names: ConstPtr, values: ConstPtr, length: ULong): ConstPtr

public expect fun v8ObjectSetAccessor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute): MaybeBool

public expect fun v8ObjectGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr

public expect fun v8ObjectGetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, receiver: ConstPtr): ConstPtr

public expect fun v8ObjectGetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): ConstPtr

public expect fun v8ObjectGetPrototype(thisRef: ConstPtr): ConstPtr

public expect fun v8ObjectSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool

public expect fun v8ObjectSetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, receiver: ConstPtr): MaybeBool

public expect fun v8ObjectSetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt, value: ConstPtr): MaybeBool

public expect fun v8ObjectSetPrototype(thisRef: ConstPtr, context: ConstPtr, prototype: ConstPtr): MaybeBool

public expect fun v8ObjectGetConstructorName(thisRef: ConstPtr): ConstPtr

public expect fun v8ObjectCreateDataProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool

public expect fun v8ObjectDefineOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute): MaybeBool

public expect fun v8ObjectDefineProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, desc: ConstPtr): MaybeBool

public expect fun v8ObjectGetIdentityHash(thisRef: ConstPtr): Int

public expect fun v8ObjectGetCreationContext(thisRef: ConstPtr): ConstPtr

public expect fun v8ObjectGetOwnPropertyNames(thisRef: ConstPtr, context: ConstPtr, filter: PropertyFilter, keyConversion: KeyConversionMode): ConstPtr

public expect fun v8ObjectGetPropertyNames(thisRef: ConstPtr, context: ConstPtr, mode: KeyCollectionMode, propertyFilter: PropertyFilter, indexFilter: IndexFilter, keyConversion: KeyConversionMode): ConstPtr

public expect fun v8ObjectHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ObjectHasIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool

public expect fun v8ObjectHasOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ObjectDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ObjectDeleteIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool

public expect fun v8ObjectInternalFieldCount(thisRef: ConstPtr): Int

public expect fun v8ObjectGetInternalField(thisRef: ConstPtr, index: Int): ConstPtr

public expect fun v8ObjectGetAlignedPointerFromInternalField(thisRef: ConstPtr, index: Int, tag: UShort): ConstPtr

public expect fun v8ObjectSetAlignedPointerInInternalField(thisRef: ConstPtr, index: Int, value: ConstPtr, tag: UShort)

public expect fun v8ObjectSetIntegrityLevel(thisRef: ConstPtr, context: ConstPtr, level: IntegrityLevel): MaybeBool

public expect fun v8ObjectSetInternalField(thisRef: ConstPtr, index: Int, data: ConstPtr)

public expect fun v8ObjectGetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr

public expect fun v8ObjectSetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool

public expect fun v8ObjectDeletePrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ObjectHasPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ObjectGetPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr)

public expect fun v8ObjectGetOwnPropertyDescriptor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr

public expect fun v8ObjectPreviewEntries(thisRef: ConstPtr, isKeyValue: MutPtr): ConstPtr

public expect fun v8ObjectGetRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr

public expect fun v8ObjectHasRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8ObjectGetRealNamedPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr)

public expect fun v8ObjectWrap(isolate: ConstPtr, wrapper: ConstPtr, value: ConstPtr, tag: UShort)

public expect fun v8ObjectUnwrap(isolate: ConstPtr, wrapper: ConstPtr, tag: UShort): MutPtr

public expect fun v8ObjectIsApiWrapper(thisRef: ConstPtr): Boolean

public expect fun v8ArrayNew(isolate: MutPtr, length: Int): ConstPtr

public expect fun v8ArrayNewWithElements(isolate: MutPtr, elements: ConstPtr, length: ULong): ConstPtr

public expect fun v8ArrayLength(array: ConstPtr): UInt

public expect fun v8MapNew(isolate: MutPtr): ConstPtr

public expect fun v8MapClear(thisRef: ConstPtr)

public expect fun v8MapGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr

public expect fun v8MapSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): ConstPtr

public expect fun v8MapHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8MapDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8MapSize(map: ConstPtr): ULong

public expect fun v8MapAsArray(thisRef: ConstPtr): ConstPtr

public expect fun v8SetNew(isolate: MutPtr): ConstPtr

public expect fun v8SetClear(thisRef: ConstPtr)

public expect fun v8SetAdd(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr

public expect fun v8SetHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8SetDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool

public expect fun v8SetSize(map: ConstPtr): ULong

public expect fun v8SetAsArray(thisRef: ConstPtr): ConstPtr

public val LAST_TAG: UShort = 0x7fffu.toUShort()

/**
 * Creates an empty object.
 */
public fun Object.Companion.new(scope: PinScope): Local<Object> = scope.castLocal({ sd -> v8ObjectNew(sd.getIsolatePtr()) }).unwrap()

/**
 * Creates a JavaScript object with the given properties, and the given
 * prototypeOrNull (which can be any JavaScript value, and if it's null,
 * the newly created object won't have a prototype at all). This is similar
 * to Object.create(). All properties will be created as enumerable,
 * configurable and writable properties.
 */
public fun Object.Companion.withPrototypeAndProperties(scope: PinScope, prototypeOrNull: Local<Value>, names: List<Local<Name>>, values: List<Local<Value>>): Local<Object> {
    check(names.size == values.size)
    val names1 = Local.sliceIntoRaw(names)
    val values1 = Local.sliceIntoRaw(values)
    return scope.castLocal({ sd ->
        v8ObjectNewWithPrototypeAndProperties(sd.getIsolatePtr(), prototypeOrNull, names1.asPtr(), values1.asPtr(), names1.len().toULong())
    }).unwrap()
}

/**
 * Set only return Just(true) or Empty(), so if it should never fail, use
 * result.Check().
 */
public fun Object.set(scope: PinScope, key: Local<Value>, value: Local<Value>): Boolean? = v8ObjectSet(this, scope.getCurrentContext(), key, value).into()

/**
 * SetWithReceiver only return Just(true) or Empty(), so if it should never fail, use
 * result.Check().
 */
public fun Object.setWithReceiver(scope: PinScope, key: Local<Value>, value: Local<Value>, receiver: Local<Object>): Boolean? = v8ObjectSetWithReceiver(this, scope.getCurrentContext(), key, value, receiver).into()

/**
 * Set only return Just(true) or Empty(), so if it should never fail, use
 * result.Check().
 */
public fun Object.setIndex(scope: PinScope, index: UInt, value: Local<Value>): Boolean? = v8ObjectSetIndex(this, scope.getCurrentContext(), index, value).into()

/**
 * Set the prototype object. This does not skip objects marked to be
 * skipped by proto and it does not consult the security handler.
 */
public fun Object.setPrototype(scope: PinScope, prototype: Local<Value>): Boolean? = v8ObjectSetPrototype(this, scope.getCurrentContext(), prototype).into()

/**
 * Returns the name of the function invoked as a constructor for this object.
 */
public fun Object.getConstructorName(): Local<String> = Local.fromRaw(v8ObjectGetConstructorName(this)).unwrap()

/**
 * Implements CreateDataProperty (ECMA-262, 7.3.4).
 *
 * Defines a configurable, writable, enumerable property with the given value
 * on the object unless the property already exists and is not configurable
 * or the object is not extensible.
 *
 * Returns true on success.
 */
public fun Object.createDataProperty(scope: PinScope, key: Local<Name>, value: Local<Value>): Boolean? = v8ObjectCreateDataProperty(this, scope.getCurrentContext(), key, value).into()

/**
 * Implements DefineOwnProperty.
 *
 * In general, CreateDataProperty will be faster, however, does not allow
 * for specifying attributes.
 *
 * Returns true on success.
 */
public fun Object.defineOwnProperty(scope: PinScope, key: Local<Name>, value: Local<Value>, attr: PropertyAttribute): Boolean? = v8ObjectDefineOwnProperty(this, scope.getCurrentContext(), key, value, attr).into()

public fun Object.defineProperty(scope: PinScope, key: Local<Name>, descriptor: PropertyDescriptor): Boolean? = v8ObjectDefineProperty(this, scope.getCurrentContext(), key, descriptor).into()

public fun Object.get(scope: PinScope, key: Local<Value>): Local<Value>? = scope.castLocal({ sd -> v8ObjectGet(this, sd.getCurrentContext(), key) })

public fun Object.getWithReceiver(scope: PinScope, key: Local<Value>, receiver: Local<Object>): Local<Value>? =
    scope.castLocal({ sd ->
        v8ObjectGetWithReceiver(this, sd.getCurrentContext(), key, receiver)
    })

public fun Object.getIndex(scope: PinScope, index: UInt): Local<Value>? =
    scope.castLocal({ sd ->
        v8ObjectGetIndex(this, sd.getCurrentContext(), index)
    })

/**
 * Get the prototype object. This does not skip objects marked to be
 * skipped by proto and it does not consult the security handler.
 */
public fun Object.getPrototype(scope: PinScope): Local<Value>? = scope.castLocal({ v8ObjectGetPrototype(this) })

/**
 * Note: SideEffectType affects the getter only, not the setter.
 */
public fun Object.setAccessor(scope: PinScope, name: Local<Name>, getter: MapFnTo<AccessorNameGetterCallback, DefaultTag>): Boolean? = this.setAccessorWithConfiguration(scope, name, AccessorConfiguration.new(getter))

public fun Object.setAccessorWithSetter(scope: PinScope, name: Local<Name>, getter: MapFnTo<AccessorNameGetterCallback, DefaultTag>, setter: MapFnTo<AccessorNameSetterCallback, DefaultTag>): Boolean? = this.setAccessorWithConfiguration(scope, name, AccessorConfiguration.new(getter).setter(setter))

public fun Object.setAccessorWithConfiguration(scope: PinScope, name: Local<Name>, configuration: AccessorConfiguration): Boolean? = v8ObjectSetAccessor(this, scope.getCurrentContext(), name, configuration.getter, configuration.setter, configuration.data.mapOrElse(nullVal, { p -> p }), configuration.propertyAttribute).into()

/**
 * Returns the V8 hash value for this value. The current implementation
 * uses a hidden property to store the identity hash.
 *
 * The return value will never be 0. Also, it is not guaranteed to be
 * unique.
 */
public fun Object.getIdentityHash(): NonZeroI32 = NonZeroI32.newUnchecked(v8ObjectGetIdentityHash(this))

/**
 * Returns the context in which the object was created.
 */
public fun Object.getCreationContext(scope: PinScope): Local<Context>? = scope.castLocal({ v8ObjectGetCreationContext(this) })

/**
 * This function has the same functionality as GetPropertyNames but the
 * returned array doesn't contain the names of properties from prototype
 * objects.
 */
public fun Object.getOwnPropertyNames(scope: PinScope, args: GetPropertyNamesArgs): Local<Array>? =
    scope.castLocal({ sd ->
        v8ObjectGetOwnPropertyNames(this, sd.getCurrentContext(), args.propertyFilter, args.keyConversion)
    })

/**
 * Returns an array containing the names of the filtered properties of this
 * object, including properties from prototype objects. The array returned by
 * this method contains the same values as would be enumerated by a for-in
 * statement over this object.
 */
public fun Object.getPropertyNames(scope: PinScope, args: GetPropertyNamesArgs): Local<Array>? =
    scope.castLocal({ sd ->
        v8ObjectGetPropertyNames(this, sd.getCurrentContext(), args.mode, args.propertyFilter, args.indexFilter, args.keyConversion)
    })

// Calls the abstract operation HasProperty(O, P) described in ECMA-262,
// 7.3.10. Returns true, if the object has the property, either own or on the
// prototype chain. Interceptors, i.e., PropertyQueryCallbacks, are called if
// present.
//
// This function has the same side effects as JavaScript's variable in object.
// For example, calling this on a revoked proxy will throw an exception.
//
// Note: This function converts the key to a name, which possibly calls back
// into JavaScript.
public fun Object.has(scope: PinScope, key: Local<Value>): Boolean? = v8ObjectHas(this, scope.getCurrentContext(), key).into()

public fun Object.hasIndex(scope: PinScope, index: UInt): Boolean? = v8ObjectHasIndex(this, scope.getCurrentContext(), index).into()

/**
 * HasOwnProperty() is like JavaScript's Object.prototype.hasOwnProperty().
 */
public fun Object.hasOwnProperty(scope: PinScope, key: Local<Name>): Boolean? = v8ObjectHasOwnProperty(this, scope.getCurrentContext(), key).into()

public fun Object.delete(scope: PinScope, key: Local<Value>): Boolean? = v8ObjectDelete(this, scope.getCurrentContext(), key).into()

public fun Object.deleteIndex(scope: PinScope, index: UInt): Boolean? = v8ObjectDeleteIndex(this, scope.getCurrentContext(), index).into()

/**
 * Gets the number of internal fields for this Object.
 */
public fun Object.internalFieldCount(): Int {
    val count = v8ObjectInternalFieldCount(this)
    return Int.tryFrom(count).expect("bad internal field count")
    // Can't happen.
}

/**
 * Gets the data from an internal field.
 */
public fun Object.getInternalField(scope: PinScope, index: Int): Local<Data>? {
    // Trying to access out-of-bounds internal fields makes V8 abort
    // in debug mode and access out-of-bounds memory in release mode.
    // The C++ API takes an i32 but doesn't check for indexes < 0, which
    // results in an out-of-bounds access in both debug and release mode.
    if (index < this.internalFieldCount() && Int.tryFrom(index) is Result.Ok<*, *>) {
        return scope.castLocal({ v8ObjectGetInternalField(this, index) })
    }
    return null
}

/**
 * Gets a 2-byte-aligned native pointer from an internal field.
 *
 * # Safety
 * This field must have been set by SetAlignedPointerInInternalField, everything else leads to undefined behavior.
 */
public fun Object.getAlignedPointerFromInternalField(index: Int, tag: UShort): ConstPtr = v8ObjectGetAlignedPointerFromInternalField(this, index, tag)

/**
 * Sets a 2-byte-aligned native pointer in an internal field.
 * To retrieve such a field, GetAlignedPointerFromInternalField must be used.
 */
public fun Object.setAlignedPointerInInternalField(index: Int, value: ConstPtr, tag: UShort) {
    v8ObjectSetAlignedPointerInInternalField(this, index, value, tag)
}

/**
 * Wraps a JS wrapper with a C++ instance.
 *
 * # Safety
 *
 * The `TAG` must be unique to the caller within the heap.
 */
public fun <T : GarbageCollected> Object.Companion.wrap(isolate: Isolate, wrapper: Local<Object>, value: GetRustObj<T>, tag: UShort) {
    run {
        check(tag < LAST_TAG)
    }
    val ptr = value.getRustObj()
    v8ObjectWrap((isolate.asRealPtr()).asConstPtr(), wrapper, ptr, tag)
}

/**
 * Unwraps a JS wrapper object.
 *
 * # Safety
 *
 * The caller must ensure that the returned pointer is always stored on
 * the stack, or is safely moved into one of the other cppgc pointer types.
 */
public fun <T : GarbageCollected> Object.Companion.unwrap(isolate: Isolate, wrapper: Local<Object>, tag: UShort): UnsafePtr<T>? {
    run {
        check(tag < LAST_TAG)
    }
    val ptr = v8ObjectUnwrap((isolate.asRealPtr()).asConstPtr(), wrapper, tag)
    return UnsafePtr.new(ptr)
}

/**
 * Returns true if this object can be generally used to wrap object objects.
 * This means that the object either follows the convention of using embedder
 * fields to denote type/instance pointers or is using the Wrap()/Unwrap()
 * APIs for the same purpose. Returns false otherwise.
 *
 * Note that there may be other objects that use embedder fields but are not
 * used as API wrapper objects. E.g., v8.Promise may in certain configuration
 * use embedder fields but promises are not generally supported as API
 * wrappers. The method will return false in those cases.
 */
public fun Object.isApiWrapper(): Boolean = v8ObjectIsApiWrapper(this)

/**
 * Sets the integrity level of the object.
 */
public fun Object.setIntegrityLevel(scope: PinScope, level: IntegrityLevel): Boolean? = v8ObjectSetIntegrityLevel(this, scope.getCurrentContext(), level).into()

/**
 * Sets the data in an internal field. Returns false when the index
 * is out of bounds, true otherwise.
 */
public fun Object.setInternalField(index: Int, data: Local<Data>): Boolean {
    // Trying to access out-of-bounds internal fields makes V8 abort
    // in debug mode and access out-of-bounds memory in release mode.
    // The C++ API takes an i32 but doesn't check for indexes < 0, which
    // results in an out-of-bounds access in both debug and release mode.
    if (index < this.internalFieldCount() && Int.tryFrom(index) is Result.Ok<*, *>) {
        v8ObjectSetInternalField(this, index, data)
        return true
    }
    return false
}

/**
 * Functionality for private properties.
 * This is an experimental feature, use at your own risk.
 * Note: Private properties are not inherited. Do not rely on this, since it
 * may change.
 */
public fun Object.getPrivate(scope: PinScope, key: Local<Private>): Local<Value>? =
    scope.castLocal({ sd ->
        v8ObjectGetPrivate(this, sd.getCurrentContext(), key)
    })

/**
 * Functionality for private properties.
 * This is an experimental feature, use at your own risk.
 * Note: Private properties are not inherited. Do not rely on this, since it
 * may change.
 */
public fun Object.setPrivate(scope: PinScope, key: Local<Private>, value: Local<Value>): Boolean? = v8ObjectSetPrivate(this, scope.getCurrentContext(), key, value).into()

/**
 * Functionality for private properties.
 * This is an experimental feature, use at your own risk.
 * Note: Private properties are not inherited. Do not rely on this, since it
 * may change.
 */
public fun Object.deletePrivate(scope: PinScope, key: Local<Private>): Boolean? = v8ObjectDeletePrivate(this, scope.getCurrentContext(), key).into()

/**
 * Functionality for private properties.
 * This is an experimental feature, use at your own risk.
 * Note: Private properties are not inherited. Do not rely on this, since it
 * may change.
 */
public fun Object.hasPrivate(scope: PinScope, key: Local<Private>): Boolean? = v8ObjectHasPrivate(this, scope.getCurrentContext(), key).into()

/**
 * Gets the property attributes of a property which can be
 * [PropertyAttribute.None] or any combination of
 * [PropertyAttribute.ReadOnly], [PropertyAttribute.DontEnum] and
 * [PropertyAttribute.DontDelete].
 * Returns [PropertyAttribute.None] when the property doesn't exist.
 */
public fun Object.getPropertyAttributes(scope: PinScope, key: Local<Value>): PropertyAttribute? {
    val localStorageL934C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL934C4
    run {
        v8ObjectGetPropertyAttributes(this, scope.getCurrentContext(), key, RustMutableReference(localStorageL934C4.asMutPtr(), localStorageL934C4.layout))
    }
    return out.into()
}

/**
 * Implements Object.getOwnPropertyDescriptor(O, P), see
 * https://tc39.es/ecma262/#sec-object.getownpropertydescriptor.
 */
public fun Object.getOwnPropertyDescriptor(scope: PinScope, key: Local<Name>): Local<Value>? =
    scope.castLocal({ sd ->
        v8ObjectGetOwnPropertyDescriptor(this, sd.getCurrentContext(), key)
    })

/**
 * If this object is a Set, Map, WeakSet or WeakMap, this returns a
 * representation of the elements of this object as an array.
 * If this object is a SetIterator or MapIterator, this returns all elements
 * of the underlying collection, starting at the iterator's current position.
 *
 * Also returns a boolean, indicating whether the returned array contains
 * key & values (for example when the value is Set.entries()).
 */
public fun Object.previewEntries(scope: PinScope): Pair<Local<Array>?, Boolean> {
    val isKeyValue = MaybeUninit.uninit(UnresolvedTypeLayout<Pair<Local<Array>?, Boolean>>())
    return run {
        val value =
            scope.castLocal({
                v8ObjectPreviewEntries(this, isKeyValue.asMutPtr())
            })
        val isKeyValue1 = isKeyValue.assumeInit()
        Pair(value, isKeyValue1)
    }
}

/**
 * If result.IsEmpty() no real property was located on the object or
 * in the prototype chain.
 * This means interceptors in the prototype chain are not called.
 */
public fun Object.getRealNamedProperty(scope: PinScope, key: Local<Name>): Local<Value>? =
    scope.castLocal({ sd ->
        v8ObjectGetRealNamedProperty(this, sd.getCurrentContext(), key)
    })

public fun Object.hasRealNamedProperty(scope: PinScope, key: Local<Name>): Boolean? = v8ObjectHasRealNamedProperty(this, scope.getCurrentContext(), key).into()

/**
 * Gets the property attributes of a real property which can be
 * None or any combination of ReadOnly, DontEnum and DontDelete.
 * Interceptors in the prototype chain are not called.
 */
public fun Object.getRealNamedPropertyAttributes(scope: PinScope, key: Local<Name>): PropertyAttribute? {
    val localStorageL1029C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL1029C4
    run {
        v8ObjectGetRealNamedPropertyAttributes(this, scope.getCurrentContext(), key, RustMutableReference(localStorageL1029C4.asMutPtr(), localStorageL1029C4.layout))
    }
    return out.into()
}

/**
 * Object integrity levels can be used to restrict what can be done to an
 * object's properties.
 */
public sealed class IntegrityLevel {
    /**
     * Frozen objects are like Sealed objects, except all existing properties are
     * also made non-writable.
     */
    public data object Frozen : IntegrityLevel()
    /**
     * Sealed objects prevent addition of any new property on the object, makes
     * all existing properties non-configurable, meaning they cannot be deleted,
     * have their enumerability, configurability, or writability changed.
     */
    public data object Sealed : IntegrityLevel()

    private fun kmDiscriminant(): Int =
        when (this) {
        Frozen -> 0
        Sealed -> 1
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
 * Creates a JavaScript array with the given length. If the length
 * is negative the returned array will have length 0.
 */
public fun Array.Companion.new(scope: PinScope, length: Int): Local<Array> = scope.castLocal({ sd -> v8ArrayNew(sd.getIsolatePtr(), length) }).unwrap()

/**
 * Creates a JavaScript array out of a Local<Value> array with a known
 * length.
 */
public fun Array.Companion.newWithElements(scope: PinScope, elements: List<Local<Value>>): Local<Array> {
    if (elements.isEmpty()) {
        return Array.new(scope, 0)
    }
    val elements1 = Local.sliceIntoRaw(elements)
    return scope.castLocal({ sd ->
        v8ArrayNewWithElements(sd.getIsolatePtr(), elements1.asPtr(), elements1.len().toULong())
    }).unwrap()
}

public fun Array.length(): UInt = v8ArrayLength(this)

public fun new(scope: PinScope): Local<Map> = scope.castLocal({ sd -> v8MapNew(sd.getIsolatePtr()) }).unwrap()

public fun Map.size(): Int = (v8MapSize(this)).toInt()

public fun Map.clear() {
    v8MapClear(this)
}

public fun Map.get(scope: PinScope, key: Local<Value>): Local<Value>? = scope.castLocal({ sd -> v8MapGet(this, sd.getCurrentContext(), key) })

public fun Map.set(scope: PinScope, key: Local<Value>, value: Local<Value>): Local<Map>? =
    scope.castLocal({ sd ->
        v8MapSet(this, sd.getCurrentContext(), key, value)
    })

public fun Map.has(scope: PinScope, key: Local<Value>): Boolean? = v8MapHas(this, scope.getCurrentContext(), key).into()

public fun Map.delete(scope: PinScope, key: Local<Value>): Boolean? = v8MapDelete(this, scope.getCurrentContext(), key).into()

/**
 * Returns an array of length size() * 2, where index N is the Nth key and
 * index N + 1 is the Nth value.
 */
public fun Map.asArray(scope: PinScope): Local<Array> = scope.castLocal({ v8MapAsArray(this) }).unwrap()

public fun Set.size(): Int = (v8SetSize(this)).toInt()

public fun Set.clear() {
    v8SetClear(this)
}

public fun Set.add(scope: PinScope, key: Local<Value>): Local<Set>? = scope.castLocal({ sd -> v8SetAdd(this, sd.getCurrentContext(), key) })

public fun Set.has(scope: PinScope, key: Local<Value>): Boolean? = v8SetHas(this, scope.getCurrentContext(), key).into()

public fun Set.delete(scope: PinScope, key: Local<Value>): Boolean? = v8SetDelete(this, scope.getCurrentContext(), key).into()

/**
 * Returns an array of length size() * 2, where index N is the Nth key and
 * index N + 1 is the Nth value.
 */
public fun Set.asArray(scope: PinScope): Local<Array> = scope.castLocal({ v8SetAsArray(this) }).unwrap()
