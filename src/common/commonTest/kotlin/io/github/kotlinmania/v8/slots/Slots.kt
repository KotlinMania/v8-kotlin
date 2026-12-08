// port-lint: tests tests/slots.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.slots

import io.github.kotlinmania.rustlang.core.cell.Cell
import io.github.kotlinmania.rustlang.core.clone.clone
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.sync.atomic.AtomicUsize
import io.github.kotlinmania.rustlang.core.sync.atomic.Ordering
import io.github.kotlinmania.rustlang.core.sync.atomic.fetchAdd
import io.github.kotlinmania.rustlang.core.sync.atomic.load
import io.github.kotlinmania.rustlang.std.sync.once.Once

public fun setup() {
    val START: Once = Once.new()
    START.callOnce({
        V8.setFlagsFromString("--expose_gc")
        V8.initializePlatform(newUnprotectedDefaultPlatform(0, false).makeShared())
        V8.initialize()
    })
}

public open class CoreIsolate(
    public var value: OwnedIsolate,
) {
    public var field0: OwnedIsolate
        get() = value
        set(v) {
            value = v
        }

    // Returns false if there was an error.
    public open fun execute(code: String): Boolean {
        val scope = pin(HandleScope.new(this.value))
        val scope1 = scope.init()
        val context = Context.new(scope1, false)
        val scope2 = ContextScope.new(scope1, context)
        val source = String.new(scope2, code).unwrap()
        val script = Script.compile(scope2, source, null).unwrap()
        val r = script.run(scope2)
        return r != null
    }

    public open fun getI(): Int {
        val s = this.value.getSlot<CoreIsolateState>().unwrap()
        return s.i
    }

    public open fun setI(i: Int) {
        val s = this.value.getSlotMut<CoreIsolateState>().unwrap()
        s.i = i
    }

    public open fun deref(): Isolate = this.value

    public open fun derefMut(): Isolate = this.value

    public companion object {
        public fun new(dropCount: AtomicUsize): CoreIsolate {
            setup()
            val isolate = Isolate.new(CoreIsolate.default())
            val state = CoreIsolateState(dropCount = dropCount, i = 0)
            isolate.setSlot(state)
            return CoreIsolate(isolate)
        }
    }
}

public open class CoreIsolateState(
    public var dropCount: AtomicUsize,
    public var i: Int,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun drop() {
        this.dropCount.fetchAdd(1, Ordering.SeqCst)
    }

    public companion object
}

public open class EsIsolate(
    public var value: CoreIsolate,
) {
    public var field0: CoreIsolate
        get() = value
        set(v) {
            value = v
        }

    public open fun getX(): Boolean {
        val state = this.value.getSlot<EsIsolateState>().unwrap()
        return state.x
    }

    public open fun setX(x: Boolean) {
        val state = this.value.getSlotMut<EsIsolateState>().unwrap()
        state.x = x
    }

    public open fun deref(): CoreIsolate = this.value

    public open fun derefMut(): CoreIsolate = this.value

    public companion object {
        public fun new(dropCount: AtomicUsize): EsIsolate {
            val coreIsolate = CoreIsolate.new(dropCount.clone())
            val state = EsIsolateState(dropCount = dropCount, x = false)
            coreIsolate.setSlot(state)
            return EsIsolate(coreIsolate)
        }
    }
}

public open class EsIsolateState(
    public var dropCount: AtomicUsize,
    public var x: Boolean,
) : AutoCloseable {
    override fun close() {
        this.drop()
    }

    public open fun drop() {
        this.dropCount.fetchAdd(1, Ordering.SeqCst)
    }

    public companion object
}

// General test for the slots system, not specific for the Deno pattern.
public open class TestState(
    public var value: Int,
) {
    public var field0: Int
        get() = value
        set(v) {
            value = v
        }

    public companion object
}

// This struct is too large to be stored in the slot by value, so it should
// automatically and transparently get boxed and unboxed.
public open class TestData(
    public var value: ULongArray,
) {
    public var field0: ULongArray
        get() = value
        set(v) {
            value = v
        }

    public open fun clone(): TestData = TestData(value)

    public companion object
}

public class SlotsTests {
    @kotlin.test.Test
    public fun slotsLayer1() {
        val dropCount = AtomicUsize.new(0)
        val coreIsolate = CoreIsolate.new(dropCount.clone())
        // The existence of a IsolateHandle that outlives the isolate should not
        // inhibit dropping of slot contents.
        val isolateHandle = coreIsolate.threadSafeHandle()
        check(coreIsolate.execute("1 + 1"))
        check(!coreIsolate.execute("throw 'foo'"))
        check(0 == coreIsolate.getI())
        coreIsolate.setI(123)
        check(123 == coreIsolate.getI())
        check(dropCount.load(Ordering.SeqCst) == 0)
        // Check that we can deref CoreIsolate by running a random v8.Isolate method
        coreIsolate.performMicrotaskCheckpoint()
        (coreIsolate).let { }
        check(dropCount.load(Ordering.SeqCst) == 1)
        (isolateHandle).let { }
    }

    @kotlin.test.Test
    public fun slotsLayer2() {
        val dropCount = AtomicUsize.new(0)
        val esIsolate = EsIsolate.new(dropCount.clone())
        // We can deref to CoreIsolate and use execute...
        check(esIsolate.execute("1 + 1"))
        check(!esIsolate.execute("throw 'bar'"))
        // We can use getX setX
        check(!esIsolate.getX())
        esIsolate.setX(true)
        check(esIsolate.getX())
        // Check that we can deref all the way to a v8.Isolate method
        esIsolate.performMicrotaskCheckpoint()
        // When we drop, both CoreIsolateState and EsIsolateState should be dropped.
        check(dropCount.load(Ordering.SeqCst) == 0)
        (esIsolate).let { }
        check(dropCount.load(Ordering.SeqCst) == 2)
    }

