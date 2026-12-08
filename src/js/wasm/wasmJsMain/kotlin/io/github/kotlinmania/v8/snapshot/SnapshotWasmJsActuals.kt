@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.snapshot

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initSnapshotNapiAddon(): Boolean

private val snapshotNapiAvailable: Boolean = initSnapshotNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorConstruct(p0, p1)")
private external fun wasmV8SnapshotV8SnapshotCreatorConstruct(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorDestruct(p0)")
private external fun wasmV8SnapshotV8SnapshotCreatorDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorGetIsolate(p0)")
private external fun wasmV8SnapshotV8SnapshotCreatorGetIsolate(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorSetDefaultContext(p0, p1)")
private external fun wasmV8SnapshotV8SnapshotCreatorSetDefaultContext(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorAddContext(p0, p1)")
private external fun wasmV8SnapshotV8SnapshotCreatorAddContext(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorAddDataToIsolate(p0, p1)")
private external fun wasmV8SnapshotV8SnapshotCreatorAddDataToIsolate(p0: String, p1: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8SnapshotV8SnapshotCreatorAddDataToContext(p0, p1, p2)")
private external fun wasmV8SnapshotV8SnapshotCreatorAddDataToContext(p0: String, p1: String, p2: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8SnapshotV8StartupDataCanBeRehashed(p0)")
private external fun wasmV8SnapshotV8StartupDataCanBeRehashed(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8SnapshotV8StartupDataIsValid(p0)")
private external fun wasmV8SnapshotV8StartupDataIsValid(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8SnapshotV8StartupDataDataDelete(p0)")
private external fun wasmV8SnapshotV8StartupDataDataDelete(p0: String)

public actual fun v8SnapshotCreatorConstruct(buf: MutPtr, params: ConstPtr) {
    if (snapshotNapiAvailable) {
        wasmV8SnapshotV8SnapshotCreatorConstruct(buf.rawAddress.toString(), params.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SnapshotCreatorDestruct(thisRef: MutPtr) {
    if (snapshotNapiAvailable) {
        wasmV8SnapshotV8SnapshotCreatorDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SnapshotCreatorGetIsolate(thisRef: ConstPtr): MutPtr =
    if (snapshotNapiAvailable) MutPtr(wasmV8SnapshotV8SnapshotCreatorGetIsolate(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorCreateBlob(thisRef: MutPtr, functionCodeHandling: FunctionCodeHandling): RawStartupData =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorSetDefaultContext(thisRef: MutPtr, context: ConstPtr) {
    if (snapshotNapiAvailable) {
        wasmV8SnapshotV8SnapshotCreatorSetDefaultContext(thisRef.rawAddress.toString(), context.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SnapshotCreatorAddContext(thisRef: MutPtr, context: ConstPtr): ULong =
    if (snapshotNapiAvailable) wasmV8SnapshotV8SnapshotCreatorAddContext(thisRef.rawAddress.toString(), context.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorAddDataToIsolate(thisRef: MutPtr, data: ConstPtr): ULong =
    if (snapshotNapiAvailable) wasmV8SnapshotV8SnapshotCreatorAddDataToIsolate(thisRef.rawAddress.toString(), data.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorAddDataToContext(thisRef: MutPtr, context: ConstPtr, data: ConstPtr): ULong =
    if (snapshotNapiAvailable) wasmV8SnapshotV8SnapshotCreatorAddDataToContext(thisRef.rawAddress.toString(), context.rawAddress.toString(), data.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StartupDataCanBeRehashed(thisRef: ConstPtr): Boolean =
    if (snapshotNapiAvailable) wasmV8SnapshotV8StartupDataCanBeRehashed(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StartupDataIsValid(thisRef: ConstPtr): Boolean =
    if (snapshotNapiAvailable) wasmV8SnapshotV8StartupDataIsValid(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StartupDataDataDelete(thisRef: ConstPtr) {
    if (snapshotNapiAvailable) {
        wasmV8SnapshotV8StartupDataDataDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
