// port-lint: source microtask.rs
package io.github.kotlinmania.v8.microtask

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.Function
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.isolate.MicrotasksPolicy
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun v8MicrotaskQueueNew(isolate: MutPtr, policy: MicrotasksPolicy): MutPtr

public expect fun v8MicrotaskQueueDestruct(queue: MutPtr)

public expect fun v8MicrotaskQueuePerformCheckpoint(isolate: MutPtr, queue: ConstPtr)

public expect fun v8MicrotaskQueueIsRunningMicrotasks(queue: ConstPtr): Boolean

public expect fun v8MicrotaskQueueGetMicrotasksScopeDepth(queue: ConstPtr): Int

public expect fun v8MicrotaskQueueEnqueueMicrotask(isolate: MutPtr, queue: ConstPtr, microtask: ConstPtr)

/**
 * Represents the microtask queue, where microtasks are stored and processed.
 * https://html.spec.whatwg.org/multipage/webappapis.html#microtask-queue
 * https://html.spec.whatwg.org/multipage/webappapis.html#enqueuejob(queuename,-job,-arguments)
 * https://html.spec.whatwg.org/multipage/webappapis.html#perform-a-microtask-checkpoint
 *
 * A MicrotaskQueue instance may be associated to multiple Contexts by passing
 * it to Context.New(), and they can be detached by Context.DetachGlobal().
 * The embedder must keep the MicrotaskQueue instance alive until all associated
 * Contexts are gone or detached.
 *
 * Use the same instance of MicrotaskQueue for all Contexts that may access each
 * other synchronously. E.g. for Web embedding, use the same instance for all
 * origins that share the same URL scheme and eTLD+1.
 */
public open class MicrotaskQueue(
    public var value: Opaque,
) : AutoCloseable {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    public open fun enqueueMicrotask(isolate: Isolate, microtask: Local<Function>) {
        v8MicrotaskQueueEnqueueMicrotask(isolate.asRealPtr(), this, microtask)
    }

    /**
     * Adds a callback to notify the embedder after microtasks were run. The
     * callback is triggered by explicit RunMicrotasks call or automatic
     * microtasks execution (see Isolate.SetMicrotasksPolicy).
     *
     * Callback will trigger even if microtasks were attempted to run,
     * but the microtasks queue was empty and no single microtask was actually
     * executed.
     *
     * Executing scripts inside the callback will not re-trigger microtasks and
     * the callback.
     */
    public open fun performCheckpoint(isolate: Isolate) {
        run {
            v8MicrotaskQueuePerformCheckpoint(isolate.asRealPtr(), this)
        }
    }

    /**
     * Removes callback that was installed by AddMicrotasksCompletedCallback.
     */
    public open fun isRunningMicrotasks(): Boolean = v8MicrotaskQueueIsRunningMicrotasks(this)

    /**
     * Returns the current depth of nested MicrotasksScope that has kRunMicrotasks.
     */
    public open fun getMicrotasksScopeDepth(): Int = v8MicrotaskQueueGetMicrotasksScopeDepth(this)

    public open fun drop() {
        v8MicrotaskQueueDestruct(this)
    }

    public companion object {
        public fun new(isolate: Isolate, policy: MicrotasksPolicy): UniqueRef<MicrotaskQueue> = UniqueRef.fromRaw(v8MicrotaskQueueNew(isolate.asRealPtr(), policy))
    }
}
