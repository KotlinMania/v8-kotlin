// port-lint: tests property_handler_flags.rs
package io.github.kotlinmania.v8

public class PropertyHandlerFlagsInlineTests {
    @kotlin.test.Test
    public fun testAttr() {
        check(PropertyHandlerFlags.NONE == null)
        check(!PropertyHandlerFlags.NONE.isNonMasking())
        check(!PropertyHandlerFlags.NONE.isOnlyInterceptStrings())
        check(!PropertyHandlerFlags.NONE.isHasNoSideEffect())
        check(!PropertyHandlerFlags.NON_MASKING == null)
        check(PropertyHandlerFlags.NON_MASKING.isNonMasking())
        check(!PropertyHandlerFlags.NON_MASKING.isOnlyInterceptStrings())
        check(!PropertyHandlerFlags.NON_MASKING.isHasNoSideEffect())
        check(!PropertyHandlerFlags.ONLY_INTERCEPT_STRINGS == null)
        check(!PropertyHandlerFlags.ONLY_INTERCEPT_STRINGS.isNonMasking())
        check(PropertyHandlerFlags.ONLY_INTERCEPT_STRINGS.isOnlyInterceptStrings())
        check(!PropertyHandlerFlags.ONLY_INTERCEPT_STRINGS.isHasNoSideEffect())
        check(!PropertyHandlerFlags.HAS_NO_SIDE_EFFECT == null)
        check(!PropertyHandlerFlags.HAS_NO_SIDE_EFFECT.isNonMasking())
        check(!PropertyHandlerFlags.HAS_NO_SIDE_EFFECT.isOnlyInterceptStrings())
        check(PropertyHandlerFlags.HAS_NO_SIDE_EFFECT.isHasNoSideEffect())
        check(PropertyHandlerFlags.NONE == Unit)
        val attr = PropertyHandlerFlags.ONLY_INTERCEPT_STRINGS or PropertyHandlerFlags.HAS_NO_SIDE_EFFECT or PropertyHandlerFlags.NON_MASKING
        check(!attr == null)
        check(attr.isNonMasking())
        check(attr.isOnlyInterceptStrings())
        check(attr.isHasNoSideEffect())
    }
}
