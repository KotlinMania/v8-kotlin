// port-lint: source platform.rs
package io.github.kotlinmania.v8.platform

import io.github.kotlinmania.rustlang.core.cmp.min
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.Long
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.support.Opaque
import io.github.kotlinmania.v8.support.Shared
import io.github.kotlinmania.v8.support.SharedPtrBase
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UniquePtr
import io.github.kotlinmania.v8.support.UniqueRef

public expect fun v8PlatformNewDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr

public expect fun v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize: Int, idleTaskSupport: Boolean): MutPtr

public expect fun v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): MutPtr

public expect fun v8PlatformNewCustomPlatform(threadPoolSize: Int, idleTaskSupport: Boolean, unprotected: Boolean, context: MutPtr): MutPtr

public expect fun v8PlatformDelete(thisRef: MutPtr)

public expect fun v8PlatformPumpMessageLoop(platform: MutPtr, isolate: MutPtr, waitForWork: Boolean): Boolean

public expect fun v8PlatformRunIdleTasks(platform: MutPtr, isolate: MutPtr, idleTimeInSeconds: Double)

public expect fun v8PlatformNotifyIsolateShutdown(platform: MutPtr, isolate: MutPtr)

public expect fun stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform>

public expect fun stdSharedPtrV8PlatformGet(ptr: ConstPtr): MutPtr

public expect fun stdSharedPtrV8PlatformCopy(ptr: ConstPtr): SharedPtrBase<Platform>

public expect fun stdSharedPtrV8PlatformReset(ptr: MutPtr)

public expect fun stdSharedPtrV8PlatformUseCount(ptr: ConstPtr): Long

