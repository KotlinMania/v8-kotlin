@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.symbol

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetHasInstanceExternV8SymbolGetHasInstance
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetIteratorExternV8SymbolGetIterator
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetMatchExternV8SymbolGetMatch
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetReplaceExternV8SymbolGetReplace
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetSearchExternV8SymbolGetSearch
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetSplitExternV8SymbolGetSplit
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetToStringTagExternV8SymbolGetToStringTag
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolGetUnscopablesExternV8SymbolGetUnscopables
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolV8SymbolDescription
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolV8SymbolFor
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolV8SymbolForApi
import io.github.kotlinmania.v8.symbol.cinterop.v8SymbolV8SymbolNew
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8SymbolNew(isolate: MutPtr, description: ConstPtr): ConstPtr =
    ConstPtr(v8SymbolV8SymbolNew(isolate.rawAddress.toCPointer<ByteVar>(), description.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SymbolFor(isolate: MutPtr, description: ConstPtr): ConstPtr =
    ConstPtr(v8SymbolV8SymbolFor(isolate.rawAddress.toCPointer<ByteVar>(), description.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SymbolForApi(isolate: MutPtr, description: ConstPtr): ConstPtr =
    ConstPtr(v8SymbolV8SymbolForApi(isolate.rawAddress.toCPointer<ByteVar>(), description.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8SymbolDescription(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolV8SymbolDescription(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getHasInstanceExternV8SymbolGetHasInstance(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetHasInstanceExternV8SymbolGetHasInstance(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getIteratorExternV8SymbolGetIterator(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetIteratorExternV8SymbolGetIterator(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getMatchExternV8SymbolGetMatch(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetMatchExternV8SymbolGetMatch(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getReplaceExternV8SymbolGetReplace(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetReplaceExternV8SymbolGetReplace(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getSearchExternV8SymbolGetSearch(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetSearchExternV8SymbolGetSearch(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getSplitExternV8SymbolGetSplit(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetSplitExternV8SymbolGetSplit(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getToPrimitiveExternV8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getToStringTagExternV8SymbolGetToStringTag(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetToStringTagExternV8SymbolGetToStringTag(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal actual fun getUnscopablesExternV8SymbolGetUnscopables(isolate: MutPtr): ConstPtr =
    ConstPtr(v8SymbolGetUnscopablesExternV8SymbolGetUnscopables(isolate.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)
