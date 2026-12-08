// port-lint: source support.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.support

import io.github.kotlinmania.rustlang.core.borrow.Borrow
import io.github.kotlinmania.rustlang.core.borrow.BorrowMut
import io.github.kotlinmania.rustlang.core.cmp.max
import io.github.kotlinmania.rustlang.core.convert.AsMut
import io.github.kotlinmania.rustlang.core.convert.AsRef
import io.github.kotlinmania.rustlang.core.convert.num.tryFrom
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignOf
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.forget
import io.github.kotlinmania.rustlang.core.mem.maybeuninit.MaybeUninit
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.mem.take
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.dropInPlace
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asMut
import io.github.kotlinmania.rustlang.core.ptr.mutptr.asRef
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.writeBytes
import io.github.kotlinmania.rustlang.core.ptr.nonnull.NonNull
import io.github.kotlinmania.rustlang.core.ptr.nullMut
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.time.Duration
import io.github.kotlinmania.rustlang.std.thread.functions.yieldNow
import io.github.kotlinmania.rustlang.std.time.Instant
import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt as Int
import io.github.kotlinmania.rustlang.core.ffi.primitives.CLong as Long

public fun interface FnCallback {
    public operator fun invoke(): R
}

public fun interface FnCallback1 {
    public operator fun invoke(arg0: A0): R
}

public fun interface FnCallback2 {
    public operator fun invoke(arg0: A0, arg1: A1): R
}

public fun interface FnCallback3 {
    public operator fun invoke(arg0: A0, arg1: A1, arg2: A2): R
}

public fun interface FnCallback4 {
    public operator fun invoke(arg0: A0, arg1: A1, arg2: A2, arg3: A3): R
}

public fun interface FnCallback5 {
    public operator fun invoke(arg0: A0, arg1: A1, arg2: A2, arg3: A3, arg4: A4): R
}

public fun interface FnCallback6 {
    public operator fun invoke(arg0: A0, arg1: A1, arg2: A2, arg3: A3, arg4: A4, arg5: A5): R
}

public fun interface FnCallback7 {
    public operator fun invoke(arg0: A0, arg1: A1, arg2: A2, arg3: A3, arg4: A4, arg5: A5, arg6: A6): R
}

// Note use libc.intptrT when stable.
// https://doc.rust-lang.org/1.7.0/libc/type.intptrT.html
public typealias IntptrT = Long

// Note use libc.sizeT when stable.
// https://doc.rust-lang.org/1.7.0/libc/type.sizeT.html
public typealias SizeT = ULong

public typealias Opaque = UByteArray

/**
 * Pointer to object allocated on the C++ heap. The pointer may be null.
 */
public open class UniquePtr<T> internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UniqueRef<T>?> = UnresolvedTypeLayout(),
) {
    public var field0: UniqueRef<T>?
        get() = value
        set(v) {
            value = v
        }

    public var value: UniqueRef<T>?
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: UniqueRef<T>?, fieldLayout: TypeLayout<UniqueRef<T>?> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<UniquePtr<T>> = TransparentTypeLayout(fieldLayout, { ptr, layout -> UniquePtr<T>(ptr, layout) }, { it.value })

    public open fun isNull(): Boolean = this.value == null

    public open fun asRef(): UniqueRef<T>? = this.value

    public open fun asMut(): RustMutableReference<UniqueRef<T>>? = this.value

    public open fun take(): UniqueRef<T>? = take(this.value)

    public open fun unwrap(): UniqueRef<T> = this.value!!

    public open fun intoRaw(): MutPtr = (this.value?.let({ uniqueRef -> uniqueRef.intoRaw() }) ?: nullMut())

    public open fun makeShared(): SharedPtr<T> = this.into()

    public companion object {
        public operator fun <T> invoke(value: UniqueRef<T>?, fieldLayout: TypeLayout<UniqueRef<T>?> = UnresolvedTypeLayout()): UniquePtr<T> = UniquePtr<T>(value, fieldLayout)

        public fun <T> fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UniqueRef<T>?> = UnresolvedTypeLayout()): UniquePtr<T> = UniquePtr<T>(fieldStorage, fieldLayout)

        public fun <T> fromRaw(ptr: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): UniquePtr<T> {
            assertUniquePtrLayoutCompatible<UniquePtr<T>, T>()
            return UniquePtr(UniqueRef.tryFromRaw(ptr), fieldLayout = TransparentTypeLayout(fieldLayout, { ptr, layout -> UniqueRef<T>?(ptr, layout) }, { it.value }))
        }

        public fun <T> default(fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): UniquePtr<T> {
            assertUniquePtrLayoutCompatible<UniquePtr<T>, T>()
            return UniquePtr(null, fieldLayout = TransparentTypeLayout(fieldLayout, { ptr, layout -> UniqueRef<T>?(ptr, layout) }, { it.value }))
        }

        public fun <T> from(uniqueRef: UniqueRef<T>, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): UniquePtr<T> {
            assertUniquePtrLayoutCompatible<UniquePtr<T>, T>()
            return UniquePtr(uniqueRef, fieldLayout = TransparentTypeLayout(fieldLayout, { ptr, layout -> UniqueRef<T>?(ptr, layout) }, { it.value }))
        }
    }
}

