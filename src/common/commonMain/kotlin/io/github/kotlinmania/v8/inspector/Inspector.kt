// port-lint: source inspector.rs
package io.github.kotlinmania.v8.inspector

import io.github.kotlinmania.rustlang.alloc.string
import io.github.kotlinmania.rustlang.core.cell.UnsafeCell
import io.github.kotlinmania.rustlang.core.convert.num.from
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.marker.PhantomPinned
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.addrOfMut
import io.github.kotlinmania.rustlang.core.mem.linearSliceView
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.pin.Pin
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.add
import io.github.kotlinmania.rustlang.core.ptr.constptr.cast
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.dangling
import io.github.kotlinmania.rustlang.core.ptr.mutptr.add
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.write
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.StackTrace
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.support.CxxVTable
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.UniquePtr
import io.github.kotlinmania.v8.support.UniqueRef

// Bindings to the V8 Inspector API. Documentation for the V8 inspector API is
// very sparse, so here are a few references for the next sorry soul who has to
// dig into it.
//
// https://medium.com/@hyperandroid/v8-inspector-from-an-embedder-standpoint-7f9c0472e2b7
// https://v8.dev/docs/inspector
// https://chromedevtools.github.io/debugger-protocol-viewer/tot/
// https://cs.chromium.org/chromium/src/v8/include/v8-inspector.h
// https://github.com/nodejs/node/blob/v13.7.0/src/inspectorAgent.cc
// https://github.com/nodejs/node/blob/v13.7.0/src/inspectorAgent.h
// https://github.com/nodejs/node/tree/v13.7.0/src/inspector
// https://github.com/denoland/deno/blob/v0.38.0/cli/inspector.rs

public expect fun v8InspectorV8InspectorChannelBaseConstruct(buf: MutPtr)

public expect fun v8InspectorV8InspectorChannelSendResponse(thisRef: MutPtr, callId: Int, message: UniquePtr<StringBuffer>)

public expect fun v8InspectorV8InspectorChannelSendNotification(thisRef: MutPtr, message: UniquePtr<StringBuffer>)

public expect fun v8InspectorV8InspectorChannelFlushProtocolNotifications(thisRef: MutPtr)

public expect fun v8InspectorV8InspectorClientBaseConstruct(buf: MutPtr)

public expect fun v8InspectorV8InspectorClientGenerateUniqueId(thisRef: MutPtr): Long

public expect fun v8InspectorV8InspectorClientRunMessageLoopOnPause(thisRef: MutPtr, contextGroupId: Int)

public expect fun v8InspectorV8InspectorClientQuitMessageLoopOnPause(thisRef: MutPtr)

public expect fun v8InspectorV8InspectorClientRunIfWaitingForDebugger(thisRef: MutPtr, contextGroupId: Int)

public expect fun v8InspectorV8InspectorClientConsoleApimessage(thisRef: MutPtr, contextGroupId: Int, level: Int, message: ConstPtr, url: ConstPtr, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace)

public expect fun v8InspectorV8InspectorSessionDelete(thisRef: MutPtr)

public expect fun v8InspectorV8InspectorSessionDispatchProtocolMessage(session: MutPtr, message: StringView)

public expect fun v8InspectorV8InspectorSessionSchedulePauseOnNextStatement(session: MutPtr, breakReason: StringView, breakDetails: StringView)

public expect fun v8InspectorV8InspectorSessionCanDispatchMethod(method: StringView): Boolean

public expect fun v8InspectorStringBufferDelete(thisRef: MutPtr)

public expect fun v8InspectorStringBufferString(thisRef: ConstPtr): StringView

public expect fun v8InspectorStringBufferCreate(source: StringView): UniquePtr<StringBuffer>

public expect fun v8InspectorV8InspectorDelete(thisRef: MutPtr)

public expect fun v8InspectorV8InspectorCreate(isolate: MutPtr, client: MutPtr): MutPtr

public expect fun v8InspectorV8InspectorConnect(inspector: MutPtr, contextGroupId: Int, channel: MutPtr, state: StringView, clientTrustLevel: V8InspectorClientTrustLevel): MutPtr

public expect fun v8InspectorV8InspectorContextCreated(thisRef: MutPtr, context: ConstPtr, contextGroupId: Int, humanReadableName: StringView, auxData: StringView)

