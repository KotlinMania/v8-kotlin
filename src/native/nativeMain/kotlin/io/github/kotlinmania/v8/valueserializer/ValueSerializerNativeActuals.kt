@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valueserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerConstruct
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerDelegateConstruct
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerDestruct
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerRelease
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerWriteDouble
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerWriteHeader
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerWriteRawBytes
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerWriteUint32
import io.github.kotlinmania.v8.valueserializer.cinterop.v8ValueSerializerV8ValueSerializerWriteUint64
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun v8ValueSerializerDelegateConstruct(buf: MutPtr) {
    v8ValueSerializerV8ValueSerializerDelegateConstruct(buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueSerializerConstruct(buf: MutPtr, isolate: MutPtr, delegate: MutPtr) {
    v8ValueSerializerV8ValueSerializerConstruct(buf.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), delegate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueSerializerDestruct(thisRef: MutPtr) {
    v8ValueSerializerV8ValueSerializerDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueSerializerRelease(thisRef: MutPtr, ptr: MutPtr, size: MutPtr) {
    v8ValueSerializerV8ValueSerializerRelease(thisRef.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>(), size.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueSerializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
}

public actual fun v8ValueSerializerWriteHeader(thisRef: MutPtr) {
    v8ValueSerializerV8ValueSerializerWriteHeader(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueSerializerWriteValue(thisRef: MutPtr, context: Local<Context>, value: Local<Value>): MaybeBool =
    null as MaybeBool

public actual fun v8ValueSerializerWriteUint32(thisRef: MutPtr, value: UInt) {
    v8ValueSerializerV8ValueSerializerWriteUint32(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ValueSerializerWriteUint64(thisRef: MutPtr, value: ULong) {
    v8ValueSerializerV8ValueSerializerWriteUint64(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ValueSerializerWriteDouble(thisRef: MutPtr, value: Double) {
    v8ValueSerializerV8ValueSerializerWriteDouble(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8ValueSerializerWriteRawBytes(thisRef: MutPtr, source: ConstPtr, length: ULong) {
    v8ValueSerializerV8ValueSerializerWriteRawBytes(thisRef.rawAddress.toCPointer<ByteVar>(), source.rawAddress.toCPointer<ByteVar>(), length)
}

public actual fun v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: MutPtr, mode: Boolean) {
    v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef.rawAddress.toCPointer<ByteVar>(), mode)
}
