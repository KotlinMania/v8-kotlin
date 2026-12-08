// port-lint: tests tests/test_single_threaded_default_platform.rs
package io.github.kotlinmania.v8.testsinglethreadeddefaultplatform

public class TestSingleThreadedDefaultPlatformTests {
    @kotlin.test.Test
    public fun singleThreadedDefaultPlatform() {
        V8.setFlagsFromString("--single_threaded")
        V8.initializePlatform(newSingleThreadedDefaultPlatform(false).makeShared())
        V8.initialize()
        run {
            val isolate = Isolate.new(Unit)
            scope(scope, isolate)
            val context = Context.new(scope, Unit)
            val scope = ContextScope.new(scope, context)
            val source = String.new(scope, "Math.random()").unwrap()
            val script = Script.compile(scope, source, null).unwrap()
            val result = script.run(scope).unwrap()
            result.toString(scope).unwrap()
        }
        V8.dispose()
        V8.disposePlatform()
    }
}
