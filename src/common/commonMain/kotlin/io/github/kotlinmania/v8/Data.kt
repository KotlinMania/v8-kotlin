// port-lint: source data.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.error.Error
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.transmuteWithLayouts
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.support.Opaque

public expect fun v8DataEq(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean

public expect fun v8DataIsBigInt(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsBoolean(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsContext(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsFixedArray(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsFunctionTemplate(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsModule(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsModuleRequest(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsName(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsNumber(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsObjectTemplate(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsPrimitive(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsPrivate(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsString(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsSymbol(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8DataIsValue(thisRef: ConstPtr): kotlin.Boolean

public expect fun v8ValueSameValue(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean

public expect fun v8ValueStrictEquals(thisRef: ConstPtr, other: ConstPtr): kotlin.Boolean

public sealed class DataError : Error {
    public data class BadType(public var actual: kotlin.String, public var expected: kotlin.String) : DataError()
    public data class NoData(public var expected: kotlin.String) : DataError()

    public open fun fmt(f: Formatter) {
        when (this) {
            is BadType -> {
                val expected = (this as BadType).expected
                val actual = (this as BadType).actual
                f.append("expected type `$expected`, got `$actual`")
            }
            is NoData -> {
                val expected1 = (this as NoData).expected
                f.append("expected `Some($expected)`, found `None`")
            }
        }
    }

    public companion object {
        public fun <E, A> badType(): DataError = DataError.BadType(expected = "DataError", actual = "DataError")

        public fun <E> noData(): DataError = DataError.NoData(expected = "DataError")
    }
}

/**
 * The superclass of objects that can reside on V8's heap.
 */
public open class Data(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    /**
     * Returns true if this data is a `BigInt`.
     */
    public open fun isBigInt(): kotlin.Boolean = v8DataIsBigInt(this)

    /**
     * Returns true if this data is a `Boolean`.
     */
    public open fun isBoolean(): kotlin.Boolean = v8DataIsBoolean(this)

    /**
     * Returns true if this data is a `Context`.
     */
    public open fun isContext(): kotlin.Boolean = v8DataIsContext(this)

    /**
     * Returns true if this data is a `FixedArray`.
     */
    public open fun isFixedArray(): kotlin.Boolean = v8DataIsFixedArray(this)

    /**
     * Returns true if this data is a `FunctionTemplate`.
     */
    public open fun isFunctionTemplate(): kotlin.Boolean = v8DataIsFunctionTemplate(this)

    /**
     * Returns true if this data is a `Module`.
     */
    public open fun isModule(): kotlin.Boolean = v8DataIsModule(this)

    /**
     * Returns true if this data is a `ModuleRequest`.
     */
    public open fun isModuleRequest(): kotlin.Boolean = v8DataIsModuleRequest(this)

    /**
     * Returns true if this data is a `Name`.
     */
    public open fun isName(): kotlin.Boolean = v8DataIsName(this)

    /**
     * Returns true if this data is a `Number`.
     */
    public open fun isNumber(): kotlin.Boolean = v8DataIsNumber(this)

    /**
     * Returns true if this data is a `ObjectTemplate`.
     */
    public open fun isObjectTemplate(): kotlin.Boolean = v8DataIsObjectTemplate(this)

    /**
     * Returns true if this data is a `Primitive`.
     */
    public open fun isPrimitive(): kotlin.Boolean = v8DataIsPrimitive(this)

    /**
     * Returns true if this data is a `Private`.
     */
    public open fun isPrivate(): kotlin.Boolean = v8DataIsPrivate(this)

    /**
     * Returns true if this data is a `String`.
     */
    public open fun isString(): kotlin.Boolean = v8DataIsString(this)

    /**
     * Returns true if this data is a `Symbol`.
     */
    public open fun isSymbol(): kotlin.Boolean = v8DataIsSymbol(this)

    /**
     * Returns true if this data is a `Value`.
     */
    public open fun isValue(): kotlin.Boolean = v8DataIsValue(this)

    public open fun eq(other: AccessorSignature): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Context): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: FixedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Module): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ModuleRequest): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: PrimitiveArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Private): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Signature): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Template): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: FunctionTemplate): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ObjectTemplate): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: UnboundModuleScript): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: External): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: DataView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigInt64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigUint64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8ClampedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigIntObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BooleanObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Date): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Function): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Map): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: NumberObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Promise): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: PromiseResolver): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Proxy): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: RegExp): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Set): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SharedArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: StringObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SymbolObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmMemoryObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmModuleObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Boolean): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Symbol): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun fromLocalData(l: Local<AccessorSignature>): Local<Data> = transmuteWithLayouts<Local<AccessorSignature>, Local<Data>>(l, UnresolvedTypeLayout<Local<AccessorSignature>>(), UnresolvedTypeLayout<Local<Data>>())

/**
 * An AccessorSignature specifies which receivers are valid parameters
 * to an accessor callback.
 */
public open class AccessorSignature(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: AccessorSignature): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A sandboxed execution context with its own set of built-in objects
 * and functions.
 */
public open class Context(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Context): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalContext(l: Local<Data>): Result<Local<Context>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isContext() -> {
            val v = l
            Result.Ok<Local<Context>, DataError>(transmuteWithLayouts<Local<Data>, Local<Context>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Context>>()))
        }
        else -> Result.Err<Local<Context>, DataError>(DataError.BadType<Context, Data>())
    }
}

