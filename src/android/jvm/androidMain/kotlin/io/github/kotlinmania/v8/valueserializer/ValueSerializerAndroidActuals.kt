@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valueserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

private object ValueSerializerJniBridge {
    init {
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerDelegateConstruct(buf: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerConstruct(buf: Long, isolate: Long, delegate: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerDestruct(thisRef: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerRelease(thisRef: Long, ptr: Long, size: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteHeader(thisRef: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteUint32(thisRef: Long, value: Int)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteUint64(thisRef: Long, value: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteDouble(thisRef: Long, value: Double)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerWriteRawBytes(thisRef: Long, source: Long, length: Long)

    @JvmStatic
    external fun v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: Long, mode: Boolean)
}

public actual fun v8ValueSerializerDelegateConstruct(buf: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerDelegateConstruct(buf.rawAddress)
}

public actual fun v8ValueSerializerConstruct(buf: MutPtr, isolate: MutPtr, delegate: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerConstruct(buf.rawAddress, isolate.rawAddress, delegate.rawAddress)
}

public actual fun v8ValueSerializerDestruct(thisRef: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerDestruct(thisRef.rawAddress)
}

public actual fun v8ValueSerializerRelease(thisRef: MutPtr, ptr: MutPtr, size: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerRelease(thisRef.rawAddress, ptr.rawAddress, size.rawAddress)
}

public actual fun v8ValueSerializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
}

public actual fun v8ValueSerializerWriteHeader(thisRef: MutPtr) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteHeader(thisRef.rawAddress)
}

public actual fun v8ValueSerializerWriteValue(thisRef: MutPtr, context: Local<Context>, value: Local<Value>): MaybeBool =
    null as MaybeBool

public actual fun v8ValueSerializerWriteUint32(thisRef: MutPtr, value: UInt) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteUint32(thisRef.rawAddress, value.toInt())
}

public actual fun v8ValueSerializerWriteUint64(thisRef: MutPtr, value: ULong) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteUint64(thisRef.rawAddress, value.toLong())
}

public actual fun v8ValueSerializerWriteDouble(thisRef: MutPtr, value: Double) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteDouble(thisRef.rawAddress, value)
}

public actual fun v8ValueSerializerWriteRawBytes(thisRef: MutPtr, source: ConstPtr, length: ULong) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerWriteRawBytes(thisRef.rawAddress, source.rawAddress, length.toLong())
}

public actual fun v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: MutPtr, mode: Boolean) {
    ValueSerializerJniBridge.v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef.rawAddress, mode)
}
