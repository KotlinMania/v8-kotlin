@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.scope.raw

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.scope.OnFailure
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8AllowJavascriptExecutionScopeConstruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8AllowJavascriptExecutionScopeDestruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8ContextEnter
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8ContextExit
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8ContextGetContinuationPreservedEmbedderData
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8ContextGetDataFromSnapshotOnce
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8ContextSetContinuationPreservedEmbedderData
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8ContextSetPromiseHooks
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8HandleScopeConstruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8HandleScopeDestruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8IsolateGetCurrent
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8IsolateGetCurrentContext
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8IsolateGetCurrentHostDefinedOptions
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8IsolateGetDataFromSnapshotOnce
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8IsolateThrowException
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8LocalNew
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchCanContinue
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchConstruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchDestruct
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchException
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchHasCaught
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchHasTerminated
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchIsVerbose
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchMessage
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchReThrow
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchReset
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchSetCaptureMessage
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchSetVerbose
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8TryCatchStackTrace
import io.github.kotlinmania.v8.scope.raw.cinterop.v8ScopeRawV8Undefined
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8IsolateGetCurrent(): MutPtr =
    MutPtr(v8ScopeRawV8IsolateGetCurrent()?.toLong() ?: 0L)

public actual fun v8IsolateGetCurrentContext(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8IsolateGetCurrentContext(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8IsolateGetEnteredOrMicrotaskContext(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8IsolateGetEnteredOrMicrotaskContext(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8IsolateThrowException(isolate: MutPtr, exception: ConstPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8IsolateThrowException(isolate.rawAddress.toCPointer<ByteVar>(), exception.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8IsolateGetDataFromSnapshotOnce(thisRef: MutPtr, index: ULong): ConstPtr =
    ConstPtr(v8ScopeRawV8IsolateGetDataFromSnapshotOnce(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8IsolateGetCurrentHostDefinedOptions(thisRef: MutPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8IsolateGetCurrentHostDefinedOptions(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ContextEnter(thisRef: ConstPtr) {
    v8ScopeRawV8ContextEnter(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextExit(thisRef: ConstPtr) {
    v8ScopeRawV8ContextExit(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextGetDataFromSnapshotOnce(thisRef: ConstPtr, index: ULong): ConstPtr =
    ConstPtr(v8ScopeRawV8ContextGetDataFromSnapshotOnce(thisRef.rawAddress.toCPointer<ByteVar>(), index)?.toLong() ?: 0L)

public actual fun v8ContextSetPromiseHooks(thisRef: ConstPtr, initHook: ConstPtr, beforeHook: ConstPtr, afterHook: ConstPtr, resolveHook: ConstPtr) {
    v8ScopeRawV8ContextSetPromiseHooks(thisRef.rawAddress.toCPointer<ByteVar>(), initHook.rawAddress.toCPointer<ByteVar>(), beforeHook.rawAddress.toCPointer<ByteVar>(), afterHook.rawAddress.toCPointer<ByteVar>(), resolveHook.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextSetContinuationPreservedEmbedderData(thisRef: MutPtr, value: ConstPtr) {
    v8ScopeRawV8ContextSetContinuationPreservedEmbedderData(thisRef.rawAddress.toCPointer<ByteVar>(), value.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ContextGetContinuationPreservedEmbedderData(thisRef: MutPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8ContextGetContinuationPreservedEmbedderData(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8HandleScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    v8ScopeRawV8HandleScopeConstruct(buf.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8HandleScopeDestruct(thisRef: MutPtr) {
    v8ScopeRawV8HandleScopeDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8LocalNew(isolate: MutPtr, other: ConstPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8LocalNew(isolate.rawAddress.toCPointer<ByteVar>(), other.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8Undefined(isolate: MutPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8Undefined(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8TryCatchConstruct(buf: MutPtr, isolate: MutPtr) {
    v8ScopeRawV8TryCatchConstruct(buf.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8TryCatchDestruct(thisRef: MutPtr) {
    v8ScopeRawV8TryCatchDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8TryCatchHasCaught(thisRef: ConstPtr): Boolean =
    v8ScopeRawV8TryCatchHasCaught(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8TryCatchCanContinue(thisRef: ConstPtr): Boolean =
    v8ScopeRawV8TryCatchCanContinue(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8TryCatchHasTerminated(thisRef: ConstPtr): Boolean =
    v8ScopeRawV8TryCatchHasTerminated(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8TryCatchIsVerbose(thisRef: ConstPtr): Boolean =
    v8ScopeRawV8TryCatchIsVerbose(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8TryCatchSetVerbose(thisRef: MutPtr, value: Boolean) {
    v8ScopeRawV8TryCatchSetVerbose(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8TryCatchSetCaptureMessage(thisRef: MutPtr, value: Boolean) {
    v8ScopeRawV8TryCatchSetCaptureMessage(thisRef.rawAddress.toCPointer<ByteVar>(), value)
}

public actual fun v8TryCatchReset(thisRef: MutPtr) {
    v8ScopeRawV8TryCatchReset(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8TryCatchException(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8TryCatchException(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8TryCatchStackTrace(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8TryCatchStackTrace(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8TryCatchMessage(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8TryCatchMessage(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8TryCatchReThrow(thisRef: MutPtr): ConstPtr =
    ConstPtr(v8ScopeRawV8TryCatchReThrow(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8DisallowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr, onFailure: OnFailure) {
}

public actual fun v8DisallowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    v8ScopeRawV8DisallowJavascriptExecutionScopeDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8AllowJavascriptExecutionScopeConstruct(buf: MutPtr, isolate: MutPtr) {
    v8ScopeRawV8AllowJavascriptExecutionScopeConstruct(buf.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8AllowJavascriptExecutionScopeDestruct(thisRef: MutPtr) {
    v8ScopeRawV8AllowJavascriptExecutionScopeDestruct(thisRef.rawAddress.toCPointer<ByteVar>())
}
