// port-lint: tests tests/test_simple_external.rs
package io.github.kotlinmania.v8.testsimpleexternal

import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public class TestSimpleExternalTestSimpleExternalTests {
    @kotlin.test.Test
    public fun test() {
        V8.setFlagsFromString("--no_freeze_flags_after_init --expose_gc --harmony-shadow-realm --allow_natives_syntax --turbo_fast_api_calls --js-source-phase-imports")
        V8.initializePlatform(newDefaultPlatform(0, false).makeShared())
        V8.initialize()
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val ex1Value = mutPtrFromRustCast(Box.intoRaw(1234567))
        val ex1HandleA = External.new(scope, ex1Value)
        check(ex1HandleA.value() == ex1Value)
        val bValue = mutPtrFromRustCast(Box.intoRaw(2334567))
        val ex1HandleB = External.new(scope, bValue)
        check(ex1HandleB.value() == bValue)
        val ex2Value = mutPtrFromRustCast(Box.intoRaw(2334567))
        val ex3Value = mutPtrFromRustCast(Box.intoRaw(-2))
        val ex2HandleA = External.new(scope, ex2Value)
        val ex3HandleA = External.new(scope, ex3Value)
        check(ex1HandleA != ex2HandleA)
        check(ex2HandleA != ex3HandleA)
        check(ex3HandleA != ex1HandleA)
        check(ex2Value != ex3Value)
        check(ex2HandleA.value() == ex2Value)
        check(ex3HandleA.value() == ex3Value)
        (Box.fromRaw(MutPtr(ex1Value.rawAddress, ex1Value.rawMeta))).let { }
        (Box.fromRaw(MutPtr(bValue.rawAddress, bValue.rawMeta))).let { }
        (Box.fromRaw(MutPtr(ex2Value.rawAddress, ex2Value.rawMeta))).let { }
        (Box.fromRaw(MutPtr(ex3Value.rawAddress, ex3Value.rawMeta))).let { }
    }
}