    @kotlin.test.Test
    public fun slotsGeneral1() {
        val coreIsolate = CoreIsolate.new(AtomicUsize.new(0))
        // Set a value in the slots system.
        val firstAdd = coreIsolate.setSlot<TestState>(TestState(0))
        // Verify that this was the first time a value of this type was added.
        check(firstAdd)
        val secondAdd = coreIsolate.setSlot<TestState>(TestState(1))
        // Verify that the set operation cause an existing value to be replaced and dropped.
        check(!secondAdd)
        // Increase the value stored.
        coreIsolate.getSlotMut<TestState>().unwrap().first += 5
        // Verify the value has changed,
        // and that it was really replaced (if it were not, the result would be 5).
        check(coreIsolate.getSlot<TestState>().unwrap().first == 6)
        // Remove the value out of the slot.
        val value = coreIsolate.removeSlot<TestState>().unwrap()
        // Verify that we got the proper value.
        check(value.first == 6)
        // Verify that the slot is empty now.
        check(coreIsolate.removeSlot<TestState>() == null)
    }

    @kotlin.test.Test
    public fun slotsGeneral2() {
        val dropCount = AtomicUsize.new(0)
        val coreIsolate = CoreIsolate.new(dropCount.clone())
        val state: CoreIsolateState = coreIsolate.removeSlot<CoreIsolateState>().unwrap()
        (coreIsolate).let { }
        // The state should not be dropped with the isolate because we own it now.
        check(dropCount.load(Ordering.SeqCst) == 0)
        // We're dropping it now on purpose.
        (state).let { }
        check(dropCount.load(Ordering.SeqCst) == 1)
    }

    @kotlin.test.Test
    public fun slotsAutoBoxing() {
        val coreIsolate = CoreIsolate.new(AtomicUsize.default())
        // Create a slot which contains `TestData` by value.
        val value1 = TestData(ulongArrayOf(1uL, 2uL, 3uL, 4uL))
        check(coreIsolate.setSlot(value1))
        // Create another slot which contains a `Holder<TestData>`. This should not
        // overwrite or conflict with the unboxed slot created above.
        val value2 = TestData(ulongArrayOf(5uL, 6uL, 7uL, 8uL))
        check(coreIsolate.setSlot(value2.clone()))
        // Verify that the `Testdata` slot exists and contains the expected value.
        check(value1 == coreIsolate.getSlot<TestData>())
        check(value1 == coreIsolate.removeSlot<TestData>())
        check(null == coreIsolate.getSlot<TestData>())
        // Verify the contents of the `Holder<Testdata>` slot.
        check(value2 == coreIsolate.getSlot<TestData>())
        check(value2 == coreIsolate.removeSlot<TestData>())
        check(null == coreIsolate.getSlot<TestData>())
    }

    @kotlin.test.Test
    public fun contextSlots() {
        setup()
        val isolate = Isolate.new(Unit)
        scope(scope, isolate)
        val context = Context.new(scope, Unit)
        check(context.setSlot(TestState(0)) == null)
        check(context.setSlot(TestState(1)) != null)
        val value = context.removeSlot<TestState>().unwrap()
        check(value.first == 1)
        check(context.removeSlot<TestState>() == null)
    }

    @kotlin.test.Test
    public fun droppedContextSlots() {
        open class DropMarker(
            public var value: Cell<Boolean>,
        ) {
            public var field0: Cell<Boolean>
                get() = value
                set(v) {
                    value = v
                }

            public open fun drop() {
                println("Dropping the drop marker")
                this.value.set(true)
            }
        }
        val isolate = CoreIsolate.new(AtomicUsize.default())
        val dropped = Cell.new(false)
        run {
            val scope = pin(HandleScope.new(isolate.derefMut()))
            val scope1 = scope.init()
            val context = Context.new(scope1, Unit)
            context.setSlot(DropMarker(dropped.clone()))
        }
        check(isolate.execute("gc()"))
        check(dropped.get())
    }

    @kotlin.test.Test
    public fun droppedContextSlotsOnKeptContext() {
        open class DropMarker(
            public var value: Cell<Boolean>,
        ) {
            public var field0: Cell<Boolean>
                get() = value
                set(v) {
                    value = v
                }

            public open fun drop() {
                println("Dropping the drop marker")
                this.value.set(true)
            }
        }
        val isolate = CoreIsolate.new(AtomicUsize.default())
        val dropped = Cell.new(false)
        val globalContext: Any?
        run {
            val scope = pin(HandleScope.new(isolate.derefMut()))
            val scope1 = scope.init()
            val context = Context.new(scope1, Unit)
            context.setSlot(DropMarker(dropped.clone()))
            globalContext = Global.new(scope1, context)
        }
        (isolate).let { }
        check(dropped.get())
    }

    @kotlin.test.Test
    public fun clearAllContextSlots() {
        setup()
        val snapshotCreator = Isolate.snapshotCreator(null, null)
        run {
            val scope = pin(HandleScope.new(snapshotCreator))
            val scope1 = scope.init()
            val context = Context.new(scope1, Unit)
            val scope2 = ContextScope.new(scope1, context)
            context.setSlot(TestState(0))
            context.clearAllSlots()
            check(context.getSlot<TestState>() == null)
            scope2.setDefaultContext(context)
        }
        snapshotCreator.createBlob(FunctionCodeHandling.Keep).unwrap()
    }
}
