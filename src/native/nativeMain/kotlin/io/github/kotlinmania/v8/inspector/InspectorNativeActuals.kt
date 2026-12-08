@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.inspector

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorStringBufferDelete
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorChannelBaseConstruct
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorClientBaseConstruct
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorClientConsoleApimessage
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorClientGenerateUniqueId
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorContextDestroyed
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorCreate
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorCreateStackTrace
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorDelete
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8InspectorSessionDelete
import io.github.kotlinmania.v8.inspector.cinterop.v8InspectorV8InspectorV8StackTraceDelete
import io.github.kotlinmania.v8.support.UniquePtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8InspectorV8InspectorChannelBaseConstruct(buf: MutPtr) {
    v8InspectorV8InspectorV8InspectorChannelBaseConstruct(buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorChannelSendResponse(thisRef: MutPtr, callId: Int, message: UniquePtr<StringBuffer>) {
}

public actual fun v8InspectorV8InspectorChannelSendNotification(thisRef: MutPtr, message: UniquePtr<StringBuffer>) {
}

public actual fun v8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef: MutPtr) {
    v8InspectorV8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorClientBaseConstruct(buf: MutPtr) {
    v8InspectorV8InspectorV8InspectorClientBaseConstruct(buf.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorClientGenerateUniqueId(thisRef: MutPtr): Long =
    v8InspectorV8InspectorV8InspectorClientGenerateUniqueId(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef: MutPtr, contextGroupId: Int) {
    v8InspectorV8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef.rawAddress.toCPointer<ByteVar>(), contextGroupId)
}

public actual fun v8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef: MutPtr) {
    v8InspectorV8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef: MutPtr, contextGroupId: Int) {
    v8InspectorV8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef.rawAddress.toCPointer<ByteVar>(), contextGroupId)
}

public actual fun v8InspectorV8InspectorClientConsoleApimessage(thisRef: MutPtr, contextGroupId: Int, level: Int, message: ConstPtr, url: ConstPtr, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
    v8InspectorV8InspectorV8InspectorClientConsoleApimessage(thisRef.rawAddress.toCPointer<ByteVar>(), contextGroupId, level, message.rawAddress.toCPointer<ByteVar>(), url.rawAddress.toCPointer<ByteVar>(), lineNumber, columnNumber, stackTrace.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorSessionDelete(thisRef: MutPtr) {
    v8InspectorV8InspectorV8InspectorSessionDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorSessionDispatchProtocolMessage(session: MutPtr, message: StringView) {
}

public actual fun v8InspectorV8InspectorSessionSchedulePauseOnNextStatement(session: MutPtr, breakReason: StringView, breakDetails: StringView) {
}

public actual fun v8InspectorV8InspectorSessionCanDispatchMethod(method: StringView): Boolean =
    Boolean()

public actual fun v8InspectorStringBufferDelete(thisRef: MutPtr) {
    v8InspectorV8InspectorStringBufferDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorStringBufferString(thisRef: ConstPtr): StringView =
    null as StringView

public actual fun v8InspectorStringBufferCreate(source: StringView): UniquePtr<StringBuffer> =
    null as UniquePtr<StringBuffer>

public actual fun v8InspectorV8InspectorDelete(thisRef: MutPtr) {
    v8InspectorV8InspectorV8InspectorDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorCreate(isolate: MutPtr, client: MutPtr): MutPtr =
    MutPtr(v8InspectorV8InspectorV8InspectorCreate(isolate.rawAddress.toCPointer<ByteVar>(), client.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8InspectorV8InspectorConnect(inspector: MutPtr, contextGroupId: Int, channel: MutPtr, state: StringView, clientTrustLevel: V8InspectorClientTrustLevel): MutPtr =
    MutPtr(0L)

public actual fun v8InspectorV8InspectorContextCreated(thisRef: MutPtr, context: ConstPtr, contextGroupId: Int, humanReadableName: StringView, auxData: StringView) {
}

public actual fun v8InspectorV8InspectorContextDestroyed(thisRef: MutPtr, context: ConstPtr) {
    v8InspectorV8InspectorV8InspectorContextDestroyed(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8InspectorV8InspectorExceptionThrown(thisRef: MutPtr, context: ConstPtr, message: StringView, exception: ConstPtr, detailedMessage: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: MutPtr, scriptId: Int): UInt =
    0u

public actual fun v8InspectorV8InspectorCreateStackTrace(thisRef: MutPtr, stackTrace: ConstPtr): MutPtr =
    MutPtr(v8InspectorV8InspectorV8InspectorCreateStackTrace(thisRef.rawAddress.toCPointer<ByteVar>(), stackTrace.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8InspectorV8StackTraceDelete(thisRef: MutPtr) {
    v8InspectorV8InspectorV8StackTraceDelete(thisRef.rawAddress.toCPointer<ByteVar>())
}
