@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.scope.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.scope.OnFailure

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8IsolateGetCurrent(): MutPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8IsolateGetCurrent")

public actual fun v8IsolateGetCurrentContext(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8IsolateGetCurrentContext")

public actual fun v8IsolateGetEnteredOrMicrotaskContext(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext")

public actual fun v8IsolateThrowException(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8IsolateThrowException")

public actual fun v8IsolateGetDataFromSnapshotOnce(thisRef: MutPtr, index: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8IsolateGetDataFromSnapshotOnce")

public actual fun v8IsolateGetCurrentHostDefinedOptions(thisRef: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8IsolateGetCurrentHostDefinedOptions")

public actual fun v8ContextEnter(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8ContextEnter")
}

public actual fun v8ContextExit(thisRef: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8ContextExit")
}

public actual fun v8ContextGetDataFromSnapshotOnce(thisRef: ConstPtr, index: ULong): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8ContextGetDataFromSnapshotOnce")

public actual fun v8ContextSetPromiseHooks(thisRef: ConstPtr, initHook: ConstPtr, beforeHook: ConstPtr, afterHook: ConstPtr, resolveHook: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8ContextSetPromiseHooks")
}

public actual fun v8ContextSetContinuationPreservedEmbedderData(thisRef: MutPtr, value: ConstPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8ContextSetContinuationPreservedEmbedderData")
}

public actual fun v8ContextGetContinuationPreservedEmbedderData(thisRef: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8ContextGetContinuationPreservedEmbedderData")

public actual fun v8HandleScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8HandleScopeConstruct")
}

public actual fun v8HandleScopeDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8HandleScopeDestruct")
}

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8LocalNew")

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8Undefined")

public actual fun v8TryCatchConstruct(buf: MutPtr, isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchConstruct")
}

public actual fun v8TryCatchDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchDestruct")
}

public actual fun v8TryCatchHasCaught(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchHasCaught")

public actual fun v8TryCatchCanContinue(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchCanContinue")

public actual fun v8TryCatchHasTerminated(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchHasTerminated")

public actual fun v8TryCatchIsVerbose(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchIsVerbose")

public actual fun v8TryCatchSetVerbose(thisRef: MutPtr, value: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchSetVerbose")
}

public actual fun v8TryCatchSetCaptureMessage(thisRef: MutPtr, value: Boolean) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchSetCaptureMessage")
}

public actual fun v8TryCatchReset(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchReset")
}

public actual fun v8TryCatchException(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchException")

public actual fun v8TryCatchStackTrace(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchStackTrace")

public actual fun v8TryCatchMessage(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchMessage")

public actual fun v8TryCatchReThrow(thisRef: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8TryCatchReThrow")

public actual fun v8DisallowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr, onFailure: OnFailure) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8DisallowJavascriptExecutionScopeConstruct")
}

public actual fun v8DisallowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct")
}

public actual fun v8AllowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8AllowJavascriptExecutionScopeConstruct")
}

public actual fun v8AllowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ScopeRawV8AllowJavascriptExecutionScopeDestruct")
}
