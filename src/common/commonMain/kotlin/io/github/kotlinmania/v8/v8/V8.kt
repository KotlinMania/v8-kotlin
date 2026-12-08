// port-lint: source V8.rs
package io.github.kotlinmania.v8.v8

import io.github.kotlinmania.rustlang.alloc.ffi.cstr.CString
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.ffi.primitives.CInt
import io.github.kotlinmania.rustlang.core.mem.AddressableLocal
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.RustMutableReference
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.UnresolvedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.linearMutSliceView
import io.github.kotlinmania.rustlang.core.mem.mutPtrFromRustCast
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.len
import io.github.kotlinmania.rustlang.core.ptr.mutptr.len
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.slice.asMutPtr
import io.github.kotlinmania.rustlang.core.slice.len
import io.github.kotlinmania.rustlang.core.str.asPtr
import io.github.kotlinmania.rustlang.core.str.len
import io.github.kotlinmania.rustlang.std.sync.nonpoison.mutex.Mutex
import io.github.kotlinmania.v8.Int
import io.github.kotlinmania.v8.platform.Platform
import io.github.kotlinmania.v8.support.DefaultTag
import io.github.kotlinmania.v8.support.MapFnTo
import io.github.kotlinmania.v8.support.SharedRef
import io.github.kotlinmania.v8.support.UnitType
import io.github.kotlinmania.v8.support.mapFnTo
import io.github.kotlinmania.v8.v8.GlobalState.*

public fun interface FnCallback {
    public operator fun invoke(file: ConstPtr, line: CInt, message: ConstPtr)
}

public fun interface FnCallback1 {
    public operator fun invoke(arg0: MutPtr, arg1: ULong): Boolean
}

public expect fun v8V8SetFlagsFromCommandLine(argc: MutPtr, argv: MutPtr, usage: ConstPtr)

public expect fun v8V8SetFlagsFromString(flags: ConstPtr, length: ULong)

public expect fun v8V8SetEntropySource(callback: EntropySource)

public expect fun v8V8GetVersion(): ConstPtr

public expect fun v8V8InitializePlatform(platform: MutPtr)

public expect fun v8V8Initialize()

public expect fun v8V8Dispose(): Boolean

public expect fun v8V8DisposePlatform()

public expect fun v8V8SetFatalErrorHandler(that: V8FatalErrorCallback)

public fun interface V8FatalErrorCallback {
    public operator fun invoke(file: ConstPtr, line: CInt, message: ConstPtr)
}

/**
 * EntropySource is used as a callback function when v8 needs a source
 * of entropy.
 */
public open class EntropySource internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<RawEntropySource> = UnresolvedTypeLayout(),
) {
    public var field0: RawEntropySource
        get() = value
        set(v) {
            value = v
        }

    public var value: RawEntropySource
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) { fieldLayout.writeNative(fieldStorage.rawAddress, value) }

    internal constructor(value: RawEntropySource, fieldLayout: TypeLayout<RawEntropySource> = UnresolvedTypeLayout()) : this(allocateNativeCell(value, fieldLayout), fieldLayout)

    public fun pointerLayout(): TypeLayout<EntropySource> = TransparentTypeLayout(fieldLayout, { ptr, layout -> EntropySource(ptr, layout) }, { it.value })

    public open fun clone(): EntropySource = EntropySource(value, fieldLayout)

    public companion object {
        public operator fun invoke(value: RawEntropySource, fieldLayout: TypeLayout<RawEntropySource> = UnresolvedTypeLayout()): EntropySource = EntropySource(value, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<RawEntropySource> = UnresolvedTypeLayout()): EntropySource = EntropySource(fieldStorage, fieldLayout)
    }
}

public interface IntoEntropySource<T> : UnitType<T>, (MutableList<UByte>) -> Boolean

public fun interface RawEntropySource {
    public operator fun invoke(arg0: MutPtr, arg1: ULong): Boolean
}

public fun fromEntropySource(arg0: (MutableList<UByte>) -> Boolean, fieldLayout: TypeLayout<FnCallback1> = UnresolvedTypeLayout()): EntropySource {
    fun adapter(buffer: MutPtr, length: Int): Boolean {
        val buffer1 = linearMutSliceView(buffer, length.toInt(), PrimitiveLayouts.U8)
        return (F.get())(buffer1)
    }
    return EntropySource(adapter<(MutableList<UByte>) -> Boolean>, fieldLayout = fieldLayout)
}

public sealed class GlobalState {
    public data object Uninitialized : GlobalState()
    public class PlatformInitialized internal constructor(valueCtorArg: SharedRef<Platform>) : GlobalState() {
        public var value: SharedRef<Platform> = valueCtorArg
            internal set

