// port-lint: source proxy.rs
package io.github.kotlinmania.v8.proxy

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Object
import io.github.kotlinmania.v8.Proxy
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope

public expect fun v8ProxyNew(context: ConstPtr, target: ConstPtr, handler: ConstPtr): ConstPtr

public expect fun v8ProxyGetHandler(thisRef: ConstPtr): ConstPtr

public expect fun v8ProxyGetTarget(thisRef: ConstPtr): ConstPtr

public expect fun v8ProxyIsRevoked(thisRef: ConstPtr): Boolean

public expect fun v8ProxyRevoke(thisRef: ConstPtr)

public fun Proxy.Companion.new(scope: PinScope, target: Local<Object>, handler: Local<Object>): Local<Proxy>? =
    scope.castLocal({ sd ->
        v8ProxyNew(sd.getCurrentContext(), target, handler)
    })

public fun Proxy.getHandler(scope: PinScope): Local<Value> = scope.castLocal({ v8ProxyGetHandler(this) }).unwrap()

public fun Proxy.getTarget(scope: PinScope): Local<Value> = scope.castLocal({ v8ProxyGetTarget(this) }).unwrap()

public fun Proxy.isRevoked(): Boolean = v8ProxyIsRevoked(this)

public fun Proxy.revoke() {
    v8ProxyRevoke(this)
}
