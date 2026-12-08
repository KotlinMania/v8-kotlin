@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.string

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.string.cinterop.v8StringV8ExternalOneByteStringResourceData
import io.github.kotlinmania.v8.string.cinterop.v8StringV8ExternalOneByteStringResourceLength
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringContainsOnlyOneByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringEmpty
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringGetExternalStringResource
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringGetExternalStringResourceBase
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringIsExternal
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringIsExternalOneByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringIsExternalTwoByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringIsOneByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringLength
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewExternalOneByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewExternalOneByteConst
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewExternalOneByteStatic
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewExternalTwoByteStatic
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewFromOneByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewFromTwoByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringNewFromUtf8
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringUtf8Length
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringValueViewConstruct
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringValueViewData
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringValueViewDestruct
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringValueViewIsOneByte
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringValueViewLength
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringWriteOneByteV2
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringWriteUtf8V2
import io.github.kotlinmania.v8.string.cinterop.v8StringV8StringWriteV2
import io.github.kotlinmania.v8.support.SizeT
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8StringEmpty(isolate: MutPtr): ConstPtr =
    ConstPtr(v8StringV8StringEmpty(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StringNewFromUtf8(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    ConstPtr(v8StringV8StringNewFromUtf8(isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), newType.toInt(), length)?.toLong() ?: 0L)

public actual fun v8StringNewFromOneByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    ConstPtr(v8StringV8StringNewFromOneByte(isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), newType.toInt(), length)?.toLong() ?: 0L)

public actual fun v8StringNewFromTwoByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    ConstPtr(v8StringV8StringNewFromTwoByte(isolate.rawAddress.toCPointer<ByteVar>(), data.rawAddress.toCPointer<ByteVar>(), newType.toInt(), length)?.toLong() ?: 0L)

public actual fun v8StringLength(thisRef: ConstPtr): Int =
    v8StringV8StringLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringUtf8Length(thisRef: ConstPtr, isolate: MutPtr): Int =
    v8StringV8StringUtf8Length(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringWriteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    v8StringV8StringWriteV2(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), offset, length, buffer.rawAddress.toCPointer<ByteVar>(), flags)
}

public actual fun v8StringWriteOneByteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    v8StringV8StringWriteOneByteV2(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), offset, length, buffer.rawAddress.toCPointer<ByteVar>(), flags)
}

public actual fun v8StringWriteUtf8V2(thisRef: ConstPtr, isolate: MutPtr, buffer: MutPtr, capacity: SizeT, flags: Int, processedCharactersReturn: MutPtr): Int =
    v8StringV8StringWriteUtf8V2(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), capacity, flags, processedCharactersReturn.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringGetExternalStringResource(thisRef: ConstPtr): MutPtr =
    MutPtr(v8StringV8StringGetExternalStringResource(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StringGetExternalStringResourceBase(thisRef: ConstPtr, encoding: MutPtr): MutPtr =
    MutPtr(v8StringV8StringGetExternalStringResourceBase(thisRef.rawAddress.toCPointer<ByteVar>(), encoding.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StringNewExternalOneByteConst(isolate: MutPtr, onebyteConst: ConstPtr): ConstPtr =
    ConstPtr(v8StringV8StringNewExternalOneByteConst(isolate.rawAddress.toCPointer<ByteVar>(), onebyteConst.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StringNewExternalOneByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    ConstPtr(v8StringV8StringNewExternalOneByteStatic(isolate.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8StringNewExternalOneByte(isolate: MutPtr, buffer: MutPtr, length: SizeT, free: V8StringNewExternalOneByteFreeCallback): ConstPtr =
    ConstPtr(v8StringV8StringNewExternalOneByte(isolate.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), length, 0L.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StringNewExternalTwoByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    ConstPtr(v8StringV8StringNewExternalTwoByteStatic(isolate.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), length)?.toLong() ?: 0L)

public actual fun v8StringIsExternal(thisRef: ConstPtr): Boolean =
    v8StringV8StringIsExternal(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringIsExternalOneByte(thisRef: ConstPtr): Boolean =
    v8StringV8StringIsExternalOneByte(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringIsExternalTwoByte(thisRef: ConstPtr): Boolean =
    v8StringV8StringIsExternalTwoByte(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringIsOneByte(thisRef: ConstPtr): Boolean =
    v8StringV8StringIsOneByte(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringContainsOnlyOneByte(thisRef: ConstPtr): Boolean =
    v8StringV8StringContainsOnlyOneByte(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ExternalOneByteStringResourceData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8StringV8ExternalOneByteStringResourceData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ExternalOneByteStringResourceLength(thisRef: ConstPtr): SizeT =
    v8StringV8ExternalOneByteStringResourceLength(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringValueViewConstruct(buf: MutPtr, isolate: MutPtr, string: ConstPtr) {
    v8StringV8StringValueViewConstruct(buf.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), string.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8StringValueViewDestruct(thisRef: MutPtr) {
    v8StringV8StringValueViewDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8StringValueViewIsOneByte(thisRef: ConstPtr): Boolean =
    v8StringV8StringValueViewIsOneByte(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8StringValueViewData(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8StringV8StringValueViewData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8StringValueViewLength(thisRef: ConstPtr): Int =
    v8StringV8StringValueViewLength(thisRef.rawAddress.toCPointer<ByteVar>())
