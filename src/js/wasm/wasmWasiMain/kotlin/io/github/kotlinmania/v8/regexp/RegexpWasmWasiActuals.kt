@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8.regexp

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8RegExpNew(context: ConstPtr, pattern: ConstPtr, flags: RegExpCreationFlags): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8RegexpV8RegExpNew")

public actual fun v8RegExpExec(thisRef: ConstPtr, context: ConstPtr, subject: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8RegexpV8RegExpExec")

public actual fun v8RegExpGetSource(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8RegexpV8RegExpGetSource")
