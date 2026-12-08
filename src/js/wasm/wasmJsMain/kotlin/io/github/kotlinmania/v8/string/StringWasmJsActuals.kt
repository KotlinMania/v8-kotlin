@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.string

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SizeT

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initStringNapiAddon(): Boolean

private val stringNapiAvailable: Boolean = initStringNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringEmpty(p0)")
private external fun wasmV8StringV8StringEmpty(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8StringV8StringNewFromUtf8(p0, p1, p2, p3)")
private external fun wasmV8StringV8StringNewFromUtf8(p0: kotlin.String, p1: kotlin.String, p2: Int, p3: Int): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8StringV8StringNewFromOneByte(p0, p1, p2, p3)")
private external fun wasmV8StringV8StringNewFromOneByte(p0: kotlin.String, p1: kotlin.String, p2: Int, p3: Int): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8StringV8StringNewFromTwoByte(p0, p1, p2, p3)")
private external fun wasmV8StringV8StringNewFromTwoByte(p0: kotlin.String, p1: kotlin.String, p2: Int, p3: Int): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringLength(p0)")
private external fun wasmV8StringV8StringLength(p0: kotlin.String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8StringV8StringUtf8Length(p0, p1)")
private external fun wasmV8StringV8StringUtf8Length(p0: kotlin.String, p1: kotlin.String): Int

@JsFun("(p0, p1, p2, p3, p4, p5) => globalThis.__km_napi_v8.v8StringV8StringWriteV2(p0, p1, p2, p3, p4, p5)")
private external fun wasmV8StringV8StringWriteV2(p0: kotlin.String, p1: kotlin.String, p2: Int, p3: Int, p4: kotlin.String, p5: Int)

@JsFun("(p0, p1, p2, p3, p4, p5) => globalThis.__km_napi_v8.v8StringV8StringWriteOneByteV2(p0, p1, p2, p3, p4, p5)")
private external fun wasmV8StringV8StringWriteOneByteV2(p0: kotlin.String, p1: kotlin.String, p2: Int, p3: Int, p4: kotlin.String, p5: Int)

@JsFun("(p0, p1, p2, p3, p4, p5) => globalThis.__km_napi_v8.v8StringV8StringWriteUtf8V2(p0, p1, p2, p3, p4, p5)")
private external fun wasmV8StringV8StringWriteUtf8V2(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String, p4: Int, p5: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringGetExternalStringResource(p0)")
private external fun wasmV8StringV8StringGetExternalStringResource(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8StringV8StringGetExternalStringResourceBase(p0, p1)")
private external fun wasmV8StringV8StringGetExternalStringResourceBase(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8StringV8StringNewExternalOneByteConst(p0, p1)")
private external fun wasmV8StringV8StringNewExternalOneByteConst(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8StringV8StringNewExternalOneByteStatic(p0, p1, p2)")
private external fun wasmV8StringV8StringNewExternalOneByteStatic(p0: kotlin.String, p1: kotlin.String, p2: Int): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8StringV8StringNewExternalOneByte(p0, p1, p2, p3)")
private external fun wasmV8StringV8StringNewExternalOneByte(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8StringV8StringNewExternalTwoByteStatic(p0, p1, p2)")
private external fun wasmV8StringV8StringNewExternalTwoByteStatic(p0: kotlin.String, p1: kotlin.String, p2: Int): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringIsExternal(p0)")
private external fun wasmV8StringV8StringIsExternal(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringIsExternalOneByte(p0)")
private external fun wasmV8StringV8StringIsExternalOneByte(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringIsExternalTwoByte(p0)")
private external fun wasmV8StringV8StringIsExternalTwoByte(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringIsOneByte(p0)")
private external fun wasmV8StringV8StringIsOneByte(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringContainsOnlyOneByte(p0)")
private external fun wasmV8StringV8StringContainsOnlyOneByte(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8ExternalOneByteStringResourceData(p0)")
private external fun wasmV8StringV8ExternalOneByteStringResourceData(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8ExternalOneByteStringResourceLength(p0)")
private external fun wasmV8StringV8ExternalOneByteStringResourceLength(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8StringV8StringValueViewConstruct(p0, p1, p2)")
private external fun wasmV8StringV8StringValueViewConstruct(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringValueViewDestruct(p0)")
private external fun wasmV8StringV8StringValueViewDestruct(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringValueViewIsOneByte(p0)")
private external fun wasmV8StringV8StringValueViewIsOneByte(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringValueViewData(p0)")
private external fun wasmV8StringV8StringValueViewData(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8StringV8StringValueViewLength(p0)")
private external fun wasmV8StringV8StringValueViewLength(p0: kotlin.String): Int

public actual fun v8StringEmpty(isolate: MutPtr): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringEmpty(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewFromUtf8(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewFromUtf8(isolate.rawAddress.toString(), data.rawAddress.toString(), newType.toInt(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewFromOneByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewFromOneByte(isolate.rawAddress.toString(), data.rawAddress.toString(), newType.toInt(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewFromTwoByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewFromTwoByte(isolate.rawAddress.toString(), data.rawAddress.toString(), newType.toInt(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringLength(thisRef: ConstPtr): Int =
    if (stringNapiAvailable) wasmV8StringV8StringLength(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringUtf8Length(thisRef: ConstPtr, isolate: MutPtr): Int =
    if (stringNapiAvailable) wasmV8StringV8StringUtf8Length(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringWriteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    if (stringNapiAvailable) {
        wasmV8StringV8StringWriteV2(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), offset.toInt(), length.toInt(), buffer.rawAddress.toString(), flags)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringWriteOneByteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    if (stringNapiAvailable) {
        wasmV8StringV8StringWriteOneByteV2(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), offset.toInt(), length.toInt(), buffer.rawAddress.toString(), flags)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringWriteUtf8V2(thisRef: ConstPtr, isolate: MutPtr, buffer: MutPtr, capacity: SizeT, flags: Int, processedCharactersReturn: MutPtr): Int =
    if (stringNapiAvailable) wasmV8StringV8StringWriteUtf8V2(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), buffer.rawAddress.toString(), capacity.toLong().toString(), flags, processedCharactersReturn.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringGetExternalStringResource(thisRef: ConstPtr): MutPtr =
    if (stringNapiAvailable) MutPtr(wasmV8StringV8StringGetExternalStringResource(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringGetExternalStringResourceBase(thisRef: ConstPtr, encoding: MutPtr): MutPtr =
    if (stringNapiAvailable) MutPtr(wasmV8StringV8StringGetExternalStringResourceBase(thisRef.rawAddress.toString(), encoding.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalOneByteConst(isolate: MutPtr, onebyteConst: ConstPtr): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewExternalOneByteConst(isolate.rawAddress.toString(), onebyteConst.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalOneByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewExternalOneByteStatic(isolate.rawAddress.toString(), buffer.rawAddress.toString(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalOneByte(isolate: MutPtr, buffer: MutPtr, length: SizeT, free: V8StringNewExternalOneByteFreeCallback): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewExternalOneByte(isolate.rawAddress.toString(), buffer.rawAddress.toString(), length.toLong().toString(), 0L.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalTwoByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringNewExternalTwoByteStatic(isolate.rawAddress.toString(), buffer.rawAddress.toString(), length).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsExternal(thisRef: ConstPtr): Boolean =
    if (stringNapiAvailable) wasmV8StringV8StringIsExternal(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsExternalOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAvailable) wasmV8StringV8StringIsExternalOneByte(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsExternalTwoByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAvailable) wasmV8StringV8StringIsExternalTwoByte(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAvailable) wasmV8StringV8StringIsOneByte(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringContainsOnlyOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAvailable) wasmV8StringV8StringContainsOnlyOneByte(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExternalOneByteStringResourceData(thisRef: ConstPtr): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8ExternalOneByteStringResourceData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExternalOneByteStringResourceLength(thisRef: ConstPtr): SizeT =
    if (stringNapiAvailable) wasmV8StringV8ExternalOneByteStringResourceLength(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringValueViewConstruct(buf: MutPtr, isolate: MutPtr, string: ConstPtr) {
    if (stringNapiAvailable) {
        wasmV8StringV8StringValueViewConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString(), string.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringValueViewDestruct(thisRef: MutPtr) {
    if (stringNapiAvailable) {
        wasmV8StringV8StringValueViewDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringValueViewIsOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAvailable) wasmV8StringV8StringValueViewIsOneByte(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringValueViewData(thisRef: ConstPtr): ConstPtr =
    if (stringNapiAvailable) ConstPtr(wasmV8StringV8StringValueViewData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringValueViewLength(thisRef: ConstPtr): Int =
    if (stringNapiAvailable) wasmV8StringV8StringValueViewLength(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")
