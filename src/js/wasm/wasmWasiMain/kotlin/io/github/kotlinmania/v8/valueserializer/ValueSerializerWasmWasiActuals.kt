@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.valueserializer

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.ArrayBuffer
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.MaybeBool

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ValueSerializerDelegateConstruct(buf: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerDelegateConstruct")
}

public actual fun v8ValueSerializerConstruct(buf: MutPtr, isolate: MutPtr, delegate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerConstruct")
}

public actual fun v8ValueSerializerDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerDestruct")
}

public actual fun v8ValueSerializerRelease(thisRef: MutPtr, ptr: MutPtr, size: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerRelease")
}

public actual fun v8ValueSerializerTransferArrayBuffer(thisRef: MutPtr, transferId: UInt, arrayBuffer: Local<ArrayBuffer>) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerTransferArrayBuffer")
}

public actual fun v8ValueSerializerWriteHeader(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerWriteHeader")
}

public actual fun v8ValueSerializerWriteValue(thisRef: MutPtr, context: Local<Context>, value: Local<Value>): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerWriteValue")

public actual fun v8ValueSerializerWriteUint32(thisRef: MutPtr, value: UInt) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerWriteUint32")
}

public actual fun v8ValueSerializerWriteUint64(thisRef: MutPtr, value: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerWriteUint64")
}

public actual fun v8ValueSerializerWriteDouble(thisRef: MutPtr, value: Double) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerWriteDouble")
}

public actual fun v8ValueSerializerWriteRawBytes(thisRef: MutPtr, source: ConstPtr, length: ULong) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerWriteRawBytes")
}

public actual fun v8ValueSerializerSetTreatArrayBufferViewsAsHostObjects(thisRef: MutPtr, mode: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ValueSerializerV8ValueSerializerSetTreatArrayBufferViewsAsHostObjects")
}
