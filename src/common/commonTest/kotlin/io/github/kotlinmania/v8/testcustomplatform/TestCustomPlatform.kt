// port-lint: tests tests/test_custom_platform.rs
package io.github.kotlinmania.v8.testcustomplatform

import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchAdd
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.rustlang.core.sync.atomic.store

public open class TestPlatformImpl(
    public var postTaskCount: AtomicUsize,
    public var postDelayedTaskCount: AtomicUsize,
) : PlatformImpl {
    public open fun postTask(isolatePtr: MutPtr) {
        this.postTaskCount.fetchAdd(1, Ordering.SeqCst)
    }

    public open fun postNonNestableTask(isolatePtr: MutPtr) {
        this.postTaskCount.fetchAdd(1, Ordering.SeqCst)
    }

    public open fun postDelayedTask(isolatePtr: MutPtr, delayInSeconds: Double) {
        this.postDelayedTaskCount.fetchAdd(1, Ordering.SeqCst)
    }

    public open fun postNonNestableDelayedTask(isolatePtr: MutPtr, delayInSeconds: Double) {
        this.postDelayedTaskCount.fetchAdd(1, Ordering.SeqCst)
    }

    public open fun postIdleTask(isolatePtr: MutPtr) {
        this.postTaskCount.fetchAdd(1, Ordering.SeqCst)
    }

    public companion object
}

public class TestCustomPlatformTests {
    @kotlin.test.Test
    public fun customPlatformForegroundTaskNotification() {
        val postTaskCount = AtomicUsize.new(0)
        val postDelayedTaskCount = AtomicUsize.new(0)
        val platformImpl = TestPlatformImpl(postTaskCount = postTaskCount.clone(), postDelayedTaskCount = postDelayedTaskCount.clone())
        V8.setFlagsFromString("--allow-natives-syntax")
        V8.initializePlatform(newCustomPlatform(0, false, true, platformImpl).makeShared())
        V8.initialize()
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            // Basic JS execution should work with the custom platform.
            val source = String.new(scope, "1 + 2").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            val result = script.run(scope).unwrap()
            val result1 = result.uint32Value(scope).unwrap()
            check(result1 == 3)
            // Reset counters before the Atomics test.
            postTaskCount.store(0, Ordering.SeqCst)
            // Atomics.waitAsync posts a foreground task when notified.
            // This verifies the custom platform receives the callback.
            val source1 = "\n      const sab = new SharedArrayBuffer(16);\n      const i32a = new Int32Array(sab);\n      const result = Atomics.waitAsync(i32a, 0, 0);\n      Atomics.notify(i32a, 0, 1);\n    "
            val source2 = String.new(scope, source1).unwrap()
            val script1 = Script.compile(scope, source2, null).unwrap()
            script1.run(scope).unwrap()
            // Pump the message loop to process the foreground task.
            while (Platform.pumpMessageLoop(V8.getCurrentPlatform(), scope, false)) {
                // do nothing
            }
        }
        // The custom platform should have received at least one foreground task
        // notification from the Atomics.waitAsync/notify sequence.
        val tasks = postTaskCount.load(Ordering.SeqCst)
        check(tasks > 0) { "expected at least one post_task callback, got $tasks" }
        V8.dispose()
        V8.disposePlatform()
    }
}
