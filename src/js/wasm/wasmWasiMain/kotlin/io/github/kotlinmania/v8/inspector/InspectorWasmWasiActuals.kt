@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.inspector

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.UniquePtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8InspectorV8InspectorChannelBaseConstruct(buf: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorChannelBaseConstruct")
}

public actual fun v8InspectorV8InspectorChannelSendResponse(thisRef: MutPtr, callId: Int, message: UniquePtr<StringBuffer>) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorChannelSendResponse")
}

public actual fun v8InspectorV8InspectorChannelSendNotification(thisRef: MutPtr, message: UniquePtr<StringBuffer>) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorChannelSendNotification")
}

public actual fun v8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications")
}

public actual fun v8InspectorV8InspectorClientBaseConstruct(buf: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorClientBaseConstruct")
}

public actual fun v8InspectorV8InspectorClientGenerateUniqueId(thisRef: MutPtr): Long =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorClientGenerateUniqueId")

public actual fun v8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef: MutPtr, contextGroupId: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause")
}

public actual fun v8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause")
}

public actual fun v8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef: MutPtr, contextGroupId: Int) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger")
}

public actual fun v8InspectorV8InspectorClientConsoleApimessage(thisRef: MutPtr, contextGroupId: Int, level: Int, message: ConstPtr, url: ConstPtr, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorClientConsoleApimessage")
}

public actual fun v8InspectorV8InspectorSessionDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorSessionDelete")
}

public actual fun v8InspectorV8InspectorSessionDispatchProtocolMessage(session: MutPtr, message: StringView) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorSessionDispatchProtocolMessage")
}

public actual fun v8InspectorV8InspectorSessionSchedulePauseOnNextStatement(session: MutPtr, breakReason: StringView, breakDetails: StringView) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorSessionSchedulePauseOnNextStatement")
}

public actual fun v8InspectorV8InspectorSessionCanDispatchMethod(method: StringView): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorSessionCanDispatchMethod")

public actual fun v8InspectorStringBufferDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorStringBufferDelete")
}

public actual fun v8InspectorStringBufferString(thisRef: ConstPtr): StringView =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorStringBufferString")

public actual fun v8InspectorStringBufferCreate(source: StringView): UniquePtr<StringBuffer> =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorStringBufferCreate")

public actual fun v8InspectorV8InspectorDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorDelete")
}

public actual fun v8InspectorV8InspectorCreate(isolate: MutPtr, client: MutPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorCreate")

public actual fun v8InspectorV8InspectorConnect(inspector: MutPtr, contextGroupId: Int, channel: MutPtr, state: StringView, clientTrustLevel: V8InspectorClientTrustLevel): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorConnect")

public actual fun v8InspectorV8InspectorContextCreated(thisRef: MutPtr, context: ConstPtr, contextGroupId: Int, humanReadableName: StringView, auxData: StringView) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorContextCreated")
}

public actual fun v8InspectorV8InspectorContextDestroyed(thisRef: MutPtr, context: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorContextDestroyed")
}

public actual fun v8InspectorV8InspectorExceptionThrown(thisRef: MutPtr, context: ConstPtr, message: StringView, exception: ConstPtr, detailedMessage: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: MutPtr, scriptId: Int): UInt =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorExceptionThrown")

public actual fun v8InspectorV8InspectorCreateStackTrace(thisRef: MutPtr, stackTrace: ConstPtr): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8InspectorCreateStackTrace")

public actual fun v8InspectorV8StackTraceDelete(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8InspectorV8InspectorV8StackTraceDelete")
}
