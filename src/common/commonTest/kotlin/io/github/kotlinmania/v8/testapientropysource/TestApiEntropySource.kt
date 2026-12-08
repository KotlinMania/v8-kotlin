// port-lint: tests tests/test_api_entropy_source.rs
package io.github.kotlinmania.v8.testapientropysource

import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchAdd
import io.github.kotlinmania.rustlang.core.sync.atomic.load

public var CALLS: AtomicUsize = AtomicUsize.new(0)

public class TestApiEntropySourceTests {
    @kotlin.test.Test
    public fun setEntropySource() {
        val N: Int = 3
        V8.setEntropySource({ buf ->
            CALLS.fetchAdd(1, Ordering.SeqCst)
            for (c in buf) {
                c = 42
            }
            true
        })
        V8.initializePlatform(newUnprotectedDefaultPlatform(0, false).makeShared())
        V8.initialize()
        // Assumes that every isolate creates a PRNG from scratch, which is currently true.
        val results = mutableListOf()
        for (unused in 0 until N) {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "Math.random()").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            val result = script.run(scope).unwrap()
            val result1 = result.toString(scope).unwrap()
            val result2 = result1.toRustStringLossy(scope)
            results.add(result2)
        }
        run {
            V8.dispose()
        }
        V8.disposePlatform()
        // All runs should have produced the same value.
        check(results.size == N)
        results.dedup()
        check(results.size == 1)
        // Doesn't have to be exactly N because V8 also calls
        // the EntropySource for things like hash seeds and ASLR.
        check(CALLS.load(Ordering.SeqCst) >= N)
    }
}
