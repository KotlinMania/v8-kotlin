@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

private val objectNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ObjectNew(isolate: MutPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectNew(isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectNewWithPrototypeAndProperties(isolate: MutPtr, prototypeOrNull: ConstPtr, names: ConstPtr, values: ConstPtr, length: ULong): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectNewWithPrototypeAndProperties(isolate.rawAddress.toString(), prototypeOrNull.rawAddress.toString(), names.rawAddress.toString(), values.rawAddress.toString(), length.toLong().toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetAccessor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGet(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, receiver: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetWithReceiver(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString(), receiver.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetIndex(thisRef.rawAddress.toString(), context.rawAddress.toString(), index.toInt()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetPrototype(thisRef: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetPrototype(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, receiver: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetPrototype(thisRef: ConstPtr, context: ConstPtr, prototype: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetConstructorName(thisRef: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetConstructorName(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectCreateDataProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectDefineOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectDefineProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, desc: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetIdentityHash(thisRef: ConstPtr): Int =
    if (objectNapiAddon != null) (objectNapiAddon.v8ObjectV8ObjectGetIdentityHash(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetCreationContext(thisRef: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetCreationContext(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetOwnPropertyNames(thisRef: ConstPtr, context: ConstPtr, filter: PropertyFilter, keyConversion: KeyConversionMode): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetPropertyNames(thisRef: ConstPtr, context: ConstPtr, mode: KeyCollectionMode, propertyFilter: PropertyFilter, indexFilter: IndexFilter, keyConversion: KeyConversionMode): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectHasIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectHasOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectDeleteIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectInternalFieldCount(thisRef: ConstPtr): Int =
    if (objectNapiAddon != null) (objectNapiAddon.v8ObjectV8ObjectInternalFieldCount(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetInternalField(thisRef: ConstPtr, index: Int): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetInternalField(thisRef.rawAddress.toString(), index) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetAlignedPointerFromInternalField(thisRef: ConstPtr, index: Int, tag: UShort): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetAlignedPointerFromInternalField(thisRef.rawAddress.toString(), index, tag.toInt()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetAlignedPointerInInternalField(thisRef: ConstPtr, index: Int, value: ConstPtr, tag: UShort) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8ObjectSetAlignedPointerInInternalField(thisRef.rawAddress.toString(), index, value.rawAddress.toString(), tag.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectSetIntegrityLevel(thisRef: ConstPtr, context: ConstPtr, level: IntegrityLevel): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetInternalField(thisRef: ConstPtr, index: Int, data: ConstPtr) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8ObjectSetInternalField(thisRef.rawAddress.toString(), index, data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectGetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetPrivate(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectSetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectDeletePrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectHasPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8ObjectGetPropertyAttributes(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectGetOwnPropertyDescriptor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetOwnPropertyDescriptor(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectPreviewEntries(thisRef: ConstPtr, isKeyValue: MutPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectPreviewEntries(thisRef.rawAddress.toString(), isKeyValue.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ObjectGetRealNamedProperty(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectHasRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectGetRealNamedPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8ObjectGetRealNamedPropertyAttributes(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString(), out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectWrap(isolate: ConstPtr, wrapper: ConstPtr, value: ConstPtr, tag: UShort) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8ObjectWrap(isolate.rawAddress.toString(), wrapper.rawAddress.toString(), value.rawAddress.toString(), tag.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectUnwrap(isolate: ConstPtr, wrapper: ConstPtr, tag: UShort): MutPtr =
    if (objectNapiAddon != null) MutPtr((objectNapiAddon.v8ObjectV8ObjectUnwrap(isolate.rawAddress.toString(), wrapper.rawAddress.toString(), tag.toInt()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectIsApiWrapper(thisRef: ConstPtr): Boolean =
    if (objectNapiAddon != null) (objectNapiAddon.v8ObjectV8ObjectIsApiWrapper(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ArrayNew(isolate.rawAddress.toString(), length) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayNewWithElements(isolate: MutPtr, elements: ConstPtr, length: ULong): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8ArrayNewWithElements(isolate.rawAddress.toString(), elements.rawAddress.toString(), length.toLong().toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayLength(array: ConstPtr): UInt =
    if (objectNapiAddon != null) (objectNapiAddon.v8ObjectV8ArrayLength(array.rawAddress.toString()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapNew(isolate: MutPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8MapNew(isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapClear(thisRef: ConstPtr) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8MapClear(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8MapGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8MapGet(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8MapSet(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString(), value.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapSize(map: ConstPtr): ULong =
    if (objectNapiAddon != null) (objectNapiAddon.v8ObjectV8MapSize(map.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MapAsArray(thisRef: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8MapAsArray(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SetNew(isolate: MutPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8SetNew(isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SetClear(thisRef: ConstPtr) {
    if (objectNapiAddon != null) {
        objectNapiAddon.v8ObjectV8SetClear(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SetAdd(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8SetAdd(thisRef.rawAddress.toString(), context.rawAddress.toString(), key.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SetHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SetDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SetSize(map: ConstPtr): ULong =
    if (objectNapiAddon != null) (objectNapiAddon.v8ObjectV8SetSize(map.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SetAsArray(thisRef: ConstPtr): ConstPtr =
    if (objectNapiAddon != null) ConstPtr((objectNapiAddon.v8ObjectV8SetAsArray(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
