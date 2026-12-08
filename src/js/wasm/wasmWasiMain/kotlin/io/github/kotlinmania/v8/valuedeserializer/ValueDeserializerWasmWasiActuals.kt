@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.valuedeserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.SharedArrayBuffer
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ValueDeserializerDelegateConstruct(buf: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerDelegateConstruct")
}

public actual fun v8ValueDeserializerConstruct(buf: MutPtr, isolate: MutPtr, data: ConstPtr, size: ULong, delegate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerConstruct")
}

public actual fun v8ValueDeserializerDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerDestruct")
}

public actual fun v8ValueDeserializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerTransferArrayBuffer")
}

public actual fun v8ValueDeserializerTransferSharedArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<SharedArrayBuffer>) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerTransferSharedArrayBuffer")
}

public actual fun v8ValueDeserializerSetSupportsLegacyWireFormat(thisRef: MutPtr, supportsLegacyWireFormat: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerSetSupportsLegacyWireFormat")
}

public actual fun v8ValueDeserializerReadHeader(thisRef: MutPtr, context: Local<Context>): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerReadHeader")

public actual fun v8ValueDeserializerReadValue(thisRef: MutPtr, context: Local<Context>): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerReadValue")

public actual fun v8ValueDeserializerReadUint32(thisRef: MutPtr, value: MutPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerReadUint32")

public actual fun v8ValueDeserializerReadUint64(thisRef: MutPtr, value: MutPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerReadUint64")

public actual fun v8ValueDeserializerReadDouble(thisRef: MutPtr, value: MutPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerReadDouble")

public actual fun v8ValueDeserializerReadRawBytes(thisRef: MutPtr, length: ULong, data: MutPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerReadRawBytes")

public actual fun v8ValueDeserializerGetWireFormatVersion(thisRef: MutPtr): UInt =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueDeserializerV8ValueDeserializerGetWireFormatVersion")
