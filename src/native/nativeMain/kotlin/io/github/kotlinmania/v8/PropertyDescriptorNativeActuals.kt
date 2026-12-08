@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorConfigurable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorConstruct
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorConstructGetSet
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorConstructValue
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorDestruct
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorEnumerable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorGet
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorHasConfigurable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorHasEnumerable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorHasGet
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorHasSet
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorHasValue
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorHasWritable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorSet
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorSetConfigurable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorSetEnumerable
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorValue
import io.github.kotlinmania.v8.cinterop.v8PropertyDescriptorV8PropertyDescriptorWritable
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8PropertyDescriptorConstruct(out: MutPtr) {
    v8PropertyDescriptorV8PropertyDescriptorConstruct(out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PropertyDescriptorConstructValue(thisRef: ConstPtr, value: ConstPtr) {
    v8PropertyDescriptorV8PropertyDescriptorConstructValue(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PropertyDescriptorConstructValueWritable(thisRef: ConstPtr, value: ConstPtr, writable: Boolean) {
    v8PropertyDescriptorV8PropertyDescriptorConstructValueWritable(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>(), writable)
}

public actual fun v8PropertyDescriptorConstructGetSet(thisRef: ConstPtr, get: ConstPtr, set: ConstPtr) {
    v8PropertyDescriptorV8PropertyDescriptorConstructGetSet(thisRef.rawAddress.toCPointer<ByteVar>(), get.rawAddress.toCPointer<ByteVar>(), set.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PropertyDescriptorDestruct(thisRef: MutPtr) {
    v8PropertyDescriptorV8PropertyDescriptorDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8PropertyDescriptorConfigurable(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorConfigurable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorEnumerable(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorEnumerable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorWritable(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorWritable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorValue(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PropertyDescriptorV8PropertyDescriptorValue(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PropertyDescriptorGet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PropertyDescriptorV8PropertyDescriptorGet(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PropertyDescriptorSet(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8PropertyDescriptorV8PropertyDescriptorSet(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8PropertyDescriptorHasConfigurable(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorHasConfigurable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorHasEnumerable(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorHasEnumerable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorHasWritable(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorHasWritable(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorHasValue(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorHasValue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorHasGet(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorHasGet(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorHasSet(thisRef: ConstPtr): Boolean =
    v8PropertyDescriptorV8PropertyDescriptorHasSet(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8PropertyDescriptorSetEnumerable(thisRef: MutPtr, enumerable: Boolean) {
    v8PropertyDescriptorV8PropertyDescriptorSetEnumerable(thisRef.rawAddress.toCPointer<ByteVar>(), enumerable)
}

public actual fun v8PropertyDescriptorSetConfigurable(thisRef: MutPtr, configurable: Boolean) {
    v8PropertyDescriptorV8PropertyDescriptorSetConfigurable(thisRef.rawAddress.toCPointer<ByteVar>(), configurable)
}
