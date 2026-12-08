// port-lint: source bigint.rs
package io.github.kotlinmania.v8.bigint

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.asPtr
import io.github.kotlinmania.v8.BigInt
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8BigIntNew(isolate: MutPtr, value: Long): ConstPtr

public expect fun v8BigIntNewFromUnsigned(isolate: MutPtr, value: ULong): ConstPtr

public expect fun v8BigIntNewFromWords(context: ConstPtr, signBit: Int, wordCount: Int, words: ConstPtr): ConstPtr

public expect fun v8BigIntUint64Value(thisRef: ConstPtr, lossless: MutPtr): ULong

public expect fun v8BigIntInt64Value(thisRef: ConstPtr, lossless: MutPtr): Long

public expect fun v8BigIntWordCount(thisRef: ConstPtr): Int

public expect fun v8BigIntToWordsArray(thisRef: ConstPtr, signBit: MutPtr, wordCount: MutPtr, words: MutPtr)

public fun BigInt.Companion.newFromI64(scope: PinScope<Unit>, value: Long): Local<BigInt> = scope.castLocal({ sd -> v8BigIntNew(sd.getIsolatePtr(), value) }).unwrap()

public fun BigInt.Companion.newFromU64(scope: PinScope<Unit>, value: ULong): Local<BigInt> =
    scope.castLocal({ sd ->
        v8BigIntNewFromUnsigned(sd.getIsolatePtr(), value)
    }).unwrap()

/**
 * Creates a new BigInt object using a specified sign bit and a
 * specified list of digits/words.
 * The resulting number is calculated as:
 *
 * (-1)^signBit * (words[0] * (2^64)^0 + words[1] * (2^64)^1 + ...)
 */
public fun BigInt.Companion.newFromWords(scope: PinScope<Unit>, signBit: Boolean, words: List<ULong>): Local<BigInt>? =
    scope.castLocal({ sd ->
        v8BigIntNewFromWords(sd.getCurrentContext(), (if (signBit) 1 else 0), words.size, words.asPtr())
    })

/**
 * Returns the value of this BigInt as an unsigned 64-bit integer, and a
 * `Boolean` indicating that the conversion was lossless when `true`.
 * The boolean value will be `false` if the return value was truncated or wrapped around,
 * in particular if the BigInt is negative.
 */
public fun BigInt.u64Value(): Pair<ULong, Boolean> {
    val lossless = MaybeUninit.uninit(UnresolvedTypeLayout<Pair<ULong, Boolean>>())
    val v = v8BigIntUint64Value(this, lossless.asMutPtr())
    val lossless1 = lossless.assumeInit()
    return Pair(v, lossless1)
}

/**
 * Returns the value of this BigInt as a signed 64-bit integer, and a `Boolean`
 * indicating that the conversion was lossless when `true`.
 * The boolean value will be `false` if the return value was truncated or wrapped around.
 */
public fun BigInt.i64Value(): Pair<Long, Boolean> {
    val lossless = MaybeUninit.uninit(UnresolvedTypeLayout<Pair<Long, Boolean>>())
    val v = v8BigIntInt64Value(this, lossless.asMutPtr())
    val lossless1 = lossless.assumeInit()
    return Pair(v, lossless1)
}

/**
 * Returns the number of 64-bit words needed to store the result of
 * `toWordsArray`.
 */
public fun BigInt.wordCount(): Int = v8BigIntWordCount(this)

/**
 * Converts this BigInt to a (signBit, words) pair. `signBit` will be true
 * if this BigInt is negative. If `words` has too few elements, the result will
 * be truncated to fit.
 */
public fun BigInt.toWordsArray(words: MutableList<ULong>): Pair<Boolean, MutableList<ULong>> {
    val signBit = MaybeUninit.uninit(UnresolvedTypeLayout<Pair<Boolean, MutableList<ULong>>>())
    val localStorageL120C4 = AddressableLocal(words.size, UnresolvedTypeLayout<Int>())
    val wordCount by localStorageL120C4
    run {
        v8BigIntToWordsArray(this, signBit.asMutPtr(), RustMutableReference(localStorageL120C4.asMutPtr(), localStorageL120C4.layout), words.asMutPtr())
    }
    val signBit1 = signBit.assumeInit()
    check(signBit1 == 0 || signBit1 == 1)
    val wordCount1 = wordCount
    return Pair(signBit1 == 1, if (wordCount1 < words.size) {
        words.subList(0, wordCount1)
    } else {
        words
    })
}
