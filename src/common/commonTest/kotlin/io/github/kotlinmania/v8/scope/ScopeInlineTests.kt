// port-lint: tests scope.rs
package io.github.kotlinmania.v8.scope

import io.github.kotlinmania.v8.Context
import io.github.kotlinmania.v8.context.ContextOptions
import io.github.kotlinmania.v8.initializeV8
import io.github.kotlinmania.v8.isolate.Isolate
import io.github.kotlinmania.v8.isolate.OwnedIsolate

// This module contains the rust wrappers for V8's scope types.
//
// There are two main types of scopes, with the other types being derived from them:
// - `HandleScope` - a scope to create and access `Local` handles
// - `TryCatch` - a scope to catch exceptions thrown from javascript
//
// There are a few important properties that make v8 scopes challenging to model in rust.
// - `HandleScope`s can (and almost certainly will be) nested, but handles are only
//   bound to the innermost `HandleScope`
//   - Importantly, this means that the Handle scopes are determined by the innermost `HandleScope`
// - Both `HandleScope` and `TryCatch`  cannot be moved, because V8 holds direct pointers to them
// - The C++ API relies heavily on inheritance, which is a bit awkward to model in rust
//
// # Example
//
// ```kotlin
// import Context
// import Object
// import scope
// import std.pin.pin
//
// V8.initialize()
// val scope = HandleScope.new(isolate)
// val scope1 = pin(scope)
// var scope2 = scope1.init()
// val context = Context.new(scope2, Unit)
// val contextScope = ContextScope.new(scope2, context)
// val obj = Object.new(contextScope)
// ```
//
// ## Explanation
// The first thing you'll notice is that creating a `HandleScope` requires a few different steps. You'll see this pattern
// across all scope types that are address-sensitive (all except for `ContextScope`):
//
// 1. Allocate the storage for the scope. At this point, the scope is not yet address-sensitive, and so it can be safely moved.
// 2. Pin the storage to the stack. This is necessary because once we initialize the scope, it must not be moved.
// 3. Initialize the scope. This is where the scope is actually initialized, and our `Pin` ensures that the scope cannot be moved.
//
// This is a bit verbose, so you can collapse it into two lines,
// ```kotlin
// import scope
// import std.pin.pin
//
// val scope = pin(HandleScope.new(isolate))
// var scope1 = scope.init()
// ```
//
// or use the provided macros:
// ```kotlin
// import scope
//
// // note that this expands into statements, introducing a new variable `scope` into the current
// // block. Using it as an expression (`val scope = v8.scope(val scope, isolate);`) will not work
// scope(scope, isolate)
// ```
//
// # Scopes as function args
// In a function that takes a scope, you'll typically want to take a `PinScope`, like
// ```kotlin
// import scope
//
// fun foo(scope: v8.PinScope) {
//     val local = Number.new(scope, 42)
// }
// ```
//
// `PinScope` is just a shorthand for `PinnedRef<HandleScope<>>`, which you can use if you really prefer.
//
// The scopes can sometimes be elided, but if you are taking or returning a `Local`, you'll need to specify at least the first one.
// ```kotlin
// import Local
// import scope
// import v8.Number
//
// fun foo(scope: v8.PinScope, arg: Local<Number>): Local<Number> {
//     Number.new(scope, arg.value() + 42.0)
// }
// ```
//
// # Deref/DerefMut
//
// Scopes implement `Deref` and `DerefMut` to allow for sort of "inheritance" of behavior. This is useful because
// it allows most methods (as mentioned above) to just take a `PinScope`, and other scopes will deref to `PinScope`.
//
// That lets you seamlessly pass, for instance, a `ContextScope` to a function that takes a `PinScope`.
// Note that pinned scopes do not implement `Deref` or `DerefMut`, themselves, rather `PinnedRef` does.
//
// The deref implementations are:
//
// PinnedRef<_, HandleScope<_, ()>> -> Isolate
// PinnedRef<_, HandleScope<_>> -> PinnedRef<_, HandleScope<_, ()>>
// PinnedRef<_, ContextScope<_, _>> -> PinnedRef<_, HandleScope<_>>
// PinnedRef<_, CallbackScope<_, _>> -> PinnedRef<_, HandleScope<_, ()>>
//
// # Internals
//
// The initialization process uses the typestate pattern. The storage for the scope is a `ScopeStorage` struct, which is
// then transititions to a `Pin<ScopeStorage<T >>`, and then `init` transitions to a `PinnedRef<T>`.
//
// The `ScopeStorage` struct tracks initialization state, and is responsible for calling the destructor when the storage is dropped
// (iff the scope was initialized).
//
// The `PinnedRef` type, returned from `init`, is a transparent wrapper around a `Pin<T>`. The reason it is a newtype is so
// that it can have specialized Deref/DerefMut implementations for the different scope types. `Pin` has a blanket implementation
// that doesn't have the behavior we want.
//
// ## Scopes
//
// The trickiest part of the scopes here are the scopes. In general, the scopes exist for a few reasons:
// - ensure that a scope can't outlive the thing it's made from (e.g. an isolate, or another scope)
// - ensure that a scope higher up the stack can't be used until the scope below it has dropped
// - ensure that the `Handle`s bound to the scope do not outlive the scope
//
// These scopes do not need to be exact, and in some cases I'm sure they are shorter than they could be,
// as long as everything lives long enough. In other words, the scopes just need to be a safe approximation.
//
// ### HandleScope
// `HandleScope` itself has only one scope, `i` which is the scope of the thing that the scope was created from
// (e.g. an isolate).
//
// The scope for handles bound to the scope is really the scope of the `HandleScope` itself. In our case,
// since we've pinned it to the stack, that is the scope of the pinned reference. So in
// `PinnedRef<HandleScope<>>`, `s` is the scope of the pinned reference, and therefore
// the handles, and i is the scope of the isolate.
//
// ### ContextScope
// ContextScope is really just a wrapper around another scope, with a `Context` added to it.
// It wraps a scope, and so it is not actually address-sensitive, and can be moved around freely.
//
// ContextScope has two scopes, `b` and `s`. `b` is the scope of the borrow of the scope
// it's wrapping, and `s` is the scope of the scope.
//
// Effectively you have `PinnedRef<T>`.
//
// The scope for handles bound to the scope is the scope of the scope that it was created from.
// So in `ContextScope<>`, `b` is the scope of the borrow of the inner scope, and `s` is the scope of the inner scope (and therefore the handles).

