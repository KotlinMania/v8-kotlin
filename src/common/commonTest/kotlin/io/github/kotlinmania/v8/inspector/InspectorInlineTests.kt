// port-lint: tests inspector.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.inspector

import io.github.kotlinmania.rustlang.alloc.string
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering.SeqCst
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchAdd
import io.github.kotlinmania.rustlang.core.sync.atomic.swap
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.support.UniquePtr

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

public var MESSAGE: List<UByte> = "Hello Pluto!".encodeToByteArray().map { it.toUByte() }

public var CALL_COUNT: AtomicUsize = AtomicUsize.new(0)

// Using repr(C) to preserve field ordering and test that everything works
// when the ChannelBase field is not the first element of the struct.
public open class TestChannel(
    public var field1: Int,
    public var field2: ULong,
) : ChannelImpl {
    public override fun sendResponse(callId: Int, message: UniquePtr<StringBuffer>) {
        check(callId == 999)
        check(message.asMut().unwrap().string().len() == MESSAGE.size)
        this.logCall()
    }

    public override fun sendNotification(message: UniquePtr<StringBuffer>) {
        check(message.asMut().unwrap().string().len() == MESSAGE.size)
        this.logCall()
    }

    public override fun flushProtocolNotifications() {
        this.logCall()
    }

    public open fun logCall() {
        check(this.field1 == -42)
        check(this.field2 == 420uL)
        CALL_COUNT.fetchAdd(1, SeqCst)
    }

    public companion object {
        public fun typeLayout(): TypeLayout<TestChannel> =
            object : TypeLayout<TestChannel> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 16L
                override fun readNative(addr: Long): TestChannel =
                    TestChannel(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                override fun writeNative(addr: Long, value: TestChannel) {
                    (PrimitiveLayouts.I32).writeNative(addr, value.field1)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.field2)
                }
                override fun readBytes(buf: ByteArray, offset: Int): TestChannel =
                    TestChannel(
                        (PrimitiveLayouts.I32).readBytes(buf, offset),
                        (PrimitiveLayouts.U64).readBytes(buf, offset + 8),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: TestChannel) {
                    (PrimitiveLayouts.I32).writeBytes(buf, offset, value.field1)
                    (PrimitiveLayouts.U64).writeBytes(buf, offset + 8, value.field2)
                }
            }

        public fun new(): TestChannel = TestChannel(field1 = -42, field2 = 420uL)
    }
}

public class InspectorInlineTests {
    @kotlin.test.Test
    public fun testChannel() {
        val channel = TestChannel.new()
        val msgView = StringView.from(MESSAGE)
        channel.sendResponse(999, StringBuffer.create(msgView))
        check(CALL_COUNT.swap(0, SeqCst) == 1)
        channel.sendNotification(StringBuffer.create(msgView))
        check(CALL_COUNT.swap(0, SeqCst) == 1)
        channel.flushProtocolNotifications()
        check(CALL_COUNT.swap(0, SeqCst) == 1)
    }
}

public class InspectorInlineTests2 {
    @kotlin.test.Test
    public fun stringViewDisplay() {
        val ok: UShortArray = ushortArrayOf(111u.toUShort(), 107u.toUShort())
        check("ok" == "${StringView.from(ok)}")
        check("ok" == (StringView.from("ok".encodeToByteArray().map { it.toUByte() })).toString())
        check("ØÞ" == "${StringView.from(listOf(216u.toUByte(), 222u.toUByte()))}")
    }
}

// Note(bnoordhuis) This needs to be fleshed out more but that can wait
// until it's actually needed.
