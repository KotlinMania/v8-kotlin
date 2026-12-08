@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.symbol

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8SymbolNew(isolate: MutPtr, description: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolV8SymbolNew")

public actual fun v8SymbolFor(isolate: MutPtr, description: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolV8SymbolFor")

public actual fun v8SymbolForApi(isolate: MutPtr, description: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolV8SymbolForApi")

public actual fun v8SymbolDescription(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolV8SymbolDescription")

internal actual fun getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator")

internal actual fun getHasInstanceExternV8SymbolGetHasInstance(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetHasInstanceExternV8SymbolGetHasInstance")

internal actual fun getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable")

internal actual fun getIteratorExternV8SymbolGetIterator(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetIteratorExternV8SymbolGetIterator")

internal actual fun getMatchExternV8SymbolGetMatch(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetMatchExternV8SymbolGetMatch")

internal actual fun getReplaceExternV8SymbolGetReplace(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetReplaceExternV8SymbolGetReplace")

internal actual fun getSearchExternV8SymbolGetSearch(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetSearchExternV8SymbolGetSearch")

internal actual fun getSplitExternV8SymbolGetSplit(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetSplitExternV8SymbolGetSplit")

internal actual fun getToPrimitiveExternV8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive")

internal actual fun getToStringTagExternV8SymbolGetToStringTag(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetToStringTagExternV8SymbolGetToStringTag")

internal actual fun getUnscopablesExternV8SymbolGetUnscopables(isolate: MutPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8SymbolGetUnscopablesExternV8SymbolGetUnscopables")