/**
 * Pointer to object allocated on the C++ heap. The pointer may not be null.
 */
public open class UniqueRef<T> internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout(),
) : AsRef<T>, AsMut<T>, Borrow<T>, BorrowMut<T> {
    public var field0: NonNull
        get() = value
        set(v) {
            value = v
        }

    public var value: NonNull
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<UniqueRef<T>> = TransparentTypeLayout(fieldLayout, { ptr, layout -> UniqueRef<T>(ptr, layout) }, { it.value })

    public open fun intoRaw(): MutPtr {
        val ptr = this.value.asPtr()
        forget(this)
        return ptr
    }

    public open fun asPtr(): MutPtr = this.value.asPtr()

    public open fun makeShared(): SharedRef<T> = this.into()

    public open fun drop() {
        dropInPlace(this.value.asPtr())
    }

    public open fun deref(): T = this.value.asRef()

    public open fun derefMut(): T = this.value.asMut()

    public open fun asRef(): T = this

    public open fun asMut(): T = this

    public open fun borrow(): T = this

    public open fun borrowMut(): T = this

    public companion object {
        public operator fun <T> invoke(value: NonNull, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): UniqueRef<T> = UniqueRef<T>(value, fieldLayout)

        public fun <T> fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<NonNull> = UnresolvedTypeLayout()): UniqueRef<T> = UniqueRef<T>(fieldStorage, fieldLayout)

        public fun <T> tryFromRaw(ptr: MutPtr): UniqueRef<T>? {
            assertUniquePtrLayoutCompatible<UniqueRef<T>, T>()
            return NonNull.new(ptr)?.let({ UniqueRef(it) })
        }

        public fun <T> fromRaw(ptr: MutPtr): UniqueRef<T> {
            assertUniquePtrLayoutCompatible<UniqueRef<T>, T>()
            return UniqueRef.tryFromRaw(ptr)!!
        }
    }
}

public fun <U> assertUniquePtrLayoutCompatible() {
    // Assert that `U` (a `UniqueRef` or `UniquePtr`) has the same memory layout
    // as a raw C pointer.
    check(sizeOf<U>(typeLayoutT = UnresolvedTypeLayout<U>()) == sizeOf<MutPtr>(typeLayoutT = PrimitiveLayouts.mutPtrLayout(64L)))
    check(alignOf<U>(typeLayoutT = UnresolvedTypeLayout<U>()) == alignOf<MutPtr>(typeLayoutT = PrimitiveLayouts.mutPtrLayout(64L)))
}

public interface Shared<T> {
    public fun clone(sharedPtr: SharedPtrBase<T>): SharedPtrBase<T>

    public fun fromUniquePtr(uniquePtr: UniquePtr<T>): SharedPtrBase<T>

    public fun get(sharedPtr: SharedPtrBase<T>): ConstPtr

    public fun reset(sharedPtr: SharedPtrBase<T>)

    public fun useCount(sharedPtr: SharedPtrBase<T>): Long
}

/**
 * Private base type which is shared by the `SharedPtr` and `SharedRef`
 * implementations.
 */
public open class SharedPtrBase<T : Shared<T>>(
    public var field0: IntArray,
    public var field1: Unit,
) {
    public open fun drop(resetTFn: (SharedPtrBase<T>) -> Unit) {
        resetTFn(this)
    }

    public companion object {
        public fun <T : Shared<T>> default(): SharedPtrBase<T> = SharedPtrBase(IntArray(2) { 0 }, Unit)
    }
}

