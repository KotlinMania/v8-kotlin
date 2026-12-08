@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8TemplateSet(thisRef: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8TemplateSet")
}

public actual fun v8TemplateSetIntrinsicDataProperty(thisRef: ConstPtr, key: ConstPtr, intrinsic: Intrinsic, attr: PropertyAttribute) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8TemplateSetIntrinsicDataProperty")
}

public actual fun v8SignatureNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8SignatureNew")

public actual fun v8FunctionTemplateNew(isolate: MutPtr, callback: FunctionCallback, dataOrNull: ConstPtr, signatureOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType, cFunctions: ConstPtr, cFunctionsLen: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateNew")

public actual fun v8FunctionTemplateGetFunction(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateGetFunction")

public actual fun v8FunctionTemplatePrototypeTemplate(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplatePrototypeTemplate")

public actual fun v8FunctionTemplateInstanceTemplate(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateInstanceTemplate")

public actual fun v8FunctionTemplateSetClassName(thisRef: ConstPtr, name: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateSetClassName")
}

public actual fun v8FunctionTemplateInherit(thisRef: ConstPtr, parent: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateInherit")
}

public actual fun v8FunctionTemplateReadOnlyPrototype(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateReadOnlyPrototype")
}

public actual fun v8FunctionTemplateRemovePrototype(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8FunctionTemplateRemovePrototype")
}

public actual fun v8ObjectTemplateNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateNew")

public actual fun v8ObjectTemplateNewInstance(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateNewInstance")

public actual fun v8ObjectTemplateInternalFieldCount(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateInternalFieldCount")

public actual fun v8ObjectTemplateSetInternalFieldCount(thisRef: ConstPtr, value: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateSetInternalFieldCount")
}

public actual fun v8ObjectTemplateSetNativeDataProperty(thisRef: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateSetNativeDataProperty")
}

public actual fun v8ObjectTemplateSetAccessorProperty(thisRef: ConstPtr, key: ConstPtr, getter: ConstPtr, setter: ConstPtr, attr: PropertyAttribute) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateSetAccessorProperty")
}

public actual fun v8ObjectTemplateSetNamedPropertyHandler(thisRef: ConstPtr, getter: NamedPropertyGetterCallback?, setter: NamedPropertySetterCallback?, query: NamedPropertyQueryCallback?, deleter: NamedPropertyDeleterCallback?, enumerator: NamedPropertyEnumeratorCallback?, definer: NamedPropertyDefinerCallback?, descriptor: NamedPropertyDescriptorCallback?, dataOrNull: ConstPtr, flags: PropertyHandlerFlags) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateSetNamedPropertyHandler")
}

public actual fun v8ObjectTemplateSetIndexedPropertyHandler(thisRef: ConstPtr, getter: IndexedPropertyGetterCallback?, setter: IndexedPropertySetterCallback?, query: IndexedPropertyQueryCallback?, deleter: IndexedPropertyDeleterCallback?, enumerator: IndexedPropertyEnumeratorCallback?, definer: IndexedPropertyDefinerCallback?, descriptor: IndexedPropertyDescriptorCallback?, dataOrNull: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateSetIndexedPropertyHandler")
}

public actual fun v8ObjectTemplateSetImmutableProto(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8TemplateV8ObjectTemplateSetImmutableProto")
}
