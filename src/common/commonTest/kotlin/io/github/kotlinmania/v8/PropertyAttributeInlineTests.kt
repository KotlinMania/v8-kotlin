// port-lint: tests property_attribute.rs
package io.github.kotlinmania.v8

public class PropertyAttributeInlineTests {
    @kotlin.test.Test
    public fun testAttr() {
        check(PropertyAttribute.NONE == null)
        check(!PropertyAttribute.NONE.isReadOnly())
        check(!PropertyAttribute.NONE.isDontEnum())
        check(!PropertyAttribute.NONE.isDontDelete())
        check(!PropertyAttribute.READ_ONLY == null)
        check(PropertyAttribute.READ_ONLY.isReadOnly())
        check(!PropertyAttribute.READ_ONLY.isDontEnum())
        check(!PropertyAttribute.READ_ONLY.isDontDelete())
        check(!PropertyAttribute.DONT_ENUM == null)
        check(!PropertyAttribute.DONT_ENUM.isReadOnly())
        check(PropertyAttribute.DONT_ENUM.isDontEnum())
        check(!PropertyAttribute.DONT_ENUM.isDontDelete())
        check(!PropertyAttribute.DONT_DELETE == null)
        check(!PropertyAttribute.DONT_DELETE.isReadOnly())
        check(!PropertyAttribute.DONT_DELETE.isDontEnum())
        check(PropertyAttribute.DONT_DELETE.isDontDelete())
        check(PropertyAttribute.NONE == Unit)
        check(PropertyAttribute.READ_ONLY == PropertyAttribute.NONE or PropertyAttribute.READ_ONLY)
        val attr = PropertyAttribute.READ_ONLY or PropertyAttribute.DONT_ENUM
        check(!attr == null)
        check(attr.isReadOnly())
        check(attr.isDontEnum())
        check(!attr.isDontDelete())
        val attr1 = PropertyAttribute.READ_ONLY or PropertyAttribute.READ_ONLY or PropertyAttribute.DONT_ENUM
        check(!attr1 == null)
        check(attr1.isReadOnly())
        check(attr1.isDontEnum())
        check(!attr1.isDontDelete())
    }
}