public interface SameType

/**
 * `AssertTypeOf` facilitates comparing types. The important difference with
 * assigning a value to a variable with an explicitly stated type is that the
 * latter allows coercions and dereferencing to change the type, whereas
 * `AssertTypeOf` requires the compared types to match exactly.
 */
public open class AssertTypeOf<T>(
    public var value: T,
) {
    public var field0: T
        get() = value
        set(v) {
            value = v
        }

    public open fun <A> isMatch() {
        check("AssertTypeOf" == "AssertTypeOf")
    }

    public companion object
}

public class ScopeInlineTests {
    @kotlin.test.Test
    public fun derefTypes() {
        initializeV8()
        val isolate = Isolate.new(Unit)
        AssertTypeOf(isolate).isMatch<OwnedIsolate>()
        val l1Hs = pin(HandleScope.new(isolate))
        val l1Hs1 = l1Hs.init()
        AssertTypeOf(l1Hs1).isMatch<PinnedRef<HandleScope<Unit>>>()
        val context = Context.new(l1Hs1, ContextOptions.default())
        run {
            val l2Cxs = ContextScope.new(l1Hs1, context)
            AssertTypeOf(l2Cxs).isMatch<ContextScope<HandleScope>>()
            run {
                val d = l2Cxs.derefMut()
                AssertTypeOf(d).isMatch<PinnedRef<HandleScope>>()
                val d1 = d.derefMut()
                AssertTypeOf(d1).isMatch<PinnedRef<HandleScope<Unit>>>()
                val d2 = d1.derefMut()
                AssertTypeOf(d2).isMatch<Isolate>()
            }
            run {
                tcScope(l3Tc, l2Cxs)
                AssertTypeOf(l3Tc).isMatch<PinnedRef<TryCatch<HandleScope>>>()
                val d3 = l3Tc.derefMut()
                AssertTypeOf(d3).isMatch<PinnedRef<HandleScope>>()
                val d4 = d3.derefMut()
                AssertTypeOf(d4).isMatch<PinnedRef<HandleScope<Unit>>>()
                val d5 = d4.derefMut()
                AssertTypeOf(d5).isMatch<Isolate>()
            }
            run {
                disallowJavascriptExecutionScope(l3Djses, l2Cxs, OnFailure.CrashOnFailure)
                AssertTypeOf(l3Djses).isMatch<PinnedRef<DisallowJavascriptExecutionScope<HandleScope>>>()
                val d6 = l3Djses.derefMut()
                AssertTypeOf(d6).isMatch<PinnedRef<HandleScope>>()
                val d7 = d6.derefMut()
                AssertTypeOf(d7).isMatch<PinnedRef<HandleScope<Unit>>>()
                val d8 = d7.derefMut()
                AssertTypeOf(d8).isMatch<Isolate>()
                run {
                    allowJavascriptExecutionScope(l4Ajses, l3Djses)
                    AssertTypeOf(l4Ajses).isMatch<PinnedRef<AllowJavascriptExecutionScope<DisallowJavascriptExecutionScope<HandleScope>>>>()
                    val d9 = l4Ajses.derefMut()
                    AssertTypeOf(d9).isMatch<PinnedRef<DisallowJavascriptExecutionScope<HandleScope>>>()
                    val d10 = d9.derefMut()
                    AssertTypeOf(d10).isMatch<PinnedRef<HandleScope>>()
                    val d11 = d10.derefMut()
                    AssertTypeOf(d11).isMatch<PinnedRef<HandleScope<Unit>>>()
                    val d12 = d11.derefMut()
                    AssertTypeOf(d12).isMatch<Isolate>()
                }
            }
            run {
                escapableHandleScope(l3Ehs, l2Cxs)
                AssertTypeOf(l3Ehs).isMatch<PinnedRef<EscapableHandleScope>>()
                run {
                    val l4Cxs = ContextScope.new(l3Ehs, context)
                    AssertTypeOf(l4Cxs).isMatch<ContextScope<EscapableHandleScope>>()
                    val d13 = l4Cxs.derefMut()
                    AssertTypeOf(d13).isMatch<PinnedRef<EscapableHandleScope>>()
                    val d14 = d13.derefMut()
                    AssertTypeOf(d14).isMatch<PinnedRef<HandleScope>>()
                    val d15 = d14.derefMut()
                    AssertTypeOf(d15).isMatch<PinnedRef<HandleScope<Unit>>>()
                    val d16 = d15.derefMut()
                    AssertTypeOf(d16).isMatch<Isolate>()
                }
                run {
                    tcScope(l4Tc, l3Ehs)
                    AssertTypeOf(l4Tc).isMatch<PinnedRef<TryCatch<EscapableHandleScope>>>()
                    val d17 = l4Tc.derefMut()
                    AssertTypeOf(d17).isMatch<PinnedRef<EscapableHandleScope>>()
                    val d18 = d17.derefMut()
                    AssertTypeOf(d18).isMatch<PinnedRef<HandleScope>>()
                    val d19 = d18.derefMut()
                    AssertTypeOf(d19).isMatch<PinnedRef<HandleScope<Unit>>>()
                    val d20 = d19.derefMut()
                    AssertTypeOf(d20).isMatch<Isolate>()
                }
                run {
                    disallowJavascriptExecutionScope(l4Djses, l3Ehs, OnFailure.CrashOnFailure)
                    AssertTypeOf(l4Djses).isMatch<PinnedRef<DisallowJavascriptExecutionScope<EscapableHandleScope>>>()
                    val d21 = l4Djses.derefMut()
                    AssertTypeOf(d21).isMatch<PinnedRef<EscapableHandleScope>>()
                    val d22 = d21.derefMut()
                    AssertTypeOf(d22).isMatch<PinnedRef<HandleScope>>()
                    val d23 = d22.derefMut()
                    AssertTypeOf(d23).isMatch<PinnedRef<HandleScope<Unit>>>()
                    val d24 = d23.derefMut()
                    AssertTypeOf(d24).isMatch<Isolate>()
                    run {
                        allowJavascriptExecutionScope(l5Ajses, l4Djses)
                        AssertTypeOf(l5Ajses).isMatch<PinnedRef<AllowJavascriptExecutionScope<DisallowJavascriptExecutionScope<EscapableHandleScope>>>>()
                        val d25 = l5Ajses.derefMut()
                        AssertTypeOf(d25).isMatch<PinnedRef<DisallowJavascriptExecutionScope<EscapableHandleScope>>>()
                        val d26 = d25.derefMut()
                        AssertTypeOf(d26).isMatch<PinnedRef<EscapableHandleScope>>()
                        val d27 = d26.derefMut()
                        AssertTypeOf(d27).isMatch<PinnedRef<HandleScope>>()
                        val d28 = d27.derefMut()
                        AssertTypeOf(d28).isMatch<PinnedRef<HandleScope<Unit>>>()
                        val d29 = d28.derefMut()
                        AssertTypeOf(d29).isMatch<Isolate>()
                    }
                }
            }
        }
        run {
            tcScope(l2Tc, l1Hs1)
            AssertTypeOf(l2Tc).isMatch<PinnedRef<TryCatch<HandleScope<Unit>>>>()
            val d30 = l2Tc.derefMut()
            AssertTypeOf(d30).isMatch<PinnedRef<HandleScope<Unit>>>()
            val d31 = d30.derefMut()
            AssertTypeOf(d31).isMatch<Isolate>()
            run {
                disallowJavascriptExecutionScope(l3Djses, l2Tc, OnFailure.CrashOnFailure)
                AssertTypeOf(l3Djses).isMatch<PinnedRef<DisallowJavascriptExecutionScope<TryCatch<HandleScope<Unit>>>>>()
                val d32 = l3Djses.derefMut()
                AssertTypeOf(d32).isMatch<PinnedRef<TryCatch<HandleScope<Unit>>>>()
                val d33 = d32.derefMut()
                AssertTypeOf(d33).isMatch<PinnedRef<HandleScope<Unit>>>()
                val d34 = d33.derefMut()
                AssertTypeOf(d34).isMatch<Isolate>()
                run {
                    allowJavascriptExecutionScope(l4Ajses, l3Djses)
                    AssertTypeOf(l4Ajses).isMatch<PinnedRef<AllowJavascriptExecutionScope<DisallowJavascriptExecutionScope<TryCatch<HandleScope<Unit>>>>>>()
                    val d35 = l4Ajses.derefMut()
                    AssertTypeOf(d35).isMatch<PinnedRef<DisallowJavascriptExecutionScope<TryCatch<HandleScope<Unit>>>>>()
                    val d36 = d35.derefMut()
                    AssertTypeOf(d36).isMatch<PinnedRef<TryCatch<HandleScope<Unit>>>>()
                    val d37 = d36.derefMut()
                    AssertTypeOf(d37).isMatch<PinnedRef<HandleScope<Unit>>>()
                    val d38 = d37.derefMut()
                    AssertTypeOf(d38).isMatch<Isolate>()
                }
            }
        }
        run {
            escapableHandleScope(l2Ehs, l1Hs1)
            AssertTypeOf(l2Ehs).isMatch<PinnedRef<EscapableHandleScope<Unit>>>()
            tcScope(l3Tc, l2Ehs)
            AssertTypeOf(l3Tc).isMatch<PinnedRef<TryCatch<EscapableHandleScope<Unit>>>>()
            val d39 = l3Tc.derefMut()
            AssertTypeOf(d39).isMatch<PinnedRef<EscapableHandleScope<Unit>>>()
            val d40 = d39.derefMut()
            AssertTypeOf(d40).isMatch<PinnedRef<HandleScope<Unit>>>()
            val d41 = d40.derefMut()
            AssertTypeOf(d41).isMatch<Isolate>()
        }
        run {
            // `CallbackScope` is meant to be used inside V8 API callback functions
            // only. It assumes that a `HandleScope` already exists on the stack, and
            // that a context has been entered. Push a `ContextScope` onto the stack
            // to also meet the second expectation.
            ContextScope.new(l1Hs1, context)
            callbackScope(l2Cbs, context)
            AssertTypeOf(l2Cbs).isMatch<PinnedRef<CallbackScope>>()
            val d42 = l2Cbs.derefMut()
            AssertTypeOf(d42).isMatch<PinnedRef<HandleScope>>()
            val d43 = d42.derefMut()
            AssertTypeOf(d43).isMatch<PinnedRef<HandleScope<Unit>>>()
            val d44 = d43.derefMut()
            AssertTypeOf(d44).isMatch<Isolate>()
        }
        run {
            val isolate1: Isolate = l1Hs1.asMut()
            callbackScope(l2Cbs, isolate1)
            AssertTypeOf(l2Cbs).isMatch<PinnedRef<CallbackScope<Unit>>>()
            val d45 = l2Cbs.derefMut()
            AssertTypeOf(d45).isMatch<PinnedRef<HandleScope<Unit>>>()
            val d46 = d45.derefMut()
            AssertTypeOf(d46).isMatch<Isolate>()
        }
    }
}
