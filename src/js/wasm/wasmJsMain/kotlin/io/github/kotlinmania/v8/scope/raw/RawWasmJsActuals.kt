@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.scope.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.scope.OnFailure

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initScopeRawNapiAddon(): Boolean

private val scopeRawNapiAvailable: Boolean = initScopeRawNapiAddon()

@JsFun("() => globalThis.__km_napi_v8.v8ScopeRawV8IsolateGetCurrent()")
private external fun wasmV8ScopeRawV8IsolateGetCurrent(): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8IsolateGetCurrentContext(p0)")
private external fun wasmV8ScopeRawV8IsolateGetCurrentContext(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(p0)")
private external fun wasmV8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8IsolateThrowException(p0, p1)")
private external fun wasmV8ScopeRawV8IsolateThrowException(p0: String, p1: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8IsolateGetDataFromSnapshotOnce(p0, p1)")
private external fun wasmV8ScopeRawV8IsolateGetDataFromSnapshotOnce(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8IsolateGetCurrentHostDefinedOptions(p0)")
private external fun wasmV8ScopeRawV8IsolateGetCurrentHostDefinedOptions(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8ContextEnter(p0)")
private external fun wasmV8ScopeRawV8ContextEnter(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8ContextExit(p0)")
private external fun wasmV8ScopeRawV8ContextExit(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8ContextGetDataFromSnapshotOnce(p0, p1)")
private external fun wasmV8ScopeRawV8ContextGetDataFromSnapshotOnce(p0: String, p1: String): String

@JsFun("(p0, p1, p2, p3, p4) => globalThis.__km_napi_v8.v8ScopeRawV8ContextSetPromiseHooks(p0, p1, p2, p3, p4)")
private external fun wasmV8ScopeRawV8ContextSetPromiseHooks(p0: String, p1: String, p2: String, p3: String, p4: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8ContextSetContinuationPreservedEmbedderData(p0, p1)")
private external fun wasmV8ScopeRawV8ContextSetContinuationPreservedEmbedderData(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8ContextGetContinuationPreservedEmbedderData(p0)")
private external fun wasmV8ScopeRawV8ContextGetContinuationPreservedEmbedderData(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8HandleScopeConstruct(p0, p1)")
private external fun wasmV8ScopeRawV8HandleScopeConstruct(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8HandleScopeDestruct(p0)")
private external fun wasmV8ScopeRawV8HandleScopeDestruct(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8LocalNew(p0, p1)")
private external fun wasmV8ScopeRawV8LocalNew(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8Undefined(p0)")
private external fun wasmV8ScopeRawV8Undefined(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchConstruct(p0, p1)")
private external fun wasmV8ScopeRawV8TryCatchConstruct(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchDestruct(p0)")
private external fun wasmV8ScopeRawV8TryCatchDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchHasCaught(p0)")
private external fun wasmV8ScopeRawV8TryCatchHasCaught(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchCanContinue(p0)")
private external fun wasmV8ScopeRawV8TryCatchCanContinue(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchHasTerminated(p0)")
private external fun wasmV8ScopeRawV8TryCatchHasTerminated(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchIsVerbose(p0)")
private external fun wasmV8ScopeRawV8TryCatchIsVerbose(p0: String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchSetVerbose(p0, p1)")
private external fun wasmV8ScopeRawV8TryCatchSetVerbose(p0: String, p1: Boolean)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchSetCaptureMessage(p0, p1)")
private external fun wasmV8ScopeRawV8TryCatchSetCaptureMessage(p0: String, p1: Boolean)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchReset(p0)")
private external fun wasmV8ScopeRawV8TryCatchReset(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchException(p0)")
private external fun wasmV8ScopeRawV8TryCatchException(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchStackTrace(p0, p1)")
private external fun wasmV8ScopeRawV8TryCatchStackTrace(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchMessage(p0)")
private external fun wasmV8ScopeRawV8TryCatchMessage(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8TryCatchReThrow(p0)")
private external fun wasmV8ScopeRawV8TryCatchReThrow(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(p0)")
private external fun wasmV8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ScopeRawV8AllowJavascriptExecutionScopeConstruct(p0, p1)")
private external fun wasmV8ScopeRawV8AllowJavascriptExecutionScopeConstruct(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ScopeRawV8AllowJavascriptExecutionScopeDestruct(p0)")
private external fun wasmV8ScopeRawV8AllowJavascriptExecutionScopeDestruct(p0: String)

public actual fun v8IsolateGetCurrent(): MutPtr =
    if (scopeRawNapiAvailable) MutPtr(wasmV8ScopeRawV8IsolateGetCurrent().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCurrentContext(isolate: MutPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8IsolateGetCurrentContext(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetEnteredOrMicrotaskContext(isolate: MutPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateThrowException(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8IsolateThrowException(isolate.rawAddress.toString(), exception.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetDataFromSnapshotOnce(thisRef: MutPtr, index: ULong): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8IsolateGetDataFromSnapshotOnce(thisRef.rawAddress.toString(), index.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCurrentHostDefinedOptions(thisRef: MutPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8IsolateGetCurrentHostDefinedOptions(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextEnter(thisRef: ConstPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8ContextEnter(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextExit(thisRef: ConstPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8ContextExit(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextGetDataFromSnapshotOnce(thisRef: ConstPtr, index: ULong): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8ContextGetDataFromSnapshotOnce(thisRef.rawAddress.toString(), index.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetPromiseHooks(thisRef: ConstPtr, initHook: ConstPtr, beforeHook: ConstPtr, afterHook: ConstPtr, resolveHook: ConstPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8ContextSetPromiseHooks(thisRef.rawAddress.toString(), initHook.rawAddress.toString(), beforeHook.rawAddress.toString(), afterHook.rawAddress.toString(), resolveHook.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextSetContinuationPreservedEmbedderData(thisRef: MutPtr, value: ConstPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8ContextSetContinuationPreservedEmbedderData(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextGetContinuationPreservedEmbedderData(thisRef: MutPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8ContextGetContinuationPreservedEmbedderData(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8HandleScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8HandleScopeConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8HandleScopeDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8HandleScopeDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8LocalNew(isolate.rawAddress.toString(), other.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8Undefined(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchConstruct(buf: MutPtr, isolate: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8TryCatchConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8TryCatchDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchHasCaught(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAvailable) wasmV8ScopeRawV8TryCatchHasCaught(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchCanContinue(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAvailable) wasmV8ScopeRawV8TryCatchCanContinue(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchHasTerminated(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAvailable) wasmV8ScopeRawV8TryCatchHasTerminated(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchIsVerbose(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAvailable) wasmV8ScopeRawV8TryCatchIsVerbose(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchSetVerbose(thisRef: MutPtr, value: Boolean) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8TryCatchSetVerbose(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchSetCaptureMessage(thisRef: MutPtr, value: Boolean) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8TryCatchSetCaptureMessage(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchReset(thisRef: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8TryCatchReset(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchException(thisRef: ConstPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8TryCatchException(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchStackTrace(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8TryCatchStackTrace(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchMessage(thisRef: ConstPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8TryCatchMessage(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchReThrow(thisRef: MutPtr): ConstPtr =
    if (scopeRawNapiAvailable) ConstPtr(wasmV8ScopeRawV8TryCatchReThrow(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DisallowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr, onFailure: OnFailure) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8DisallowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8AllowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8AllowJavascriptExecutionScopeConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8AllowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAvailable) {
        wasmV8ScopeRawV8AllowJavascriptExecutionScopeDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
