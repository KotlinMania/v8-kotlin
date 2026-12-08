@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ArrayLength
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ArrayNew
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ArrayNewWithElements
import io.github.kotlinmania.v8.cinterop.v8ObjectV8MapAsArray
import io.github.kotlinmania.v8.cinterop.v8ObjectV8MapClear
import io.github.kotlinmania.v8.cinterop.v8ObjectV8MapGet
import io.github.kotlinmania.v8.cinterop.v8ObjectV8MapNew
import io.github.kotlinmania.v8.cinterop.v8ObjectV8MapSet
import io.github.kotlinmania.v8.cinterop.v8ObjectV8MapSize
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGet
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetAlignedPointerFromInternalField
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetConstructorName
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetCreationContext
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetIdentityHash
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetIndex
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetInternalField
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetOwnPropertyDescriptor
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetPrivate
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetPropertyAttributes
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetPrototype
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetRealNamedProperty
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetRealNamedPropertyAttributes
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectGetWithReceiver
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectInternalFieldCount
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectIsApiWrapper
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectNew
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectNewWithPrototypeAndProperties
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectPreviewEntries
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectSetAlignedPointerInInternalField
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectSetInternalField
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectUnwrap
import io.github.kotlinmania.v8.cinterop.v8ObjectV8ObjectWrap
import io.github.kotlinmania.v8.cinterop.v8ObjectV8SetAdd
import io.github.kotlinmania.v8.cinterop.v8ObjectV8SetAsArray
import io.github.kotlinmania.v8.cinterop.v8ObjectV8SetClear
import io.github.kotlinmania.v8.cinterop.v8ObjectV8SetNew
import io.github.kotlinmania.v8.cinterop.v8ObjectV8SetSize
import io.github.kotlinmania.v8.support.MaybeBool
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ObjectNew(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectNew(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectNewWithPrototypeAndProperties(isolate: MutPtr, prototypeOrNull: ConstPtr, names: ConstPtr, values: ConstPtr, length: ULong): ConstPtr =
    ConstPtr(v8ObjectV8ObjectNewWithPrototypeAndProperties(isolate.rawAddress.toCPointer<ByteVar>(), prototypeOrNull.rawAddress.toCPointer<ByteVar>(), names.rawAddress.toCPointer<ByteVar>(), values.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8ObjectSetAccessor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGet(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectGetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, receiver: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetWithReceiver(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>(), receiver.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectGetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetIndex(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8ObjectGetPrototype(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetPrototype(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, receiver: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetPrototype(thisRef: ConstPtr, context: ConstPtr, prototype: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetConstructorName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetConstructorName(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectCreateDataProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDefineOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDefineProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, desc: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetIdentityHash(thisRef: ConstPtr): Int =
    v8ObjectV8ObjectGetIdentityHash(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ObjectGetCreationContext(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetCreationContext(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectGetOwnPropertyNames(thisRef: ConstPtr, context: ConstPtr, filter: PropertyFilter, keyConversion: KeyConversionMode): ConstPtr =
    ConstPtr(0L)

public actual fun v8ObjectGetPropertyNames(thisRef: ConstPtr, context: ConstPtr, mode: KeyCollectionMode, propertyFilter: PropertyFilter, indexFilter: IndexFilter, keyConversion: KeyConversionMode): ConstPtr =
    ConstPtr(0L)

public actual fun v8ObjectHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectHasIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectHasOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDeleteIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectInternalFieldCount(thisRef: ConstPtr): Int =
    v8ObjectV8ObjectInternalFieldCount(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ObjectGetInternalField(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetInternalField(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8ObjectGetAlignedPointerFromInternalField(thisRef: ConstPtr, index: Int, tag: UShort): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetAlignedPointerFromInternalField(thisRef.rawAddress.toCPointer<ByteVar>(), index, tag)?.toLong() ?: 0L)

public actual fun v8ObjectSetAlignedPointerInInternalField(thisRef: ConstPtr, index: Int, value: ConstPtr, tag: UShort) {
    v8ObjectV8ObjectSetAlignedPointerInInternalField(thisRef.rawAddress.toCPointer<ByteVar>(), index, value.rawAddress.toCPointer<ByteVar>(), tag)
}

public actual fun v8ObjectSetIntegrityLevel(thisRef: ConstPtr, context: ConstPtr, level: IntegrityLevel): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetInternalField(thisRef: ConstPtr, index: Int, data: ConstPtr) {
    v8ObjectV8ObjectSetInternalField(thisRef.rawAddress.toCPointer<ByteVar>(), index, data.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ObjectGetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetPrivate(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectSetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDeletePrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectHasPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    v8ObjectV8ObjectGetPropertyAttributes(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ObjectGetOwnPropertyDescriptor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetOwnPropertyDescriptor(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectPreviewEntries(thisRef: ConstPtr, isKeyValue: MutPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectPreviewEntries(thisRef.rawAddress.toCPointer<ByteVar>(), isKeyValue.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectGetRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8ObjectGetRealNamedProperty(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectHasRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetRealNamedPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    v8ObjectV8ObjectGetRealNamedPropertyAttributes(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>(), out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ObjectWrap(isolate: ConstPtr, wrapper: ConstPtr, value: ConstPtr, tag: UShort) {
    v8ObjectV8ObjectWrap(isolate.rawAddress.toCPointer<ByteVar>(), wrapper.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), tag)
}

public actual fun v8ObjectUnwrap(isolate: ConstPtr, wrapper: ConstPtr, tag: UShort): MutPtr =
    MutPtr(v8ObjectV8ObjectUnwrap(isolate.rawAddress.toCPointer<ByteVar>(), wrapper.rawAddress.toCPointer<ByteVar>(), tag)?.toLong() ?: 0L)

public actual fun v8ObjectIsApiWrapper(thisRef: ConstPtr): Boolean =
    v8ObjectV8ObjectIsApiWrapper(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    ConstPtr(v8ObjectV8ArrayNew(isolate.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8ArrayNewWithElements(isolate: MutPtr, elements: ConstPtr, length: ULong): ConstPtr =
    ConstPtr(v8ObjectV8ArrayNewWithElements(isolate.rawAddress.toCPointer<ByteVar>(), elements.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8ArrayLength(array: ConstPtr): UInt =
    v8ObjectV8ArrayLength(array.rawAddress.toCPointer<ByteVar>())

public actual fun v8MapNew(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ObjectV8MapNew(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8MapClear(thisRef: ConstPtr) {
    v8ObjectV8MapClear(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8MapGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8MapGet(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8MapSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8MapSet(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8MapHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8MapDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8MapSize(map: ConstPtr): ULong =
    v8ObjectV8MapSize(map.rawAddress.toCPointer<ByteVar>())

public actual fun v8MapAsArray(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8MapAsArray(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SetNew(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ObjectV8SetNew(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SetClear(thisRef: ConstPtr) {
    v8ObjectV8SetClear(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8SetAdd(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8SetAdd(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>(), key.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SetHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8SetDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8SetSize(map: ConstPtr): ULong =
    v8ObjectV8SetSize(map.rawAddress.toCPointer<ByteVar>())

public actual fun v8SetAsArray(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ObjectV8SetAsArray(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