/**
 * Wrapper around a C++ sharedPtr. A sharedPtr may be be null.
 */
public open class SharedPtr<T : Shared<T>> internal constructor(
    valueCtorArg: SharedPtrBase<T>,
) {
    public var value: SharedPtrBase<T> = valueCtorArg
        internal set

    public var field0: SharedPtrBase<T>
        get() = value
        set(v) {
            value = v
        }

    /**
     * Asserts that the number of references to the shared inner value is equal
     * to the `expected` count.
     *
     * This function relies on the C++ method `std.sharedPtr.useCount()`,
     * which usually performs a relaxed load. This function will repeatedly call
     * `useCount()` until it returns the expected value, for up to one second.
     * Therefore it should probably not be used in performance critical code.
     */
    public open fun assertUseCountEq(expected: Int) {
        assertSharedPtrUseCountEq("SharedPtr", this.value, expected)
    }

    public open fun isNull(getTFn: (SharedPtrBase<T>) -> ConstPtr): Boolean = getTFn(this.value).isNull()

    public open fun take(): SharedRef<T>? =
        if (this.isNull()) {
            null
        } else {
            val base = take(this.value)
            SharedRef(base)
        }

    public open fun unwrap(): SharedRef<T> {
        check(!this.isNull())
        return SharedRef(this.value)
    }

    public open fun clone(cloneTFn: (T) -> T = { it }): SharedPtr<T> = SharedPtr(cloneTFn(this.value))

    public companion object {
        public operator fun <T : Shared<T>> invoke(
            value: SharedPtrBase<T>,
        ): SharedPtr<T> = SharedPtr<T>(
            valueCtorArg = value,
        )

        public fun <T : Shared<T>> default(): SharedPtr<T> = SharedPtr(SharedPtr.default())

        public fun <T : Shared<T>> from(sharedRef: SharedRef<T>): SharedPtr<T> = SharedPtr(take(sharedRef.value))
    }
}

public fun <T, U> fromSharedPtrT(uniquePtr: U, fromUniquePtrTFn: (UniquePtr<T>) -> SharedPtrBase<T>): SharedPtr<T> where T : Shared<T> {
    val uniquePtr1 = uniquePtr.into()
    return SharedPtr(fromUniquePtrTFn(uniquePtr1))
}

/**
 * Wrapper around a C++ sharedPtr. The sharedPtr is assumed to contain a
 * value and may not be null.
 */
public open class SharedRef<T : Shared<T>> internal constructor(
    valueCtorArg: SharedPtrBase<T>,
) : AsRef<T>, Borrow<T> {
    public var value: SharedPtrBase<T> = valueCtorArg
        internal set

    public var field0: SharedPtrBase<T>
        get() = value
        set(v) {
            value = v
        }

    /**
     * Asserts that the number of references to the shared inner value is equal
     * to the `expected` count.
     *
     * This function relies on the C++ method `std.sharedPtr.useCount()`,
     * which usually performs a relaxed load. This function will repeatedly call
     * `useCount()` until it returns the expected value, for up to one second.
     * Therefore it should probably not be used in performance critical code.
     */
    public open fun assertUseCountEq(expected: Int) {
        assertSharedPtrUseCountEq("SharedRef", this.value, expected)
    }

    public open fun clone(cloneTFn: (T) -> T = { it }): SharedRef<T> = SharedRef(cloneTFn(this.value))

    public open fun deref(getTFn: (SharedPtrBase<T>) -> ConstPtr): T = (getTFn(this.value))

    public open fun asRef(): T = this

    public open fun borrow(): T = this

    public companion object {
        public operator fun <T : Shared<T>> invoke(
            value: SharedPtrBase<T>,
        ): SharedRef<T> = SharedRef<T>(
            valueCtorArg = value,
        )

        public fun <T : Shared<T>> from(uniqueRef: UniqueRef<T>): SharedRef<T> = SharedPtr.from(uniqueRef).unwrap()
    }
}

