@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.cppgc

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private val cppgcNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun cppgcInitializeProcess(platform: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcInitializeProcess(platform.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcShutdownProcess() {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcShutdownProcess()
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8CppHeapCreate(platform: MutPtr, markingSupport: MarkingType, sweepingSupport: SweepingType): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcV8CppHeapCreate(platform.rawAddress.toString(), markingSupport.toInt(), sweepingSupport.toInt()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8CppHeapTerminate(heap: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcV8CppHeapTerminate(heap.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8CppHeapDelete(heap: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcV8CppHeapDelete(heap.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMakeGarbageCollectable(heap: MutPtr, size: ULong, alignment: ULong): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcMakeGarbageCollectable(heap.rawAddress.toString(), size.toLong().toString(), alignment.toLong().toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(heap.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcHeapCollectGarbageForTesting(heap: MutPtr, stackState: EmbedderStackState) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcHeapCollectGarbageForTesting(heap.rawAddress.toString(), stackState.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcVisitorTraceMember(visitor: MutPtr, member: ConstPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcVisitorTraceMember(visitor.rawAddress.toString(), member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcVisitorTraceWeakMember(visitor: MutPtr, member: ConstPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcVisitorTraceWeakMember(visitor.rawAddress.toString(), member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcVisitorTraceTracedReference(visitor: MutPtr, reference: ConstPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcVisitorTraceTracedReference(visitor.rawAddress.toString(), reference.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMemberConstruct(member: MutPtr, obj: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcMemberConstruct(member.rawAddress.toString(), obj.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMemberDestruct(member: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcMemberDestruct(member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcMemberGet(member: ConstPtr): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcMemberGet(member.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcMemberAssign(member: MutPtr, other: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcMemberAssign(member.rawAddress.toString(), other.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakMemberConstruct(member: MutPtr, obj: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcWeakMemberConstruct(member.rawAddress.toString(), obj.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakMemberDestruct(member: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcWeakMemberDestruct(member.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakMemberGet(member: ConstPtr): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcWeakMemberGet(member.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcWeakMemberAssign(member: MutPtr, other: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcWeakMemberAssign(member.rawAddress.toString(), other.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcPersistentConstruct(obj: MutPtr): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcPersistentConstruct(obj.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcPersistentDestruct(thisRef: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcPersistentDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcPersistentAssign(thisRef.rawAddress.toString(), ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcPersistentGet(thisRef: ConstPtr): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcPersistentGet(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcWeakPersistentConstruct(obj: MutPtr): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcWeakPersistentConstruct(obj.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun cppgcWeakPersistentDestruct(thisRef: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcWeakPersistentDestruct(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    if (cppgcNapiAddon != null) {
        cppgcNapiAddon.v8CppgcCppgcWeakPersistentAssign(thisRef.rawAddress.toString(), ptr.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun cppgcWeakPersistentGet(thisRef: ConstPtr): MutPtr =
    if (cppgcNapiAddon != null) MutPtr((cppgcNapiAddon.v8CppgcCppgcWeakPersistentGet(thisRef.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")
