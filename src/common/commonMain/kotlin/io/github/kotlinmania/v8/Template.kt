// port-lint: source template.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.convert.num.tryFrom
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.fastapi.CFunction
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.mapFnTo

public expect fun v8TemplateSet(thisRef: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute)

public expect fun v8TemplateSetIntrinsicDataProperty(thisRef: ConstPtr, key: ConstPtr, intrinsic: Intrinsic, attr: PropertyAttribute)

public expect fun v8SignatureNew(isolate: MutPtr, templ: ConstPtr): ConstPtr

public expect fun v8FunctionTemplateNew(isolate: MutPtr, callback: FunctionCallback, dataOrNull: ConstPtr, signatureOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType, cFunctions: ConstPtr, cFunctionsLen: ULong): ConstPtr

public expect fun v8FunctionTemplateGetFunction(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8FunctionTemplatePrototypeTemplate(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionTemplateInstanceTemplate(thisRef: ConstPtr): ConstPtr

public expect fun v8FunctionTemplateSetClassName(thisRef: ConstPtr, name: ConstPtr)

public expect fun v8FunctionTemplateInherit(thisRef: ConstPtr, parent: ConstPtr)

public expect fun v8FunctionTemplateReadOnlyPrototype(thisRef: ConstPtr)

public expect fun v8FunctionTemplateRemovePrototype(thisRef: ConstPtr)

public expect fun v8ObjectTemplateNew(isolate: MutPtr, templ: ConstPtr): ConstPtr

public expect fun v8ObjectTemplateNewInstance(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ObjectTemplateInternalFieldCount(thisRef: ConstPtr): Int

public expect fun v8ObjectTemplateSetInternalFieldCount(thisRef: ConstPtr, value: Int)

public expect fun v8ObjectTemplateSetNativeDataProperty(thisRef: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute)

public expect fun v8ObjectTemplateSetAccessorProperty(thisRef: ConstPtr, key: ConstPtr, getter: ConstPtr, setter: ConstPtr, attr: PropertyAttribute)

public expect fun v8ObjectTemplateSetNamedPropertyHandler(thisRef: ConstPtr, getter: NamedPropertyGetterCallback?, setter: NamedPropertySetterCallback?, query: NamedPropertyQueryCallback?, deleter: NamedPropertyDeleterCallback?, enumerator: NamedPropertyEnumeratorCallback?, definer: NamedPropertyDefinerCallback?, descriptor: NamedPropertyDescriptorCallback?, dataOrNull: ConstPtr, flags: PropertyHandlerFlags)

public expect fun v8ObjectTemplateSetIndexedPropertyHandler(thisRef: ConstPtr, getter: IndexedPropertyGetterCallback?, setter: IndexedPropertySetterCallback?, query: IndexedPropertyQueryCallback?, deleter: IndexedPropertyDeleterCallback?, enumerator: IndexedPropertyEnumeratorCallback?, definer: IndexedPropertyDefinerCallback?, descriptor: IndexedPropertyDescriptorCallback?, dataOrNull: ConstPtr)

public expect fun v8ObjectTemplateSetImmutableProto(thisRef: ConstPtr)

public typealias AccessorNameGetterCallback = NamedGetterCallbackForAccessor

/**
 * Note: [ReturnValue] is ignored for accessors.
 */
public typealias AccessorNameSetterCallback = NamedSetterCallbackForAccessor

/**
 * Interceptor for get requests on an object.
 *
 * Use [ReturnValue] to set the return value of the intercepted get request. If
 * the property does not exist the callback should not set the result and must
 * not produce side effects.
 *
 * See also [ObjectTemplate.setHandler].
 */
public typealias NamedPropertyGetterCallback = NamedGetterCallback

/**
 * Interceptor for set requests on an object.
 *
 * Use [ReturnValue] to indicate whether the request was intercepted or not. If
 * the setter successfully intercepts the request, i.e., if the request should
 * not be further executed, call [ReturnValue.set]. If the setter did not
 * intercept the request, i.e., if the request should be handled as if no
 * interceptor is present, do not not call set() and do not produce side
 * effects.
 *
 * See also [ObjectTemplate.setNamedPropertyHandler].
 */
public typealias NamedPropertySetterCallback = NamedSetterCallback

/**
 * Intercepts all requests that query the attributes of the property, e.g.,
 * getOwnPropertyDescriptor(), propertyIsEnumerable(), and defineProperty().
 *
 * Use [ReturnValue.set] to set the property attributes. The value is an
 * integer encoding a [PropertyAttribute]. If the property does not exist the
 * callback should not set the result and must not produce side effects.
 *
 * Note: Some functions query the property attributes internally, even though
 * they do not return the attributes. For example, hasOwnProperty() can trigger
 * this interceptor depending on the state of the object.
 *
 * See also [ObjectTemplate.setNamedPropertyHandler].
 */
public typealias NamedPropertyQueryCallback = NamedQueryCallback

/**
 * Interceptor for delete requests on an object.
 *
 * Use [ReturnValue] to indicate whether the request was intercepted or not. If
 * the deleter successfully intercepts the request, i.e., if the request should
 * not be further executed, call [ReturnValue.set] with a boolean value. The
 * value is used as the return value of delete. If the deleter does not
 * intercept the request then it should not set the result and must not produce
 * side effects.
 *
 * Note: If you need to mimic the behavior of delete, i.e., throw in strict
 * mode instead of returning false, use
 * [PropertyCallbackArguments.shouldThrowOnError] to determine if you are
 * in strict mode.
 *
 * See also [ObjectTemplate.setNamedPropertyHandler].
 */
public typealias NamedPropertyDeleterCallback = NamedDeleterCallback

/**
 * Returns an array containing the names of the properties the named property getter intercepts.
 *
 * Note: The values in the array must be of type v8.Name.
 *
 * See also [ObjectTemplate.setNamedPropertyHandler].
 */
public typealias NamedPropertyEnumeratorCallback = PropertyEnumeratorCallback

/**
 * Interceptor for defineProperty requests on an object.
 *
 * Use [ReturnValue] to indicate whether the request was intercepted or not. If
 * the definer successfully intercepts the request, i.e., if the request should
 * not be further executed, call [ReturnValue.set]. If the definer did not
 * intercept the request, i.e., if the request should be handled as if no
 * interceptor is present, do not not call set() and do not produce side
 * effects.
 *
 * See also [ObjectTemplate.setNamedPropertyHandler].
 */
public typealias NamedPropertyDefinerCallback = NamedDefinerCallback

/**
 * Interceptor for getOwnPropertyDescriptor requests on an object.
 *
 * Use [ReturnValue.set] to set the return value of the intercepted request.
 * The return value must be an object that can be converted to a
 * [PropertyDescriptor], e.g., a [Value] returned from
 * `Object.getOwnPropertyDescriptor()`.
 *
 * Note: If GetOwnPropertyDescriptor is intercepted, it will always return
 * true, i.e., indicate that the property was found.
 *
 * See also [ObjectTemplate.setNamedPropertyHandler].
 */
public typealias NamedPropertyDescriptorCallback = NamedGetterCallback

/**
 * See [GenericNamedPropertyGetterCallback].
 */
public typealias IndexedPropertyGetterCallback = IndexedGetterCallback

/**
 * See [GenericNamedPropertySetterCallback].
 */
public typealias IndexedPropertySetterCallback = IndexedSetterCallback

/**
 * See [GenericNamedPropertyQueryCallback].
 */
public typealias IndexedPropertyQueryCallback = IndexedQueryCallback

/**
 * See [GenericNamedPropertyDeleterCallback].
 */
public typealias IndexedPropertyDeleterCallback = IndexedDeleterCallback

/**
 * See [GenericNamedPropertyEnumeratorCallback].
 */
public typealias IndexedPropertyEnumeratorCallback = PropertyEnumeratorCallback

/**
 * See [GenericNamedPropertyDefinerCallback].
 */
public typealias IndexedPropertyDefinerCallback = IndexedDefinerCallback

/**
 * See [GenericNamedPropertyDescriptorCallback].
 */
public typealias IndexedPropertyDescriptorCallback = IndexedGetterCallback

public open class AccessorConfiguration internal constructor(
    public var getter: AccessorNameGetterCallback,
    public var setter: AccessorNameSetterCallback?,
    dataCtorArg: Local<Value>?,
    public var propertyAttribute: PropertyAttribute,
) {
    public var data: Local<Value>? = dataCtorArg
        internal set

    public open fun setter(setter: MapFnTo<AccessorNameSetterCallback, DefaultTag>): AccessorConfiguration {
        this.setter = setter.mapFnTo()
        return this
    }

    public open fun propertyAttribute(propertyAttribute: PropertyAttribute): AccessorConfiguration {
        this.propertyAttribute = propertyAttribute
        return this
    }

    /**
     * Set the associated data. The default is no associated data.
     */
    public open fun data(data: Local<Value>): AccessorConfiguration {
        this.data = data
        return this
    }

    public companion object {
        public operator fun invoke(
            getter: AccessorNameGetterCallback,
            setter: AccessorNameSetterCallback?,
            data: Local<Value>?,
            propertyAttribute: PropertyAttribute,
        ): AccessorConfiguration = AccessorConfiguration(
            getter = getter,
            setter = setter,
            dataCtorArg = data,
            propertyAttribute = propertyAttribute,
        )

        public fun new(getter: MapFnTo<AccessorNameGetterCallback, DefaultTag>): AccessorConfiguration = AccessorConfiguration(getter = getter.mapFnTo(), setter = null, data = null, propertyAttribute = PropertyAttribute.NONE)
    }
}

public open class NamedPropertyHandlerConfiguration internal constructor(
    public var getter: NamedPropertyGetterCallback?,
    public var setter: NamedPropertySetterCallback?,
    public var query: NamedPropertyQueryCallback?,
    public var deleter: NamedPropertyDeleterCallback?,
    public var enumerator: NamedPropertyEnumeratorCallback?,
    public var definer: NamedPropertyDefinerCallback?,
    public var descriptor: NamedPropertyDescriptorCallback?,
    dataCtorArg: Local<Value>?,
    public var flags: PropertyHandlerFlags,
) {
    public var data: Local<Value>? = dataCtorArg
        internal set

    public open fun isSome(): Boolean = this.getter != null || this.setter != null || this.query != null || this.deleter != null || this.enumerator != null || this.definer != null || this.descriptor != null || !this.flags == null

    public open fun getter(getter: MapFnTo<NamedPropertyGetterCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.getter = getter.mapFnTo()
        return this
    }

    public open fun getterRaw(getter: NamedPropertyGetterCallback): NamedPropertyHandlerConfiguration {
        this.getter = getter
        return this
    }

    public open fun setter(setter: MapFnTo<NamedPropertySetterCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.setter = setter.mapFnTo()
        return this
    }

    public open fun setterRaw(setter: NamedPropertySetterCallback): NamedPropertyHandlerConfiguration {
        this.setter = setter
        return this
    }

    public open fun query(query: MapFnTo<NamedPropertyQueryCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.query = query.mapFnTo()
        return this
    }

    public open fun queryRaw(query: NamedPropertyQueryCallback): NamedPropertyHandlerConfiguration {
        this.query = query
        return this
    }

    public open fun deleter(deleter: MapFnTo<NamedPropertyDeleterCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.deleter = deleter.mapFnTo()
        return this
    }

    public open fun deleterRaw(deleter: NamedPropertyDeleterCallback): NamedPropertyHandlerConfiguration {
        this.deleter = deleter
        return this
    }

    public open fun enumerator(enumerator: MapFnTo<NamedPropertyEnumeratorCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.enumerator = enumerator.mapFnTo()
        return this
    }

    public open fun enumeratorRaw(enumerator: NamedPropertyEnumeratorCallback): NamedPropertyHandlerConfiguration {
        this.enumerator = enumerator
        return this
    }

    public open fun definer(definer: MapFnTo<NamedPropertyDefinerCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.definer = definer.mapFnTo()
        return this
    }

    public open fun definerRaw(definer: NamedPropertyDefinerCallback): NamedPropertyHandlerConfiguration {
        this.definer = definer
        return this
    }

    public open fun descriptor(descriptor: MapFnTo<NamedPropertyDescriptorCallback, DefaultTag>): NamedPropertyHandlerConfiguration {
        this.descriptor = descriptor.mapFnTo()
        return this
    }

    public open fun descriptorRaw(descriptor: NamedPropertyDescriptorCallback): NamedPropertyHandlerConfiguration {
        this.descriptor = descriptor
        return this
    }

    /**
     * Set the associated data. The default is no associated data.
     */
    public open fun data(data: Local<Value>): NamedPropertyHandlerConfiguration {
        this.data = data
        return this
    }

    /**
     * Set the property handler flags. The default is PropertyHandlerFlags.None.
     */
    public open fun flags(flags: PropertyHandlerFlags): NamedPropertyHandlerConfiguration {
        this.flags = flags
        return this
    }

    public companion object {
        public operator fun invoke(
            getter: NamedPropertyGetterCallback?,
            setter: NamedPropertySetterCallback?,
            query: NamedPropertyQueryCallback?,
            deleter: NamedPropertyDeleterCallback?,
            enumerator: NamedPropertyEnumeratorCallback?,
            definer: NamedPropertyDefinerCallback?,
            descriptor: NamedPropertyDescriptorCallback?,
            data: Local<Value>?,
            flags: PropertyHandlerFlags,
        ): NamedPropertyHandlerConfiguration = NamedPropertyHandlerConfiguration(
            getter = getter,
            setter = setter,
            query = query,
            deleter = deleter,
            enumerator = enumerator,
            definer = definer,
            descriptor = descriptor,
            dataCtorArg = data,
            flags = flags,
        )

        public fun new(): NamedPropertyHandlerConfiguration = NamedPropertyHandlerConfiguration(getter = null, setter = null, query = null, deleter = null, enumerator = null, definer = null, descriptor = null, data = null, flags = PropertyHandlerFlags.NONE)
    }
}

public open class IndexedPropertyHandlerConfiguration internal constructor(
    public var getter: IndexedPropertyGetterCallback?,
    public var setter: IndexedPropertySetterCallback?,
    public var query: IndexedPropertyQueryCallback?,
    public var deleter: IndexedPropertyDeleterCallback?,
    public var enumerator: IndexedPropertyEnumeratorCallback?,
    public var definer: IndexedPropertyDefinerCallback?,
    public var descriptor: IndexedPropertyDescriptorCallback?,
    dataCtorArg: Local<Value>?,
    public var flags: PropertyHandlerFlags,
) {
    public var data: Local<Value>? = dataCtorArg
        internal set

    public open fun isSome(): Boolean = this.getter != null || this.setter != null || this.query != null || this.deleter != null || this.enumerator != null || this.definer != null || this.descriptor != null || !this.flags == null

    public open fun getter(getter: MapFnTo<IndexedPropertyGetterCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.getter = getter.mapFnTo()
        return this
    }

    public open fun getterRaw(getter: IndexedPropertyGetterCallback): IndexedPropertyHandlerConfiguration {
        this.getter = getter
        return this
    }

    public open fun setter(setter: MapFnTo<IndexedPropertySetterCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.setter = setter.mapFnTo()
        return this
    }

    public open fun setterRaw(setter: IndexedPropertySetterCallback): IndexedPropertyHandlerConfiguration {
        this.setter = setter
        return this
    }

    public open fun query(query: MapFnTo<IndexedPropertyQueryCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.query = query.mapFnTo()
        return this
    }

    public open fun queryRaw(query: IndexedPropertyQueryCallback): IndexedPropertyHandlerConfiguration {
        this.query = query
        return this
    }

    public open fun deleter(deleter: MapFnTo<IndexedPropertyDeleterCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.deleter = deleter.mapFnTo()
        return this
    }

    public open fun deleterRaw(deleter: IndexedPropertyDeleterCallback): IndexedPropertyHandlerConfiguration {
        this.deleter = deleter
        return this
    }

    public open fun enumerator(enumerator: MapFnTo<IndexedPropertyEnumeratorCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.enumerator = enumerator.mapFnTo()
        return this
    }

    public open fun enumeratorRaw(enumerator: IndexedPropertyEnumeratorCallback): IndexedPropertyHandlerConfiguration {
        this.enumerator = enumerator
        return this
    }

    public open fun definer(definer: MapFnTo<IndexedPropertyDefinerCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.definer = definer.mapFnTo()
        return this
    }

    public open fun definerRaw(definer: IndexedPropertyDefinerCallback): IndexedPropertyHandlerConfiguration {
        this.definer = definer
        return this
    }

    public open fun descriptor(descriptor: MapFnTo<IndexedPropertyDescriptorCallback, DefaultTag>): IndexedPropertyHandlerConfiguration {
        this.descriptor = descriptor.mapFnTo()
        return this
    }

    public open fun descriptorRaw(descriptor: IndexedPropertyDescriptorCallback): IndexedPropertyHandlerConfiguration {
        this.descriptor = descriptor
        return this
    }

    /**
     * Set the associated data. The default is no associated data.
     */
    public open fun data(data: Local<Value>): IndexedPropertyHandlerConfiguration {
        this.data = data
        return this
    }

    /**
     * Set the property handler flags. The default is PropertyHandlerFlags.None.
     */
    public open fun flags(flags: PropertyHandlerFlags): IndexedPropertyHandlerConfiguration {
        this.flags = flags
        return this
    }

    public companion object {
        public operator fun invoke(
            getter: IndexedPropertyGetterCallback?,
            setter: IndexedPropertySetterCallback?,
            query: IndexedPropertyQueryCallback?,
            deleter: IndexedPropertyDeleterCallback?,
            enumerator: IndexedPropertyEnumeratorCallback?,
            definer: IndexedPropertyDefinerCallback?,
            descriptor: IndexedPropertyDescriptorCallback?,
            data: Local<Value>?,
            flags: PropertyHandlerFlags,
        ): IndexedPropertyHandlerConfiguration = IndexedPropertyHandlerConfiguration(
            getter = getter,
            setter = setter,
            query = query,
            deleter = deleter,
            enumerator = enumerator,
            definer = definer,
            descriptor = descriptor,
            dataCtorArg = data,
            flags = flags,
        )

        public fun new(): IndexedPropertyHandlerConfiguration = IndexedPropertyHandlerConfiguration(getter = null, setter = null, query = null, deleter = null, enumerator = null, definer = null, descriptor = null, data = null, flags = PropertyHandlerFlags.NONE)
    }
}

public sealed class Intrinsic {
    public data object ArrayProtoEntries : Intrinsic()
    public data object ArrayProtoForEach : Intrinsic()
    public data object ArrayProtoKeys : Intrinsic()
    public data object ArrayProtoValues : Intrinsic()
    public data object ArrayPrototype : Intrinsic()
    public data object AsyncIteratorPrototype : Intrinsic()
    public data object ErrorPrototype : Intrinsic()
    public data object IteratorPrototype : Intrinsic()
    public data object MapIteratorPrototype : Intrinsic()
    public data object ObjProtoValueOf : Intrinsic()
    public data object SetIteratorPrototype : Intrinsic()

    private fun kmDiscriminant(): Int =
        when (this) {
        ArrayProtoEntries -> 0
        ArrayProtoForEach -> 1
        ArrayProtoKeys -> 2
        ArrayProtoValues -> 3
        ArrayPrototype -> 4
        AsyncIteratorPrototype -> 5
        ErrorPrototype -> 6
        IteratorPrototype -> 7
        MapIteratorPrototype -> 8
        ObjProtoValueOf -> 9
        SetIteratorPrototype -> 10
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
 * Adds a property to each instance created by this template.
 */
public fun Template.set(key: Local<Name>, value: Local<Data>) {
    this.setWithAttr(key, value, PropertyAttribute.NONE)
}

/**
 * Adds a property to each instance created by this template with
 * the specified property attributes.
 */
public fun Template.setWithAttr(key: Local<Name>, value: Local<Data>, attr: PropertyAttribute) {
    v8TemplateSet(this, key, value, attr)
}

/**
 * During template instantiation, sets the value with the
 * intrinsic property from the correct context.
 */
public fun Template.setIntrinsicDataProperty(key: Local<Name>, intrinsic: Intrinsic, attr: PropertyAttribute) {
    run {
        v8TemplateSetIntrinsicDataProperty(this, key, intrinsic, attr)
    }
}

/**
 * Set the function call signature. The default is no signature.
 */
public fun FunctionBuilder<FunctionTemplate>.signature(signature: Local<Signature>): FunctionBuilder<FunctionTemplate> {
    this.signature = signature
    return this
}

/**
 * Creates the function template.
 */
public fun FunctionBuilder<FunctionTemplate>.build(scope: PinScope<Unit>): Local<FunctionTemplate> =
    scope.castLocal({ sd ->
        v8FunctionTemplateNew(sd.getIsolatePtr(), this.callback, this.data.mapOrElse(nullVal, { p -> p }), this.signature.mapOrElse(nullVal, { p -> p }), this.length, this.constructorBehavior, this.sideEffectType, ConstPtr(0L), 0uL)
    }).unwrap()

/**
 * It's not required to provide `CFunctionInfo` for the overloads - if they
 * are omitted, then they will be automatically created. In some cases it is
 * useful to pass them explicitly - eg. when you are snapshotting you'd provide
 * the overloads and `CFunctionInfo` that would be placed in the external
 * references array.
 */
public fun FunctionBuilder<FunctionTemplate>.buildFast(scope: PinScope, overloads: List<CFunction>): Local<FunctionTemplate> =
    scope.castLocal({ sd ->
        v8FunctionTemplateNew(sd.getIsolatePtr(), this.callback, this.data.mapOrElse(nullVal, { p -> p }), this.signature.mapOrElse(nullVal, { p -> p }), this.length, ConstructorBehavior.Throw, this.sideEffectType, overloads.asPtr(), overloads.size.toULong())
    }).unwrap()

/**
 * A Signature specifies which receiver is valid for a function.
 *
 * A receiver matches a given signature if the receiver (or any of its
 * hidden prototypes) was created from the signature's FunctionTemplate, or
 * from a FunctionTemplate that inherits directly or indirectly from the
 * signature's FunctionTemplate.
 */
public fun Signature.Companion.new(scope: PinScope<Unit>, templ: Local<FunctionTemplate>): Local<Signature> = scope.castLocal({ sd -> v8SignatureNew(sd.getIsolatePtr(), templ) }).unwrap()

/**
 * Create a FunctionBuilder to configure a FunctionTemplate.
 * This is the same as FunctionBuilder::<FunctionTemplate>::new().
 */
public fun FunctionTemplate.Companion.builder(callback: MapFnTo<FunctionCallback, DefaultTag>): FunctionBuilder<FunctionTemplate> = FunctionBuilder.new(callback)

public fun FunctionTemplate.Companion.builderRaw(callback: FunctionCallback): FunctionBuilder<FunctionTemplate> = FunctionBuilder.newRaw(callback)

/**
 * Creates a function template.
 */
public fun FunctionTemplate.Companion.new(scope: PinScope<Unit>, callback: MapFnTo<FunctionCallback, DefaultTag>): Local<FunctionTemplate> = FunctionTemplate.builder(callback).build(scope)

public fun FunctionTemplate.Companion.newRaw(scope: PinScope<Unit>, callback: FunctionCallback): Local<FunctionTemplate> = FunctionTemplate.builderRaw(callback).build(scope)

/**
 * Returns the unique function instance in the current execution context.
 */
public fun FunctionTemplate.getFunction(scope: PinScope): Local<Function>? =
    scope.castLocal({ sd ->
        v8FunctionTemplateGetFunction(this, sd.getCurrentContext())
    })

/**
 * Set the class name of the FunctionTemplate. This is used for
 * printing objects created with the function created from the
 * FunctionTemplate as its constructor.
 */
public fun FunctionTemplate.setClassName(name: Local<String>) {
    v8FunctionTemplateSetClassName(this, name)
}

/**
 * Returns the ObjectTemplate that is used by this
 * FunctionTemplate as a PrototypeTemplate
 */
public fun FunctionTemplate.prototypeTemplate(scope: PinScope<Unit>): Local<ObjectTemplate> = scope.castLocal({ sd -> v8FunctionTemplatePrototypeTemplate(this) }).unwrap()

/**
 * Returns the object template that is used for instances created when this function
 * template is called as a constructor.
 */
public fun FunctionTemplate.instanceTemplate(scope: PinScope<Unit>): Local<ObjectTemplate> = scope.castLocal({ sd -> v8FunctionTemplateInstanceTemplate(this) }).unwrap()

/**
 * Causes the function template to inherit from a parent function template.
 * This means the function's prototype.__proto__ is set to the parent function's prototype.
 */
public fun FunctionTemplate.inherit(parent: Local<FunctionTemplate>) {
    v8FunctionTemplateInherit(this, parent)
}

/**
 * Sets the ReadOnly flag in the attributes of the `prototype` property
 * of functions created from this FunctionTemplate to true.
 */
public fun FunctionTemplate.readOnlyPrototype() {
    v8FunctionTemplateReadOnlyPrototype(this)
}

/**
 * Removes the prototype property from functions created from this FunctionTemplate.
 */
public fun FunctionTemplate.removePrototype() {
    v8FunctionTemplateRemovePrototype(this)
}

/**
 * Creates an object template.
 */
public fun ObjectTemplate.Companion.new(scope: PinScope<Unit>): Local<ObjectTemplate> =
    scope.castLocal({ sd ->
        v8ObjectTemplateNew(sd.getIsolatePtr(), ConstPtr(0L))
    }).unwrap()

/**
 * Creates an object template from a function template.
 */
public fun ObjectTemplate.Companion.newFromTemplate(scope: PinScope<Unit>, templ: Local<FunctionTemplate>): Local<ObjectTemplate> = scope.castLocal({ sd -> v8ObjectTemplateNew(sd.getIsolatePtr(), templ) }).unwrap()

/**
 * Creates a new instance of this object template.
 */
public fun ObjectTemplate.newInstance(scope: PinScope): Local<Object>? =
    scope.castLocal({ sd ->
        v8ObjectTemplateNewInstance(this, sd.getCurrentContext())
    })

/**
 * Gets the number of internal fields for objects generated from
 * this template.
 */
public fun ObjectTemplate.internalFieldCount(): Int {
    val count = v8ObjectTemplateInternalFieldCount(this)
    return Int.tryFrom(count).expect("bad internal field count")
    // Can't happen.
}

/**
 * Sets the number of internal fields for objects generated from
 * this template.
 */
public fun ObjectTemplate.setInternalFieldCount(value: Int): Boolean {
    // The C++ API takes an i32 but trying to set a value < 0
    // results in unpredictable behavior, hence we disallow it.
    return run {
        val matchVal = Int.tryFrom(value)
        when (matchVal) { is Result.Ok<*, *> -> {
            val value1 = matchVal.okValue()
            v8ObjectTemplateSetInternalFieldCount(this, value1)
            true
        }; is Result.Err<*, *> -> {
            false
        } }
    }
}

public fun ObjectTemplate.setAccessor(key: Local<Name>, getter: MapFnTo<AccessorNameGetterCallback, DefaultTag>) {
    this.setAccessorWithConfiguration(key, AccessorConfiguration.new(getter))
}

public fun ObjectTemplate.setAccessorWithSetter(key: Local<Name>, getter: MapFnTo<AccessorNameGetterCallback, DefaultTag>, setter: MapFnTo<AccessorNameSetterCallback, DefaultTag>) {
    this.setAccessorWithConfiguration(key, AccessorConfiguration.new(getter).setter(setter))
}

public fun ObjectTemplate.setAccessorWithConfiguration(key: Local<Name>, configuration: AccessorConfiguration) {
    run {
        v8ObjectTemplateSetNativeDataProperty(this, key, configuration.getter, configuration.setter, (configuration.data?.let({ p -> p }) ?: nullVal()), configuration.propertyAttribute)
    }
}

// Re uses the AccessorNameGetterCallback to avoid implementation conflicts since the declaration for
// GenericNamedPropertyGetterCallback and  AccessorNameGetterCallback are the same
public fun ObjectTemplate.setNamedPropertyHandler(configuration: NamedPropertyHandlerConfiguration) {
    check(configuration.isSome())
    run {
        v8ObjectTemplateSetNamedPropertyHandler(this, configuration.getter, configuration.setter, configuration.query, configuration.deleter, configuration.enumerator, configuration.definer, configuration.descriptor, (configuration.data?.let({ p -> p }) ?: nullVal()), configuration.flags)
    }
}

public fun ObjectTemplate.setIndexedPropertyHandler(configuration: IndexedPropertyHandlerConfiguration) {
    check(configuration.isSome())
    run {
        v8ObjectTemplateSetIndexedPropertyHandler(this, configuration.getter, configuration.setter, configuration.query, configuration.deleter, configuration.enumerator, configuration.definer, configuration.descriptor, (configuration.data?.let({ p -> p }) ?: nullVal()))
    }
}

/**
 * Sets an [accessor property](https://tc39.es/ecma262/#sec-property-attributes)
 * on the object template.
 *
 * # Panics
 *
 * Panics if both `getter` and `setter` are `None`.
 */
public fun ObjectTemplate.setAccessorProperty(key: Local<Name>, getter: Local<FunctionTemplate>?, setter: Local<FunctionTemplate>?, attr: PropertyAttribute) {
    check(getter != null || setter != null)
    run {
        val getter1 = (getter?.let({ v -> v }) ?: nullVal())
        val setter1 = (setter?.let({ v -> v }) ?: nullVal())
        v8ObjectTemplateSetAccessorProperty(this, key, getter1, setter1, attr)
    }
}

/**
 * Makes the ObjectTemplate for an immutable prototype exotic object,
 * with an immutable proto.
 */
public fun ObjectTemplate.setImmutableProto() {
    v8ObjectTemplateSetImmutableProto(this)
}
