// port-lint: tests tests/test_external_deserialize.rs
package io.github.kotlinmania.v8.testexternaldeserialize

import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.nullVal

public fun callback(scope: PinScope, args: FunctionCallbackArguments, rv: ReturnValue<Value>) {
    val data = args.data().cast().value()
    val data1 = data.toULong()
    rv.set(BigInt.newFromU64(scope, data1).into())
}

public class TestExternalDeserializeTests {
    @kotlin.test.Test
    public fun externalDeserialize() {
        val platform = newDefaultPlatform(0, false).makeShared()
        V8.initializePlatform(platform)
        V8.initialize()
        val blob = run {
            val externalReferences = listOf(ExternalReference(function = ::callback.mapFnTo()), ExternalReference(pointer = 1), ExternalReference(pointer = MutPtr(0L)))
            val isolate = Isolate.snapshotCreator(externalReferences.toMutableList().into(), CreateParams.default())
            run {
                scope(scope, isolate)
                val context = Context.new(scope, Unit)
                scope.setDefaultContext(context)
                val scope = ContextScope.new(scope, context)
                val data = External.new(scope, 1)
                val ft = FunctionTemplate.builder(::callback).data(data.into()).build(scope)
                val f = ft.getFunction(scope).unwrap()
                val global = context.global(scope)
                val key = String.new(scope, "f").unwrap()
                global.set(scope, key.into(), f.into()).unwrap()
            }
            isolate.createBlob(FunctionCodeHandling.Keep).unwrap()
        }
        run {
            val externalReferences2 = listOf(ExternalReference(function = ::callback.mapFnTo()), ExternalReference(pointer = 3), ExternalReference(pointer = MutPtr(0L)))
            val isolateB = Isolate.new(CreateParams.default().snapshotBlob(blob).externalReferences(externalReferences2.toMutableList().into()))
            run {
                scope(scope, isolateB)
                val context1 = Context.new(scope, Unit)
                val scope1 = ContextScope.new(scope, context1)
                val global1 = context1.global(scope1)
                val key1 = String.new(scope1, "f").unwrap()
                val f1 = global1.get(scope1, key1.into())!!.cast()
                val nullVal = nullVal(scope1)
                val result = f1.call(scope1, nullVal.into(), listOf())
                check(result.unwrap().toRustStringLossy(scope1) == "3")
            }
        }
        run {
            V8.dispose()
        }
        V8.disposePlatform()
    }
}
