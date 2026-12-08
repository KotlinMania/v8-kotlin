// port-lint: tests tests/test_api_flags.rs
package io.github.kotlinmania.v8.testapiflags

public class TestApiFlagsTests {
    // Tests from the same file run in a single process. That's why this test
    // is in its own file, because changing flags affects the whole process.
    @kotlin.test.Test
    public fun setFlagsFromString() {
        V8.setFlagsFromString("--use_strict")
        V8.initializePlatform(newUnprotectedDefaultPlatform(0, false).makeShared())
        V8.initialize()
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        val scope = ContextScope.new(scope, context)
        val source = "(function() { return this })()"
        val source1 = String.new(scope, source).unwrap()
        val script = Script.compile(scope, source1, null).unwrap()
        val result = script.run(scope).unwrap()
        check(result.isUndefined())
        // Because of --useStrict.
    }
}
