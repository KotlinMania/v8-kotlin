// port-lint: tests tests/test_platform_atomics_pump_message_loop.rs
package io.github.kotlinmania.v8.testplatformatomicspumpmessageloop

public class TestPlatformAtomicsPumpMessageLoopTests {
    @kotlin.test.Test
    public fun atomicsPumpMessageLoop() {
        V8.setFlagsFromString("--allow-natives-syntax")
        V8.initializePlatform(newUnprotectedDefaultPlatform(0, false).makeShared())
        V8.initialize()
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val source = "\n    function assertEquals(a, b) {\n      if (a === b) return;\n      throw a + \" does not equal \" + b;\n    }\n\n    const sab = new SharedArrayBuffer(16);\n    const i32a = new Int32Array(sab);\n\n    let resolved = false;\n    (function() {\n      const result = Atomics.waitAsync(i32a, 0, 0);\n      result.value.then(\n        (value) => { assertEquals(\"ok\", value); resolved = true; },\n        () => { assertUnreachable();\n      });\n    })();\n\n    const notify_return_value = Atomics.notify(i32a, 0, 1);\n    assertEquals(1, notify_return_value);\n    assertEquals(0, %AtomicsNumWaitersForTesting(i32a, 0));\n    assertEquals(1, %AtomicsNumUnresolvedAsyncPromisesForTesting(i32a, 0));\n  "
        val source1 = String.new(scope, source).unwrap()
        val script = Script.compile(scope, source1, null).unwrap()
        script.run(scope).unwrap()
        while (Platform.pumpMessageLoop(V8.getCurrentPlatform(), scope, false)) {
            // do nothing
        }
        val source2 = "\n    assertEquals(0, %AtomicsNumUnresolvedAsyncPromisesForTesting(i32a, 0));\n  "
        val source21 = String.new(scope, source2).unwrap()
        val script2 = Script.compile(scope, source21, null).unwrap()
        script2.run(scope).unwrap()
    }
}
