@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.cppgc

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initCppgcNapiAddon(): Boolean

private val cppgcNapiAvailable: Boolean = initCppgcNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcInitializeProcess(p0)")
private external fun wasmV8CppgcCppgcInitializeProcess(p0: String)

@JsFun("() => globalThis.__km_napi_v8.v8CppgcCppgcShutdownProcess()")
private external fun wasmV8CppgcCppgcShutdownProcess()

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8CppgcV8CppHeapCreate(p0, p1, p2)")
private external fun wasmV8CppgcV8CppHeapCreate(p0: String, p1: Int, p2: Int): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcV8CppHeapTerminate(p0)")
private external fun wasmV8CppgcV8CppHeapTerminate(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcV8CppHeapDelete(p0)")
private external fun wasmV8CppgcV8CppHeapDelete(p0: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8CppgcCppgcMakeGarbageCollectable(p0, p1, p2)")
private external fun wasmV8CppgcCppgcMakeGarbageCollectable(p0: String, p1: String, p2: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(p0)")
private external fun wasmV8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcHeapCollectGarbageForTesting(p0, p1)")
private external fun wasmV8CppgcCppgcHeapCollectGarbageForTesting(p0: String, p1: Int)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcVisitorTraceMember(p0, p1)")
private external fun wasmV8CppgcCppgcVisitorTraceMember(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcVisitorTraceWeakMember(p0, p1)")
private external fun wasmV8CppgcCppgcVisitorTraceWeakMember(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcVisitorTraceTracedReference(p0, p1)")
private external fun wasmV8CppgcCppgcVisitorTraceTracedReference(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcMemberConstruct(p0, p1)")
private external fun wasmV8CppgcCppgcMemberConstruct(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcMemberDestruct(p0)")
private external fun wasmV8CppgcCppgcMemberDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcMemberGet(p0)")
private external fun wasmV8CppgcCppgcMemberGet(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcMemberAssign(p0, p1)")
private external fun wasmV8CppgcCppgcMemberAssign(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcWeakMemberConstruct(p0, p1)")
private external fun wasmV8CppgcCppgcWeakMemberConstruct(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcWeakMemberDestruct(p0)")
private external fun wasmV8CppgcCppgcWeakMemberDestruct(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcWeakMemberGet(p0)")
private external fun wasmV8CppgcCppgcWeakMemberGet(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcWeakMemberAssign(p0, p1)")
private external fun wasmV8CppgcCppgcWeakMemberAssign(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcPersistentConstruct(p0)")
private external fun wasmV8CppgcCppgcPersistentConstruct(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcPersistentDestruct(p0)")
private external fun wasmV8CppgcCppgcPersistentDestruct(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcPersistentAssign(p0, p1)")
private external fun wasmV8CppgcCppgcPersistentAssign(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcPersistentGet(p0)")
private external fun wasmV8CppgcCppgcPersistentGet(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcWeakPersistentConstruct(p0)")
private external fun wasmV8CppgcCppgcWeakPersistentConstruct(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcWeakPersistentDestruct(p0)")
private external fun wasmV8CppgcCppgcWeakPersistentDestruct(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8CppgcCppgcWeakPersistentAssign(p0, p1)")
private external fun wasmV8CppgcCppgcWeakPersistentAssign(p0: String, p1: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8CppgcCppgcWeakPersistentGet(p0)")
private external fun wasmV8CppgcCppgcWeakPersistentGet(p0: String): String

public actual fun cppgcInitializeProcess(platform: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcInitializeProcess(platform.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcShutdownProcess() {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcShutdownProcess()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8CppHeapCreate(platform: MutPtr, markingSupport: MarkingType, sweepingSupport: SweepingType): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcV8CppHeapCreate(platform.rawAddress.toString(), markingSupport.toInt(), sweepingSupport.toInt()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8CppHeapTerminate(heap: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcV8CppHeapTerminate(heap.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8CppHeapDelete(heap: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcV8CppHeapDelete(heap.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMakeGarbageCollectable(heap: MutPtr, size: ULong, alignment: ULong): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcMakeGarbageCollectable(heap.rawAddress.toString(), size.toLong().toString(), alignment.toLong().toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(heap.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcHeapCollectGarbageForTesting(heap: MutPtr, stackState: EmbedderStackState) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcHeapCollectGarbageForTesting(heap.rawAddress.toString(), stackState.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcVisitorTraceMember(visitor: MutPtr, member: ConstPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcVisitorTraceMember(visitor.rawAddress.toString(), member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcVisitorTraceWeakMember(visitor: MutPtr, member: ConstPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcVisitorTraceWeakMember(visitor.rawAddress.toString(), member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcVisitorTraceTracedReference(visitor: MutPtr, reference: ConstPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcVisitorTraceTracedReference(visitor.rawAddress.toString(), reference.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMemberConstruct(member: MutPtr, obj: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcMemberConstruct(member.rawAddress.toString(), obj.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMemberDestruct(member: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcMemberDestruct(member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMemberGet(member: ConstPtr): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcMemberGet(member.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcMemberAssign(member: MutPtr, other: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcMemberAssign(member.rawAddress.toString(), other.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakMemberConstruct(member: MutPtr, obj: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcWeakMemberConstruct(member.rawAddress.toString(), obj.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakMemberDestruct(member: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcWeakMemberDestruct(member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakMemberGet(member: ConstPtr): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcWeakMemberGet(member.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcWeakMemberAssign(member: MutPtr, other: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcWeakMemberAssign(member.rawAddress.toString(), other.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcPersistentConstruct(obj: MutPtr): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcPersistentConstruct(obj.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcPersistentDestruct(thisRef: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcPersistentDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcPersistentAssign(thisRef.rawAddress.toString(), ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcPersistentGet(thisRef: ConstPtr): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcPersistentGet(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcWeakPersistentConstruct(obj: MutPtr): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcWeakPersistentConstruct(obj.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcWeakPersistentDestruct(thisRef: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcWeakPersistentDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    if (cppgcNapiAvailable) {
        wasmV8CppgcCppgcWeakPersistentAssign(thisRef.rawAddress.toString(), ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakPersistentGet(thisRef: ConstPtr): MutPtr =
    if (cppgcNapiAvailable) MutPtr(wasmV8CppgcCppgcWeakPersistentGet(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