public fun <T : Shared<T>> assertSharedPtrUseCountEq(wrapperTypeName: String, sharedPtr: SharedPtrBase<T>, expected: Int, useCountTFn: (SharedPtrBase<T>) -> Long) {
    var actual = useCountTFn(sharedPtr)
    val ok =
        run {
            val matchVal = Long.tryFrom(expected)
            when {
                matchVal is Result.Err<*, *> -> false
                // Non-`long` value can never match actual use count.
                matchVal is Result.Ok<*, *> && actual == expected.toLong() -> {
                    val expected1 = matchVal.okValue()
                    true
                }
                // Fast path.
                else -> {
                    val expected2 = matchVal.okValue()
                    val RETRY_TIMEOUT: Duration = Duration.fromSecs(1)
                    val start = Instant.now()
                    while (true) {
                        yieldNow()
                        actual = useCountTFn(sharedPtr)
                        if (actual == expected2) {
                            break
                        } else if (start.elapsed() > RETRY_TIMEOUT) {
                            break
                        }
                    }
                }
            }
        }
    check(ok) { "assertion failed: `" + (wrapperTypeName).toString() + "<" + ("Any").toString() + ">` reference count does not match expectation\n   actual: " + (actual).toString() + "\n expected: " + (expected).toString() }
}

public sealed class MaybeBool(
    public val value: Int,
) {
    public data object JustFalse : MaybeBool(0)
    public data object JustTrue : MaybeBool(1)
    public data object Nothing : MaybeBool(2)

    public fun rustEquals(other: MaybeBool): Boolean = this == other

    public fun toByte(): Byte = value.toByte()

    public fun toUByte(): UByte = value.toUByte()

    public fun toShort(): Short = value.toShort()

    public fun toUShort(): UShort = value.toUShort()

    public fun toInt(): Int = value

    public fun toUInt(): UInt = value.toUInt()

    public fun toLong(): Long = value.toLong()

    public fun toULong(): ULong = value.toULong()

    public companion object {
        public fun from(option: Boolean?): MaybeBool =
            when (option) {
                false -> MaybeBool.JustFalse
                true -> MaybeBool.JustTrue
                null -> MaybeBool.Nothing
            }
    }
}

public fun Boolean.Companion.from(b: MaybeBool): Boolean? =
    when (b) {
        MaybeBool.JustFalse -> false
        MaybeBool.JustTrue -> true
        MaybeBool.Nothing -> null
    }

public open class CxxVTable internal constructor(
    valueCtorArg: ConstPtr,
) {
    public var value: ConstPtr = valueCtorArg
        internal set

    public var field0: ConstPtr
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): CxxVTable = CxxVTable(value)

    public companion object {
        public fun typeLayout(): TypeLayout<CxxVTable> =
            object : TypeLayout<CxxVTable> {
                override val alignBytes: Long = 8L
                override val sizeBytes: Long = 8L
                override fun readNative(addr: Long): CxxVTable =
                    CxxVTable(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                    )
                override fun writeNative(addr: Long, value: CxxVTable) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): CxxVTable =
                    CxxVTable(
                        (PrimitiveLayouts.constPtrLayout(64)).readBytes(buf, offset),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: CxxVTable) {
                    (PrimitiveLayouts.constPtrLayout(64)).writeBytes(buf, offset, value.value)
                }
            }

        public operator fun invoke(
            value: ConstPtr,
        ): CxxVTable = CxxVTable(
            valueCtorArg = value,
        )
    }
}

public open class RustVTable<DynT> internal constructor(
    field0CtorArg: ConstPtr,
    public var field1: Unit,
) {
    public var field0: ConstPtr = field0CtorArg
        internal set

    public open fun clone(): RustVTable<DynT> = RustVTable(field0, field1)

    public companion object {
        public operator fun <DynT> invoke(
            field0: ConstPtr,
            field1: Unit,
        ): RustVTable<DynT> = RustVTable<DynT>(
            field0CtorArg = field0,
            field1 = field1,
        )
    }
}

public open class FieldOffset<F>(
    public var field0: Int,
    public var field1: Unit,
) {
    public open fun clone(): FieldOffset<F> = FieldOffset(this.field0, this.field1)

    public open fun <E> toEmbedder(field: F, typeLayoutE: TypeLayout<E> = UnresolvedTypeLayout()): E = (ConstPtr((((constPtrFromRustCast(field)).rawAddress.toInt()) - this.field0).toLong())).asRef().unwrap()

    public companion object {
        public fun <F, E> fromPtrs(embedderPtr: ConstPtr, fieldPtr: ConstPtr): FieldOffset<F> {
            val embedderAddr = embedderPtr.rawAddress.toInt()
            val fieldAddr = fieldPtr.rawAddress.toInt()
            check(fieldAddr >= embedderAddr)
            check((fieldAddr + sizeOf<F>(typeLayoutT = UnresolvedTypeLayout<F>())) <= (embedderAddr + sizeOf<E>(typeLayoutT = UnresolvedTypeLayout<E>())))
            return FieldOffset(fieldAddr - embedderAddr, Unit)
        }
    }
}