/**
 * A fixed-sized array with elements of type Data.
 */
public open class FixedArray(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: FixedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalFixedArray(l: Local<Data>): Result<Local<FixedArray>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isFixedArray() -> {
            val v = l
            Result.Ok<Local<FixedArray>, DataError>(transmuteWithLayouts<Local<Data>, Local<FixedArray>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<FixedArray>>()))
        }
        else -> Result.Err<Local<FixedArray>, DataError>(DataError.BadType<FixedArray, Data>())
    }
}

/**
 * An error message.
 */
public open class Message(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun eq(other: Message): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A compiled JavaScript module.
 */
public open class Module(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Module): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalModule(l: Local<Data>): Result<Local<Module>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isModule() -> {
            val v = l
            Result.Ok<Local<Module>, DataError>(transmuteWithLayouts<Local<Data>, Local<Module>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Module>>()))
        }
        else -> Result.Err<Local<Module>, DataError>(DataError.BadType<Module, Data>())
    }
}

public open class ModuleRequest(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ModuleRequest): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalModuleRequest(l: Local<Data>): Result<Local<ModuleRequest>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isModuleRequest() -> {
            val v = l
            Result.Ok<Local<ModuleRequest>, DataError>(transmuteWithLayouts<Local<Data>, Local<ModuleRequest>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<ModuleRequest>>()))
        }
        else -> Result.Err<Local<ModuleRequest>, DataError>(DataError.BadType<ModuleRequest, Data>())
    }
}

/**
 * An array to hold Primitive values. This is used by the embedder to
 * pass host defined options to the ScriptOptions during compilation.
 *
 * This is passed back to the embedder as part of
 * HostImportModuleDynamicallyCallback for module loading.
 */
public open class PrimitiveArray(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: PrimitiveArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A private symbol
 *
 * This is an experimental feature. Use at your own risk.
 */
public open class Private(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Private): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalPrivate(l: Local<Data>): Result<Local<Private>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isPrivate() -> {
            val v = l
            Result.Ok<Local<Private>, DataError>(transmuteWithLayouts<Local<Data>, Local<Private>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Private>>()))
        }
        else -> Result.Err<Local<Private>, DataError>(DataError.BadType<Private, Data>())
    }
}

/**
 * A compiled JavaScript script, tied to a Context which was active when the
 * script was compiled.
 */
public open class Script(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun eq(other: Script): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A container type that holds relevant metadata for module loading.
 *
 * This is passed back to the embedder as part of
 * HostImportModuleDynamicallyCallback for module loading.
 */
public open class ScriptOrModule(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun eq(other: ScriptOrModule): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A Signature specifies which receiver is valid for a function.
 *
 * A receiver matches a given signature if the receiver (or any of its
 * hidden prototypes) was created from the signature's FunctionTemplate, or
 * from a FunctionTemplate that inherits directly or indirectly from the
 * signature's FunctionTemplate.
 */
public open class Signature(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Signature): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A single JavaScript stack frame.
 */
public open class StackFrame(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun eq(other: StackFrame): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * Representation of a JavaScript stack trace. The information collected is a
 * snapshot of the execution stack and the information remains valid after
 * execution continues.
 */
public open class StackTrace(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun eq(other: StackTrace): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * The superclass of object and function templates.
 */
public open class Template(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Template): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: FunctionTemplate): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ObjectTemplate): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalTemplate(l: Local<Data>): Result<Local<Template>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isFunctionTemplate() || l.isObjectTemplate() -> {
            val v = l
            Result.Ok<Local<Template>, DataError>(transmuteWithLayouts<Local<Data>, Local<Template>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Template>>()))
        }
        else -> Result.Err<Local<Template>, DataError>(DataError.BadType<Template, Data>())
    }
}

public fun fromLocalTemplate(l: Local<FunctionTemplate>): Local<Template> = transmuteWithLayouts<Local<FunctionTemplate>, Local<Template>>(l, UnresolvedTypeLayout<Local<FunctionTemplate>>(), UnresolvedTypeLayout<Local<Template>>())

