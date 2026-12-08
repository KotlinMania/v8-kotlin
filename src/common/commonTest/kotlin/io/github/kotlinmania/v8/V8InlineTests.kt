package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.std.sync.once.Once
import io.github.kotlinmania.v8.platform.newDefaultPlatform
import io.github.kotlinmania.v8.v8.initialize
import io.github.kotlinmania.v8.v8.initializePlatform

// # Example
//
// ```kotlin
// val platform = newDefaultPlatform(0, false).makeShared()
// V8.initializePlatform(platform)
// V8.initialize()
// val isolate = Isolate.new(Unit)
// val scope = pin(HandleScope.new(isolate))
// val scope1 = scope.init()
// val context = Context.new(scope1, Unit)
// val scope2 = ContextScope.new(scope1, context)
// val code = String.new(scope2, "'Hello' + ' World!'").unwrap()
// println("javascript code: ${code.toRustStringLossy(scope2)}")
// val script = Script.compile(scope2, code, null).unwrap()
// val result = script.run(scope2).unwrap()
// val result1 = result.toString(scope2).unwrap()
// println("result: ${result1.toRustStringLossy(scope2)}")
// ```

public class V8InlineTests {
    @kotlin.test.Test
    public fun initializeV8() {
        val INIT: Once = Once.new()
        INIT.callOnce({
            initializePlatform(newDefaultPlatform(0u, false).makeShared())
            initialize()
        })
    }
}
