@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.inspector

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.UniquePtr

private val inspectorNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8InspectorV8InspectorChannelBaseConstruct(buf: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorChannelBaseConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorChannelSendResponse(thisRef: MutPtr, callId: Int, message: UniquePtr<StringBuffer>) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8InspectorV8InspectorChannelSendNotification(thisRef: MutPtr, message: UniquePtr<StringBuffer>) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorClientBaseConstruct(buf: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorClientBaseConstruct(buf.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorClientGenerateUniqueId(thisRef: MutPtr): Long =
    if (inspectorNapiAddon != null) (inspectorNapiAddon.v8InspectorV8InspectorV8InspectorClientGenerateUniqueId(thisRef.rawAddress.toString()) as String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef: MutPtr, contextGroupId: Int) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef.rawAddress.toString(), contextGroupId)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef: MutPtr, contextGroupId: Int) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef.rawAddress.toString(), contextGroupId)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorClientConsoleApimessage(thisRef: MutPtr, contextGroupId: Int, level: Int, message: ConstPtr, url: ConstPtr, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorClientConsoleApimessage(thisRef.rawAddress.toString(), contextGroupId, level, message.rawAddress.toString(), url.rawAddress.toString(), lineNumber.toInt(), columnNumber.toInt(), stackTrace.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorSessionDelete(thisRef: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorSessionDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorSessionDispatchProtocolMessage(session: MutPtr, message: StringView) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8InspectorV8InspectorSessionSchedulePauseOnNextStatement(session: MutPtr, breakReason: StringView, breakDetails: StringView) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8InspectorV8InspectorSessionCanDispatchMethod(method: StringView): Boolean =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorStringBufferDelete(thisRef: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorStringBufferDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorStringBufferString(thisRef: ConstPtr): StringView =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorStringBufferCreate(source: StringView): UniquePtr<StringBuffer> =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorV8InspectorDelete(thisRef: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorCreate(isolate: MutPtr, client: MutPtr): MutPtr =
    if (inspectorNapiAddon != null) MutPtr((inspectorNapiAddon.v8InspectorV8InspectorV8InspectorCreate(isolate.rawAddress.toString(), client.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorV8InspectorConnect(inspector: MutPtr, contextGroupId: Int, channel: MutPtr, state: StringView, clientTrustLevel: V8InspectorClientTrustLevel): MutPtr =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorV8InspectorContextCreated(thisRef: MutPtr, context: ConstPtr, contextGroupId: Int, humanReadableName: StringView, auxData: StringView) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8InspectorV8InspectorContextDestroyed(thisRef: MutPtr, context: ConstPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8InspectorContextDestroyed(thisRef.rawAddress.toString(), context.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8InspectorV8InspectorExceptionThrown(thisRef: MutPtr, context: ConstPtr, message: StringView, exception: ConstPtr, detailedMessage: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: MutPtr, scriptId: Int): UInt =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorV8InspectorCreateStackTrace(thisRef: MutPtr, stackTrace: ConstPtr): MutPtr =
    if (inspectorNapiAddon != null) MutPtr((inspectorNapiAddon.v8InspectorV8InspectorV8InspectorCreateStackTrace(thisRef.rawAddress.toString(), stackTrace.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8InspectorV8StackTraceDelete(thisRef: MutPtr) {
    if (inspectorNapiAddon != null) {
        inspectorNapiAddon.v8InspectorV8InspectorV8StackTraceDelete(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