/**
 * A FunctionTemplate is used to create functions at runtime. There
 * can only be one function created from a FunctionTemplate in a
 * context. The scope of the created function is equal to the
 * scope of the context. So in case the embedder needs to create
 * temporary functions that can be collected using Scripts is
 * preferred.
 *
 * Any modification of a FunctionTemplate after first instantiation will trigger
 * a crash.
 *
 * A FunctionTemplate can have properties, these properties are added to the
 * function object when it is created.
 *
 * A FunctionTemplate has a corresponding instance template which is
 * used to create object instances when the function is used as a
 * constructor. Properties added to the instance template are added to
 * each object instance.
 *
 * A FunctionTemplate can have a prototype template. The prototype template
 * is used to create the prototype object of the function.
 *
 * The following example shows how to use a FunctionTemplate:
 *
 * ```ignore
 *    v8.Local<v8.FunctionTemplate> t = v8.FunctionTemplate.New(isolate);
 *    t->Set(isolate, "funcProperty", v8.Number.New(isolate, 1));
 *
 *    v8.Local<v8.Template> protoT = t->PrototypeTemplate();
 *    protoT->Set(isolate,
 *                 "protoMethod",
 *                 v8.FunctionTemplate.New(isolate, InvokeCallback));
 *    protoT->Set(isolate, "protoConst", v8.Number.New(isolate, 2));
 *
 *    v8.Local<v8.ObjectTemplate> instanceT = t->InstanceTemplate();
 *    instanceT->SetAccessor(
 *        String.NewFromUtf8Literal(isolate, "instanceAccessor"),
 *        InstanceAccessorCallback);
 *    instanceT->SetHandler(
 *        NamedPropertyHandlerConfiguration(PropertyHandlerCallback));
 *    instanceT->Set(String.NewFromUtf8Literal(isolate, "instanceProperty"),
 *                    Number.New(isolate, 3));
 *
 *    v8.Local<v8.Function> function = t->GetFunction();
 *    v8.Local<v8.Object> instance = function->NewInstance();
 * ```
 *
 * Let's use "function" as the JS variable name of the function object
 * and "instance" for the instance object created above. The function
 * and the instance will have the following properties:
 *
 * ```ignore
 *   funcProperty in function == true;
 *   function.funcProperty == 1;
 *
 *   function.prototype.protoMethod() invokes `InvokeCallback`
 *   function.prototype.protoConst == 2;
 *
 *   instance instanceof function == true;
 *   instance.instanceAccessor calls `InstanceAccessorCallback`
 *   instance.instanceProperty == 3;
 * ```
 *
 * A FunctionTemplate can inherit from another one by calling the
 * FunctionTemplate.Inherit method. The following graph illustrates
 * the semantics of inheritance:
 *
 * ```ignore
 *   FunctionTemplate Parent  -> Parent() . prototype -> { }
 *     ^                                                  ^
 *     | Inherit(Parent)                                  | .__proto__
 *     |                                                  |
 *   FunctionTemplate Child   -> Child()  . prototype -> { }
 * ```
 *
 * A FunctionTemplate `Child` inherits from `Parent`, the prototype
 * object of the Child() function has __proto__ pointing to the
 * Parent() function's prototype object. An instance of the Child
 * function has all properties on Parent's instance templates.
 *
 * Let Parent be the FunctionTemplate initialized in the previous
 * section and create a Child FunctionTemplate by:
 *
 * ```ignore
 *   Local<FunctionTemplate> parent = t;
 *   Local<FunctionTemplate> child = FunctionTemplate.New();
 *   child->Inherit(parent);
 *
 *   Local<Function> childFunction = child->GetFunction();
 *   Local<Object> childInstance = childFunction->NewInstance();
 * ```
 *
 * The Child function and Child instance will have the following
 * properties:
 *
 * ```ignore
 *   childFunc.prototype.__proto__ == function.prototype;
 *   childInstance.instanceAccessor calls `InstanceAccessorCallback`
 *   childInstance.instanceProperty == 3;
 * ```
 *
 * The additional `cFunction` parameter refers to a fast API call, which
 * must not trigger GC or JavaScript execution, or call into V8 in other
 * ways. For more information how to define them, see
 * include/v8-fast-api-calls.h. Please note that this feature is still
 * experimental.
 */
public open class FunctionTemplate(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Template = (UnresolvedTypeLayout<Template>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Template): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: FunctionTemplate): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalFunctionTemplate(l: Local<Data>): Result<Local<FunctionTemplate>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isFunctionTemplate() -> {
            val v = l
            Result.Ok<Local<FunctionTemplate>, DataError>(transmuteWithLayouts<Local<Data>, Local<FunctionTemplate>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<FunctionTemplate>>()))
        }
        else -> Result.Err<Local<FunctionTemplate>, DataError>(DataError.BadType<FunctionTemplate, Data>())
    }
}

/**
 * An ObjectTemplate is used to create objects at runtime.
 *
 * Properties added to an ObjectTemplate are added to each object
 * created from the ObjectTemplate.
 */
public open class ObjectTemplate(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Template = (UnresolvedTypeLayout<Template>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Template): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ObjectTemplate): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalObjectTemplate(l: Local<Data>): Result<Local<ObjectTemplate>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isObjectTemplate() -> {
            val v = l
            Result.Ok<Local<ObjectTemplate>, DataError>(transmuteWithLayouts<Local<Data>, Local<ObjectTemplate>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<ObjectTemplate>>()))
        }
        else -> Result.Err<Local<ObjectTemplate>, DataError>(DataError.BadType<ObjectTemplate, Data>())
    }
}

/**
 * A compiled JavaScript module, not yet tied to a Context.
 */
public open class UnboundModuleScript(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: UnboundModuleScript): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * A compiled JavaScript script, not yet tied to a Context.
 */
public open class UnboundScript(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun eq(other: UnboundScript): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * The superclass of all JavaScript values and objects.
 */
public open class Value(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): Value = Value(value)

    public open fun deref(): Data = (UnresolvedTypeLayout<Data>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: External): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: DataView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigInt64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigUint64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8ClampedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigIntObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BooleanObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Date): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Function): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Map): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: NumberObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Promise): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: PromiseResolver): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Proxy): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: RegExp): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Set): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SharedArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: StringObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SymbolObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmMemoryObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmModuleObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: BigInt): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Boolean): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Name): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: String): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Symbol): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Number): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Integer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Int32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Uint32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public companion object
}