        public operator fun component1(): SharedRef<Platform> = this.value

        public fun copy(value: SharedRef<Platform> = this.value): PlatformInitialized = PlatformInitialized(valueCtorArg = value)

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is PlatformInitialized) return false
            if (this.value != other.value) return false
            return true
        }

        override fun hashCode(): Int = this.value.hashCode()

        public companion object {
            public operator fun invoke(
                value: SharedRef<Platform>,
            ): PlatformInitialized = PlatformInitialized(
                valueCtorArg = value,
            )
        }
    }
    public class Initialized internal constructor(valueCtorArg: SharedRef<Platform>) : GlobalState() {
        public var value: SharedRef<Platform> = valueCtorArg
            internal set

        public operator fun component1(): SharedRef<Platform> = this.value

        public fun copy(value: SharedRef<Platform> = this.value): Initialized = Initialized(valueCtorArg = value)

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Initialized) return false
            if (this.value != other.value) return false
            return true
        }

        override fun hashCode(): Int = this.value.hashCode()

        public companion object {
            public operator fun invoke(
                value: SharedRef<Platform>,
            ): Initialized = Initialized(
                valueCtorArg = value,
            )
        }
    }
    public class Disposed internal constructor(valueCtorArg: SharedRef<Platform>) : GlobalState() {
        public var value: SharedRef<Platform> = valueCtorArg
            internal set

        public operator fun component1(): SharedRef<Platform> = this.value

        public fun copy(value: SharedRef<Platform> = this.value): Disposed = Disposed(valueCtorArg = value)

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            if (other !is Disposed) return false
            if (this.value != other.value) return false
            return true
        }

        override fun hashCode(): Int = this.value.hashCode()

        public companion object {
            public operator fun invoke(
                value: SharedRef<Platform>,
            ): Disposed = Disposed(
                valueCtorArg = value,
            )
        }
    }
    public data object PlatformShutdown : GlobalState()
}

public var GLOBAL_STATE: Mutex<GlobalState> = Mutex.new(Uninitialized)

public fun assertInitialized() {
    val globalStateGuard = GLOBAL_STATE.lock().unwrap()
    when (globalStateGuard) {
        is Initialized -> {}
        else -> error("Invalid global state")
    }
}

/**
 * Pass the command line arguments to v8.
 * The first element of args (which usually corresponds to the binary name) is
 * ignored.
 * Returns a vector of command line arguments that V8 did not understand.
 * Note: Check whether this is safe to do after globally initializing v8.
 */
public fun setFlagsFromCommandLine(args: List<String>): List<String> = setFlagsFromCommandLineWithUsage(args, null)

/**
 * The example code below is here to avoid the V8 usage string and options
 * that are printed to stdout by this function. Placing this here instead of
 * in a test allows the output to be suppressed.
 *
 * # Examples
 *
 * ```kotlin
 * val r = V8.setFlagsFromCommandLineWithUsage(mutableListOf("binaryname".toString(), "--help".toString()), "Usage: binaryname --startup-src=file\n\n")
 * check(r == mutableListOf("binaryname".toString()))
 * ```
 */
public fun setFlagsFromCommandLineWithUsage(args: List<String>, usage: String?): List<String> {
    // denoSetV8Flags(int* argc, char** argv) mutates argc and argv to remove
    // flags that v8 understands.
    // Make a new array, that can be modified by V8.SetFlagsFromCommandLine(),
    // containing mutable raw pointers to the individual command line args.
    val rawArgv = args.map({ arg -> CString.new(arg).unwrap().intoBytesWithNul() }).collect<Vec>()
    val cArgv = rawArgv.iterMut().map({ arg -> mutPtrFromRustCast(arg.asMutPtr()) }).collect<Vec>()
    // Store the length of the cArgv array in a local variable. We'll pass
    // a pointer to this local variable to denoSetV8Flags(), which then
    // updates its value.
    val localStorageL137C2 = AddressableLocal(cArgv.len(), UnresolvedTypeLayout<Int>())
    val cArgvLen by localStorageL137C2
    // Let v8 parse the arguments it recognizes and remove them from cArgv.
    val cUsage =
        when (usage) {
            null -> ConstPtr(0L)
            else -> {
                val str = usage
                constPtrFromRustCast(CString.new(str).unwrap().intoRaw())
            }
        }
    run {
        v8V8SetFlagsFromCommandLine(RustMutableReference(localStorageL137C2.asMutPtr(), localStorageL137C2.layout), cArgv.asMutPtr(), cUsage)
    }
    // If cArgvLen was updated we have to change the length of cArgv to match.
    cArgv.truncate(cArgvLen)
    // Copy the modified arguments list into a proper rust vec and return it.
    return cArgv.iter().map({ ptr -> run {
        val cstr = CStr.fromPtr(constPtrFromRustCast(ptr))
        val slice = cstr.toStr().unwrap()
        slice.toString()
    } }).toMutableList()
}

