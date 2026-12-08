// port-lint: source value.rs
package io.github.kotlinmania.v8.value

import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.isNull
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.BigInt
import io.github.kotlinmania.v8.Boolean
import io.github.kotlinmania.v8.Int32
import io.github.kotlinmania.v8.Integer
import io.github.kotlinmania.v8.Number
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.String
import io.github.kotlinmania.v8.Uint32
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.Maybe

public expect fun v8ValueIsUndefined(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsNull(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsNullOrUndefined(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsTrue(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsFalse(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsName(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsString(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsSymbol(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsFunction(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsArray(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsBigInt(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsBoolean(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsNumber(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsExternal(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsInt32(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsUint32(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsDate(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsArgumentsObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsBigIntObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsBooleanObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsNumberObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsStringObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsSymbolObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsNativeError(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsRegExp(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsAsyncFunction(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsGeneratorFunction(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsGeneratorObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsPromise(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsMap(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsSet(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsMapIterator(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsSetIterator(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsSetGeneratorObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsWeakMap(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsWeakSet(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsArrayBuffer(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsArrayBufferView(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsTypedArray(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsUint8Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsUint8ClampedArray(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsInt8Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsUint16Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsInt16Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsUint32Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsInt32Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsFloat16Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsFloat32Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsFloat64Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsBigInt64Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsBigUint64Array(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsDataView(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsSharedArrayBuffer(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsProxy(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsWasmMemoryObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsWasmModuleObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueIsModuleNamespaceObject(thisRef: ConstPtr): Boolean

public expect fun v8ValueStrictEquals(thisRef: ConstPtr, that: ConstPtr): Boolean

public expect fun v8ValueSameValue(thisRef: ConstPtr, that: ConstPtr): Boolean

public expect fun v8ValueInstanceOf(thisRef: ConstPtr, context: ConstPtr, obj: ConstPtr, out: MutPtr)

public expect fun v8ValueToBigInt(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToNumber(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToString(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToDetailString(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToObject(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToInteger(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToUint32(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToInt32(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8ValueToBoolean(thisRef: ConstPtr, isolate: MutPtr): ConstPtr

public expect fun v8ValueNumberValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr)

public expect fun v8ValueIntegerValue(thisRef: ConstPtr, context: ConstPtr, out: MutPtr)

public expect fun v8ValueUint32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr)

public expect fun v8ValueInt32Value(thisRef: ConstPtr, context: ConstPtr, out: MutPtr)

public expect fun v8ValueBooleanValue(thisRef: ConstPtr, isolate: MutPtr): Boolean

public expect fun v8ValueGetHash(thisRef: ConstPtr): UInt

public expect fun v8ValueTypeOf(thisRef: ConstPtr, isolate: MutPtr): ConstPtr

/**
 * Returns true if this value is the undefined value.  See ECMA-262 4.3.10.
 */
public fun Value.isUndefined(): Boolean = v8ValueIsUndefined(this)

/**
 * Returns true if this value is the null value.  See ECMA-262 4.3.11.
 */
public fun Value.isNull(): Boolean = v8ValueIsNull(this)

/**
 * Returns true if this value is either the null or the undefined value.
 * See ECMA-262 4.3.11. and 4.3.12
 */
public fun Value.isNullOrUndefined(): Boolean = v8ValueIsNullOrUndefined(this)

/**
 * Returns true if this value is true.
 * This is not the same as `BooleanValue()`. The latter performs a
 * conversion to boolean, i.e. the result of `Boolean(value)` in JS, whereas
 * this checks `value == = true`.
 */
public fun Value.isTrue(): Boolean = v8ValueIsTrue(this)

/**
 * Returns true if this value is false.
 * This is not the same as `!BooleanValue()`. The latter performs a
 * conversion to boolean, i.e. the result of `!Boolean(value)` in JS, whereas
 * this checks `value == = false`.
 */
public fun Value.isFalse(): Boolean = v8ValueIsFalse(this)

/**
 * Returns true if this value is a symbol or a string.
 * This is equivalent to
 * `typeof value === `string` || typeof value === `symbol`` in JS.
 */
public fun Value.isName(): Boolean = v8ValueIsName(this)

/**
 * Returns true if this value is an instance of the String type.
 * See ECMA-262 8.4.
 */
public fun Value.isString(): Boolean = v8ValueIsString(this)

/**
 * Returns true if this value is a symbol.
 * This is equivalent to `typeof value === `symbol`` in JS.
 */
public fun Value.isSymbol(): Boolean = v8ValueIsSymbol(this)

/**
 * Returns true if this value is a function.
 */
public fun Value.isFunction(): Boolean = v8ValueIsFunction(this)

/**
 * Returns true if this value is an array. Note that it will return false for
 * an Proxy for an array.
 */
public fun Value.isArray(): Boolean = v8ValueIsArray(this)

/**
 * Returns true if this value is an object.
 */
public fun Value.isObject(): Boolean = v8ValueIsObject(this)

/**
 * Returns true if this value is a bigint.
 * This is equivalent to `typeof value === `bigint`` in JS.
 */
public fun Value.isBigInt(): Boolean = v8ValueIsBigInt(this)

/**
 * Returns true if this value is boolean.
 * This is equivalent to `typeof value === `boolean`` in JS.
 */
public fun Value.isBoolean(): Boolean = v8ValueIsBoolean(this)

/**
 * Returns true if this value is a number.
 */
public fun Value.isNumber(): Boolean = v8ValueIsNumber(this)

/**
 * Returns true if this value is an `External` object.
 */
public fun Value.isExternal(): Boolean = v8ValueIsExternal(this)

/**
 * Returns true if this value is a 32-bit signed integer.
 */
public fun Value.isInt32(): Boolean = v8ValueIsInt32(this)

/**
 * Returns true if this value is a 32-bit unsigned integer.
 */
public fun Value.isUint32(): Boolean = v8ValueIsUint32(this)

/**
 * Returns true if this value is a Date.
 */
public fun Value.isDate(): Boolean = v8ValueIsDate(this)

/**
 * Returns true if this value is an Arguments object.
 */
public fun Value.isArgumentsObject(): Boolean = v8ValueIsArgumentsObject(this)

/**
 * Returns true if this value is a BigInt object.
 */
public fun Value.isBigIntObject(): Boolean = v8ValueIsBigIntObject(this)

/**
 * Returns true if this value is a Boolean object.
 */
public fun Value.isBooleanObject(): Boolean = v8ValueIsBooleanObject(this)

/**
 * Returns true if this value is a Number object.
 */
public fun Value.isNumberObject(): Boolean = v8ValueIsNumberObject(this)

/**
 * Returns true if this value is a String object.
 */
public fun Value.isStringObject(): Boolean = v8ValueIsStringObject(this)

/**
 * Returns true if this value is a Symbol object.
 */
public fun Value.isSymbolObject(): Boolean = v8ValueIsSymbolObject(this)

/**
 * Returns true if this value is a NativeError.
 */
public fun Value.isNativeError(): Boolean = v8ValueIsNativeError(this)

/**
 * Returns true if this value is a RegExp.
 */
public fun Value.isRegExp(): Boolean = v8ValueIsRegExp(this)

/**
 * Returns true if this value is an async function.
 */
public fun Value.isAsyncFunction(): Boolean = v8ValueIsAsyncFunction(this)

/**
 * Returns true if this value is a Generator function.
 */
public fun Value.isGeneratorFunction(): Boolean = v8ValueIsGeneratorFunction(this)

/**
 * Returns true if this value is a Promise.
 */
public fun Value.isPromise(): Boolean = v8ValueIsPromise(this)

/**
 * Returns true if this value is a Map.
 */
public fun Value.isMap(): Boolean = v8ValueIsMap(this)

/**
 * Returns true if this value is a Set.
 */
public fun Value.isSet(): Boolean = v8ValueIsSet(this)

/**
 * Returns true if this value is a Map Iterator.
 */
public fun Value.isMapIterator(): Boolean = v8ValueIsMapIterator(this)

/**
 * Returns true if this value is a Set Iterator.
 */
public fun Value.isSetIterator(): Boolean = v8ValueIsSetIterator(this)

/**
 * Returns true if this value is a Generator Object.
 */
public fun Value.isGeneratorObject(): Boolean = v8ValueIsSetGeneratorObject(this)

/**
 * Returns true if this value is a WeakMap.
 */
public fun Value.isWeakMap(): Boolean = v8ValueIsWeakMap(this)

/**
 * Returns true if this value is a WeakSet.
 */
public fun Value.isWeakSet(): Boolean = v8ValueIsWeakSet(this)

/**
 * Returns true if this value is an ArrayBuffer.
 */
public fun Value.isArrayBuffer(): Boolean = v8ValueIsArrayBuffer(this)

/**
 * Returns true if this value is an ArrayBufferView.
 */
public fun Value.isArrayBufferView(): Boolean = v8ValueIsArrayBufferView(this)

/**
 * Returns true if this value is one of TypedArrays.
 */
public fun Value.isTypedArray(): Boolean = v8ValueIsTypedArray(this)

/**
 * Returns true if this value is an Uint8Array.
 */
public fun Value.isUint8Array(): Boolean = v8ValueIsUint8Array(this)

/**
 * Returns true if this value is an Uint8ClampedArray.
 */
public fun Value.isUint8ClampedArray(): Boolean = v8ValueIsUint8ClampedArray(this)

/**
 * Returns true if this value is an Int8Array.
 */
public fun Value.isInt8Array(): Boolean = v8ValueIsInt8Array(this)

/**
 * Returns true if this value is an Uint16Array.
 */
public fun Value.isUint16Array(): Boolean = v8ValueIsUint16Array(this)

/**
 * Returns true if this value is an Int16Array.
 */
public fun Value.isInt16Array(): Boolean = v8ValueIsInt16Array(this)

/**
 * Returns true if this value is an Uint32Array.
 */
public fun Value.isUint32Array(): Boolean = v8ValueIsUint32Array(this)

/**
 * Returns true if this value is an Int32Array.
 */
public fun Value.isInt32Array(): Boolean = v8ValueIsInt32Array(this)

/**
 * Returns true if this value is a Float16Array.
 */
public fun Value.isFloat16Array(): Boolean = v8ValueIsFloat16Array(this)

/**
 * Returns true if this value is a Float32Array.
 */
public fun Value.isFloat32Array(): Boolean = v8ValueIsFloat32Array(this)

/**
 * Returns true if this value is a Float64Array.
 */
public fun Value.isFloat64Array(): Boolean = v8ValueIsFloat64Array(this)

/**
 * Returns true if this value is a BigInt64Array.
 */
public fun Value.isBigInt64Array(): Boolean = v8ValueIsBigInt64Array(this)

/**
 * Returns true if this value is a BigUint64Array.
 */
public fun Value.isBigUint64Array(): Boolean = v8ValueIsBigUint64Array(this)

/**
 * Returns true if this value is a DataView.
 */
public fun Value.isDataView(): Boolean = v8ValueIsDataView(this)

/**
 * Returns true if this value is a SharedArrayBuffer.
 * This is an experimental feature.
 */
public fun Value.isSharedArrayBuffer(): Boolean = v8ValueIsSharedArrayBuffer(this)

/**
 * Returns true if this value is a JavaScript Proxy.
 */
public fun Value.isProxy(): Boolean = v8ValueIsProxy(this)

/**
 * Returns true if this value is a WasmMemoryObject.
 */
public fun Value.isWasmMemoryObject(): Boolean = v8ValueIsWasmMemoryObject(this)

/**
 * Returns true if this value is a WasmModuleObject.
 */
public fun Value.isWasmModuleObject(): Boolean = v8ValueIsWasmModuleObject(this)

/**
 * Returns true if the value is a Module Namespace Object.
 */
public fun Value.isModuleNamespaceObject(): Boolean = v8ValueIsModuleNamespaceObject(this)

public fun Value.strictEquals(that: Local<Value>): Boolean = v8ValueStrictEquals(this, that)

public fun Value.sameValue(that: Local<Value>): Boolean = v8ValueSameValue(this, that)

/**
 * Implements the the abstract operation `SameValueZero`, which is defined in
 * ECMA-262 6th edition § 7.2.10
 * (http://ecma-international.org/ecma-262/6.0/#sec-samevaluezero).
 *
 * This operation is used to compare values for the purpose of insertion into
 * a `Set`, or determining whether `Map` keys are equivalent. Its semantics
 * are almost the same as `strictEquals()` and `sameValue()`, with the
 * following important distinctions:
 *   - It considers `NaN` equal to `NaN` (unlike `strictEquals()`).
 *   - It considers `- 0` equal to `0` (unlike `sameValue()`).
 */
public fun Value.sameValueZero(that: Local<Value>): Boolean {
    // The SMI representation of zero is also zero. In debug builds, double
    // check this, so in the unlikely event that V8 changes its internal
    // representation of SMIs such that this invariant no longer holds, we'd
    // catch it.
    return this.sameValue(that) ||
        run {
            val zero = Integer.zero().into()
            this.strictEquals(zero) && that.strictEquals(zero)
        }
}

public fun Value.toBigInt(scope: PinScope): Local<BigInt>? = scope.castLocal({ sd -> v8ValueToBigInt(this, sd.getCurrentContext()) })

public fun Value.toNumber(scope: PinScope): Local<Number>? = scope.castLocal({ sd -> v8ValueToNumber(this, sd.getCurrentContext()) })

public fun Value.toString(scope: PinScope): Local<String>? = scope.castLocal({ sd -> v8ValueToString(this, sd.getCurrentContext()) })

/**
 * Convenience function not present in the original V8 API.
 */
public fun Value.toRustStringLossy(scope: PinScope): String = (this.toString(scope)?.let({ s -> s.toRustStringLossy(scope) }) ?: String.String.new())

public fun Value.toDetailString(scope: PinScope): Local<String>? =
    scope.castLocal({ sd ->
        v8ValueToDetailString(this, sd.getCurrentContext())
    })

public fun Value.toObject(scope: PinScope): Local<Object>? = scope.castLocal({ sd -> v8ValueToObject(this, sd.getCurrentContext()) })

public fun Value.toInteger(scope: PinScope): Local<Integer>? = scope.castLocal({ sd -> v8ValueToInteger(this, sd.getCurrentContext()) })

public fun Value.toUint32(scope: PinScope): Local<Uint32>? = scope.castLocal({ sd -> v8ValueToUint32(this, sd.getCurrentContext()) })

public fun Value.toInt32(scope: PinScope): Local<Int32>? = scope.castLocal({ sd -> v8ValueToInt32(this, sd.getCurrentContext()) })

/**
 * Perform the equivalent of Boolean(value) in JS. This can never fail.
 */
public fun Value.toBoolean(scope: PinScope): Local<Boolean> = scope.castLocal({ sd -> v8ValueToBoolean(this, sd.getIsolatePtr()) }).unwrap()

public fun Value.instanceOf(scope: PinScope, obj: Local<Object>): Boolean? {
    val localStorageL658C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL658C4
    run {
        v8ValueInstanceOf(this, scope.getCurrentContext(), obj, RustMutableReference(localStorageL658C4.asMutPtr(), localStorageL658C4.layout))
    }
    return out.into()
}

public fun Value.numberValue(scope: PinScope): Double? {
    val localStorageL672C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL672C4
    run {
        v8ValueNumberValue(this, scope.getCurrentContext(), RustMutableReference(localStorageL672C4.asMutPtr(), localStorageL672C4.layout))
    }
    return out.into()
}

public fun Value.integerValue(scope: PinScope): Long? {
    val localStorageL681C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL681C4
    run {
        v8ValueIntegerValue(this, scope.getCurrentContext(), RustMutableReference(localStorageL681C4.asMutPtr(), localStorageL681C4.layout))
    }
    return out.into()
}

public fun Value.uint32Value(scope: PinScope): UInt? {
    val localStorageL690C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL690C4
    run {
        v8ValueUint32Value(this, scope.getCurrentContext(), RustMutableReference(localStorageL690C4.asMutPtr(), localStorageL690C4.layout))
    }
    return out.into()
}

public fun Value.int32Value(scope: PinScope): Int? {
    val localStorageL699C4 = AddressableLocal(Maybe.default(), UnresolvedTypeLayout<Any?>())
    val out by localStorageL699C4
    run {
        v8ValueInt32Value(this, scope.getCurrentContext(), RustMutableReference(localStorageL699C4.asMutPtr(), localStorageL699C4.layout))
    }
    return out.into()
}

public fun Value.booleanValue(scope: PinScope): Boolean = v8ValueBooleanValue(this, scope.getIsolatePtr())

/**
 * Get the hash of this value. The hash is not guaranteed to be
 * unique. For |Object| and |Name| instances the result is equal to
 * |GetIdentityHash|. Hashes are not guaranteed to be stable across
 * different isolates or processes.
 */
public fun Value.getHash(): UInt = v8ValueGetHash(this)

public fun Value.typeOf(scope: PinScope): Local<String> = scope.castLocal({ sd -> v8ValueTypeOf(this, sd.getIsolatePtr()) }).unwrap()

/**
 * Utility method that returns human readable representation of the
 * underlying value.
 */
public fun Value.typeRepr(): kotlin.String =
    if (this.isModuleNamespaceObject()) {
        "Module"
    } else if (this.isWasmModuleObject()) {
        "WASM module"
    } else if (this.isWasmMemoryObject()) {
        "WASM memory object"
    } else if (this.isProxy()) {
        "Proxy"
    } else if (this.isSharedArrayBuffer()) {
        "SharedArrayBuffer"
    } else if (this.isDataView()) {
        "DataView"
    } else if (this.isBigUint64Array()) {
        "BigUint64Array"
    } else if (this.isBigInt64Array()) {
        "BigInt64Array"
    } else if (this.isFloat64Array()) {
        "Float64Array"
    } else if (this.isFloat32Array()) {
        "Float32Array"
    } else if (this.isInt32Array()) {
        "Int32Array"
    } else if (this.isUint32Array()) {
        "Uint32Array"
    } else if (this.isInt16Array()) {
        "Int16Array"
    } else if (this.isUint16Array()) {
        "Uint16Array"
    } else if (this.isInt8Array()) {
        "Int8Array"
    } else if (this.isUint8ClampedArray()) {
        "Uint8ClampedArray"
    } else if (this.isUint8Array()) {
        "Uint8Array"
    } else if (this.isTypedArray()) {
        "TypedArray"
    } else if (this.isArrayBufferView()) {
        "ArrayBufferView"
    } else if (this.isArrayBuffer()) {
        "ArrayBuffer"
    } else if (this.isWeakSet()) {
        "WeakSet"
    } else if (this.isWeakMap()) {
        "WeakMap"
    } else if (this.isSetIterator()) {
        "Set Iterator"
    } else if (this.isMapIterator()) {
        "Map Iterator"
    } else if (this.isSet()) {
        "Set"
    } else if (this.isMap()) {
        "Map"
    } else if (this.isPromise()) {
        "Promise"
    } else if (this.isGeneratorFunction()) {
        "Generator function"
    } else if (this.isAsyncFunction()) {
        "Async function"
    } else if (this.isRegExp()) {
        "RegExp"
    } else if (this.isDate()) {
        "Date"
    } else if (this.isNumber()) {
        "Number"
    } else if (this.isBoolean()) {
        "Boolean"
    } else if (this.isBigInt()) {
        "bigint"
    } else if (this.isArray()) {
        "array"
    } else if (this.isFunction()) {
        "function"
    } else if (this.isSymbol()) {
        "symbol"
    } else if (this.isString()) {
        "string"
    } else if (this.isNull()) {
        "null"
    } else if (this.isUndefined()) {
        "undefined"
    } else {
        "unknown"
    }