public fun tryFromLocalValue(l: Local<Data>): Result<Local<Value>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() -> {
            val v = l
            Result.Ok<Local<Value>, DataError>(transmuteWithLayouts<Local<Data>, Local<Value>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Value>>()))
        }
        else -> Result.Err<Local<Value>, DataError>(DataError.BadType<Value, Data>())
    }
}

public fun fromLocalValue(l: Local<External>): Local<Value> = transmuteWithLayouts<Local<External>, Local<Value>>(l, UnresolvedTypeLayout<Local<External>>(), UnresolvedTypeLayout<Local<Value>>())

/**
 * A JavaScript value that wraps a C++ void*. This type of value is mainly used
 * to associate C++ data structures with JavaScript objects.
 */
public open class External(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Value = (UnresolvedTypeLayout<Value>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: External): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalExternal(l: Local<Data>): Result<Local<External>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isExternal() -> {
            val v = l
            Result.Ok<Local<External>, DataError>(transmuteWithLayouts<Local<Data>, Local<External>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<External>>()))
        }
        else -> Result.Err<Local<External>, DataError>(DataError.BadType<External, Data>())
    }
}

/**
 * A JavaScript object (ECMA-262, 4.3.3)
 */
public open class Object(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Value = (UnresolvedTypeLayout<Value>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: DataView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigInt64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigUint64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8ClampedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigIntObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BooleanObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Date): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Function): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Map): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: NumberObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Promise): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: PromiseResolver): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Proxy): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: RegExp): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Set): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SharedArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: StringObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SymbolObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmMemoryObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmModuleObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalObject(l: Local<Data>): Result<Local<Object>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isObject() -> {
            val v = l
            Result.Ok<Local<Object>, DataError>(transmuteWithLayouts<Local<Data>, Local<Object>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Object>>()))
        }
        else -> Result.Err<Local<Object>, DataError>(DataError.BadType<Object, Data>())
    }
}

public fun fromLocalObject(l: Local<Array>): Local<Object> = transmuteWithLayouts<Local<Array>, Local<Object>>(l, UnresolvedTypeLayout<Local<Array>>(), UnresolvedTypeLayout<Local<Object>>())

/**
 * An instance of the built-in array constructor (ECMA-262, 15.4.2).
 */
public open class Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalArray(l: Local<Data>): Result<Local<Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isArray() -> {
            val v = l
            Result.Ok<Local<Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Array>>()))
        }
        else -> Result.Err<Local<Array>, DataError>(DataError.BadType<Array, Data>())
    }
}

/**
 * An instance of the built-in ArrayBuffer constructor (ES6 draft 15.13.5).
 */
public open class ArrayBuffer(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalArrayBuffer(l: Local<Data>): Result<Local<ArrayBuffer>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isArrayBuffer() -> {
            val v = l
            Result.Ok<Local<ArrayBuffer>, DataError>(transmuteWithLayouts<Local<Data>, Local<ArrayBuffer>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<ArrayBuffer>>()))
        }
        else -> Result.Err<Local<ArrayBuffer>, DataError>(DataError.BadType<ArrayBuffer, Data>())
    }
}

/**
 * A base class for an instance of one of "views" over ArrayBuffer,
 * including TypedArrays and DataView (ES6 draft 15.13).
 */
public open class ArrayBufferView(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: DataView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigInt64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigUint64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8ClampedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalArrayBufferView(l: Local<Data>): Result<Local<ArrayBufferView>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isArrayBufferView() -> {
            val v = l
            Result.Ok<Local<ArrayBufferView>, DataError>(transmuteWithLayouts<Local<Data>, Local<ArrayBufferView>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<ArrayBufferView>>()))
        }
        else -> Result.Err<Local<ArrayBufferView>, DataError>(DataError.BadType<ArrayBufferView, Data>())
    }
}

public fun fromLocalArrayBufferView(l: Local<DataView>): Local<ArrayBufferView> = transmuteWithLayouts<Local<DataView>, Local<ArrayBufferView>>(l, UnresolvedTypeLayout<Local<DataView>>(), UnresolvedTypeLayout<Local<ArrayBufferView>>())

/**
 * An instance of DataView constructor (ES6 draft 15.13.7).
 */
public open class DataView(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): ArrayBufferView = (UnresolvedTypeLayout<ArrayBufferView>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: DataView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalDataView(l: Local<Data>): Result<Local<DataView>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isDataView() -> {
            val v = l
            Result.Ok<Local<DataView>, DataError>(transmuteWithLayouts<Local<Data>, Local<DataView>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<DataView>>()))
        }
        else -> Result.Err<Local<DataView>, DataError>(DataError.BadType<DataView, Data>())
    }
}

/**
 * A base class for an instance of TypedArray series of constructors
 * (ES6 draft 15.13.6).
 */
public open class TypedArray(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): ArrayBufferView = (UnresolvedTypeLayout<ArrayBufferView>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigInt64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigUint64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8ClampedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalTypedArray(l: Local<Data>): Result<Local<TypedArray>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isTypedArray() -> {
            val v = l
            Result.Ok<Local<TypedArray>, DataError>(transmuteWithLayouts<Local<Data>, Local<TypedArray>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<TypedArray>>()))
        }
        else -> Result.Err<Local<TypedArray>, DataError>(DataError.BadType<TypedArray, Data>())
    }
}