public expect fun v8InspectorV8InspectorContextDestroyed(thisRef: MutPtr, context: ConstPtr)

public expect fun v8InspectorV8InspectorExceptionThrown(thisRef: MutPtr, context: ConstPtr, message: StringView, exception: ConstPtr, detailedMessage: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: MutPtr, scriptId: Int): UInt

public expect fun v8InspectorV8InspectorCreateStackTrace(thisRef: MutPtr, stackTrace: ConstPtr): MutPtr

public expect fun v8InspectorV8StackTraceDelete(thisRef: MutPtr)

public fun v8InspectorV8InspectorChannelBaseSendResponse(thisRef: MutPtr, callId: Int, message: UniquePtr<StringBuffer>) {
    run {
        val channel = ChannelHeap.fromRaw((thisRef).asConstPtr())
        channel.imp.sendResponse(callId, message)
    }
}

public fun v8InspectorV8InspectorChannelBaseSendNotification(thisRef: MutPtr, message: UniquePtr<StringBuffer>) {
    run {
        ChannelHeap.fromRaw((thisRef).asConstPtr()).imp.sendNotification(message)
    }
}

public fun v8InspectorV8InspectorChannelBaseFlushProtocolNotifications(thisRef: MutPtr) {
    run {
        ChannelHeap.fromRaw((thisRef).asConstPtr()).imp.flushProtocolNotifications()
    }
}

public fun v8InspectorV8InspectorClientBaseGenerateUniqueId(thisRef: MutPtr): Long = V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.generateUniqueId()

public fun v8InspectorV8InspectorClientBaseRunMessageLoopOnPause(thisRef: MutPtr, contextGroupId: Int) {
    run {
        V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.runMessageLoopOnPause(contextGroupId)
    }
}

public fun v8InspectorV8InspectorClientBaseQuitMessageLoopOnPause(thisRef: MutPtr) {
    run {
        V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.quitMessageLoopOnPause()
    }
}

public fun v8InspectorV8InspectorClientBaseRunIfWaitingForDebugger(thisRef: MutPtr, contextGroupId: Int) {
    run {
        V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.runIfWaitingForDebugger(contextGroupId)
    }
}

public fun v8InspectorV8InspectorClientBaseConsoleApimessage(thisRef: MutPtr, contextGroupId: Int, level: Int, message: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
    run {
        V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.consoleApiMessage(contextGroupId, level, message, url, lineNumber, columnNumber, stackTrace)
    }
}

public fun v8InspectorV8InspectorClientBaseEnsureDefaultContextInGroup(thisRef: MutPtr, contextGroupId: Int): ConstPtr =
    when (val matchVal = V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.ensureDefaultContextInGroup(contextGroupId)) {
        null -> MutPtr(0L)
        else -> {
            val h = matchVal
            h
        }
    }

public fun v8InspectorV8InspectorClientBaseResourceNameToUrl(thisRef: MutPtr, resourceName: StringView): MutPtr = V8InspectorClientHeap.fromRaw((thisRef).asConstPtr()).imp.resourceNameToUrl(resourceName).andThen({ v -> v.take() }).map({ r -> r.intoRaw() }).unwrapOr(MutPtr(0L))

public open class RawChannel(
    public var cxxVtable: CxxVTable,
) {
    public companion object
}

public open class Channel internal constructor(
    heapCtorArg: Pin<ChannelHeap>,
) {
    public var heap: Pin<ChannelHeap> = heapCtorArg
        internal set

    public open fun fmt(f: StringBuilder) {
        DebugStruct(f, "Channel").finish()
    }

    public open fun raw(): MutPtr = this.heap.raw.get()

    public open fun sendResponse(callId: Int, message: UniquePtr<StringBuffer>) {
        run {
            v8InspectorV8InspectorChannelSendResponse(this.raw(), callId, message)
        }
    }

    public open fun sendNotification(message: UniquePtr<StringBuffer>) {
        run {
            v8InspectorV8InspectorChannelSendNotification(this.raw(), message)
        }
    }

    public open fun flushProtocolNotifications() {
        run {
            v8InspectorV8InspectorChannelFlushProtocolNotifications(this.raw())
        }
    }

    public companion object {
        public operator fun invoke(
            heap: Pin<ChannelHeap>,
        ): Channel = Channel(
            heapCtorArg = heap,
        )

        public fun new(imp: ChannelImpl): Channel {
            val heap = Box.intoRaw(MaybeUninit.uninit(UnresolvedTypeLayout<ChannelHeap>())).cast()
            run {
                val raw = addrOfMut(heap.raw)
                v8InspectorV8InspectorChannelBaseConstruct(raw.cast())
                val impPtr = addrOfMut(heap.imp)
                impPtr.write(imp)
            }
            return Channel(heap = Box.intoPin(Box.fromRaw(heap.cast())))
        }
    }
}

