@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object TemplateJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8TemplateV8SignatureNew(isolate: Long, templ: Long): Long

    @JvmStatic
    external fun v8TemplateV8FunctionTemplateGetFunction(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8TemplateV8FunctionTemplatePrototypeTemplate(thisRef: Long): Long

    @JvmStatic
    external fun v8TemplateV8FunctionTemplateInstanceTemplate(thisRef: Long): Long

    @JvmStatic
    external fun v8TemplateV8FunctionTemplateSetClassName(thisRef: Long, name: Long)

    @JvmStatic
    external fun v8TemplateV8FunctionTemplateInherit(thisRef: Long, parent: Long)

    @JvmStatic
    external fun v8TemplateV8FunctionTemplateReadOnlyPrototype(thisRef: Long)

    @JvmStatic
    external fun v8TemplateV8FunctionTemplateRemovePrototype(thisRef: Long)

    @JvmStatic
    external fun v8TemplateV8ObjectTemplateNew(isolate: Long, templ: Long): Long

    @JvmStatic
    external fun v8TemplateV8ObjectTemplateNewInstance(thisRef: Long, context: Long): Long

    @JvmStatic
    external fun v8TemplateV8ObjectTemplateInternalFieldCount(thisRef: Long): Int

    @JvmStatic
    external fun v8TemplateV8ObjectTemplateSetInternalFieldCount(thisRef: Long, value: Int)

    @JvmStatic
    external fun v8TemplateV8ObjectTemplateSetIndexedPropertyHandler(thisRef: Long, getter: Long, setter: Long, query: Long, deleter: Long, enumerator: Long, definer: Long, descriptor: Long, dataOrNull: Long)

    @JvmStatic
    external fun v8TemplateV8ObjectTemplateSetImmutableProto(thisRef: Long)
}

public actual fun v8TemplateSet(thisRef: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute) {
}

public actual fun v8TemplateSetIntrinsicDataProperty(thisRef: ConstPtr, key: ConstPtr, intrinsic: Intrinsic, attr: PropertyAttribute) {
}

public actual fun v8SignatureNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    ConstPtr(TemplateJniBridge.v8TemplateV8SignatureNew(isolate.rawAddress, templ.rawAddress))

public actual fun v8FunctionTemplateNew(isolate: MutPtr, callback: FunctionCallback, dataOrNull: ConstPtr, signatureOrNull: ConstPtr, length: Int, constructorBehavior: ConstructorBehavior, sideEffectType: SideEffectType, cFunctions: ConstPtr, cFunctionsLen: ULong): ConstPtr =
    ConstPtr(0L)

public actual fun v8FunctionTemplateGetFunction(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(TemplateJniBridge.v8TemplateV8FunctionTemplateGetFunction(thisRef.rawAddress, context.rawAddress))

public actual fun v8FunctionTemplatePrototypeTemplate(thisRef: ConstPtr): ConstPtr =
    ConstPtr(TemplateJniBridge.v8TemplateV8FunctionTemplatePrototypeTemplate(thisRef.rawAddress))

public actual fun v8FunctionTemplateInstanceTemplate(thisRef: ConstPtr): ConstPtr =
    ConstPtr(TemplateJniBridge.v8TemplateV8FunctionTemplateInstanceTemplate(thisRef.rawAddress))

public actual fun v8FunctionTemplateSetClassName(thisRef: ConstPtr, name: ConstPtr) {
    TemplateJniBridge.v8TemplateV8FunctionTemplateSetClassName(thisRef.rawAddress, name.rawAddress)
}

public actual fun v8FunctionTemplateInherit(thisRef: ConstPtr, parent: ConstPtr) {
    TemplateJniBridge.v8TemplateV8FunctionTemplateInherit(thisRef.rawAddress, parent.rawAddress)
}

public actual fun v8FunctionTemplateReadOnlyPrototype(thisRef: ConstPtr) {
    TemplateJniBridge.v8TemplateV8FunctionTemplateReadOnlyPrototype(thisRef.rawAddress)
}

public actual fun v8FunctionTemplateRemovePrototype(thisRef: ConstPtr) {
    TemplateJniBridge.v8TemplateV8FunctionTemplateRemovePrototype(thisRef.rawAddress)
}

public actual fun v8ObjectTemplateNew(isolate: MutPtr, templ: ConstPtr): ConstPtr =
    ConstPtr(TemplateJniBridge.v8TemplateV8ObjectTemplateNew(isolate.rawAddress, templ.rawAddress))

public actual fun v8ObjectTemplateNewInstance(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(TemplateJniBridge.v8TemplateV8ObjectTemplateNewInstance(thisRef.rawAddress, context.rawAddress))

public actual fun v8ObjectTemplateInternalFieldCount(thisRef: ConstPtr): Int =
    TemplateJniBridge.v8TemplateV8ObjectTemplateInternalFieldCount(thisRef.rawAddress)

public actual fun v8ObjectTemplateSetInternalFieldCount(thisRef: ConstPtr, value: Int) {
    TemplateJniBridge.v8TemplateV8ObjectTemplateSetInternalFieldCount(thisRef.rawAddress, value)
}

public actual fun v8ObjectTemplateSetNativeDataProperty(thisRef: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute) {
}

public actual fun v8ObjectTemplateSetAccessorProperty(thisRef: ConstPtr, key: ConstPtr, getter: ConstPtr, setter: ConstPtr, attr: PropertyAttribute) {
}

public actual fun v8ObjectTemplateSetNamedPropertyHandler(thisRef: ConstPtr, getter: NamedPropertyGetterCallback?, setter: NamedPropertySetterCallback?, query: NamedPropertyQueryCallback?, deleter: NamedPropertyDeleterCallback?, enumerator: NamedPropertyEnumeratorCallback?, definer: NamedPropertyDefinerCallback?, descriptor: NamedPropertyDescriptorCallback?, dataOrNull: ConstPtr, flags: PropertyHandlerFlags) {
}

public actual fun v8ObjectTemplateSetIndexedPropertyHandler(thisRef: ConstPtr, getter: IndexedPropertyGetterCallback?, setter: IndexedPropertySetterCallback?, query: IndexedPropertyQueryCallback?, deleter: IndexedPropertyDeleterCallback?, enumerator: IndexedPropertyEnumeratorCallback?, definer: IndexedPropertyDefinerCallback?, descriptor: IndexedPropertyDescriptorCallback?, dataOrNull: ConstPtr) {
    TemplateJniBridge.v8TemplateV8ObjectTemplateSetIndexedPropertyHandler(thisRef.rawAddress, getter.rawAddress, setter.rawAddress, query.rawAddress, deleter.rawAddress, enumerator.rawAddress, definer.rawAddress, descriptor.rawAddress, dataOrNull.rawAddress)
}

public actual fun v8ObjectTemplateSetImmutableProto(thisRef: ConstPtr) {
    TemplateJniBridge.v8TemplateV8ObjectTemplateSetImmutableProto(thisRef.rawAddress)
}
