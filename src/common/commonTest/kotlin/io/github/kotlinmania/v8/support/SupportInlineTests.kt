// port-lint: tests support.rs
package io.github.kotlinmania.v8.support

import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.forget
import io.github.kotlinmania.rustlang.core.mem.take
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt as Int
import io.github.kotlinmania.rustlang.core.ffi.primitives.CLong as Long

public open class MockSharedObj(
    public var inner: UInt,
) : Shared<MockSharedObj> {
    public companion object {
        public fun typeLayout(): TypeLayout<MockSharedObj> =
            object : TypeLayout<MockSharedObj> {
                override val alignBytes: Long = 4L
                override val sizeBytes: Long = 4L
                override fun readNative(addr: Long): MockSharedObj =
                    MockSharedObj(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: MockSharedObj) {
                    (PrimitiveLayouts.U32).writeNative(addr, value.inner)
                }
                override fun readBytes(buf: ByteArray, offset: Int): MockSharedObj =
                    MockSharedObj(
                        (PrimitiveLayouts.U32).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: MockSharedObj) {
                    (PrimitiveLayouts.U32).writeBytes(buf, offset, value.inner)
                }
            }

        public val INSTANCE_A: MockSharedObj = MockSharedObj(inner = 11111u)

        public val INSTANCE_B: MockSharedObj = MockSharedObj(inner = 22222u)

        public val SHARED_PTR_BASE_A: SharedPtrBase<MockSharedObj> = SharedPtrBase(intArrayOf(1, 1), Unit)

        public val SHARED_PTR_BASE_B: SharedPtrBase<MockSharedObj> = SharedPtrBase(intArrayOf(2, 2), Unit)

        public fun clone(arg0: SharedPtrBase<MockSharedObj>): SharedPtrBase<MockSharedObj> {
            error("unsupported")
        }

        public fun fromUniquePtr(arg0: UniquePtr<MockSharedObj>): SharedPtrBase<MockSharedObj> {
            error("unsupported")
        }

        public fun get(p: SharedPtrBase<MockSharedObj>): ConstPtr =
            when {
                p == MockSharedObj.SHARED_PTR_BASE_A -> MockSharedObj.INSTANCE_A
                p == MockSharedObj.SHARED_PTR_BASE_B -> MockSharedObj.INSTANCE_B
                p == ConstPtr(0L) -> {
                    val p1 = p
                    ConstPtr(0L)
                }
                else -> error("unreachable")
            }

        public fun reset(p: SharedPtrBase<MockSharedObj>) {
            forget(take(p))
        }

        public fun useCount(p: SharedPtrBase<MockSharedObj>): Long =
            when {
                p == MockSharedObj.SHARED_PTR_BASE_A -> 1L
                p == MockSharedObj.SHARED_PTR_BASE_B -> 2L
                p == 0L -> {
                    val p1 = p
                    0L
                }
                else -> error("unreachable")
            }
    }
}

public class SupportInlineTests {
    @kotlin.test.Test
    public fun sharedPtrAndSharedRef() {
        val sharedPtrA1 = SharedPtr(MockSharedObj.SHARED_PTR_BASE_A)
        check(!sharedPtrA1.isNull())
        sharedPtrA1.assertUseCountEq(1)
        val sharedRefA: SharedRef = sharedPtrA1.take()!!
        check(sharedRefA.inner == 11111)
        sharedRefA.assertUseCountEq(1)
        check(sharedPtrA1.isNull())
        sharedPtrA1.assertUseCountEq(0)
        val sharedPtrA2: SharedPtr = sharedRefA.into()
        check(!sharedPtrA2.isNull())
        sharedPtrA2.assertUseCountEq(1)
        check(sharedPtrA2.unwrap().inner == 11111)
        val sharedPtrB1 = SharedPtr(MockSharedObj.SHARED_PTR_BASE_B)
        check(!sharedPtrB1.isNull())
        sharedPtrB1.assertUseCountEq(2)
        val sharedRefB: SharedRef = sharedPtrB1.take()!!
        check(sharedRefB.inner == 22222)
        sharedRefB.assertUseCountEq(2)
        check(sharedPtrB1.isNull())
        sharedPtrB1.assertUseCountEq(0)
        val sharedPtrB2: SharedPtr = sharedRefB.into()
        check(!sharedPtrB2.isNull())
        sharedPtrB2.assertUseCountEq(2)
        check(sharedPtrB2.unwrap().inner == 22222)
    }

    @kotlin.test.Test
    public fun sharedPtrUseCountAssertionFailed() {
        val panic = kotlin.test.assertFails(block = fun() {
            val sharedPtr: SharedPtr<MockSharedObj> = SharedPtr.default()
            sharedPtr.assertUseCountEq(3)
        })
        kotlin.test.assertTrue(panic.message?.contains("assertion failed: `SharedPtr<v8::support::tests::MockSharedObj>` reference count does not match expectation") == true)
    }

    @kotlin.test.Test
    public fun sharedRefUseCountAssertionFailed() {
        val panic = kotlin.test.assertFails(block = fun() {
            val sharedRef = SharedRef(MockSharedObj.SHARED_PTR_BASE_B)
            sharedRef.assertUseCountEq(7)
        })
        kotlin.test.assertTrue(panic.message?.contains("assertion failed: `SharedRef<v8::support::tests::MockSharedObj>` reference count does not match expectation") == true)
    }
}
