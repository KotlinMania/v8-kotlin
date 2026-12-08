@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scope.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.scope.OnFailure

private val scopeRawNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8IsolateGetCurrent(): MutPtr =
    if (scopeRawNapiAddon != null) MutPtr((scopeRawNapiAddon.v8ScopeRawV8IsolateGetCurrent() as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCurrentContext(isolate: MutPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8IsolateGetCurrentContext(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetEnteredOrMicrotaskContext(isolate: MutPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateThrowException(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8IsolateThrowException(isolate.rawAddress.toString(), exception.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetDataFromSnapshotOnce(thisRef: MutPtr, index: ULong): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8IsolateGetDataFromSnapshotOnce(thisRef.rawAddress.toString(), index.toLong().toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCurrentHostDefinedOptions(thisRef: MutPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8IsolateGetCurrentHostDefinedOptions(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextEnter(thisRef: ConstPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8ContextEnter(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextExit(thisRef: ConstPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8ContextExit(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextGetDataFromSnapshotOnce(thisRef: ConstPtr, index: ULong): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8ContextGetDataFromSnapshotOnce(thisRef.rawAddress.toString(), index.toLong().toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ContextSetPromiseHooks(thisRef: ConstPtr, initHook: ConstPtr, beforeHook: ConstPtr, afterHook: ConstPtr, resolveHook: ConstPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8ContextSetPromiseHooks(thisRef.rawAddress.toString(), initHook.rawAddress.toString(), beforeHook.rawAddress.toString(), afterHook.rawAddress.toString(), resolveHook.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextSetContinuationPreservedEmbedderData(thisRef: MutPtr, value: ConstPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8ContextSetContinuationPreservedEmbedderData(thisRef.rawAddress.toString(), value.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ContextGetContinuationPreservedEmbedderData(thisRef: MutPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8ContextGetContinuationPreservedEmbedderData(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8HandleScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8HandleScopeConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8HandleScopeDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8HandleScopeDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8LocalNew(isolate.rawAddress.toString(), other.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8Undefined(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchConstruct(buf: MutPtr, isolate: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8TryCatchConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8TryCatchDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchHasCaught(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAddon != null) (scopeRawNapiAddon.v8ScopeRawV8TryCatchHasCaught(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchCanContinue(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAddon != null) (scopeRawNapiAddon.v8ScopeRawV8TryCatchCanContinue(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchHasTerminated(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAddon != null) (scopeRawNapiAddon.v8ScopeRawV8TryCatchHasTerminated(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchIsVerbose(thisRef: ConstPtr): Boolean =
    if (scopeRawNapiAddon != null) (scopeRawNapiAddon.v8ScopeRawV8TryCatchIsVerbose(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchSetVerbose(thisRef: MutPtr, value: Boolean) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8TryCatchSetVerbose(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchSetCaptureMessage(thisRef: MutPtr, value: Boolean) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8TryCatchSetCaptureMessage(thisRef.rawAddress.toString(), value)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchReset(thisRef: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8TryCatchReset(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8TryCatchException(thisRef: ConstPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8TryCatchException(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchStackTrace(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8TryCatchStackTrace(thisRef.rawAddress.toString(), context.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchMessage(thisRef: ConstPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8TryCatchMessage(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8TryCatchReThrow(thisRef: MutPtr): ConstPtr =
    if (scopeRawNapiAddon != null) ConstPtr((scopeRawNapiAddon.v8ScopeRawV8TryCatchReThrow(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8DisallowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr, onFailure: OnFailure) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8DisallowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8AllowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8AllowJavascriptExecutionScopeConstruct(buf.rawAddress.toString(), isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8AllowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    if (scopeRawNapiAddon != null) {
        scopeRawNapiAddon.v8ScopeRawV8AllowJavascriptExecutionScopeDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