public open class ChannelHeap internal constructor(
    rawCtorArg: UnsafeCell<RawChannel>,
    public var imp: ChannelImpl,
    public var pinned: PhantomPinned,
) {
    public var raw: UnsafeCell<RawChannel> = rawCtorArg
        internal set

    public companion object {
        public operator fun invoke(
            raw: UnsafeCell<RawChannel>,
            imp: ChannelImpl,
            pinned: PhantomPinned,
        ): ChannelHeap = ChannelHeap(
            rawCtorArg = raw,
            imp = imp,
            pinned = pinned,
        )

        public fun fromRaw(thisRef: ConstPtr): ChannelHeap = (UnresolvedTypeLayout<ChannelHeap>()).readNative((thisRef.cast()).rawAddress)
    }
}

public interface ChannelImpl {
    public fun sendResponse(callId: Int, message: UniquePtr<StringBuffer>)

    public fun sendNotification(message: UniquePtr<StringBuffer>)

    public fun flushProtocolNotifications()
}

public open class RawV8InspectorClient(
    public var cxxVtable: CxxVTable,
) {
    public companion object
}

public interface V8InspectorClientImpl {
    public fun runMessageLoopOnPause(contextGroupId: Int) {}

    public fun quitMessageLoopOnPause() {}

    public fun runIfWaitingForDebugger(contextGroupId: Int) {}

    public fun generateUniqueId(): Long {
        return 0L
        // 0 = let V8 pick a unique id itself
    }