public fun fromLocalTypedArray(l: Local<BigInt64Array>): Local<TypedArray> = transmuteWithLayouts<Local<BigInt64Array>, Local<TypedArray>>(l, UnresolvedTypeLayout<Local<BigInt64Array>>(), UnresolvedTypeLayout<Local<TypedArray>>())

/**
 * An instance of BigInt64Array constructor.
 */
public open class BigInt64Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigInt64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalBigInt64Array(l: Local<Data>): Result<Local<BigInt64Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isBigInt64Array() -> {
            val v = l
            Result.Ok<Local<BigInt64Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<BigInt64Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<BigInt64Array>>()))
        }
        else -> Result.Err<Local<BigInt64Array>, DataError>(DataError.BadType<BigInt64Array, Data>())
    }
}

/**
 * An instance of BigUint64Array constructor.
 */
public open class BigUint64Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigUint64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalBigUint64Array(l: Local<Data>): Result<Local<BigUint64Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isBigUint64Array() -> {
            val v = l
            Result.Ok<Local<BigUint64Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<BigUint64Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<BigUint64Array>>()))
        }
        else -> Result.Err<Local<BigUint64Array>, DataError>(DataError.BadType<BigUint64Array, Data>())
    }
}

/**
 * An instance of Float16Array constructor.
 */
public open class Float16Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalFloat16Array(l: Local<Data>): Result<Local<Float16Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isFloat16Array() -> {
            val v = l
            Result.Ok<Local<Float16Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Float16Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Float16Array>>()))
        }
        else -> Result.Err<Local<Float16Array>, DataError>(DataError.BadType<Float16Array, Data>())
    }
}

/**
 * An instance of Float32Array constructor (ES6 draft 15.13.6).
 */
public open class Float32Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalFloat32Array(l: Local<Data>): Result<Local<Float32Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isFloat32Array() -> {
            val v = l
            Result.Ok<Local<Float32Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Float32Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Float32Array>>()))
        }
        else -> Result.Err<Local<Float32Array>, DataError>(DataError.BadType<Float32Array, Data>())
    }
}

/**
 * An instance of Float64Array constructor (ES6 draft 15.13.6).
 */
public open class Float64Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Float64Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalFloat64Array(l: Local<Data>): Result<Local<Float64Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isFloat64Array() -> {
            val v = l
            Result.Ok<Local<Float64Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Float64Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Float64Array>>()))
        }
        else -> Result.Err<Local<Float64Array>, DataError>(DataError.BadType<Float64Array, Data>())
    }
}

/**
 * An instance of Int16Array constructor (ES6 draft 15.13.6).
 */
public open class Int16Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalInt16Array(l: Local<Data>): Result<Local<Int16Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isInt16Array() -> {
            val v = l
            Result.Ok<Local<Int16Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Int16Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Int16Array>>()))
        }
        else -> Result.Err<Local<Int16Array>, DataError>(DataError.BadType<Int16Array, Data>())
    }
}

/**
 * An instance of Int32Array constructor (ES6 draft 15.13.6).
 */
public open class Int32Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalInt32Array(l: Local<Data>): Result<Local<Int32Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isInt32Array() -> {
            val v = l
            Result.Ok<Local<Int32Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Int32Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Int32Array>>()))
        }
        else -> Result.Err<Local<Int32Array>, DataError>(DataError.BadType<Int32Array, Data>())
    }
}

/**
 * An instance of Int8Array constructor (ES6 draft 15.13.6).
 */
public open class Int8Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Int8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalInt8Array(l: Local<Data>): Result<Local<Int8Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isInt8Array() -> {
            val v = l
            Result.Ok<Local<Int8Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Int8Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Int8Array>>()))
        }
        else -> Result.Err<Local<Int8Array>, DataError>(DataError.BadType<Int8Array, Data>())
    }
}

/**
 * An instance of Uint16Array constructor (ES6 draft 15.13.6).
 */
public open class Uint16Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint16Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalUint16Array(l: Local<Data>): Result<Local<Uint16Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isUint16Array() -> {
            val v = l
            Result.Ok<Local<Uint16Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Uint16Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Uint16Array>>()))
        }
        else -> Result.Err<Local<Uint16Array>, DataError>(DataError.BadType<Uint16Array, Data>())
    }
}

/**
 * An instance of Uint32Array constructor (ES6 draft 15.13.6).
 */
public open class Uint32Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint32Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalUint32Array(l: Local<Data>): Result<Local<Uint32Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isUint32Array() -> {
            val v = l
            Result.Ok<Local<Uint32Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Uint32Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Uint32Array>>()))
        }
        else -> Result.Err<Local<Uint32Array>, DataError>(DataError.BadType<Uint32Array, Data>())
    }
}

/**
 * An instance of Uint8Array constructor (ES6 draft 15.13.6).
 */
public open class Uint8Array(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8Array): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalUint8Array(l: Local<Data>): Result<Local<Uint8Array>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isUint8Array() -> {
            val v = l
            Result.Ok<Local<Uint8Array>, DataError>(transmuteWithLayouts<Local<Data>, Local<Uint8Array>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Uint8Array>>()))
        }
        else -> Result.Err<Local<Uint8Array>, DataError>(DataError.BadType<Uint8Array, Data>())
    }
}

/**
 * An instance of Uint8ClampedArray constructor (ES6 draft 15.13.6).
 */
