// port-lint: source regexp.rs
package io.github.kotlinmania.v8.regexp

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.RegExp
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8RegExpNew(context: ConstPtr, pattern: ConstPtr, flags: RegExpCreationFlags): ConstPtr

public expect fun v8RegExpExec(thisRef: ConstPtr, context: ConstPtr, subject: ConstPtr): ConstPtr

public expect fun v8RegExpGetSource(thisRef: ConstPtr): ConstPtr

public fun RegExp.Companion.new(scope: PinScope, pattern: Local<String>, flags: RegExpCreationFlags): Local<RegExp>? =
    scope.castLocal({ sd ->
        v8RegExpNew(sd.getCurrentContext(), pattern, flags)
    })

public fun RegExp.exec(scope: PinScope, subject: Local<String>): Local<Object>? =
    scope.castLocal({ sd ->
        v8RegExpExec(this, sd.getCurrentContext(), subject)
    })

public fun RegExp.getSource(scope: PinScope): Local<String> = scope.castLocal({ v8RegExpGetSource(this) }).unwrap()
