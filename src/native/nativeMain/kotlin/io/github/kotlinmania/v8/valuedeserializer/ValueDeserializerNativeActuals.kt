@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.valuedeserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerConstruct
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerDelegateConstruct
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerDestruct
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerReadDouble
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerReadRawBytes
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerReadUint32
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerReadUint64
import io.github.kotlinmania.v8.valuedeserializer.cinterop.v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun v8ValueDeserializerDelegateConstruct(buf: MutPtr) {
    v8ValueDeserializerV8ValueDeserializerDelegateConstruct(buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueDeserializerConstruct(buf: MutPtr, isolate: MutPtr, data: ConstPtr, size: ULong, delegate: MutPtr) {
    v8ValueDeserializerV8ValueDeserializerConstruct(buf.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), size, delegate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueDeserializerDestruct(thisRef: MutPtr) {
    v8ValueDeserializerV8ValueDeserializerDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ValueDeserializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
}

public actual fun v8ValueDeserializerTransferSharedArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<SharedArrayBuffer>) {
}

public actual fun v8ValueDeserializerSetSupportsLegacyWireFormat(thisRef: MutPtr, supportsLegacyWireFormat: Boolean) {
    v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat(thisRef.rawAddress.toCPointer<ByteVar>(), supportsLegacyWireFormat)
}

public actual fun v8ValueDeserializerReadHeader(thisRef: MutPtr, context: Local<Context>): MaybeBool =
    null as MaybeBool

public actual fun v8ValueDeserializerReadValue(thisRef: MutPtr, context: Local<Context>): ConstPtr =
    ConstPtr(0L)

public actual fun v8ValueDeserializerReadUint32(thisRef: MutPtr, value: MutPtr): Boolean =
    v8ValueDeserializerV8ValueDeserializerReadUint32(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueDeserializerReadUint64(thisRef: MutPtr, value: MutPtr): Boolean =
    v8ValueDeserializerV8ValueDeserializerReadUint64(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueDeserializerReadDouble(thisRef: MutPtr, value: MutPtr): Boolean =
    v8ValueDeserializerV8ValueDeserializerReadDouble(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueDeserializerReadRawBytes(thisRef: MutPtr, length: ULong, data: MutPtr): Boolean =
    v8ValueDeserializerV8ValueDeserializerReadRawBytes(thisRef.rawAddress.toCPointer<ByteVar>(), length, data.rawAddress.toCPointer<ByteVar>())

public actual fun v8ValueDeserializerGetWireFormatVersion(thisRef: MutPtr): UInt =
    v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion(thisRef.rawAddress.toCPointer<ByteVar>())
