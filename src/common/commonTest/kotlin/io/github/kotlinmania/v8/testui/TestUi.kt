// port-lint: tests tests/test_ui.rs
package io.github.kotlinmania.v8.testui

// Don't run UI tests on emulated environment or nightly build.
public fun ui() {
    // This environment variable tells build.rs that we're running trybuild tests,
    // so it won't rebuild V8.
    run {
        setVar("DENO_TRYBUILD", "1")
        setVar("RUSTY_V8_SRC_BINDING_PATH", env("RUSTY_V8_SRC_BINDING_PATH"))
    }
    val t = TestCases.new()
    t.compileFail("tests/compile_fail/*.rs")
}
