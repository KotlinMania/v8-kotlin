// port-lint: source number.rs
package io.github.kotlinmania.v8.number

import io.github.kotlinmania.rustlang.core.alloc.layout.Layout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Int32
import io.github.kotlinmania.v8.Integer
import io.github.kotlinmania.v8.Number
import io.github.kotlinmania.v8.Uint32
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8NumberNew(isolate: MutPtr, value: Double): ConstPtr

public expect fun v8NumberValue(thisRef: ConstPtr): Double

public expect fun v8IntegerNew(isolate: MutPtr, value: Int): ConstPtr

public expect fun v8IntegerNewFromUnsigned(isolate: MutPtr, value: UInt): ConstPtr

public expect fun v8IntegerValue(thisRef: ConstPtr): Long

public expect fun v8Uint32Value(thisRef: ConstPtr): UInt

public expect fun v8Int32Value(thisRef: ConstPtr): Int

public fun Number.Companion.new(scope: PinScope<Unit>, value: Double): Local<Number> = scope.castLocal({ sd -> v8NumberNew(sd.getIsolatePtr(), value) }).unwrap()

public fun Number.value(): Double = v8NumberValue(this)

public fun Integer.Companion.new(scope: PinScope<Unit>, value: Int): Local<Integer> = scope.castLocal({ sd -> v8IntegerNew(sd.getIsolatePtr(), value) }).unwrap()

public fun Integer.Companion.newFromUnsigned(scope: PinScope<Unit>, value: UInt): Local<Integer> =
    scope.castLocal({ sd ->
        v8IntegerNewFromUnsigned(sd.getIsolatePtr(), value)
    }).unwrap()

public fun Integer.value(): Long = v8IntegerValue(this)

/**
 * Internal helper function to produce a handle containing a SMI zero value,
 * without the need for the caller to provide (or have entered) a
 * `HandleScope`.
 */
public fun Integer.Companion.zero(): Local<Integer> {
    // The SMI representation of zero is also zero. In debug builds, double
    // check this, so in the unlikely event that V8 changes its internal
    // representation of SMIs such that this invariant no longer holds, we'd
    // catch it.
    val ZERO_SMI: Int = 0
    val zeroRaw = (constPtrFromRustCast(ZERO_SMI)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
    val zeroNn = NonNull.newUnchecked(zeroRaw)
    val zeroLocal = Local.fromNonNull(zeroNn)
    check(Layout.new<Int>(typeLayoutT = PrimitiveLayouts.USIZE32) == Layout.new<Local<Integer>>(typeLayoutT = UnresolvedTypeLayout<Local<Integer>>()))
    check(zeroLocal.value() == 0)
    return zeroLocal
}

public fun Uint32.value(): UInt = v8Uint32Value(this)

public fun Int32.value(): Int = v8Int32Value(this)
