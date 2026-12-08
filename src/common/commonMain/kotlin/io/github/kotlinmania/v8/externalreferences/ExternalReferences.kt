// port-lint: source external_references.rs
package io.github.kotlinmania.v8.externalreferences

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.FunctionCallback
import io.github.kotlinmania.v8.IndexedDefinerCallback
import io.github.kotlinmania.v8.IndexedDeleterCallback
import io.github.kotlinmania.v8.IndexedGetterCallback
import io.github.kotlinmania.v8.IndexedQueryCallback
import io.github.kotlinmania.v8.IndexedSetterCallback
import io.github.kotlinmania.v8.NamedDefinerCallback
import io.github.kotlinmania.v8.NamedDeleterCallback
import io.github.kotlinmania.v8.NamedGetterCallback
import io.github.kotlinmania.v8.NamedQueryCallback
import io.github.kotlinmania.v8.NamedSetterCallback
import io.github.kotlinmania.v8.PropertyEnumeratorCallback
import io.github.kotlinmania.v8.isolate.MessageCallback

public class ExternalReference internal constructor(
    public var function: FunctionCallback?,
    public var namedGetter: NamedGetterCallback?,
    public var namedSetter: NamedSetterCallback?,
    public var namedDefiner: NamedDefinerCallback?,
    public var namedDeleter: NamedDeleterCallback?,
    public var namedQuery: NamedQueryCallback?,
    public var indexedGetter: IndexedGetterCallback?,
    public var indexedSetter: IndexedSetterCallback?,
    public var indexedDefiner: IndexedDefinerCallback?,
    public var indexedDeleter: IndexedDeleterCallback?,
    public var indexedQuery: IndexedQueryCallback?,
    public var enumerator: PropertyEnumeratorCallback?,
    public var message: MessageCallback?,
    pointerCtorArg: MutPtr?,
    typeInfoCtorArg: ConstPtr?,
) {
    public var pointer: MutPtr? = pointerCtorArg
        internal set

    public var typeInfo: ConstPtr? = typeInfoCtorArg
        internal set

    public constructor() : this(
        function = null,
        namedGetter = null,
        namedSetter = null,
        namedDefiner = null,
        namedDeleter = null,
        namedQuery = null,
        indexedGetter = null,
        indexedSetter = null,
        indexedDefiner = null,
        indexedDeleter = null,
        indexedQuery = null,
        enumerator = null,
        message = null,
        pointerCtorArg = null,
        typeInfoCtorArg = null,
    )

    public open fun fmt(f: StringBuilder) {
        // SAFETY: All union fields are the same size
        (this.pointer).fmt(f)
    }

    public open fun eq(other: ExternalReference): Boolean = this.pointer.eq(other.pointer)

    public companion object {
        public operator fun invoke(
            function: FunctionCallback? = null,
            namedGetter: NamedGetterCallback? = null,
            namedSetter: NamedSetterCallback? = null,
            namedDefiner: NamedDefinerCallback? = null,
            namedDeleter: NamedDeleterCallback? = null,
            namedQuery: NamedQueryCallback? = null,
            indexedGetter: IndexedGetterCallback? = null,
            indexedSetter: IndexedSetterCallback? = null,
            indexedDefiner: IndexedDefinerCallback? = null,
            indexedDeleter: IndexedDeleterCallback? = null,
            indexedQuery: IndexedQueryCallback? = null,
            enumerator: PropertyEnumeratorCallback? = null,
            message: MessageCallback? = null,
            pointer: MutPtr? = null,
            typeInfo: ConstPtr? = null,
        ): ExternalReference = ExternalReference(
            function = function,
            namedGetter = namedGetter,
            namedSetter = namedSetter,
            namedDefiner = namedDefiner,
            namedDeleter = namedDeleter,
            namedQuery = namedQuery,
            indexedGetter = indexedGetter,
            indexedSetter = indexedSetter,
            indexedDefiner = indexedDefiner,
            indexedDeleter = indexedDeleter,
            indexedQuery = indexedQuery,
            enumerator = enumerator,
            message = message,
            pointerCtorArg = pointer,
            typeInfoCtorArg = typeInfo,
        )
    }
}