    public fun consoleApiMessage(contextGroupId: Int, level: Int, message: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {}

    public fun ensureDefaultContextInGroup(contextGroupId: Int): Local<Context>? = null

    public fun resourceNameToUrl(resourceName: StringView): UniquePtr<StringBuffer>? = null
}

// V8 will hold onto a raw pointer to the RawV8InspectorClient, so we need to
// make sure it stays pinned.
public open class V8InspectorClientHeap internal constructor(
    rawCtorArg: UnsafeCell<RawV8InspectorClient>,
    // this doesn't need to be pinned, but it's convenient to keep it here
    // so we can access it from a pointer to the RawV8InspectorClient
    public var imp: V8InspectorClientImpl,
    public var pinned: PhantomPinned,
) {
    public var raw: UnsafeCell<RawV8InspectorClient> = rawCtorArg
        internal set

    public companion object {
        public operator fun invoke(
            raw: UnsafeCell<RawV8InspectorClient>,
            imp: V8InspectorClientImpl,
            pinned: PhantomPinned,
        ): V8InspectorClientHeap = V8InspectorClientHeap(
            rawCtorArg = raw,
            imp = imp,
            pinned = pinned,
        )

        public fun fromRaw(thisRef: ConstPtr): V8InspectorClientHeap = (UnresolvedTypeLayout<V8InspectorClientHeap>()).readNative((thisRef.cast()).rawAddress)
    }
}

public open class V8InspectorClient internal constructor(
    heapCtorArg: Pin<V8InspectorClientHeap>,
) {
    public var heap: Pin<V8InspectorClientHeap> = heapCtorArg
        internal set

    public open fun runMessageLoopOnPause(contextGroupId: Int) {
        run {
            v8InspectorV8InspectorClientRunMessageLoopOnPause(this.raw(), contextGroupId)
        }
    }

    public open fun quitMessageLoopOnPause() {
        v8InspectorV8InspectorClientQuitMessageLoopOnPause(this.raw())
    }

    public open fun runIfWaitingForDebugger(contextGroupId: Int) {
        run {
            v8InspectorV8InspectorClientRunIfWaitingForDebugger(this.raw(), contextGroupId)
        }
    }

    public open fun consoleApiMessage(contextGroupId: Int, level: Int, message: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: V8StackTrace) {
        run {
            v8InspectorV8InspectorClientConsoleApimessage(this.raw(), contextGroupId, level, message, url, lineNumber, columnNumber, stackTrace)
        }
    }

    public open fun generateUniqueId(): Long = v8InspectorV8InspectorClientGenerateUniqueId(this.raw())

    public open fun raw(): MutPtr = this.heap.raw.get()

    public open fun fmt(f: Formatter) {
        DebugStruct(f, "V8InspectorClient").finish()
    }

    public companion object {
        public operator fun invoke(
            heap: Pin<V8InspectorClientHeap>,
        ): V8InspectorClient = V8InspectorClient(
            heapCtorArg = heap,
        )

        public fun new(imp: V8InspectorClientImpl): V8InspectorClient {
            val heap1 =
                run {
                    val heap = Box.intoRaw(MaybeUninit.uninit(UnresolvedTypeLayout<V8InspectorClientHeap>()))
                    val raw = addrOfMut(heap.cast().raw)
                    v8InspectorV8InspectorClientBaseConstruct(raw.cast())
                    val impPtr = addrOfMut(heap.cast().imp)
                    impPtr.write(imp)
                    Box.intoPin(Box.fromRaw(heap.cast()))
                }
            return V8InspectorClient(heap = heap1)
        }
    }
}

public open class RawV8InspectorSession(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

public open class V8InspectorSession internal constructor(
    rawCtorArg: UniqueRef<RawV8InspectorSession>,
    // this isn't actually used, but it needs to live
    // as long as the session
    public var channel: Channel,
) : AutoCloseable {
    public var raw: UniqueRef<RawV8InspectorSession> = rawCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    public open fun dispatchProtocolMessage(message: StringView) {
        run {
            v8InspectorV8InspectorSessionDispatchProtocolMessage(this.raw.asPtr(), message)
        }
    }

    public open fun schedulePauseOnNextStatement(reason: StringView, detail: StringView) {
        run {
            v8InspectorV8InspectorSessionSchedulePauseOnNextStatement(this.raw.asPtr(), reason, detail)
        }
    }

    public open fun drop() {
        v8InspectorV8InspectorSessionDelete(this.raw.asPtr())
    }

    public companion object {
        public operator fun invoke(
            raw: UniqueRef<RawV8InspectorSession>,
            channel: Channel,
        ): V8InspectorSession = V8InspectorSession(
            rawCtorArg = raw,
            channel = channel,
        )

        public fun canDispatchMethod(method: StringView): Boolean = v8InspectorV8InspectorSessionCanDispatchMethod(method)
    }
}

// Note: in C++, this class is intended to be user-extensible, just like
// like `Task`, `Client`, `Channel`. In Rust this would ideally also be the
// case, but currently to obtain a `UniquePtr<StringBuffer>` is by making a
// copy using `StringBuffer.create()`.
public open class StringBuffer(
    public var cxxVtable: CxxVTable,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    // Note: make it possible to obtain a `UniquePtr<StringBuffer>` directly from
    // an owned `List<UByte>` or `List<UShort>`,
    // The C++ class definition does not declare `string()` to be a const method,
    // therefore we declare self as mutable here.
    // Note: figure out whether it'd be safe to assume a const receiver here.
    // That would make it possible to implement `Deref<Target = StringBuffer>`.
    public open fun string(): StringView = v8InspectorStringBufferString(this)

    public open fun drop() {
        v8InspectorStringBufferDelete(this)
    }

    public companion object {
        /**
         * This method copies contents.
         */
        public fun create(source: StringView): UniquePtr<StringBuffer> = v8InspectorStringBufferCreate(source)
    }
}

// Notes:
// * This class is ported, not wrapped using bindings.
// * Since Rust `repr(Boolean)` is not allowed, we're assuming that `Boolean` and
// `UByte` have the same size. This is assumption is checked in support.h'.
// Note: find/open upstream issue to allow @repr(Boolean) support.
public sealed class StringView {
    // Do not reorder!
    public class U16 internal constructor(valueCtorArg: CharacterArray<UShort>) : StringView() {
        public var value: CharacterArray<UShort> = valueCtorArg
            internal set

        public operator fun component1(): CharacterArray<UShort> = this.value

        public fun copy(value: CharacterArray<UShort> = this.value): U16 = U16(valueCtorArg = value)

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is U16) return false
            if (this.value != other.value) return false
            return true
        }

        override fun hashCode(): Int = this.value.hashCode()

        public companion object {
            public operator fun invoke(
                value: CharacterArray<UShort>,
            ): U16 = U16(
                valueCtorArg = value,
            )
        }
    }
    public class U8 internal constructor(valueCtorArg: CharacterArray<UByte>) : StringView() {
        public var value: CharacterArray<UByte> = valueCtorArg
            internal set

