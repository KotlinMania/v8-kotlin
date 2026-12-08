@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.microtask

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.isolate.MicrotasksPolicy

private val microtaskNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8MicrotaskQueueNew(isolate: MutPtr, policy: MicrotasksPolicy): MutPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MicrotaskQueueDestruct(queue: MutPtr) {
    if (microtaskNapiAddon != null) {
        microtaskNapiAddon.v8MicrotaskV8MicrotaskQueueDestruct(queue.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8MicrotaskQueuePerformCheckpoint(isolate: MutPtr, queue: ConstPtr) {
    if (microtaskNapiAddon != null) {
        microtaskNapiAddon.v8MicrotaskV8MicrotaskQueuePerformCheckpoint(isolate.rawAddress.toString(), queue.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8MicrotaskQueueIsRunningMicrotasks(queue: ConstPtr): Boolean =
    if (microtaskNapiAddon != null) (microtaskNapiAddon.v8MicrotaskV8MicrotaskQueueIsRunningMicrotasks(queue.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MicrotaskQueueGetMicrotasksScopeDepth(queue: ConstPtr): Int =
    if (microtaskNapiAddon != null) (microtaskNapiAddon.v8MicrotaskV8MicrotaskQueueGetMicrotasksScopeDepth(queue.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8MicrotaskQueueEnqueueMicrotask(isolate: MutPtr, queue: ConstPtr, microtask: ConstPtr) {
    if (microtaskNapiAddon != null) {
        microtaskNapiAddon.v8MicrotaskV8MicrotaskQueueEnqueueMicrotask(isolate.rawAddress.toString(), queue.rawAddress.toString(), microtask.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
