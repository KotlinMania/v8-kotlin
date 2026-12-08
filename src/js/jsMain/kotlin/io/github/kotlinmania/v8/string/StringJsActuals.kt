@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.string

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SizeT

private val stringNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8StringEmpty(isolate: MutPtr): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringEmpty(isolate.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewFromUtf8(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewFromUtf8(isolate.rawAddress.toString(), data.rawAddress.toString(), newType.toInt(), length) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewFromOneByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewFromOneByte(isolate.rawAddress.toString(), data.rawAddress.toString(), newType.toInt(), length) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewFromTwoByte(isolate: MutPtr, data: ConstPtr, newType: NewStringType, length: Int): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewFromTwoByte(isolate.rawAddress.toString(), data.rawAddress.toString(), newType.toInt(), length) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringLength(thisRef: ConstPtr): Int =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringLength(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringUtf8Length(thisRef: ConstPtr, isolate: MutPtr): Int =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringUtf8Length(thisRef.rawAddress.toString(), isolate.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringWriteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    if (stringNapiAddon != null) {
        stringNapiAddon.v8StringV8StringWriteV2(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), offset.toInt(), length.toInt(), buffer.rawAddress.toString(), flags)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringWriteOneByteV2(thisRef: ConstPtr, isolate: MutPtr, offset: UInt, length: UInt, buffer: MutPtr, flags: Int) {
    if (stringNapiAddon != null) {
        stringNapiAddon.v8StringV8StringWriteOneByteV2(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), offset.toInt(), length.toInt(), buffer.rawAddress.toString(), flags)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringWriteUtf8V2(thisRef: ConstPtr, isolate: MutPtr, buffer: MutPtr, capacity: SizeT, flags: Int, processedCharactersReturn: MutPtr): Int =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringWriteUtf8V2(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), buffer.rawAddress.toString(), capacity.toLong().toString(), flags, processedCharactersReturn.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringGetExternalStringResource(thisRef: ConstPtr): MutPtr =
    if (stringNapiAddon != null) MutPtr((stringNapiAddon.v8StringV8StringGetExternalStringResource(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringGetExternalStringResourceBase(thisRef: ConstPtr, encoding: MutPtr): MutPtr =
    if (stringNapiAddon != null) MutPtr((stringNapiAddon.v8StringV8StringGetExternalStringResourceBase(thisRef.rawAddress.toString(), encoding.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalOneByteConst(isolate: MutPtr, onebyteConst: ConstPtr): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewExternalOneByteConst(isolate.rawAddress.toString(), onebyteConst.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalOneByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewExternalOneByteStatic(isolate.rawAddress.toString(), buffer.rawAddress.toString(), length) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalOneByte(isolate: MutPtr, buffer: MutPtr, length: SizeT, free: V8StringNewExternalOneByteFreeCallback): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewExternalOneByte(isolate.rawAddress.toString(), buffer.rawAddress.toString(), length.toLong().toString(), 0L.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringNewExternalTwoByteStatic(isolate: MutPtr, buffer: ConstPtr, length: Int): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringNewExternalTwoByteStatic(isolate.rawAddress.toString(), buffer.rawAddress.toString(), length) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsExternal(thisRef: ConstPtr): Boolean =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringIsExternal(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsExternalOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringIsExternalOneByte(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsExternalTwoByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringIsExternalTwoByte(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringIsOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringIsOneByte(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringContainsOnlyOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringContainsOnlyOneByte(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExternalOneByteStringResourceData(thisRef: ConstPtr): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8ExternalOneByteStringResourceData(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ExternalOneByteStringResourceLength(thisRef: ConstPtr): SizeT =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8ExternalOneByteStringResourceLength(thisRef.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringValueViewConstruct(buf: MutPtr, isolate: MutPtr, string: ConstPtr) {
    if (stringNapiAddon != null) {
        stringNapiAddon.v8StringV8StringValueViewConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString(), string.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringValueViewDestruct(thisRef: MutPtr) {
    if (stringNapiAddon != null) {
        stringNapiAddon.v8StringV8StringValueViewDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8StringValueViewIsOneByte(thisRef: ConstPtr): Boolean =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringValueViewIsOneByte(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringValueViewData(thisRef: ConstPtr): ConstPtr =
    if (stringNapiAddon != null) ConstPtr((stringNapiAddon.v8StringV8StringValueViewData(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StringValueViewLength(thisRef: ConstPtr): Int =
    if (stringNapiAddon != null) (stringNapiAddon.v8StringV8StringValueViewLength(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")
