@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplateGetFunction
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplateInherit
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplateInstanceTemplate
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplatePrototypeTemplate
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplateReadOnlyPrototype
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplateRemovePrototype
import io.github.kotlinmania.v8.cinterop.v8TemplateV8FunctionTemplateSetClassName
import io.github.kotlinmania.v8.cinterop.v8TemplateV8ObjectTemplateInternalFieldCount
import io.github.kotlinmania.v8.cinterop.v8TemplateV8ObjectTemplateNew
import io.github.kotlinmania.v8.cinterop.v8TemplateV8ObjectTemplateNewInstance
import io.github.kotlinmania.v8.cinterop.v8TemplateV8ObjectTemplateSetImmutableProto
import io.github.kotlinmania.v8.cinterop.v8TemplateV8ObjectTemplateSetIndexedPropertyHandler
import io.github.kotlinmania.v8.cinterop.v8TemplateV8ObjectTemplateSetInternalFieldCount
import io.github.kotlinmania.v8.cinterop.v8TemplateV8SignatureNew
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8TemplateSet(thisRef: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute) {
}

public actual fun v8TemplateSetIntrinsicDataProperty(thisRef: ConstPtr, key: ConstPtr, intrinsic: Intrinsic, attr: PropertyAttribute) {
}

public actual fun v8SignatureNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    ConstPtr(v8TemplateV8SignatureNew(isolate.rawAddress.toCPointer<ByteVar>(), templ.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionTemplateNew(isolate: MutPtr, callback: FunctionCallback, dataOrNull: ConstPtr, signatureOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType, cFunctions: ConstPtr, cFunctionsLen: ULong): ConstPtr =
    ConstPtr(0L)

public actual fun v8FunctionTemplateGetFunction(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8TemplateV8FunctionTemplateGetFunction(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionTemplatePrototypeTemplate(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8TemplateV8FunctionTemplatePrototypeTemplate(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionTemplateInstanceTemplate(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8TemplateV8FunctionTemplateInstanceTemplate(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8FunctionTemplateSetClassName(thisRef: ConstPtr, name: ConstPtr) {
    v8TemplateV8FunctionTemplateSetClassName(thisRef.rawAddress.toCPointer<ByteVar>(), name.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8FunctionTemplateInherit(thisRef: ConstPtr, parent: ConstPtr) {
    v8TemplateV8FunctionTemplateInherit(thisRef.rawAddress.toCPointer<ByteVar>(), parent.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8FunctionTemplateReadOnlyPrototype(thisRef: ConstPtr) {
    v8TemplateV8FunctionTemplateReadOnlyPrototype(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8FunctionTemplateRemovePrototype(thisRef: ConstPtr) {
    v8TemplateV8FunctionTemplateRemovePrototype(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ObjectTemplateNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    ConstPtr(v8TemplateV8ObjectTemplateNew(isolate.rawAddress.toCPointer<ByteVar>(), templ.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectTemplateNewInstance(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8TemplateV8ObjectTemplateNewInstance(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ObjectTemplateInternalFieldCount(thisRef: ConstPtr): Int =
    v8TemplateV8ObjectTemplateInternalFieldCount(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ObjectTemplateSetInternalFieldCount(thisRef: ConstPtr, value: Int) {
    v8TemplateV8ObjectTemplateSetInternalFieldCount(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ObjectTemplateSetNativeDataProperty(thisRef: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute) {
}

public actual fun v8ObjectTemplateSetAccessorProperty(thisRef: ConstPtr, key: ConstPtr, getter: ConstPtr, setter: ConstPtr, attr: PropertyAttribute) {
}

public actual fun v8ObjectTemplateSetNamedPropertyHandler(thisRef: ConstPtr, getter: NamedPropertyGetterCallback?, setter: NamedPropertySetterCallback?, query: NamedPropertyQueryCallback?, deleter: NamedPropertyDeleterCallback?, enumerator: NamedPropertyEnumeratorCallback?, definer: NamedPropertyDefinerCallback?, descriptor: NamedPropertyDescriptorCallback?, dataOrNull: ConstPtr, flags: PropertyHandlerFlags) {
}

public actual fun v8ObjectTemplateSetIndexedPropertyHandler(thisRef: ConstPtr, getter: IndexedPropertyGetterCallback?, setter: IndexedPropertySetterCallback?, query: IndexedPropertyQueryCallback?, deleter: IndexedPropertyDeleterCallback?, enumerator: IndexedPropertyEnumeratorCallback?, definer: IndexedPropertyDefinerCallback?, descriptor: IndexedPropertyDescriptorCallback?, dataOrNull: ConstPtr) {
    v8TemplateV8ObjectTemplateSetIndexedPropertyHandler(thisRef.rawAddress.toCPointer<ByteVar>(), getter.rawAddress.toCPointer<ByteVar>(), setter.rawAddress.toCPointer<ByteVar>(), query.rawAddress.toCPointer<ByteVar>(), deleter.rawAddress.toCPointer<ByteVar>(), enumerator.rawAddress.toCPointer<ByteVar>(), definer.rawAddress.toCPointer<ByteVar>(), descriptor.rawAddress.toCPointer<ByteVar>(), dataOrNull.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ObjectTemplateSetImmutableProto(thisRef: ConstPtr) {
    v8TemplateV8ObjectTemplateSetImmutableProto(thisRef.rawAddress.toCPointer<ByteVar>())
}
