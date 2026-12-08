// port-lint: tests array_buffer.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.rustlang.core.sync.atomic.store
import io.github.kotlinmania.v8.platform.newDefaultPlatform
import io.github.kotlinmania.v8.v8.initialize
import io.github.kotlinmania.v8.v8.initializePlatform

public fun interface FnCallback {
    public operator fun invoke(data: MutPtr, byteLength: ULong, deleterData: MutPtr)
}

public fun interface FnCallback1 {
    public operator fun invoke(handle: ConstPtr, len: ULong): MutPtr
}

public fun interface FnCallback2 {
    public operator fun invoke(handle: ConstPtr, data: MutPtr, len: ULong)
}

public fun interface FnCallback3 {
    public operator fun invoke(handle: ConstPtr)
}

public class ArrayBufferInlineTests {
    @kotlin.test.Test
    public fun testRustAllocator() {
        fun allocate(arg0: AtomicUsize, arg1: Int): MutPtr {
            error("unsupported")
        }
        fun allocateUninitialized(arg0: AtomicUsize, arg1: Int): MutPtr {
            error("unsupported")
        }
        fun free(arg0: AtomicUsize, arg1: MutPtr, arg2: Int) {
            error("unsupported")
        }
        fun drop(x: ConstPtr) {
            run {
                val arc = Arc.fromRaw(x)
                arc.store(42, Ordering.SeqCst)
            }
        }
        val retval = AtomicUsize.new(0)
        val vtable: RustAllocatorVtable<AtomicUsize> = RustAllocatorVtable(allocate = ::allocate, allocateUninitialized = ::allocateUninitialized, free = ::free, drop = ::drop)
        newRustAllocator(Arc.intoRaw(retval.clone()), vtable)
        check(retval.load(Ordering.SeqCst) == 42)
        check(Arc.strongCount(retval) == 1)
    }

    @kotlin.test.Test
    public fun testDefaultAllocator() {
        initializePlatform(newDefaultPlatform(0u, false).makeShared())
        initialize()
        newDefaultAllocator()
    }
}