public open class Uint8ClampedArray(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): TypedArray = (UnresolvedTypeLayout<TypedArray>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: ArrayBufferView): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: TypedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Uint8ClampedArray): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalUint8ClampedArray(l: Local<Data>): Result<Local<Uint8ClampedArray>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isUint8ClampedArray() -> {
            val v = l
            Result.Ok<Local<Uint8ClampedArray>, DataError>(transmuteWithLayouts<Local<Data>, Local<Uint8ClampedArray>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Uint8ClampedArray>>()))
        }
        else -> Result.Err<Local<Uint8ClampedArray>, DataError>(DataError.BadType<Uint8ClampedArray, Data>())
    }
}

/**
 * A BigInt object (https://tc39.github.io/proposal-bigint)
 */
public open class BigIntObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BigIntObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalBigIntObject(l: Local<Data>): Result<Local<BigIntObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isBigIntObject() -> {
            val v = l
            Result.Ok<Local<BigIntObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<BigIntObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<BigIntObject>>()))
        }
        else -> Result.Err<Local<BigIntObject>, DataError>(DataError.BadType<BigIntObject, Data>())
    }
}

/**
 * A Boolean object (ECMA-262, 4.3.15).
 */
public open class BooleanObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: BooleanObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalBooleanObject(l: Local<Data>): Result<Local<BooleanObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isBooleanObject() -> {
            val v = l
            Result.Ok<Local<BooleanObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<BooleanObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<BooleanObject>>()))
        }
        else -> Result.Err<Local<BooleanObject>, DataError>(DataError.BadType<BooleanObject, Data>())
    }
}

/**
 * An instance of the built-in Date constructor (ECMA-262, 15.9).
 */
public open class Date(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Date): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalDate(l: Local<Data>): Result<Local<Date>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isDate() -> {
            val v = l
            Result.Ok<Local<Date>, DataError>(transmuteWithLayouts<Local<Data>, Local<Date>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Date>>()))
        }
        else -> Result.Err<Local<Date>, DataError>(DataError.BadType<Date, Data>())
    }
}

/**
 * A JavaScript function object (ECMA-262, 15.3).
 */
public open class Function(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Function): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalFunction(l: Local<Data>): Result<Local<Function>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isFunction() -> {
            val v = l
            Result.Ok<Local<Function>, DataError>(transmuteWithLayouts<Local<Data>, Local<Function>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Function>>()))
        }
        else -> Result.Err<Local<Function>, DataError>(DataError.BadType<Function, Data>())
    }
}

/**
 * An instance of the built-in Map constructor (ECMA-262, 6th Edition, 23.1.1).
 */
public open class Map(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Map): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalMap(l: Local<Data>): Result<Local<Map>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isMap() -> {
            val v = l
            Result.Ok<Local<Map>, DataError>(transmuteWithLayouts<Local<Data>, Local<Map>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Map>>()))
        }
        else -> Result.Err<Local<Map>, DataError>(DataError.BadType<Map, Data>())
    }
}

/**
 * A Number object (ECMA-262, 4.3.21).
 */
public open class NumberObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: NumberObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalNumberObject(l: Local<Data>): Result<Local<NumberObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isNumberObject() -> {
            val v = l
            Result.Ok<Local<NumberObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<NumberObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<NumberObject>>()))
        }
        else -> Result.Err<Local<NumberObject>, DataError>(DataError.BadType<NumberObject, Data>())
    }
}

/**
 * An instance of the built-in Promise constructor (ES6 draft).
 */
public open class Promise(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Promise): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalPromise(l: Local<Data>): Result<Local<Promise>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isPromise() -> {
            val v = l
            Result.Ok<Local<Promise>, DataError>(transmuteWithLayouts<Local<Data>, Local<Promise>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Promise>>()))
        }
        else -> Result.Err<Local<Promise>, DataError>(DataError.BadType<Promise, Data>())
    }
}

public open class PromiseResolver(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: PromiseResolver): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

/**
 * An instance of the built-in Proxy constructor (ECMA-262, 6th Edition,
 * 26.2.1).
 */
public open class Proxy(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Proxy): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalProxy(l: Local<Data>): Result<Local<Proxy>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isProxy() -> {
            val v = l
            Result.Ok<Local<Proxy>, DataError>(transmuteWithLayouts<Local<Data>, Local<Proxy>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Proxy>>()))
        }
        else -> Result.Err<Local<Proxy>, DataError>(DataError.BadType<Proxy, Data>())
    }
}

/**
 * An instance of the built-in RegExp constructor (ECMA-262, 15.10).
 */
public open class RegExp(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: RegExp): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalRegExp(l: Local<Data>): Result<Local<RegExp>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isRegExp() -> {
            val v = l
            Result.Ok<Local<RegExp>, DataError>(transmuteWithLayouts<Local<Data>, Local<RegExp>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<RegExp>>()))
        }
        else -> Result.Err<Local<RegExp>, DataError>(DataError.BadType<RegExp, Data>())
    }
}

/**
 * An instance of the built-in Set constructor (ECMA-262, 6th Edition, 23.2.1).
 */
public open class Set(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Set): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalSet(l: Local<Data>): Result<Local<Set>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isSet() -> {
            val v = l
            Result.Ok<Local<Set>, DataError>(transmuteWithLayouts<Local<Data>, Local<Set>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Set>>()))
        }
        else -> Result.Err<Local<Set>, DataError>(DataError.BadType<Set, Data>())
    }
}

