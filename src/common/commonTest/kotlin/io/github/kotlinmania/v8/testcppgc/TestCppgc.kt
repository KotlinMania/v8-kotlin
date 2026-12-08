// port-lint: tests tests/test_cppgc.rs
package io.github.kotlinmania.v8.testcppgc

import io.github.kotlinmania.rustlang.core.U128
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.ffi.cstr.CStr
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchAdd
import io.github.kotlinmania.rustlang.core.sync.atomic.getMut
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.rustlang.std.sync.nonpoison.rwlock.RwLock
import io.github.kotlinmania.rustlang.std.sync.nonpoison.rwlock.RwLockWriteGuard
import io.github.kotlinmania.rustlang.std.sync.once.Once

public var PROCESS_LOCK: RwLock<Unit> = RwLock.new(Unit)

//
// /// Set up global state for a test that can run in parallel with other tests.
// pub(super) fn parallelTest() -> SetupGuard<RwLockReadGuard<static, ()>> (
// initializeOnce();
// SetupGuard.new(PROCESS_LOCK.read().unwrap())
// )
//

/**
 * Set up global state for a test that must be the only test running.
 */
public fun sequentialTest(): SetupGuard<RwLockWriteGuard<Unit>> {
    initializeOnce()
    return SetupGuard.new(PROCESS_LOCK.write().unwrap())
}

public fun initializeOnce() {
    val START: Once = Once.new()
    START.callOnce({
        check(setCommonData77(includeAligned(Align16, "../third_party/icu/common/icudtl.dat")).isOk())
        V8.setFlagsFromString("--no_freeze_flags_after_init --expose_gc --harmony-import-assertions --harmony-shadow-realm --allow_natives_syntax --turbo_fast_api_calls")
        val platform = newUnprotectedDefaultPlatform(0, false).makeShared()
        V8.initializePlatform(platform.clone())
        V8.initialize()
    })
}

public open class SetupGuard<G>(
    public var inner: G,
) {
    public companion object {
        public fun <G> new(inner: G): SetupGuard<G> = SetupGuard(inner = inner)
    }
}

public val TAG: UShort = 1u.toUShort()

public fun executeScript(contextScope: ContextScope<HandleScope>, source: String) {
    scope(scope, contextScope)
    tcScope(scope, scope)
    val source1 = String.new(scope, source).unwrap()
    val script = Script.compile(scope, source1, null).expect("failed to compile script")
    if (script.run(scope) == null) {
        val exceptionString = scope.stackTrace().orElse({ scope.exception() }).mapOrElse({ "no stack trace".into() }, { value -> value.toRustStringLossy(scope) })
        error("$exceptionString")
    }
}

