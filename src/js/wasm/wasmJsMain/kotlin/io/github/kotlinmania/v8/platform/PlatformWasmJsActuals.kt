@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.platform

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.UniquePtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initPlatformNapiAddon(): Boolean

private val platformNapiAvailable: Boolean = initPlatformNapiAddon()

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PlatformV8PlatformNewDefaultPlatform(p0, p1)")
private external fun wasmV8PlatformV8PlatformNewDefaultPlatform(p0: Int, p1: Boolean): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PlatformV8PlatformNewUnprotectedDefaultPlatform(p0, p1)")
private external fun wasmV8PlatformV8PlatformNewUnprotectedDefaultPlatform(p0: Int, p1: Boolean): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PlatformV8PlatformNewSingleThreadedDefaultPlatform(p0)")
private external fun wasmV8PlatformV8PlatformNewSingleThreadedDefaultPlatform(p0: Boolean): String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8PlatformV8PlatformNewCustomPlatform(p0, p1, p2, p3)")
private external fun wasmV8PlatformV8PlatformNewCustomPlatform(p0: Int, p1: Boolean, p2: Boolean, p3: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PlatformV8PlatformDelete(p0)")
private external fun wasmV8PlatformV8PlatformDelete(p0: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PlatformV8PlatformPumpMessageLoop(p0, p1, p2)")
private external fun wasmV8PlatformV8PlatformPumpMessageLoop(p0: String, p1: String, p2: Boolean): Boolean

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8PlatformV8PlatformRunIdleTasks(p0, p1, p2)")
private external fun wasmV8PlatformV8PlatformRunIdleTasks(p0: String, p1: String, p2: Double)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8PlatformV8PlatformNotifyIsolateShutdown(p0, p1)")
private external fun wasmV8PlatformV8PlatformNotifyIsolateShutdown(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8PlatformStdSharedPtrV8PlatformGet(p0)")
private external fun wasmV8PlatformStdSharedPtrV8PlatformGet(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8PlatformStdSharedPtrV8PlatformReset(p0)")
private external fun wasmV8PlatformStdSharedPtrV8PlatformReset(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8PlatformStdSharedPtrV8PlatformUseCount(p0)")
private external fun wasmV8PlatformStdSharedPtrV8PlatformUseCount(p0: String): String

public actual fun v8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    if (platformNapiAvailable) MutPtr(wasmV8PlatformV8PlatformNewDefaultPlatform(threadPoolSize, idleTaskSupport).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr =
    if (platformNapiAvailable) MutPtr(wasmV8PlatformV8PlatformNewUnprotectedDefaultPlatform(threadPoolSize, idleTaskSupport).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): MutPtr =
    if (platformNapiAvailable) MutPtr(wasmV8PlatformV8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: MutPtr): MutPtr =
    if (platformNapiAvailable) MutPtr(wasmV8PlatformV8PlatformNewCustomPlatform(threadPoolSize, idleTaskSupport, unprotected, context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformDelete(thisRef: MutPtr) {
    if (platformNapiAvailable) {
        wasmV8PlatformV8PlatformDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PlatformPumpMessageLoop(platform: MutPtr, isolate: MutPtr, waitForWork: Boolean): Boolean =
    if (platformNapiAvailable) wasmV8PlatformV8PlatformPumpMessageLoop(platform.rawAddress.toString(), isolate.rawAddress.toString(), waitForWork) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8PlatformRunIdleTasks(platform: MutPtr, isolate: MutPtr, idleTimeInSeconds: Double) {
    if (platformNapiAvailable) {
        wasmV8PlatformV8PlatformRunIdleTasks(platform.rawAddress.toString(), isolate.rawAddress.toString(), idleTimeInSeconds)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8PlatformNotifyIsolateShutdown(platform: MutPtr, isolate: MutPtr) {
    if (platformNapiAvailable) {
        wasmV8PlatformV8PlatformNotifyIsolateShutdown(platform.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8PlatformGet(ptr: ConstPtr): MutPtr =
    if (platformNapiAvailable) MutPtr(wasmV8PlatformStdSharedPtrV8PlatformGet(ptr.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8PlatformCopy(ptr: ConstPtr): SharedPtrBase<Platform> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun stdSharedPtrV8PlatformReset(ptr: MutPtr) {
    if (platformNapiAvailable) {
        wasmV8PlatformStdSharedPtrV8PlatformReset(ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun stdSharedPtrV8PlatformUseCount(ptr: ConstPtr): Long =
    if (platformNapiAvailable) wasmV8PlatformStdSharedPtrV8PlatformUseCount(ptr.rawAddress.toString()).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")