/**
 * An instance of the built-in SharedArrayBuffer constructor.
 */
public open class SharedArrayBuffer(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SharedArrayBuffer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalSharedArrayBuffer(l: Local<Data>): Result<Local<SharedArrayBuffer>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isSharedArrayBuffer() -> {
            val v = l
            Result.Ok<Local<SharedArrayBuffer>, DataError>(transmuteWithLayouts<Local<Data>, Local<SharedArrayBuffer>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<SharedArrayBuffer>>()))
        }
        else -> Result.Err<Local<SharedArrayBuffer>, DataError>(DataError.BadType<SharedArrayBuffer, Data>())
    }
}

/**
 * A String object (ECMA-262, 4.3.18).
 */
public open class StringObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: StringObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalStringObject(l: Local<Data>): Result<Local<StringObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isStringObject() -> {
            val v = l
            Result.Ok<Local<StringObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<StringObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<StringObject>>()))
        }
        else -> Result.Err<Local<StringObject>, DataError>(DataError.BadType<StringObject, Data>())
    }
}

/**
 * A Symbol object (ECMA-262 edition 6).
 */
public open class SymbolObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: SymbolObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalSymbolObject(l: Local<Data>): Result<Local<SymbolObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isSymbolObject() -> {
            val v = l
            Result.Ok<Local<SymbolObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<SymbolObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<SymbolObject>>()))
        }
        else -> Result.Err<Local<SymbolObject>, DataError>(DataError.BadType<SymbolObject, Data>())
    }
}

public open class WasmMemoryObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmMemoryObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalWasmMemoryObject(l: Local<Data>): Result<Local<WasmMemoryObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isWasmMemoryObject() -> {
            val v = l
            Result.Ok<Local<WasmMemoryObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<WasmMemoryObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<WasmMemoryObject>>()))
        }
        else -> Result.Err<Local<WasmMemoryObject>, DataError>(DataError.BadType<WasmMemoryObject, Data>())
    }
}

public open class WasmModuleObject(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Object = (UnresolvedTypeLayout<Object>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Object): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: WasmModuleObject): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalWasmModuleObject(l: Local<Data>): Result<Local<WasmModuleObject>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isValue() && cast<Value>(l).isWasmModuleObject() -> {
            val v = l
            Result.Ok<Local<WasmModuleObject>, DataError>(transmuteWithLayouts<Local<Data>, Local<WasmModuleObject>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<WasmModuleObject>>()))
        }
        else -> Result.Err<Local<WasmModuleObject>, DataError>(DataError.BadType<WasmModuleObject, Data>())
    }
}

/**
 * The superclass of primitive values. See ECMA-262 4.3.2.
 */
public open class Primitive(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Value = (UnresolvedTypeLayout<Value>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: BigInt): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Boolean): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Name): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: String): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Symbol): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Number): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Integer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Int32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Uint32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public companion object
}

public fun tryFromLocalPrimitive(l: Local<Data>): Result<Local<Primitive>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isPrimitive() -> {
            val v = l
            Result.Ok<Local<Primitive>, DataError>(transmuteWithLayouts<Local<Data>, Local<Primitive>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Primitive>>()))
        }
        else -> Result.Err<Local<Primitive>, DataError>(DataError.BadType<Primitive, Data>())
    }
}

public fun fromLocalPrimitive(l: Local<BigInt>): Local<Primitive> = transmuteWithLayouts<Local<BigInt>, Local<Primitive>>(l, UnresolvedTypeLayout<Local<BigInt>>(), UnresolvedTypeLayout<Local<Primitive>>())

/**
 * A JavaScript BigInt value (https://tc39.github.io/proposal-bigint)
 */
public open class BigInt(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Primitive = (UnresolvedTypeLayout<Primitive>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: BigInt): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public companion object
}

public fun tryFromLocalBigInt(l: Local<Data>): Result<Local<BigInt>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isBigInt() -> {
            val v = l
            Result.Ok<Local<BigInt>, DataError>(transmuteWithLayouts<Local<Data>, Local<BigInt>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<BigInt>>()))
        }
        else -> Result.Err<Local<BigInt>, DataError>(DataError.BadType<BigInt, Data>())
    }
}

/**
 * A primitive boolean value (ECMA-262, 4.3.14). Either the true
 * or false value.
 */
public open class Boolean(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Primitive = (UnresolvedTypeLayout<Primitive>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Boolean): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalBoolean(l: Local<Data>): Result<Local<Boolean>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isBoolean() -> {
            val v = l
            Result.Ok<Local<Boolean>, DataError>(transmuteWithLayouts<Local<Data>, Local<Boolean>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Boolean>>()))
        }
        else -> Result.Err<Local<Boolean>, DataError>(DataError.BadType<Boolean, Data>())
    }
}

/**
 * A superclass for symbols and strings.
 */
public open class Name(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Primitive = (UnresolvedTypeLayout<Primitive>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Name): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: String): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: Symbol): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalName(l: Local<Data>): Result<Local<Name>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isName() -> {
            val v = l
            Result.Ok<Local<Name>, DataError>(transmuteWithLayouts<Local<Data>, Local<Name>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Name>>()))
        }
        else -> Result.Err<Local<Name>, DataError>(DataError.BadType<Name, Data>())
    }
}

