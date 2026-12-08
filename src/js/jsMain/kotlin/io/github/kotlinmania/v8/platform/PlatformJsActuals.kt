@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.platform

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.UniquePtr

private val platformNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    if (platformNapiAddon != null) MutPtr((platformNapiAddon.v8PlatformV8PlatformNewDefaultPlatform(threadPoolSize, idleTaskSupport) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    if (platformNapiAddon != null) MutPtr((platformNapiAddon.v8PlatformV8PlatformNewUnprotectedDefaultPlatform(threadPoolSize, idleTaskSupport) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): MutPtr =
    if (platformNapiAddon != null) MutPtr((platformNapiAddon.v8PlatformV8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: MutPtr): MutPtr =
    if (platformNapiAddon != null) MutPtr((platformNapiAddon.v8PlatformV8PlatformNewCustomPlatform(threadPoolSize, idleTaskSupport, unprotected, context.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformDelete(thisRef: MutPtr) {
    if (platformNapiAddon != null) {
        platformNapiAddon.v8PlatformV8PlatformDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PlatformPumpMessageLoop(platform: MutPtr, isolate: MutPtr, waitForWork: Boolean): Boolean =
    if (platformNapiAddon != null) (platformNapiAddon.v8PlatformV8PlatformPumpMessageLoop(platform.rawAddress.toString(), isolate.rawAddress.toString(), waitForWork) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformRunIdleTasks(platform: MutPtr, isolate: MutPtr, idleTimeInSeconds: Double) {
    if (platformNapiAddon != null) {
        platformNapiAddon.v8PlatformV8PlatformRunIdleTasks(platform.rawAddress.toString(), isolate.rawAddress.toString(), idleTimeInSeconds)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PlatformNotifyIsolateShutdown(platform: MutPtr, isolate: MutPtr) {
    if (platformNapiAddon != null) {
        platformNapiAddon.v8PlatformV8PlatformNotifyIsolateShutdown(platform.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8PlatformGet(ptr: ConstPtr): MutPtr =
    if (platformNapiAddon != null) MutPtr((platformNapiAddon.v8PlatformStdSharedPtrV8PlatformGet(ptr.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8PlatformCopy(ptr: ConstPtr): SharedPtrBase<Platform> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8PlatformReset(ptr: MutPtr) {
    if (platformNapiAddon != null) {
        platformNapiAddon.v8PlatformStdSharedPtrV8PlatformReset(ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8PlatformUseCount(ptr: ConstPtr): Long =
    if (platformNapiAddon != null) (platformNapiAddon.v8PlatformStdSharedPtrV8PlatformUseCount(ptr.rawAddress.toString()) as String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")
