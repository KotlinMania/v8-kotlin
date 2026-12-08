@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initArrayBufferNapiAddon(): Boolean

private val arrayBufferNapiAvailable: Boolean = initArrayBufferNapiAddon()

@JsFun("() => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator()")
private external fun wasmV8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator(): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferAllocatorDelete(p0)")
private external fun wasmV8ArrayBufferV8ArrayBufferAllocatorDelete(p0: kotlin.String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferNewWithByteLength(p0, p1)")
private external fun wasmV8ArrayBufferV8ArrayBufferNewWithByteLength(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferNewWithBackingStore(p0, p1)")
private external fun wasmV8ArrayBufferV8ArrayBufferNewWithBackingStore(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferSetDetachKey(p0, p1)")
private external fun wasmV8ArrayBufferV8ArrayBufferSetDetachKey(p0: kotlin.String, p1: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferData(p0)")
private external fun wasmV8ArrayBufferV8ArrayBufferData(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferIsDetachable(p0)")
private external fun wasmV8ArrayBufferV8ArrayBufferIsDetachable(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferWasDetached(p0)")
private external fun wasmV8ArrayBufferV8ArrayBufferWasDetached(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferByteLength(p0)")
private external fun wasmV8ArrayBufferV8ArrayBufferByteLength(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(p0, p1)")
private external fun wasmV8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferNewBackingStoreWithData(p0, p1, p2, p3)")
private external fun wasmV8ArrayBufferV8ArrayBufferNewBackingStoreWithData(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8BackingStoreData(p0)")
private external fun wasmV8ArrayBufferV8BackingStoreData(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8BackingStoreByteLength(p0)")
private external fun wasmV8ArrayBufferV8BackingStoreByteLength(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8BackingStoreIsShared(p0)")
private external fun wasmV8ArrayBufferV8BackingStoreIsShared(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(p0)")
private external fun wasmV8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferV8BackingStoreDelete(p0)")
private external fun wasmV8ArrayBufferV8BackingStoreDelete(p0: kotlin.String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ArrayBufferV8DataViewNew(p0, p1, p2)")
private external fun wasmV8ArrayBufferV8DataViewNew(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferStdSharedPtrV8BackingStoreGet(p0)")
private external fun wasmV8ArrayBufferStdSharedPtrV8BackingStoreGet(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferStdSharedPtrV8BackingStoreReset(p0)")
private external fun wasmV8ArrayBufferStdSharedPtrV8BackingStoreReset(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferStdSharedPtrV8BackingStoreUseCount(p0)")
private external fun wasmV8ArrayBufferStdSharedPtrV8BackingStoreUseCount(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(p0)")
private external fun wasmV8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(p0)")
private external fun wasmV8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(p0: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(p0)")
private external fun wasmV8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(p0, p1)")
private external fun wasmV8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(p0: kotlin.String, p1: kotlin.String): kotlin.String

public actual fun v8ArrayBufferAllocatorNewDefaultAllocator(): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferAllocatorDelete(thisRef: MutPtr) {
    if (arrayBufferNapiAvailable) {
        wasmV8ArrayBufferV8ArrayBufferAllocatorDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    if (arrayBufferNapiAvailable) ConstPtr(wasmV8ArrayBufferV8ArrayBufferNewWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    if (arrayBufferNapiAvailable) ConstPtr(wasmV8ArrayBufferV8ArrayBufferNewWithBackingStore(isolate.rawAddress.toString(), backingStore.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferDetach(thisRef: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferSetDetachKey(thisRef: ConstPtr, key: ConstPtr) {
    if (arrayBufferNapiAvailable) {
        wasmV8ArrayBufferV8ArrayBufferSetDetachKey(thisRef.rawAddress.toString(), key.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ArrayBufferData(thisRef: ConstPtr): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferV8ArrayBufferData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferIsDetachable(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferV8ArrayBufferIsDetachable(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferWasDetached(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferV8ArrayBufferWasDetached(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferByteLength(thisRef: ConstPtr): ULong =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferV8ArrayBufferByteLength(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferV8ArrayBufferNewBackingStoreWithData(data.rawAddress.toString(), byteLength.toLong().toString(), 0L.toString(), deleterData.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreData(thisRef: ConstPtr): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferV8BackingStoreData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreByteLength(thisRef: ConstPtr): ULong =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferV8BackingStoreByteLength(thisRef.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreIsShared(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferV8BackingStoreIsShared(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreIsResizableByUserJavaScript(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreDelete(thisRef: MutPtr) {
    if (arrayBufferNapiAvailable) {
        wasmV8ArrayBufferV8BackingStoreDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8DataViewNew(arraybuffer: ConstPtr, byteOffset: ULong, length: ULong): ConstPtr =
    if (arrayBufferNapiAvailable) ConstPtr(wasmV8ArrayBufferV8DataViewNew(arraybuffer.rawAddress.toString(), byteOffset.toLong().toString(), length.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreCopy(ptr: ConstPtr): SharedPtrBase<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreGet(ptr: ConstPtr): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferStdSharedPtrV8BackingStoreGet(ptr.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreReset(ptr: MutPtr) {
    if (arrayBufferNapiAvailable) {
        wasmV8ArrayBufferStdSharedPtrV8BackingStoreReset(ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8BackingStoreUseCount(ptr: ConstPtr): Long =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferStdSharedPtrV8BackingStoreUseCount(ptr.rawAddress.toString()).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorCopy(ptr: ConstPtr): SharedPtrBase<Allocator> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorGet(ptr: ConstPtr): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(ptr.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorReset(ptr: MutPtr) {
    if (arrayBufferNapiAvailable) {
        wasmV8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: ConstPtr): Long =
    if (arrayBufferNapiAvailable) wasmV8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(ptr.rawAddress.toString()).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferAllocatorNewRustAllocator(handle: ConstPtr, vtable: ConstPtr): MutPtr =
    if (arrayBufferNapiAvailable) MutPtr(wasmV8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(handle.rawAddress.toString(), vtable.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