/**
 * Sets V8 flags from a string.
 */
public fun setFlagsFromString(flags: String) {
    run {
        v8V8SetFlagsFromString(flags.asPtr(), flags.length.toULong())
    }
}

/**
 * Allows the host application to provide a callback which can be used
 * as a source of entropy for random number generators.
 */
public fun setEntropySource(callback: UnitType<*>) {
    v8V8SetEntropySource(callback.into())
}

/**
 * Get the version string.
 */
public fun getVersion(): String {
    val version = v8V8GetVersion()
    val cStr = CStr.fromPtr(version)
    return cStr.toStr().unwrap()
}

/**
 * Sets the v8.Platform to use. This should be invoked before V8 is
 * initialized.
 */
public fun initializePlatform(platform: SharedRef<Platform>) {
    var globalStateGuard = GLOBAL_STATE.lock().unwrap()
    globalStateGuard = when (globalStateGuard) {
        Uninitialized -> PlatformInitialized(platform.clone())
        else -> error("Invalid global state")
    }
    run {
        run {
            v8V8InitializePlatform((constPtrFromRustCast(platform)).let { ptrSrc -> MutPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })
        }
    }
}

/**
 * Initializes V8. This function needs to be called before the first Isolate
 * is created. It always returns true.
 */
public fun initialize() {
    var globalStateGuard = GLOBAL_STATE.lock().unwrap()
    globalStateGuard = when (globalStateGuard) {
        is PlatformInitialized -> {
            val (platform) = globalStateGuard
            Initialized(platform.clone())
        }
        else -> error("Invalid global state")
    }
    v8V8Initialize()
}

/**
 * Sets the v8.Platform to use. This should be invoked before V8 is
 * initialized.
 */
public fun getCurrentPlatform(): SharedRef<Platform> {
    val globalStateGuard = GLOBAL_STATE.lock().unwrap()
    return when (globalStateGuard) {
        is Initialized -> {
            val (platform) = globalStateGuard
            platform.clone()
        }
        else -> error("Invalid global state")
    }
}

/**
 * Releases any resources used by v8 and stops any utility threads
 * that may be running.  Note that disposing v8 is permanent, it
 * cannot be reinitialized.
 *
 * It should generally not be necessary to dispose v8 before exiting
 * a process, this should happen automatically.  It is only necessary
 * to use if the process needs the resources taken up by v8.
 *
 * # Safety
 *
 * Calling this function before completely disposing all isolates will lead
 * to a crash.
 */
public fun dispose(): Boolean {
    var globalStateGuard = GLOBAL_STATE.lock().unwrap()
    globalStateGuard = when (globalStateGuard) {
        is Initialized -> {
            val (platform) = globalStateGuard
            Disposed(platform.clone())
        }
        else -> error("Invalid global state")
    }
    check(v8V8Dispose())
    return true
}

/**
 * Clears all references to the v8.Platform. This should be invoked after
 * V8 was disposed. If it is called if V8 is not disposed, it will panic.
 */
public fun disposePlatform() {
    var globalStateGuard = GLOBAL_STATE.lock().unwrap()
    // First check that the global state is disposed. If it is we dispose the
    // platform. We then drop the platform.
    globalStateGuard = when (globalStateGuard) {
        is Disposed -> {
            v8V8DisposePlatform()
            PlatformShutdown
        }
        else -> error("Invalid global state")
    }
}

public fun mapFnFromMappingV8FatalErrorCallback(): V8FatalErrorCallback {
    val f =
        { file, line, message -> run {
            val file1 = CStr.fromPtr(file).toStr().unwrapOrDefault()
            val message1 = CStr.fromPtr(message).toStr().unwrapOrDefault()
            (F.get())(file1, line, message1)
        } }
    return f.toCFn()
}

/**
 * Set the callback to invoke in the case of CHECK failures or fatal
 * errors. This is distinct from Isolate.SetFatalErrorHandler, which
 * is invoked in response to API usage failures.
 */
public fun setFatalErrorHandler(that: MapFnTo<V8FatalErrorCallback, DefaultTag>) {
    run {
        v8V8SetFatalErrorHandler(that.mapFnTo())
    }
}