public fun fromLocalName(l: Local<String>): Local<Name> = transmuteWithLayouts<Local<String>, Local<Name>>(l, UnresolvedTypeLayout<Local<String>>(), UnresolvedTypeLayout<Local<Name>>())

/**
 * A JavaScript string value (ECMA-262, 4.3.17).
 */
public open class String(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Name = (UnresolvedTypeLayout<Name>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Name): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: String): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public companion object
}

public fun tryFromLocalString(l: Local<Data>): Result<Local<String>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isString() -> {
            val v = l
            Result.Ok<Local<String>, DataError>(transmuteWithLayouts<Local<Data>, Local<String>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<String>>()))
        }
        else -> Result.Err<Local<String>, DataError>(DataError.BadType<String, Data>())
    }
}

/**
 * A JavaScript symbol (ECMA-262 edition 6)
 */
public open class Symbol(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Name = (UnresolvedTypeLayout<Name>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getIdentityHash()).hashCode()
        return state
    }

    public open fun eq(other: Data): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Name): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public open fun eq(other: Symbol): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8DataEq(a, b)
    }

    public companion object
}

public fun tryFromLocalSymbol(l: Local<Data>): Result<Local<Symbol>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isSymbol() -> {
            val v = l
            Result.Ok<Local<Symbol>, DataError>(transmuteWithLayouts<Local<Data>, Local<Symbol>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Symbol>>()))
        }
        else -> Result.Err<Local<Symbol>, DataError>(DataError.BadType<Symbol, Data>())
    }
}

/**
 * A JavaScript number value (ECMA-262, 4.3.20)
 */
public open class Number(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Primitive = (UnresolvedTypeLayout<Primitive>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Number): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Integer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Int32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Uint32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public companion object
}

public fun tryFromLocalNumber(l: Local<Data>): Result<Local<Number>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isNumber() -> {
            val v = l
            Result.Ok<Local<Number>, DataError>(transmuteWithLayouts<Local<Data>, Local<Number>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Number>>()))
        }
        else -> Result.Err<Local<Number>, DataError>(DataError.BadType<Number, Data>())
    }
}

public fun fromLocalNumber(l: Local<Integer>): Local<Number> = transmuteWithLayouts<Local<Integer>, Local<Number>>(l, UnresolvedTypeLayout<Local<Integer>>(), UnresolvedTypeLayout<Local<Number>>())

/**
 * A JavaScript value representing a signed integer.
 */
public open class Integer(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Number = (UnresolvedTypeLayout<Number>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Number): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Integer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: Int32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: Uint32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public companion object
}

public fun tryFromLocalInteger(l: Local<Data>): Result<Local<Integer>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isNumber() && (cast<Number>(l).isInt32() || cast<Number>(l).isUint32()) -> {
            val v = l
            Result.Ok<Local<Integer>, DataError>(transmuteWithLayouts<Local<Data>, Local<Integer>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Integer>>()))
        }
        else -> Result.Err<Local<Integer>, DataError>(DataError.BadType<Integer, Data>())
    }
}

public fun fromLocalInteger(l: Local<Int32>): Local<Integer> = transmuteWithLayouts<Local<Int32>, Local<Integer>>(l, UnresolvedTypeLayout<Local<Int32>>(), UnresolvedTypeLayout<Local<Integer>>())

/**
 * A JavaScript value representing a 32-bit signed integer.
 */
public open class Int32(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Integer = (UnresolvedTypeLayout<Integer>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Number): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Integer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: Int32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public companion object
}

public fun tryFromLocalInt32(l: Local<Data>): Result<Local<Int32>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isNumber() && cast<Number>(l).isInt32() -> {
            val v = l
            Result.Ok<Local<Int32>, DataError>(transmuteWithLayouts<Local<Data>, Local<Int32>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Int32>>()))
        }
        else -> Result.Err<Local<Int32>, DataError>(DataError.BadType<Int32, Data>())
    }
}

/**
 * A JavaScript value representing a 32-bit unsigned integer.
 */
public open class Uint32(
    public var value: Opaque,
) {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    public open fun deref(): Integer = (UnresolvedTypeLayout<Integer>()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress)

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (this.getHash()).hashCode()
        return state
    }

    public open fun eq(other: Value): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Primitive): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Number): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueSameValue(a, b) ||
            run {
                val zero = Local.from(Integer.zero())
                v8ValueStrictEquals(a, zero) && v8ValueStrictEquals(b, zero)
            }
    }

    public open fun eq(other: Integer): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public open fun eq(other: Uint32): kotlin.Boolean {
        val a = (constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        val b = (constPtrFromRustCast(other)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }
        return v8ValueStrictEquals(a, b)
    }

    public companion object
}

public fun tryFromLocalUint32(l: Local<Data>): Result<Local<Uint32>, DataError> {
    fun <T> cast(l1: Local<Data>): Local<T> = transmuteWithLayouts<Local<Data>, Local<T>>(l1, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<T>>())
    return when {
        l.isNumber() && cast<Number>(l).isUint32() -> {
            val v = l
            Result.Ok<Local<Uint32>, DataError>(transmuteWithLayouts<Local<Data>, Local<Uint32>>(l, UnresolvedTypeLayout<Local<Data>>(), UnresolvedTypeLayout<Local<Uint32>>()))
        }
        else -> Result.Err<Local<Uint32>, DataError>(DataError.BadType<Uint32, Data>())
    }
}
