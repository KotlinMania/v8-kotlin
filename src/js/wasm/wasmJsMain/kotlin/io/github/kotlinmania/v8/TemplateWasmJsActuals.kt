@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initTemplateNapiAddon(): Boolean

private val templateNapiAvailable: Boolean = initTemplateNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8SignatureNew(p0, p1)")
private external fun wasmV8TemplateV8SignatureNew(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplateGetFunction(p0, p1)")
private external fun wasmV8TemplateV8FunctionTemplateGetFunction(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplatePrototypeTemplate(p0)")
private external fun wasmV8TemplateV8FunctionTemplatePrototypeTemplate(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplateInstanceTemplate(p0)")
private external fun wasmV8TemplateV8FunctionTemplateInstanceTemplate(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplateSetClassName(p0, p1)")
private external fun wasmV8TemplateV8FunctionTemplateSetClassName(p0: kotlin.String, p1: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplateInherit(p0, p1)")
private external fun wasmV8TemplateV8FunctionTemplateInherit(p0: kotlin.String, p1: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplateReadOnlyPrototype(p0)")
private external fun wasmV8TemplateV8FunctionTemplateReadOnlyPrototype(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8TemplateV8FunctionTemplateRemovePrototype(p0)")
private external fun wasmV8TemplateV8FunctionTemplateRemovePrototype(p0: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8ObjectTemplateNew(p0, p1)")
private external fun wasmV8TemplateV8ObjectTemplateNew(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8ObjectTemplateNewInstance(p0, p1)")
private external fun wasmV8TemplateV8ObjectTemplateNewInstance(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8TemplateV8ObjectTemplateInternalFieldCount(p0)")
private external fun wasmV8TemplateV8ObjectTemplateInternalFieldCount(p0: kotlin.String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8TemplateV8ObjectTemplateSetInternalFieldCount(p0, p1)")
private external fun wasmV8TemplateV8ObjectTemplateSetInternalFieldCount(p0: kotlin.String, p1: Int)

@JsFun("(p0, p1, p2, p3, p4, p5, p6, p7, p8) => globalThis.__km_napi_v8.v8TemplateV8ObjectTemplateSetIndexedPropertyHandler(p0, p1, p2, p3, p4, p5, p6, p7, p8)")
private external fun wasmV8TemplateV8ObjectTemplateSetIndexedPropertyHandler(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String, p4: kotlin.String, p5: kotlin.String, p6: kotlin.String, p7: kotlin.String, p8: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8TemplateV8ObjectTemplateSetImmutableProto(p0)")
private external fun wasmV8TemplateV8ObjectTemplateSetImmutableProto(p0: kotlin.String)

public actual fun v8TemplateSet(thisRef: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8TemplateSetIntrinsicDataProperty(thisRef: ConstPtr, key: ConstPtr, intrinsic: Intrinsic, attr: PropertyAttribute) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8SignatureNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    if (templateNapiAvailable) ConstPtr(wasmV8TemplateV8SignatureNew(isolate.rawAddress.toString(), templ.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionTemplateNew(isolate: MutPtr, callback: FunctionCallback, dataOrNull: ConstPtr, signatureOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType, cFunctions: ConstPtr, cFunctionsLen: ULong): ConstPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionTemplateGetFunction(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (templateNapiAvailable) ConstPtr(wasmV8TemplateV8FunctionTemplateGetFunction(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionTemplatePrototypeTemplate(thisRef: ConstPtr): ConstPtr =
    if (templateNapiAvailable) ConstPtr(wasmV8TemplateV8FunctionTemplatePrototypeTemplate(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionTemplateInstanceTemplate(thisRef: ConstPtr): ConstPtr =
    if (templateNapiAvailable) ConstPtr(wasmV8TemplateV8FunctionTemplateInstanceTemplate(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8FunctionTemplateSetClassName(thisRef: ConstPtr, name: ConstPtr) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8FunctionTemplateSetClassName(thisRef.rawAddress.toString(), name.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8FunctionTemplateInherit(thisRef: ConstPtr, parent: ConstPtr) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8FunctionTemplateInherit(thisRef.rawAddress.toString(), parent.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8FunctionTemplateReadOnlyPrototype(thisRef: ConstPtr) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8FunctionTemplateReadOnlyPrototype(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8FunctionTemplateRemovePrototype(thisRef: ConstPtr) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8FunctionTemplateRemovePrototype(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectTemplateNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    if (templateNapiAvailable) ConstPtr(wasmV8TemplateV8ObjectTemplateNew(isolate.rawAddress.toString(), templ.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectTemplateNewInstance(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (templateNapiAvailable) ConstPtr(wasmV8TemplateV8ObjectTemplateNewInstance(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectTemplateInternalFieldCount(thisRef: ConstPtr): Int =
    if (templateNapiAvailable) wasmV8TemplateV8ObjectTemplateInternalFieldCount(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ObjectTemplateSetInternalFieldCount(thisRef: ConstPtr, value: Int) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8ObjectTemplateSetInternalFieldCount(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectTemplateSetNativeDataProperty(thisRef: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8ObjectTemplateSetAccessorProperty(thisRef: ConstPtr, key: ConstPtr, getter: ConstPtr, setter: ConstPtr, attr: PropertyAttribute) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8ObjectTemplateSetNamedPropertyHandler(thisRef: ConstPtr, getter: NamedPropertyGetterCallback?, setter: NamedPropertySetterCallback?, query: NamedPropertyQueryCallback?, deleter: NamedPropertyDeleterCallback?, enumerator: NamedPropertyEnumeratorCallback?, definer: NamedPropertyDefinerCallback?, descriptor: NamedPropertyDescriptorCallback?, dataOrNull: ConstPtr, flags: PropertyHandlerFlags) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8ObjectTemplateSetIndexedPropertyHandler(thisRef: ConstPtr, getter: IndexedPropertyGetterCallback?, setter: IndexedPropertySetterCallback?, query: IndexedPropertyQueryCallback?, deleter: IndexedPropertyDeleterCallback?, enumerator: IndexedPropertyEnumeratorCallback?, definer: IndexedPropertyDefinerCallback?, descriptor: IndexedPropertyDescriptorCallback?, dataOrNull: ConstPtr) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8ObjectTemplateSetIndexedPropertyHandler(thisRef.rawAddress.toString(), getter.rawAddress.toString(), setter.rawAddress.toString(), query.rawAddress.toString(), deleter.rawAddress.toString(), enumerator.rawAddress.toString(), definer.rawAddress.toString(), descriptor.rawAddress.toString(), dataOrNull.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ObjectTemplateSetImmutableProto(thisRef: ConstPtr) {
    if (templateNapiAvailable) {
        wasmV8TemplateV8ObjectTemplateSetImmutableProto(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
