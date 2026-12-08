// port-lint: tests tests/test_concurrent_isolate_creation_and_disposal.rs
package io.github.kotlinmania.v8.testconcurrentisolatecreationanddisposal

public class TestConcurrentIsolateCreationAndDisposalTests {
    @kotlin.test.Test
    public fun concurrentIsolateCreationAndDisposal() {
        val platform = newDefaultPlatform(0, false).makeShared()
        V8.initializePlatform(platform)
        V8.initialize()
        for (round in 0 until 1000) {
            println("round $round")
            val threads =
                repeatWith({
                    spawn({
                        Isolate.new(Default.default())
                    })
                }).take(16).collect<Vec>()
            for (joinHandle in threads) {
                joinHandle.join().unwrap()
            }
        }
        V8.dispose()
        V8.disposePlatform()
    }
}
