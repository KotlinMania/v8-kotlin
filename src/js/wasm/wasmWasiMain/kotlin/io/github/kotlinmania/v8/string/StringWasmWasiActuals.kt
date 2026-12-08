@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.string

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SizeT

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8StringEmpty(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringEmpty")

public actual fun v8StringNewFromUtf8(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewFromUtf8")

public actual fun v8StringNewFromOneByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewFromOneByte")

public actual fun v8StringNewFromTwoByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewFromTwoByte")

public actual fun v8StringLength(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringLength")

public actual fun v8StringUtf8Length(thisRef: ConstPtr, isolate: MutPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringUtf8Length")

public actual fun v8StringWriteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringWriteV2")
}

public actual fun v8StringWriteOneByteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringWriteOneByteV2")
}

public actual fun v8StringWriteUtf8V2(thisRef: ConstPtr, isolate: MutPtr, buffer: MutPtr, capacity: SizeT, flags: Int, processedCharactersReturn: MutPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringWriteUtf8V2")

public actual fun v8StringGetExternalStringResource(thisRef: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringGetExternalStringResource")

public actual fun v8StringGetExternalStringResourceBase(thisRef: ConstPtr, encoding: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringGetExternalStringResourceBase")

public actual fun v8StringNewExternalOneByteConst(isolate: MutPtr, onebyteConst: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewExternalOneByteConst")

public actual fun v8StringNewExternalOneByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewExternalOneByteStatic")

public actual fun v8StringNewExternalOneByte(isolate: MutPtr, buffer: MutPtr, length: SizeT, free: V8StringNewExternalOneByteFreeCallback): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewExternalOneByte")

public actual fun v8StringNewExternalTwoByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringNewExternalTwoByteStatic")

public actual fun v8StringIsExternal(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringIsExternal")

public actual fun v8StringIsExternalOneByte(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringIsExternalOneByte")

public actual fun v8StringIsExternalTwoByte(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringIsExternalTwoByte")

public actual fun v8StringIsOneByte(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringIsOneByte")

public actual fun v8StringContainsOnlyOneByte(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringContainsOnlyOneByte")

public actual fun v8ExternalOneByteStringResourceData(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8ExternalOneByteStringResourceData")

public actual fun v8ExternalOneByteStringResourceLength(thisRef: ConstPtr): SizeT =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8ExternalOneByteStringResourceLength")

public actual fun v8StringValueViewConstruct(buf: MutPtr, isolate: MutPtr, string: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringValueViewConstruct")
}

public actual fun v8StringValueViewDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringValueViewDestruct")
}

public actual fun v8StringValueViewIsOneByte(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringValueViewIsOneByte")

public actual fun v8StringValueViewData(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringValueViewData")

public actual fun v8StringValueViewLength(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8StringV8StringValueViewLength")
