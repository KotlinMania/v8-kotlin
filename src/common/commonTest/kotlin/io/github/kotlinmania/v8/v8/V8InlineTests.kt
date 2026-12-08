// port-lint: tests V8.rs
package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.v8.GlobalState.*

public fun interface FnCallback {
    public operator fun invoke(file: ConstPtr, line: CInt, message: ConstPtr)
}

// __IsSandboxEnabled is used for testing that sandbox is actually
// enabled and is not a stable API
public expect fun v8V8IsSandboxEnabled(): Boolean

public fun isSandboxed(): Boolean = v8V8IsSandboxEnabled()

public class V8TestSandboxUseInlineTests {
    @kotlin.test.Test
    public fun testSandboxOn() {
        check(isSandboxed())
    }

    @kotlin.test.Test
    public fun testSandboxOff() {
        check(!isSandboxed())
    }
}
