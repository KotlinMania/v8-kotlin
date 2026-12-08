@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ObjectNew(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectNew")

public actual fun v8ObjectNewWithPrototypeAndProperties(isolate: MutPtr, prototypeOrNull: ConstPtr, names: ConstPtr, values: ConstPtr, length: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectNewWithPrototypeAndProperties")

public actual fun v8ObjectSetAccessor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetAccessor")

public actual fun v8ObjectGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGet")

public actual fun v8ObjectGetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, receiver: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetWithReceiver")

public actual fun v8ObjectGetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetIndex")

public actual fun v8ObjectGetPrototype(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetPrototype")

public actual fun v8ObjectSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSet")

public actual fun v8ObjectSetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, receiver: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetWithReceiver")

public actual fun v8ObjectSetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetIndex")

public actual fun v8ObjectSetPrototype(thisRef: ConstPtr, context: ConstPtr, prototype: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetPrototype")

public actual fun v8ObjectGetConstructorName(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetConstructorName")

public actual fun v8ObjectCreateDataProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectCreateDataProperty")

public actual fun v8ObjectDefineOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectDefineOwnProperty")

public actual fun v8ObjectDefineProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, desc: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectDefineProperty")

public actual fun v8ObjectGetIdentityHash(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetIdentityHash")

public actual fun v8ObjectGetCreationContext(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetCreationContext")

public actual fun v8ObjectGetOwnPropertyNames(thisRef: ConstPtr, context: ConstPtr, filter: PropertyFilter, keyConversion: KeyConversionMode): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetOwnPropertyNames")

public actual fun v8ObjectGetPropertyNames(thisRef: ConstPtr, context: ConstPtr, mode: KeyCollectionMode, propertyFilter: PropertyFilter, indexFilter: IndexFilter, keyConversion: KeyConversionMode): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetPropertyNames")

public actual fun v8ObjectHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectHas")

public actual fun v8ObjectHasIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectHasIndex")

public actual fun v8ObjectHasOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectHasOwnProperty")

public actual fun v8ObjectDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectDelete")

public actual fun v8ObjectDeleteIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectDeleteIndex")

public actual fun v8ObjectInternalFieldCount(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectInternalFieldCount")

public actual fun v8ObjectGetInternalField(thisRef: ConstPtr, index: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetInternalField")

public actual fun v8ObjectGetAlignedPointerFromInternalField(thisRef: ConstPtr, index: Int, tag: UShort): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetAlignedPointerFromInternalField")

public actual fun v8ObjectSetAlignedPointerInInternalField(thisRef: ConstPtr, index: Int, value: ConstPtr, tag: UShort) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetAlignedPointerInInternalField")
}

public actual fun v8ObjectSetIntegrityLevel(thisRef: ConstPtr, context: ConstPtr, level: IntegrityLevel): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetIntegrityLevel")

public actual fun v8ObjectSetInternalField(thisRef: ConstPtr, index: Int, data: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetInternalField")
}

public actual fun v8ObjectGetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetPrivate")

public actual fun v8ObjectSetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectSetPrivate")

public actual fun v8ObjectDeletePrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectDeletePrivate")

public actual fun v8ObjectHasPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectHasPrivate")

public actual fun v8ObjectGetPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetPropertyAttributes")
}

public actual fun v8ObjectGetOwnPropertyDescriptor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetOwnPropertyDescriptor")

public actual fun v8ObjectPreviewEntries(thisRef: ConstPtr, isKeyValue: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectPreviewEntries")

public actual fun v8ObjectGetRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetRealNamedProperty")

public actual fun v8ObjectHasRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectHasRealNamedProperty")

public actual fun v8ObjectGetRealNamedPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectGetRealNamedPropertyAttributes")
}

public actual fun v8ObjectWrap(isolate: ConstPtr, wrapper: ConstPtr, value: ConstPtr, tag: UShort) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectWrap")
}

public actual fun v8ObjectUnwrap(isolate: ConstPtr, wrapper: ConstPtr, tag: UShort): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectUnwrap")

public actual fun v8ObjectIsApiWrapper(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ObjectIsApiWrapper")

public actual fun v8ArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ArrayNew")

public actual fun v8ArrayNewWithElements(isolate: MutPtr, elements: ConstPtr, length: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ArrayNewWithElements")

public actual fun v8ArrayLength(array: ConstPtr): UInt =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8ArrayLength")

public actual fun v8MapNew(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapNew")

public actual fun v8MapClear(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapClear")
}

public actual fun v8MapGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapGet")

public actual fun v8MapSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapSet")

public actual fun v8MapHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapHas")

public actual fun v8MapDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapDelete")

public actual fun v8MapSize(map: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapSize")

public actual fun v8MapAsArray(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8MapAsArray")

public actual fun v8SetNew(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetNew")

public actual fun v8SetClear(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetClear")
}

public actual fun v8SetAdd(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetAdd")

public actual fun v8SetHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetHas")

public actual fun v8SetDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetDelete")

public actual fun v8SetSize(map: ConstPtr): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetSize")

public actual fun v8SetAsArray(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ObjectV8SetAsArray")