public open class Platform(
    public var value: Opaque,
) : Shared<Platform>, AutoCloseable {
    public var field0: Opaque
        get() = value
        set(v) {
            value = v
        }

    override fun close() {
        this.drop()
    }

    public open fun drop() {
        v8PlatformDelete(this)
    }

    public companion object {
        /**
         * Returns a new instance of the default v8.Platform implementation.
         *
         * |threadPoolSize| is the number of worker threads to allocate for
         * background jobs. If a value of zero is passed, a suitable default
         * based on the current number of processors online will be chosen.
         * If |idleTaskSupport| is enabled then the platform will accept idle
         * tasks (IdleTasksEnabled will return true) and will rely on the embedder
         * calling v8.platform.RunIdleTasks to process the idle tasks.
         *
         * The default platform for v8 may include restrictions and caveats on thread
         * creation and initialization. This platform should only be used in cases
         * where v8 can be reliably initialized on the application's main thread, or
         * the parent thread to all threads in the system that will use v8.
         *
         * One example of a restriction is the use of Memory Protection Keys (pkeys)
         * on modern Linux systems using modern Intel/AMD processors. This particular
         * technology requires that all threads using v8 are created as descendent
         * threads of the thread that called `v8.Initialize`.
         */
        public fun new(threadPoolSize: UInt, idleTaskSupport: Boolean): UniqueRef<Platform> = UniqueRef.fromRaw(v8PlatformNewDefaultPlatform(threadPoolSize.min(16u).toInt(), idleTaskSupport))

        /**
         * Creates a platform that is identical to the default platform, but does not
         * enforce thread-isolated allocations. This may reduce security in some
         * cases, so this method should be used with caution in cases where the
         * threading guarantees of `newDefaultPlatform` cannot be upheld (generally
         * for tests).
         */
        public fun newUnprotected(threadPoolSize: UInt, idleTaskSupport: Boolean): UniqueRef<Platform> = UniqueRef.fromRaw(v8PlatformNewUnprotectedDefaultPlatform(threadPoolSize.min(16u).toInt(), idleTaskSupport))

        /**
         * The same as new() but disables the worker thread pool.
         * It must be used with the --single-threaded V8 flag.
         *
         * If |idleTaskSupport| is enabled then the platform will accept idle
         * tasks (IdleTasksEnabled will return true) and will rely on the embedder
         * calling v8.platform.RunIdleTasks to process the idle tasks.
         */
        public fun newSingleThreaded(idleTaskSupport: Boolean): UniqueRef<Platform> = UniqueRef.fromRaw(v8PlatformNewSingleThreadedDefaultPlatform(idleTaskSupport))

        /**
         * Creates a custom platform backed by `DefaultPlatform` that delegates
         * virtual method overrides to the provided [PlatformImpl] trait object.
         *
         * The trait object is owned by the platform and will be dropped when the
         * platform is destroyed.
         */
        public fun newCustom(threadPoolSize: UInt, idleTaskSupport: Boolean, unprotected: Boolean, platformImpl: PlatformImpl): UniqueRef<Platform> {
            // Double-box: inner Holder<dynamic> is a fat pointer, outer Holder gives us a
            // thin pointer we can pass through C++ void*.
            val boxed: PlatformImpl = platformImpl
            val context = mutPtrFromRustCast(Box.intoRaw(boxed))
            // threadPoolSize clamping (0 → hardwareConcurrency, max 16) is
            // handled on the C++ side in v8PlatformNewCustomPlatform.
            return UniqueRef.fromRaw(v8PlatformNewCustomPlatform(threadPoolSize.toInt(), idleTaskSupport, unprotected, context))
        }

        /**
         * Pumps the message loop for the given isolate.
         *
         * The caller has to make sure that this is called from the right thread.
         * Returns true if a task was executed, and false otherwise. If the call to
         * PumpMessageLoop is nested within another call to PumpMessageLoop, only
         * nestable tasks may run. Otherwise, any task may run. Unless requested through
         * the |waitForWork| parameter, this call does not block if no task is pending.
         */
        public fun pumpMessageLoop(platform: SharedRef<Platform>, isolate: Isolate, waitForWork: Boolean): Boolean = v8PlatformPumpMessageLoop((constPtrFromRustCast(platform)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, isolate.asRealPtr(), waitForWork)

        /**
         * Runs pending idle tasks for at most |idleTimeInSeconds| seconds.
         *
         * The caller has to make sure that this is called from the right thread.
         * This call does not block if no task is pending.
         */
        public fun runIdleTasks(platform: SharedRef<Platform>, isolate: Isolate, idleTimeInSeconds: Double) {
            run {
                v8PlatformRunIdleTasks((constPtrFromRustCast(platform)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, isolate.asRealPtr(), idleTimeInSeconds)
            }
        }

        /**
         * Notifies the given platform about the Isolate getting deleted soon. Has to
         * be called for all Isolates which are deleted - unless we're shutting down
         * the platform.
         *
         * The |platform| has to be created using |NewDefaultPlatform|.
         */
        public fun notifyIsolateShutdown(platform: SharedRef<Platform>, isolate: Isolate) {
            run {
                v8PlatformNotifyIsolateShutdown((constPtrFromRustCast(platform)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) }, isolate.asRealPtr())
            }
        }

        public fun fromUniquePtr(uniquePtr: UniquePtr<Platform>): SharedPtrBase<Platform> = stdSharedPtrV8PlatformConvertStdUniquePtr(uniquePtr)

        public fun get(ptr: SharedPtrBase<Platform>): ConstPtr = stdSharedPtrV8PlatformGet(ptr)

        public fun clone(ptr: SharedPtrBase<Platform>): SharedPtrBase<Platform> = stdSharedPtrV8PlatformCopy(ptr)

        public fun reset(ptr: SharedPtrBase<Platform>) {
            stdSharedPtrV8PlatformReset(ptr)
        }

        public fun useCount(ptr: SharedPtrBase<Platform>): Long = stdSharedPtrV8PlatformUseCount(ptr)
    }
}

/**
 * Trait for customizing platform behavior, following the same pattern as
 * [`V8InspectorClientImpl`](inspector.V8InspectorClientImpl).
 *
 * Implement this trait to receive callbacks for overridden C++ virtual
 * methods on the `DefaultPlatform` and its per-isolate `TaskRunner`.
 *
 * The C++ `CustomPlatform` wraps each isolate's `TaskRunner` so that
 * every `PostTask` / `PostDelayedTask` / etc. call is forwarded to the
 * default implementation *and* notifies Rust through the corresponding
 * trait method.
 *
 * All methods have default no-op implementations; override only what
 * you need.
 *
 * Implementations must be `ThreadSafe` as callbacks may fire from any
 * thread.
 */
public interface PlatformImpl {
    /**
     * Called when `TaskRunner.PostTask` is invoked for the given isolate.
     *
     * The task itself has already been forwarded to the default platform's
     * queue and will be executed by `PumpMessageLoop`. This callback is a
     * notification that a new task is available.
     *
     * May be called from ANY thread (V8 background threads, etc.).
     */
    public fun postTask(isolatePtr: MutPtr) {}

    /**
     * Called when `TaskRunner.PostNonNestableTask` is invoked.
     *
     * Same semantics as [`postTask`](Self.postTask).
     */
    public fun postNonNestableTask(isolatePtr: MutPtr) {}

    /**
     * Called when `TaskRunner.PostDelayedTask` is invoked.
     *
     * The task has been forwarded to the default runner's delayed queue.
     * `delayInSeconds` is the delay before the task should execute.
     * Embedders should schedule a wake-up after this delay.
     *
     * May be called from ANY thread.
     */
    public fun postDelayedTask(isolatePtr: MutPtr, delayInSeconds: Double) {}

    /**
     * Called when `TaskRunner.PostNonNestableDelayedTask` is invoked.
     *
     * Same semantics as [`postDelayedTask`](Self.postDelayedTask).
     */
    public fun postNonNestableDelayedTask(isolatePtr: MutPtr, delayInSeconds: Double) {}

    /**
     * Called when `TaskRunner.PostIdleTask` is invoked.
     *
     * Same semantics as [`postTask`](Self.postTask).
     */
    public fun postIdleTask(isolatePtr: MutPtr) {}
}

// FFI callbacks called from C++ CustomPlatform/CustomTaskRunner.
// `context` is a raw pointer to a `Holder<dynamic PlatformImpl>`.
public fun v8PlatformCustomPlatformBasePostTask(context: MutPtr, isolate: MutPtr) {
    val imp = (UnresolvedTypeLayout<PlatformImpl>()).readNative(((ConstPtr(context.rawAddress, context.rawMeta))).rawAddress)
    imp.postTask(isolate)
}

public fun v8PlatformCustomPlatformBasePostNonNestableTask(context: MutPtr, isolate: MutPtr) {
    val imp = (UnresolvedTypeLayout<PlatformImpl>()).readNative(((ConstPtr(context.rawAddress, context.rawMeta))).rawAddress)
    imp.postNonNestableTask(isolate)
}

public fun v8PlatformCustomPlatformBasePostDelayedTask(context: MutPtr, isolate: MutPtr, delayInSeconds: Double) {
    val imp = (UnresolvedTypeLayout<PlatformImpl>()).readNative(((ConstPtr(context.rawAddress, context.rawMeta))).rawAddress)
    imp.postDelayedTask(isolate, delayInSeconds)
}

public fun v8PlatformCustomPlatformBasePostNonNestableDelayedTask(context: MutPtr, isolate: MutPtr, delayInSeconds: Double) {
    val imp = (UnresolvedTypeLayout<PlatformImpl>()).readNative(((ConstPtr(context.rawAddress, context.rawMeta))).rawAddress)
    imp.postNonNestableDelayedTask(isolate, delayInSeconds)
}

public fun v8PlatformCustomPlatformBasePostIdleTask(context: MutPtr, isolate: MutPtr) {
    val imp = (UnresolvedTypeLayout<PlatformImpl>()).readNative(((ConstPtr(context.rawAddress, context.rawMeta))).rawAddress)
    imp.postIdleTask(isolate)
}

public fun v8PlatformCustomPlatformBaseDrop(context: MutPtr) {
    run {
        Box.fromRaw(MutPtr(context.rawAddress, context.rawMeta))
    }
}

/**
 * Returns a new instance of the default v8.Platform implementation.
 *
 * |threadPoolSize| is the number of worker threads to allocate for
 * background jobs. If a value of zero is passed, a suitable default
 * based on the current number of processors online will be chosen.
 * If |idleTaskSupport| is enabled then the platform will accept idle
 * tasks (IdleTasksEnabled will return true) and will rely on the embedder
 * calling v8.platform.RunIdleTasks to process the idle tasks.
 *
 * The default platform for v8 may include restrictions and caveats on thread
 * creation and initialization. This platform should only be used in cases
 * where v8 can be reliably initialized on the application's main thread, or
 * the parent thread to all threads in the system that will use v8.
 *
 * One example of a restriction is the use of Memory Protection Keys (pkeys) on
 * modern Linux systems using modern Intel/AMD processors. This particular
 * technology requires that all threads using v8 are created as descendent
 * threads of the thread that called `v8.Initialize`.
 */
public fun newDefaultPlatform(threadPoolSize: UInt, idleTaskSupport: Boolean): UniqueRef<Platform> = Platform.new(threadPoolSize, idleTaskSupport)

/**
 * Creates a platform that is identical to the default platform, but does not
 * enforce thread-isolated allocations. This may reduce security in some cases,
 * so this method should be used with caution in cases where the threading
 * guarantees of `newDefaultPlatform` cannot be upheld (generally for tests).
 */
public fun newUnprotectedDefaultPlatform(threadPoolSize: UInt, idleTaskSupport: Boolean): UniqueRef<Platform> = Platform.newUnprotected(threadPoolSize, idleTaskSupport)

/**
 * The same as newDefaultPlatform() but disables the worker thread pool.
 * It must be used with the --single-threaded V8 flag.
 *
 * If |idleTaskSupport| is enabled then the platform will accept idle
 * tasks (IdleTasksEnabled will return true) and will rely on the embedder
 * calling v8.platform.RunIdleTasks to process the idle tasks.
 */
public fun newSingleThreadedDefaultPlatform(idleTaskSupport: Boolean): UniqueRef<Platform> = Platform.newSingleThreaded(idleTaskSupport)

/**
 * Creates a custom platform backed by `DefaultPlatform` that delegates
 * virtual method overrides to the provided [PlatformImpl] trait object.
 *
 * This follows the same pattern as
 * [`V8InspectorClient.new`](inspector.V8InspectorClient.new).
 *
 * When `unprotected` is true, thread-isolated allocations are disabled
 * (same as `newUnprotectedDefaultPlatform`). This is required when
 * isolates may be created on threads other than the one that called
 * `V8.initialize`.
 */
public fun newCustomPlatform(threadPoolSize: UInt, idleTaskSupport: Boolean, unprotected: Boolean, platformImpl: PlatformImpl): UniqueRef<Platform> = Platform.newCustom(threadPoolSize, idleTaskSupport, unprotected, platformImpl)