public class TestCppgcTests {
    @kotlin.test.Test
    public fun cppgcObjectWrap8() {
        run {
            val TRACE_COUNT: AtomicUsize = AtomicUsize.new(0)
            val DROP_COUNT: AtomicUsize = AtomicUsize.new(0)
            open class Wrap(
                public var value: TracedReference<Value>,
            ) : GarbageCollected {
                public open fun trace(visitor: Visitor) {
                    TRACE_COUNT.fetchAdd(1, Ordering.SeqCst)
                    visitor.trace(this.value)
                }

                public open fun getName(): CStr = "Eyecatcher"

                public open fun drop() {
                    DROP_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            }
            fun opWrap(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
                fun empty(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {}
                val templ = FunctionTemplate.new(scope, ::empty)
                val func = templ.getFunction(scope).unwrap()
                val obj = func.newInstance(scope, listOf()).unwrap()
                check(obj.isApiWrapper())
                val wrap = Wrap(value = TracedReference.new(scope, args.get(0)))
                val member = makeGarbageCollected(scope.getCppHeap().unwrap(), wrap)
                run {
                    Object.wrap<Wrap>(scope, obj, member, TAG)
                }
                rv.set(obj.into())
            }
            fun opUnwrap(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue) {
                val obj = args.get(0).tryInto().unwrap()
                val member = Object.unwrap<Wrap>(scope, obj, TAG)
                rv.set(member.unwrap().asRef().value.get(scope)!!)
            }
            run {
                val isolate = Isolate.new(CreateParams.default())
                run {
                    val handleScope = pin(HandleScope.new(isolate))
                    val handleScope1 = handleScope.init()
                    val context = Context.new(handleScope1, Unit)
                    val scope = ContextScope.new(handleScope1, context)
                    val global = context.global(scope)
                    run {
                        val func = Function.new(scope, ::opWrap).unwrap()
                        val name = String.new(scope, "wrap").unwrap()
                        global.set(scope, name.into(), func.into()).unwrap()
                    }
                    run {
                        val func1 = Function.new(scope, ::opUnwrap).unwrap()
                        val name1 = String.new(scope, "unwrap").unwrap()
                        global.set(scope, name1.into(), func1.into()).unwrap()
                    }
                    executeScript(scope, "\n          {\n            const x = {};\n            const y = unwrap(wrap(x)); // collected\n            if (x !== y) {\n              throw new Error('mismatch');\n            }\n          }\n\n          globalThis.wrapped = wrap(wrap({})); // not collected\n        ")
                    check(DROP_COUNT.load(Ordering.SeqCst) == 0)
                    run {
                        val vec = mutableListOf()
                        scope.takeHeapSnapshot({ chunk ->
                            vec.addAll(chunk)
                            true
                        })
                        val s = String.fromUtf8(vec).unwrap()
                        check(s.contains("Eyecatcher"))
                    }
                    scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
                    check(TRACE_COUNT.load(Ordering.SeqCst) > 0)
                    check(DROP_COUNT.load(Ordering.SeqCst) == 1)
                    executeScript(scope, "\n          globalThis.wrapped = undefined;\n        ")
                    scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
                    check(DROP_COUNT.load(Ordering.SeqCst) == 3)
                }
            }
        }
    }

    @kotlin.test.Test
    public fun cppgcObjectWrap16() {
        run {
            val TRACE_COUNT: AtomicUsize = AtomicUsize.new(0)
            val DROP_COUNT: AtomicUsize = AtomicUsize.new(0)
            open class Wrap(
                public var big: U128,
                public var value: TracedReference<Value>,
            ) : GarbageCollected {
                public open fun trace(visitor: Visitor) {
                    TRACE_COUNT.fetchAdd(1, Ordering.SeqCst)
                    visitor.trace(this.value)
                }

                public open fun getName(): CStr = "Eyecatcher"

                public open fun drop() {
                    DROP_COUNT.fetchAdd(1, Ordering.SeqCst)
                }
            }
            fun opWrap(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
                fun empty(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {}
                val templ = FunctionTemplate.new(scope, ::empty)
                val func = templ.getFunction(scope).unwrap()
                val obj = func.newInstance(scope, listOf()).unwrap()
                check(obj.isApiWrapper())
                val wrap = Wrap(big = 0, value = TracedReference.new(scope, args.get(0)))
                val member = makeGarbageCollected(scope.getCppHeap().unwrap(), wrap)
                run {
                    Object.wrap<Wrap>(scope, obj, member, TAG)
                }
                rv.set(obj.into())
            }
            fun opUnwrap(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue) {
                val obj = args.get(0).tryInto().unwrap()
                val member = Object.unwrap<Wrap>(scope, obj, TAG)
                rv.set(member.unwrap().asRef().value.get(scope)!!)
            }
            run {
                val isolate = Isolate.new(CreateParams.default())
                run {
                    val handleScope = pin(HandleScope.new(isolate))
                    val handleScope1 = handleScope.init()
                    val context = Context.new(handleScope1, Unit)
                    val scope = ContextScope.new(handleScope1, context)
                    val global = context.global(scope)
                    run {
                        val func = Function.new(scope, ::opWrap).unwrap()
                        val name = String.new(scope, "wrap").unwrap()
                        global.set(scope, name.into(), func.into()).unwrap()
                    }
                    run {
                        val func1 = Function.new(scope, ::opUnwrap).unwrap()
                        val name1 = String.new(scope, "unwrap").unwrap()
                        global.set(scope, name1.into(), func1.into()).unwrap()
                    }
                    executeScript(scope, "\n          {\n            const x = {};\n            const y = unwrap(wrap(x)); // collected\n            if (x !== y) {\n              throw new Error('mismatch');\n            }\n          }\n\n          globalThis.wrapped = wrap(wrap({})); // not collected\n        ")
                    check(DROP_COUNT.load(Ordering.SeqCst) == 0)
                    run {
                        val vec = mutableListOf()
                        scope.takeHeapSnapshot({ chunk ->
                            vec.addAll(chunk)
                            true
                        })
                        val s = String.fromUtf8(vec).unwrap()
                        check(s.contains("Eyecatcher"))
                    }
                    scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
                    check(TRACE_COUNT.load(Ordering.SeqCst) > 0)
                    check(DROP_COUNT.load(Ordering.SeqCst) == 1)
                    executeScript(scope, "\n          globalThis.wrapped = undefined;\n        ")
                    scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
                    check(DROP_COUNT.load(Ordering.SeqCst) == 3)
                }
            }
        }
    }

    @kotlin.test.Test
    public fun cppgcCell() {
        open class Wrap(
            public var int: GcCell<Int>,
            public var inner: GcCell<Inner>,
        ) : GarbageCollected {
            public open fun trace(visitor: Visitor) {
                visitor.trace(this.inner)
            }

            public open fun getName(): CStr = "GcCellWrap"
        }
        open class Inner(
            public var other: Member<Wrap>,
        ) : Traced {
            public open fun trace(visitor: Visitor) {
                visitor.trace(this.other)
            }
        }
        fun opWrap(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
            fun empty(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {}
            val templ = FunctionTemplate.new(scope, ::empty)
            val func = templ.getFunction(scope).unwrap()
            val obj = func.newInstance(scope, listOf()).unwrap()
            check(obj.isApiWrapper())
            val int = Local.tryFrom(args.get(0)).expect("expected integer")
            val other = Local.tryFrom(args.get(1)).ok()?.let({ obj1 -> Object.unwrap(scope, obj1, TAG).expect("expected wrapped object") })
            val wrap = Wrap(int = GcCell.new(int.value().toInt()), inner = GcCell.new(Inner(other = Member.empty())))
            val wrapped = makeGarbageCollected(scope.getCppHeap().unwrap(), wrap)
            if (other != null) {
                val other1 = other
                // Initialize the member with the other object.
                wrapped.asRef().inner.getMut(scope).other.set(other1)
            }
            run {
                Object.wrap<Wrap>(scope, obj, wrapped, TAG)
            }
            rv.set(obj.into())
        }
        fun opUnwrap(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue) {
            val obj = args.get(0).tryInto().unwrap()
            val wrapped = Object.unwrap<Wrap>(scope, obj, TAG).unwrap()
            val inner = wrapped.asRef().inner.get(scope)
            val other = (inner.other.get()) ?: return
            val int = other.int.get(scope)
            rv.set(Integer.new(scope, int).into())
        }
        run {
            val isolate = Isolate.new(CreateParams.default())
            run {
                scope(handleScope, isolate)
                val context = Context.new(handleScope, Unit)
                val scope = ContextScope.new(handleScope, context)
                val global = context.global(scope)
                run {
                    val func = Function.new(scope, ::opWrap).unwrap()
                    val name = String.new(scope, "wrap").unwrap()
                    global.set(scope, name.into(), func.into()).unwrap()
                }
                run {
                    val func1 = Function.new(scope, ::opUnwrap).unwrap()
                    val name1 = String.new(scope, "unwrap").unwrap()
                    global.set(scope, name1.into(), func1.into()).unwrap()
                }
                executeScript(scope, "\n          const a = wrap(123);\n          const b = wrap(456, a);\n          globalThis.testValue = unwrap(b); // 123\n        ")
                run {
                    val vec = mutableListOf()
                    scope.takeHeapSnapshot({ chunk ->
                        vec.addAll(chunk)
                        true
                    })
                    val s = String.fromUtf8(vec).unwrap()
                    check(s.contains("GcCellWrap"))
                }
                scope.requestGarbageCollectionForTesting(GarbageCollectionType.Full)
                executeScript(scope, "\n          if (globalThis.testValue !== 123) {\n            throw new Error('testValue should be 123');\n          }\n        ")
            }
        }
    }
}
