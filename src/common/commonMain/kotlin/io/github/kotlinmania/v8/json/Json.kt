// port-lint: source json.rs
package io.github.kotlinmania.v8.json

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

// A JSON Parser and Stringifier.

public expect fun v8JsonParse(context: ConstPtr, jsonString: ConstPtr): ConstPtr

public expect fun v8JsonStringify(context: ConstPtr, jsonObject: ConstPtr): ConstPtr

/**
 * Tries to parse the string `jsonString` and returns it as value if
 * successful.
 */
public fun parse(scope: PinScope, jsonString: Local<String>): Local<Value>? = scope.castLocal({ sd -> v8JsonParse(sd.getCurrentContext(), jsonString) })

/**
 * Tries to stringify the JSON-serializable object `jsonObject` and returns
 * it as string if successful.
 */
public fun stringify(scope: PinScope, jsonObject: Local<Value>): Local<String>? =
    scope.castLocal({ sd ->
        v8JsonStringify(sd.getCurrentContext(), jsonObject)
    })
