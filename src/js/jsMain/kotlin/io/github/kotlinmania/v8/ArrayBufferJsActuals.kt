@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr

private val arrayBufferNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ArrayBufferAllocatorNewDefaultAllocator(): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferAllocatorNewDefaultAllocator() as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferAllocatorDelete(thisRef: MutPtr) {
    if (arrayBufferNapiAddon != null) {
        arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferAllocatorDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ArrayBufferNewWithByteLength(isolate: MutPtr, byteLength: ULong): ConstPtr =
    if (arrayBufferNapiAddon != null) ConstPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferNewWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferNewWithBackingStore(isolate: MutPtr, backingStore: ConstPtr): ConstPtr =
    if (arrayBufferNapiAddon != null) ConstPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferNewWithBackingStore(isolate.rawAddress.toString(), backingStore.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferDetach(thisRef: ConstPtr, key: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferSetDetachKey(thisRef: ConstPtr, key: ConstPtr) {
    if (arrayBufferNapiAddon != null) {
        arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferSetDetachKey(thisRef.rawAddress.toString(), key.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ArrayBufferData(thisRef: ConstPtr): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferData(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferIsDetachable(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferIsDetachable(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferWasDetached(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferWasDetached(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferByteLength(thisRef: ConstPtr): ULong =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferByteLength(thisRef.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferGetBackingStore(thisRef: ConstPtr): SharedRef<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferNewBackingStoreWithByteLength(isolate: MutPtr, byteLength: ULong): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferNewBackingStoreWithByteLength(isolate.rawAddress.toString(), byteLength.toLong().toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferNewBackingStoreWithData(data: MutPtr, byteLength: ULong, deleter: BackingStoreDeleterCallback, deleterData: MutPtr): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferNewBackingStoreWithData(data.rawAddress.toString(), byteLength.toLong().toString(), 0L.toString(), deleterData.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreData(thisRef: ConstPtr): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferV8BackingStoreData(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreByteLength(thisRef: ConstPtr): ULong =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferV8BackingStoreByteLength(thisRef.rawAddress.toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreIsShared(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferV8BackingStoreIsShared(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreIsResizableByUserJavaScript(thisRef: ConstPtr): Boolean =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferV8BackingStoreIsResizableByUserJavaScript(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8BackingStoreDelete(thisRef: MutPtr) {
    if (arrayBufferNapiAddon != null) {
        arrayBufferNapiAddon.v8ArrayBufferV8BackingStoreDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8DataViewNew(arraybuffer: ConstPtr, byteOffset: ULong, length: ULong): ConstPtr =
    if (arrayBufferNapiAddon != null) ConstPtr((arrayBufferNapiAddon.v8ArrayBufferV8DataViewNew(arraybuffer.rawAddress.toString(), byteOffset.toLong().toString(), length.toLong().toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreCopy(ptr: ConstPtr): SharedPtrBase<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreConvertStdUniquePtr(uniquePtr: UniquePtr<BackingStore>): SharedPtrBase<BackingStore> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreGet(ptr: ConstPtr): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferStdSharedPtrV8BackingStoreGet(ptr.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8BackingStoreReset(ptr: MutPtr) {
    if (arrayBufferNapiAddon != null) {
        arrayBufferNapiAddon.v8ArrayBufferStdSharedPtrV8BackingStoreReset(ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8BackingStoreUseCount(ptr: ConstPtr): Long =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferStdSharedPtrV8BackingStoreUseCount(ptr.rawAddress.toString()) as kotlin.String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorCopy(ptr: ConstPtr): SharedPtrBase<Allocator> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorConvertStdUniquePtr(uniquePtr: UniquePtr<Allocator>): SharedPtrBase<Allocator> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorGet(ptr: ConstPtr): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorGet(ptr.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8ArrayBufferAllocatorReset(ptr: MutPtr) {
    if (arrayBufferNapiAddon != null) {
        arrayBufferNapiAddon.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorReset(ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8ArrayBufferAllocatorUseCount(ptr: ConstPtr): Long =
    if (arrayBufferNapiAddon != null) (arrayBufferNapiAddon.v8ArrayBufferStdSharedPtrV8ArrayBufferAllocatorUseCount(ptr.rawAddress.toString()) as kotlin.String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ArrayBufferAllocatorNewRustAllocator(handle: ConstPtr, vtable: ConstPtr): MutPtr =
    if (arrayBufferNapiAddon != null) MutPtr((arrayBufferNapiAddon.v8ArrayBufferV8ArrayBufferAllocatorNewRustAllocator(handle.rawAddress.toString(), vtable.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