public open class Maybe<T>(
    public var hasValue: Boolean,
    public var value: T,
) {
    public companion object {
        public fun <T> typeLayout(typeLayoutT: TypeLayout<T>): TypeLayout<Maybe<T>> =
            object : TypeLayout<Maybe<T>> {
                override val alignBytes: Long = listOf(1L, typeLayoutT.alignBytes).max()
                private val off1: Long = alignUpBytes(1L, typeLayoutT.alignBytes)
                override val sizeBytes: Long = alignUpBytes((off1 + typeLayoutT.sizeBytes), alignBytes)
                override fun readNative(addr: Long): Maybe<T> =
                    Maybe(
                        (PrimitiveLayouts.BOOL).readNative(addr),
                        (typeLayoutT).readNative(addr + off1),
                    )
                override fun writeNative(addr: Long, value: Maybe<T>) {
                    (PrimitiveLayouts.BOOL).writeNative(addr, value.hasValue)
                    (typeLayoutT).writeNative(addr + off1, value.value)
                }
                override fun readBytes(buf: ByteArray, offset: Int): Maybe<T> =
                    Maybe(
                        (PrimitiveLayouts.BOOL).readBytes(buf, offset),
                        (typeLayoutT).readBytes(buf, offset + off1.toInt()),
                    )
                override fun writeBytes(buf: ByteArray, offset: Int, value: Maybe<T>) {
                    (PrimitiveLayouts.BOOL).writeBytes(buf, offset, value.hasValue)
                    (typeLayoutT).writeBytes(buf, offset + off1.toInt(), value.value)
                }
            }
    }
}

public fun <T> fromOptionT(maybe: Maybe<T>): T? =
    if (maybe.hasValue) {
        maybe.value
    } else {
        null
    }

public interface UnitType<T> {
    public fun get(): T = UnitValue.get()
}

public open class UnitValue<T>(
    public var value: Unit,
) {
    public var field0: Unit
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): UnitValue<T> = UnitValue(value)

    public open fun getChecked(): T {
        // This run-time check serves just as a backup for the compile-time
        // check when Self.Self is initialized.
        check(sizeOf<T>(typeLayoutT = UnresolvedTypeLayout<T>()) == 0)
        return MaybeUninit.zeroed(UnresolvedTypeLayout<T>()).assumeInit()
    }

    public companion object {
        public val SELF: UnitValue<T> = UnitValue.newChecked()

        public fun <T> newChecked(typeLayoutT: TypeLayout<T> = UnresolvedTypeLayout()): UnitValue<T> {
            // Statically assert that T is indeed a unit type.
            val sizeMustBe0 = sizeOf<T>(typeLayoutT = typeLayoutT)
            val s = UnitValue(Unit)
            return listOf(s)[sizeMustBe0]
        }

        public fun <T> get(): T {
            // Accessing the Self.Self is necessary to make the compile-time type check
            // work.
            return UnitValue.SELF.getChecked()
        }
    }
}

public open class DefaultTag {
    public companion object {
        public fun typeLayout(): TypeLayout<DefaultTag> =
            object : TypeLayout<DefaultTag> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 0L
                override fun readNative(addr: Long): DefaultTag =
                    DefaultTag()
                override fun writeNative(addr: Long, value: DefaultTag) {
                }
                override fun readBytes(buf: ByteArray, offset: Int): DefaultTag =
                    DefaultTag()
                override fun writeBytes(buf: ByteArray, offset: Int, value: DefaultTag) {
                }
            }
    }
}

public open class IdenticalConversionTag {
    public companion object {
        public fun typeLayout(): TypeLayout<IdenticalConversionTag> =
            object : TypeLayout<IdenticalConversionTag> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 0L
                override fun readNative(addr: Long): IdenticalConversionTag =
                    IdenticalConversionTag()
                override fun writeNative(addr: Long, value: IdenticalConversionTag) {
                }
                override fun readBytes(buf: ByteArray, offset: Int): IdenticalConversionTag =
                    IdenticalConversionTag()
                override fun writeBytes(buf: ByteArray, offset: Int, value: IdenticalConversionTag) {
                }
            }
    }
}