        public operator fun component1(): CharacterArray<UByte> = this.value

        public fun copy(value: CharacterArray<UByte> = this.value): U8 = U8(valueCtorArg = value)

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is U8) return false
            if (this.value != other.value) return false
            return true
        }

        override fun hashCode(): Int = this.value.hashCode()

        public companion object {
            public operator fun invoke(
                value: CharacterArray<UByte>,
            ): U8 = U8(
                valueCtorArg = value,
            )
        }
    }

    public open fun fmt(f: StringBuilder) {
        when (this) {
            is U16 -> {
                val (v) = this as U16
                f.append("$v")
            }
            is U8 -> {
                val (v1) = this as U8
                f.append("$v")
            }
        }
    }

    public open fun is8bit(): Boolean =
        when (this) {
            is U16 -> false
            is U8 -> true
        }

    public open fun isEmpty(): Boolean = this.len() == 0

    public open fun len(): Int =
        when (this) {
            is U16 -> {
                val (v) = this as U16
                v.len()
            }
            is U8 -> {
                val (v1) = this as U8
                v1.len()
            }
        }

    public open fun characters8(): List<UByte>? =
        when (this) {
            is U16 -> null
            is U8 -> {
                val (v) = this as U8
                v
            }
        }

    public open fun characters16(): List<UShort>? =
        when (this) {
            is U16 -> {
                val (v) = this as U16
                v
            }
            is U8 -> null
        }

    public open fun intoIter(): StringViewIterator = StringViewIterator(view = this, pos = 0)

    public companion object {
        public fun empty(): StringView = StringView.U8(CharacterArray.empty())

        public fun from(v: List<UByte>): StringView = StringView.U8(CharacterArray.from(v))

        public fun fromUShortSlice(v: List<UShort>): StringView = StringView.U16(CharacterArray.from(v))
    }
}

public open class CharacterArray<T>(
    public var mLength: Int,
    public var mCharacters: ConstPtr,
    public var phantom: Unit,
) {
    public open fun clone(): CharacterArray<T> = CharacterArray(mLength, mCharacters, phantom)

    public open fun len(): Int = this.mLength

    public open fun getAt(index: Int): T? =
        if (index < this.mLength) {
            (UnresolvedTypeLayout<T>()).readNative((this.mCharacters.add(index, UnresolvedTypeLayout<T>())).rawAddress)
        } else {
            null
        }

    public open fun deref(): List<T> {
        val mLength = this.mLength
        var mCharacters = this.mCharacters
        if (mCharacters.isNull()) {
            check(mLength == 0)
            mCharacters = NonNull.dangling().asPtr()
        }
        return linearSliceView(mCharacters, mLength.toInt(), UnresolvedTypeLayout<T>())
    }

    public companion object {
        public fun <T> from(v: List<T>): CharacterArray<T> = CharacterArray(mLength = v.size, mCharacters = v.asPtr(), phantom = Unit)
    }
}

public fun CharacterArray.Companion.empty(): CharacterArray<UByte> = CharacterArray(mLength = 0, mCharacters = ConstPtr(0L), phantom = Unit)

public fun CharacterArray<UByte>.fmt(f: StringBuilder) {
    f.append(this.iter().cloned().map(Char::from).joinToString(""))
}

