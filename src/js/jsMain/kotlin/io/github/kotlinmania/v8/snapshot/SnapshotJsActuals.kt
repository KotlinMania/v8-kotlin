@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.snapshot

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val snapshotNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8SnapshotCreatorConstruct(buf: MutPtr, params: ConstPtr) {
    if (snapshotNapiAddon != null) {
        snapshotNapiAddon.v8SnapshotV8SnapshotCreatorConstruct(buf.rawAddress.toString(), params.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SnapshotCreatorDestruct(thisRef: MutPtr) {
    if (snapshotNapiAddon != null) {
        snapshotNapiAddon.v8SnapshotV8SnapshotCreatorDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SnapshotCreatorGetIsolate(thisRef: ConstPtr): MutPtr =
    if (snapshotNapiAddon != null) MutPtr((snapshotNapiAddon.v8SnapshotV8SnapshotCreatorGetIsolate(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorCreateBlob(thisRef: MutPtr, functionCodeHandling: FunctionCodeHandling): RawStartupData =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorSetDefaultContext(thisRef: MutPtr, context: ConstPtr) {
    if (snapshotNapiAddon != null) {
        snapshotNapiAddon.v8SnapshotV8SnapshotCreatorSetDefaultContext(thisRef.rawAddress.toString(), context.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8SnapshotCreatorAddContext(thisRef: MutPtr, context: ConstPtr): ULong =
    if (snapshotNapiAddon != null) (snapshotNapiAddon.v8SnapshotV8SnapshotCreatorAddContext(thisRef.rawAddress.toString(), context.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorAddDataToIsolate(thisRef: MutPtr, data: ConstPtr): ULong =
    if (snapshotNapiAddon != null) (snapshotNapiAddon.v8SnapshotV8SnapshotCreatorAddDataToIsolate(thisRef.rawAddress.toString(), data.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8SnapshotCreatorAddDataToContext(thisRef: MutPtr, context: ConstPtr, data: ConstPtr): ULong =
    if (snapshotNapiAddon != null) (snapshotNapiAddon.v8SnapshotV8SnapshotCreatorAddDataToContext(thisRef.rawAddress.toString(), context.rawAddress.toString(), data.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StartupDataCanBeRehashed(thisRef: ConstPtr): Boolean =
    if (snapshotNapiAddon != null) (snapshotNapiAddon.v8SnapshotV8StartupDataCanBeRehashed(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StartupDataIsValid(thisRef: ConstPtr): Boolean =
    if (snapshotNapiAddon != null) (snapshotNapiAddon.v8SnapshotV8StartupDataIsValid(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8StartupDataDataDelete(thisRef: ConstPtr) {
    if (snapshotNapiAddon != null) {
        snapshotNapiAddon.v8SnapshotV8StartupDataDataDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