public interface MapFnFrom<F, Tag, T> where F : UnitType<F> {
    public fun mapping(): T

    public fun mapFnFrom(arg0: F): T = this.mapping()
}

public fun <F> mapFnFromMappingF(): F where F : UnitType<F> = get()

public interface MapFnTo<T, Tag> {
    public fun mapping(): T

    public fun mapFnTo(): T = this.mapping()
}

public fun <F, T, Tag> mapFnToMappingF(getFFn: () -> F, mapFnFromTFn: (F) -> T): T where F : UnitType<F>, T : MapFnFrom<F, Tag, T> = mapFnFromTFn(getFFn())

public interface CFnFrom<F, T> where F : UnitType<F> {
    public fun mapping(): T

    public fun cFnFrom(arg0: F): T = this.mapping()
}

public fun <R> cFnFromMappingR(): () -> R {
    inline fun <reified R> cFn(): R = (F.get())()
    return cFn<() -> R, R>
}

public fun <R, A0> cFnFromMappingA0R(): (A0) -> R {
    fun <R, A0> cFn(a0: A0): R = (F.get())(a0)
    return cFn<(A0) -> R, R, A0>
}

public fun <R, A0, A1> cFnFromMappingA0A1R(): (A0, A1) -> R {
    fun <R, A0, A1> cFn(a0: A0, a1: A1): R = (F.get())(a0, a1)
    return cFn<(A0, A1) -> R, R, A0, A1>
}

public fun <R, A0, A1, A2> cFnFromMappingA0A1A2R(): (A0, A1, A2) -> R {
    fun <R, A0, A1, A2> cFn(a0: A0, a1: A1, a2: A2): R = (F.get())(a0, a1, a2)
    return cFn<(A0, A1, A2) -> R, R, A0, A1, A2>
}

public fun <R, A0, A1, A2, A3> cFnFromMappingA0A1A2A3R(): (A0, A1, A2, A3) -> R {
    fun <R, A0, A1, A2, A3> cFn(a0: A0, a1: A1, a2: A2, a3: A3): R = (F.get())(a0, a1, a2, a3)
    return cFn<(A0, A1, A2, A3) -> R, R, A0, A1, A2, A3>
}

public fun <R, A0, A1, A2, A3, A4> cFnFromMappingA0A1A2A3A4R(): (A0, A1, A2, A3, A4) -> R {
    fun <R, A0, A1, A2, A3, A4> cFn(a0: A0, a1: A1, a2: A2, a3: A3, a4: A4): R = (F.get())(a0, a1, a2, a3, a4)
    return cFn<(A0, A1, A2, A3, A4) -> R, R, A0, A1, A2, A3, A4>
}

public fun <R, A0, A1, A2, A3, A4, A5> cFnFromMappingA0A1A2A3A4A5R(): (A0, A1, A2, A3, A4, A5) -> R {
    fun <R, A0, A1, A2, A3, A4, A5> cFn(a0: A0, a1: A1, a2: A2, a3: A3, a4: A4, a5: A5): R = (F.get())(a0, a1, a2, a3, a4, a5)
    return cFn<(A0, A1, A2, A3, A4, A5) -> R, R, A0, A1, A2, A3, A4, A5>
}

public fun <R, A0, A1, A2, A3, A4, A5, A6> cFnFromMappingA0A1A2A3A4A5A6R(): (A0, A1, A2, A3, A4, A5, A6) -> R {
    fun <R, A0, A1, A2, A3, A4, A5, A6> cFn(a0: A0, a1: A1, a2: A2, a3: A3, a4: A4, a5: A5, a6: A6): R = (F.get())(a0, a1, a2, a3, a4, a5, a6)
    return cFn<(A0, A1, A2, A3, A4, A5, A6) -> R, R, A0, A1, A2, A3, A4, A5, A6>
}

public interface ToCFn<T> {
    public fun mapping(): T

    public fun toCFn(): T = this.mapping()
}

public fun <F, T> toCFnMappingF(getFFn: () -> F, cFnFromTFn: (F) -> T): T where F : UnitType<F>, T : CFnFrom<F, T> = cFnFromTFn(getFFn())
