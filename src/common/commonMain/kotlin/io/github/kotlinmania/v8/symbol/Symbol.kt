// port-lint: source symbol.rs
package io.github.kotlinmania.v8.symbol

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.nullVal
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Symbol
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8SymbolNew(isolate: MutPtr, description: ConstPtr): ConstPtr

public expect fun v8SymbolFor(isolate: MutPtr, description: ConstPtr): ConstPtr

public expect fun v8SymbolForApi(isolate: MutPtr, description: ConstPtr): ConstPtr

public expect fun v8SymbolDescription(thisRef: ConstPtr, isolate: MutPtr): ConstPtr

/**
 * Create a symbol. If description is not empty, it will be used as the
 * description.
 */
public fun Symbol.Companion.new(scope: PinScope<Unit>, description: Local<String>?): Local<Symbol> =
    (scope.castLocal({ sd ->
        v8SymbolNew(sd.getIsolatePtr(), (description?.let({ v -> v }) ?: nullVal()))
    }))!!

/**
 * Access global symbol registry.
 * Note that symbols created this way are never collected, so
 * they should only be used for statically fixed properties.
 * Also, there is only one global description space for the descriptions used as
 * keys.
 * To minimize the potential for clashes, use qualified descriptions as keys.
 * Corresponds to v8.Symbol.For() in C++.
 */
public fun Symbol.Companion.forKey(scope: PinScope<Unit>, description: Local<String>): Local<Symbol> = scope.castLocal({ sd -> v8SymbolFor(sd.getIsolatePtr(), description) }).unwrap()

/**
 * Retrieve a global symbol. Similar to `forKey`, but using a separate
 * registry that is not accessible by (and cannot clash with) JavaScript code.
 * Corresponds to v8.Symbol.ForApi() in C++.
 */
public fun Symbol.Companion.forApi(scope: PinScope<Unit>, description: Local<String>): Local<Symbol> =
    scope.castLocal({ sd ->
        v8SymbolForApi(sd.getIsolatePtr(), description)
    }).unwrap()

/**
 * Returns the description string of the symbol, or undefined if none.
 */
public fun Symbol.description(scope: PinScope<Unit>): Local<Value> = scope.castLocal({ sd -> v8SymbolDescription(this, sd.getIsolatePtr()) }).unwrap()

public fun Symbol.Companion.getAsyncIterator(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr = getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate)
    return scope.castLocal({ sd -> v8SymbolGetAsyncIterator(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getHasInstance(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetHasInstance(isolate: MutPtr): ConstPtr = getHasInstanceExternV8SymbolGetHasInstance(isolate)
    return scope.castLocal({ sd -> v8SymbolGetHasInstance(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getIsConcatSpreadable(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr = getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate)
    return scope.castLocal({ sd -> v8SymbolGetIsConcatSpreadable(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getIterator(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetIterator(isolate: MutPtr): ConstPtr = getIteratorExternV8SymbolGetIterator(isolate)
    return scope.castLocal({ sd -> v8SymbolGetIterator(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getMatch(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetMatch(isolate: MutPtr): ConstPtr = getMatchExternV8SymbolGetMatch(isolate)
    return scope.castLocal({ sd -> v8SymbolGetMatch(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getReplace(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetReplace(isolate: MutPtr): ConstPtr = getReplaceExternV8SymbolGetReplace(isolate)
    return scope.castLocal({ sd -> v8SymbolGetReplace(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getSearch(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetSearch(isolate: MutPtr): ConstPtr = getSearchExternV8SymbolGetSearch(isolate)
    return scope.castLocal({ sd -> v8SymbolGetSearch(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getSplit(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetSplit(isolate: MutPtr): ConstPtr = getSplitExternV8SymbolGetSplit(isolate)
    return scope.castLocal({ sd -> v8SymbolGetSplit(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getToPrimitive(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr = getToPrimitiveExternV8SymbolGetToPrimitive(isolate)
    return scope.castLocal({ sd -> v8SymbolGetToPrimitive(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getToStringTag(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetToStringTag(isolate: MutPtr): ConstPtr = getToStringTagExternV8SymbolGetToStringTag(isolate)
    return scope.castLocal({ sd -> v8SymbolGetToStringTag(sd.getIsolatePtr()) }).unwrap()
}

public fun Symbol.Companion.getUnscopables(scope: PinScope<Unit>): Local<Symbol> {
    fun v8SymbolGetUnscopables(isolate: MutPtr): ConstPtr = getUnscopablesExternV8SymbolGetUnscopables(isolate)
    return scope.castLocal({ sd -> v8SymbolGetUnscopables(sd.getIsolatePtr()) }).unwrap()
}

internal expect fun getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr

internal expect fun getHasInstanceExternV8SymbolGetHasInstance(isolate: MutPtr): ConstPtr

internal expect fun getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr

internal expect fun getIteratorExternV8SymbolGetIterator(isolate: MutPtr): ConstPtr

internal expect fun getMatchExternV8SymbolGetMatch(isolate: MutPtr): ConstPtr

internal expect fun getReplaceExternV8SymbolGetReplace(isolate: MutPtr): ConstPtr

internal expect fun getSearchExternV8SymbolGetSearch(isolate: MutPtr): ConstPtr

internal expect fun getSplitExternV8SymbolGetSplit(isolate: MutPtr): ConstPtr

internal expect fun getToPrimitiveExternV8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr

internal expect fun getToStringTagExternV8SymbolGetToStringTag(isolate: MutPtr): ConstPtr

internal expect fun getUnscopablesExternV8SymbolGetUnscopables(isolate: MutPtr): ConstPtr