public open class StringViewIterator(
    public var view: StringView,
    public var pos: Int,
) : Iterable<UShort> {
    override fun iterator(): Iterator<UShort> = object : AbstractIterator<UShort>() {
        override fun computeNext() {
            when (val v = this@StringViewIterator.next()) {
                null -> done()
                else -> setNext(v)
            }
        }
    }

    public open fun clone(): StringViewIterator = StringViewIterator(view, pos)

    public open fun next(): UShort? {
        val result =
            when (val matchVal = this.view) {
                is StringView.U16 -> {
                    val (v) = matchVal
                    (v.getAt(this.pos) ?: return null)
                }
                is StringView.U8 -> {
                    val (v1) = matchVal
                    UShort.from((v1.getAt(this.pos) ?: return null))
                }
            }
        this.pos += 1
        return result
    }

    public open fun len(): Int = this.view.len()

    public companion object
}

public sealed class V8InspectorClientTrustLevel(
    public val value: Int,
) {
    public data object Untrusted : V8InspectorClientTrustLevel(0)
    public data object FullyTrusted : V8InspectorClientTrustLevel(1)

    public fun rustEquals(other: V8InspectorClientTrustLevel): Boolean = this == other

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()
}

public open class RawV8Inspector(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

public open class V8Inspector internal constructor(
    rawCtorArg: UniqueRef<RawV8Inspector>,
    public var client: V8InspectorClient,
) : AutoCloseable {
    public var raw: UniqueRef<RawV8Inspector> = rawCtorArg
        internal set

    override fun close() {
        this.drop()
    }

    // note: in theory v8 could mutate through this pointer.
    // this is fine, though, because we never create a rust reference
    // to the actual RawV8Inspector, we only use raw pointers which
    // don't enforce the immutability guarantee
    public open fun raw(): MutPtr = this.raw.asPtr()

    public open fun connect(contextGroupId: Int, channel: Channel, state: StringView, clientTrustLevel: V8InspectorClientTrustLevel): V8InspectorSession {
        val raw = UniqueRef.fromRaw(v8InspectorV8InspectorConnect(this.raw(), contextGroupId, channel.raw(), state, clientTrustLevel))
        return V8InspectorSession(raw = raw, channel = channel)
    }

    /**
     * Note: this method deviates from the C++ API here because it's a lot of
     * work to bind the V8ContextInfo, which is not used elsewhere.
     */
    public open fun contextCreated(context: Local<Context>, contextGroupId: Int, humanReadableName: StringView, auxData: StringView) {
        run {
            v8InspectorV8InspectorContextCreated(this.raw(), context, contextGroupId, humanReadableName, auxData)
        }
    }

    public open fun contextDestroyed(context: Local<Context>) {
        v8InspectorV8InspectorContextDestroyed(this.raw(), context)
    }

    public open fun exceptionThrown(context: Local<Context>, message: StringView, exception: Local<Value>, detailedMessage: StringView, url: StringView, lineNumber: UInt, columnNumber: UInt, stackTrace: UniquePtr<V8StackTrace>, scriptId: Int): UInt = v8InspectorV8InspectorExceptionThrown(this.raw(), context, message, exception, detailedMessage, url, lineNumber, columnNumber, stackTrace.intoRaw(), scriptId)

    public open fun createStackTrace(stackTrace: Local<StackTrace>?): UniquePtr<V8StackTrace> = UniquePtr.fromRaw(v8InspectorV8InspectorCreateStackTrace(this.raw(), run { val optRecv0 = stackTrace; val optDefault0 = ConstPtr(0L); if (optRecv0 != null) optRecv0.let({ v -> v }) else optDefault0 }))

    public open fun drop() {
        v8InspectorV8InspectorDelete(this.raw())
    }

    public companion object {
        public operator fun invoke(
            raw: UniqueRef<RawV8Inspector>,
            client: V8InspectorClient,
        ): V8Inspector = V8Inspector(
            rawCtorArg = raw,
            client = client,
        )

        public fun create(isolate: Isolate, client: V8InspectorClient): V8Inspector {
            val raw = UniqueRef.fromRaw(v8InspectorV8InspectorCreate(isolate.asRealPtr(), client.raw()))
            return V8Inspector(raw = raw, client = client)
        }
    }
}

public open class V8StackTrace(
    public var cxxVtable: CxxVTable,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun drop() {
        v8InspectorV8StackTraceDelete(this)
    }

    public companion object
}

// Note(bnoordhuis) This needs to be fleshed out more but that can wait
// until it's actually needed.
