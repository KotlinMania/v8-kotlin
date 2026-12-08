// port-lint: tests isolate_create_params.rs
package io.github.kotlinmania.v8.isolatecreateparams

public class IsolateCreateParamsInlineTests {
    @kotlin.test.Test
    public fun createParamDefaults() {
        val params = CreateParams.default()
        check(params.raw.allowAtomicsWait)
    }
}
