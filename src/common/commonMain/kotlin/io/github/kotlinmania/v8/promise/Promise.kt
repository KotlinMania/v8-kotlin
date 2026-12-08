// port-lint: source promise.rs
package io.github.kotlinmania.v8.promise

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.Function
import io.github.kotlinmania.v8.Promise
import io.github.kotlinmania.v8.PromiseResolver
import io.github.kotlinmania.v8.Value
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.MaybeBool

public expect fun v8PromiseResolverNew(context: ConstPtr): ConstPtr

public expect fun v8PromiseResolverGetPromise(thisRef: ConstPtr): ConstPtr

public expect fun v8PromiseResolverResolve(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool

public expect fun v8PromiseResolverReject(thisRef: ConstPtr, context: ConstPtr, value: ConstPtr): MaybeBool

public expect fun v8PromiseState(thisRef: ConstPtr): PromiseState

public expect fun v8PromiseHasHandler(thisRef: ConstPtr): Boolean

public expect fun v8PromiseMarkAsHandled(thisRef: ConstPtr)

public expect fun v8PromiseResult(thisRef: ConstPtr): ConstPtr

public expect fun v8PromiseCatch(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr

public expect fun v8PromiseThen(thisRef: ConstPtr, context: ConstPtr, handler: ConstPtr): ConstPtr

public expect fun v8PromiseThen2(thisRef: ConstPtr, context: ConstPtr, onFulfilled: ConstPtr, onRejected: ConstPtr): ConstPtr

public expect fun v8PromiseRejectMessageGetPromise(thisRef: ConstPtr): ConstPtr

public expect fun v8PromiseRejectMessageGetValue(thisRef: ConstPtr): ConstPtr

public expect fun v8PromiseRejectMessageGetEvent(thisRef: ConstPtr): PromiseRejectEvent

public sealed class PromiseState {
    public data object Pending : PromiseState()
    public data object Fulfilled : PromiseState()
    public data object Rejected : PromiseState()

    public fun rustEquals(other: PromiseState): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        Pending -> 0
        Fulfilled -> 1
        Rejected -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

/**
 * Returns the value of the [[PromiseState]] field.
 */
public fun Promise.state(): PromiseState = v8PromiseState(this)

/**
 * Returns true if the promise has at least one derived promise, and
 * therefore resolve/reject handlers (including default handler).
 */
public fun Promise.hasHandler(): Boolean = v8PromiseHasHandler(this)

/**
 * Marks this promise as handled to avoid reporting unhandled rejections.
 */
public fun Promise.markAsHandled() {
    v8PromiseMarkAsHandled(this)
}

/**
 * Returns the content of the [[PromiseResult]] field. The Promise must not
 * be pending.
 */
public fun Promise.result(scope: PinScope): Local<Value> = scope.castLocal({ v8PromiseResult(this) }).unwrap()

/**
 * Register a rejection handler with a promise.
 *
 * See `Self.then2`.
 */
public fun Promise.catch(scope: PinScope, handler: Local<Function>): Local<Promise>? =
    scope.castLocal({ sd ->
        v8PromiseCatch(this, sd.getCurrentContext(), handler)
    })

/**
 * Register a resolution handler with a promise.
 *
 * See `Self.then2`.
 */
public fun Promise.then(scope: PinScope, handler: Local<Function>): Local<Promise>? =
    scope.castLocal({ sd ->
        v8PromiseThen(this, sd.getCurrentContext(), handler)
    })

/**
 * Register a resolution/rejection handler with a promise.
 * The handler is given the respective resolution/rejection value as
 * an argument. If the promise is already resolved/rejected, the handler is
 * invoked at the end of turn.
 */
public fun Promise.then2(scope: PinScope, onFulfilled: Local<Function>, onRejected: Local<Function>): Local<Promise>? =
    scope.castLocal({ sd ->
        v8PromiseThen2(this, sd.getCurrentContext(), onFulfilled, onRejected)
    })

/**
 * Create a new resolver, along with an associated promise in pending state.
 */
public fun PromiseResolver.Companion.new(scope: PinScope): Local<PromiseResolver>? = scope.castLocal({ sd -> v8PromiseResolverNew(sd.getCurrentContext()) })

/**
 * Extract the associated promise.
 */
public fun PromiseResolver.getPromise(scope: PinScope): Local<Promise> = scope.castLocal({ v8PromiseResolverGetPromise(this) }).unwrap()

/**
 * Resolve the associated promise with a given value.
 * Ignored if the promise is no longer pending.
 */
public fun PromiseResolver.resolve(scope: PinScope, value: Local<Value>): Boolean? = v8PromiseResolverResolve(this, scope.getCurrentContext(), value).into()

/**
 * Reject the associated promise with a given value.
 * Ignored if the promise is no longer pending.
 */
public fun PromiseResolver.reject(scope: PinScope, value: Local<Value>): Boolean? = v8PromiseResolverReject(this, scope.getCurrentContext(), value).into()

public sealed class PromiseRejectEvent {
    public data object PromiseRejectWithNoHandler : PromiseRejectEvent()
    public data object PromiseHandlerAddedAfterReject : PromiseRejectEvent()
    public data object PromiseRejectAfterResolved : PromiseRejectEvent()
    public data object PromiseResolveAfterResolved : PromiseRejectEvent()

    public fun rustEquals(other: PromiseRejectEvent): Boolean = this == other

    private fun kmDiscriminant(): Int =
        when (this) {
        PromiseRejectWithNoHandler -> 0
        PromiseHandlerAddedAfterReject -> 1
        PromiseRejectAfterResolved -> 2
        PromiseResolveAfterResolved -> 3
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()
}

public open class PromiseRejectMessage(
    public var field0: IntArray,
    public var field1: Unit,
) {
    public open fun clone(): PromiseRejectMessage = PromiseRejectMessage(field0, field1)

    public open fun getPromise(): Local<Promise> = Local.fromRaw(v8PromiseRejectMessageGetPromise(this)).unwrap()

    public open fun getEvent(): PromiseRejectEvent = v8PromiseRejectMessageGetEvent(this)

    public open fun getValue(): Local<Value>? = Local.fromRaw(v8PromiseRejectMessageGetValue(this))

    public companion object
}
