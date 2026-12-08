@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8.isolate

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.GCType
import io.github.kotlinmania.v8.support.SizeT

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initIsolateNapiAddon(): Boolean

private val isolateNapiAvailable: Boolean = initIsolateNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateNew(p0)")
private external fun wasmV8IsolateV8IsolateNew(p0: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateDispose(p0)")
private external fun wasmV8IsolateV8IsolateDispose(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateGetNumberOfDataSlots(p0)")
private external fun wasmV8IsolateV8IsolateGetNumberOfDataSlots(p0: String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateGetData(p0, p1)")
private external fun wasmV8IsolateV8IsolateGetData(p0: String, p1: Int): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetData(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateSetData(p0: String, p1: Int, p2: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateEnter(p0)")
private external fun wasmV8IsolateV8IsolateEnter(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateExit(p0)")
private external fun wasmV8IsolateV8IsolateExit(p0: String)

@JsFun("() => globalThis.__km_napi_v8.v8IsolateV8IsolateGetCurrent()")
private external fun wasmV8IsolateV8IsolateGetCurrent(): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateMemoryPressureNotification(p0, p1)")
private external fun wasmV8IsolateV8IsolateMemoryPressureNotification(p0: String, p1: Int)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateClearKeptObjects(p0)")
private external fun wasmV8IsolateV8IsolateClearKeptObjects(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateLowMemoryNotification(p0)")
private external fun wasmV8IsolateV8IsolateLowMemoryNotification(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateGetHeapStatistics(p0, p1)")
private external fun wasmV8IsolateV8IsolateGetHeapStatistics(p0: String, p1: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(p0: String, p1: Boolean, p2: Int)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateAddMessageListener(p0, p1)")
private external fun wasmV8IsolateV8IsolateAddMessageListener(p0: String, p1: String): Boolean

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateRemoveGcprologueCallback(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateRemoveGcprologueCallback(p0: String, p1: String, p2: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateRemoveGcepilogueCallback(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateRemoveGcepilogueCallback(p0: String, p1: String, p2: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateNumberOfHeapSpaces(p0)")
private external fun wasmV8IsolateV8IsolateNumberOfHeapSpaces(p0: String): String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateGetHeapSpaceStatistics(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateGetHeapSpaceStatistics(p0: String, p1: String, p2: String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(p0, p1)")
private external fun wasmV8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(p0: String, p1: String): Boolean

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateAddNearHeapLimitCallback(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateAddNearHeapLimitCallback(p0: String, p1: String, p2: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateRemoveNearHeapLimitCallback(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateRemoveNearHeapLimitCallback(p0: String, p1: String, p2: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetOomerrorHandler(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetOomerrorHandler(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(p0, p1)")
private external fun wasmV8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(p0: String, p1: String): String

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateGetCppHeap(p0)")
private external fun wasmV8IsolateV8IsolateGetCppHeap(p0: String): String

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetPrepareStackTraceCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetPrepareStackTraceCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetPromiseHook(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetPromiseHook(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetPromiseRejectCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetPromiseRejectCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetUseCounterCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetUseCounterCallback(p0: String, p1: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8IsolateRequestInterrupt(p0, p1, p2)")
private external fun wasmV8IsolateV8IsolateRequestInterrupt(p0: String, p1: String, p2: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateTerminateExecution(p0)")
private external fun wasmV8IsolateV8IsolateTerminateExecution(p0: String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateIsExecutionTerminating(p0)")
private external fun wasmV8IsolateV8IsolateIsExecutionTerminating(p0: String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateCancelTerminateExecution(p0)")
private external fun wasmV8IsolateV8IsolateCancelTerminateExecution(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetMicrotasksPolicy(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetMicrotasksPolicy(p0: String, p1: Int)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolatePerformMicrotaskCheckpoint(p0)")
private external fun wasmV8IsolateV8IsolatePerformMicrotaskCheckpoint(p0: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateEnqueueMicrotask(p0, p1)")
private external fun wasmV8IsolateV8IsolateEnqueueMicrotask(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetAllowAtomicsWait(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetAllowAtomicsWait(p0: String, p1: Boolean)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateSetWasmStreamingCallback(p0, p1)")
private external fun wasmV8IsolateV8IsolateSetWasmStreamingCallback(p0: String, p1: String)

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateDateTimeConfigurationChangeNotification(p0, p1)")
private external fun wasmV8IsolateV8IsolateDateTimeConfigurationChangeNotification(p0: String, p1: Int)

@JsFun("(p0) => globalThis.__km_napi_v8.v8IsolateV8IsolateHasPendingBackgroundTasks(p0)")
private external fun wasmV8IsolateV8IsolateHasPendingBackgroundTasks(p0: String): Boolean

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8IsolateV8IsolateRequestGarbageCollectionForTesting(p0, p1)")
private external fun wasmV8IsolateV8IsolateRequestGarbageCollectionForTesting(p0: String, p1: String)

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8IsolateV8HeapProfilerTakeHeapSnapshot(p0, p1, p2)")
private external fun wasmV8IsolateV8HeapProfilerTakeHeapSnapshot(p0: String, p1: String, p2: String)

public actual fun v8IsolateNew(params: ConstPtr): MutPtr =
    if (isolateNapiAvailable) MutPtr(wasmV8IsolateV8IsolateNew(params.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateDispose(thisRef: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateDispose(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetNumberOfDataSlots(thisRef: ConstPtr): UInt =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateGetNumberOfDataSlots(thisRef.rawAddress.toString()).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetData(isolate: ConstPtr, slot: UInt): MutPtr =
    if (isolateNapiAvailable) MutPtr(wasmV8IsolateV8IsolateGetData(isolate.rawAddress.toString(), slot.toInt()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateSetData(isolate: ConstPtr, slot: UInt, data: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetData(isolate.rawAddress.toString(), slot.toInt(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateEnter(thisRef: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateEnter(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateExit(thisRef: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateExit(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetCurrent(): MutPtr =
    if (isolateNapiAvailable) MutPtr(wasmV8IsolateV8IsolateGetCurrent().toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateMemoryPressureNotification(thisRef: MutPtr, level: UByte) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateMemoryPressureNotification(thisRef.rawAddress.toString(), level.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateClearKeptObjects(isolate: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateClearKeptObjects(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateLowMemoryNotification(isolate: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateLowMemoryNotification(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetHeapStatistics(thisRef: MutPtr, s: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateGetHeapStatistics(thisRef.rawAddress.toString(), s.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: MutPtr, capture: Boolean, frameLimit: Int) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef.rawAddress.toString(), capture, frameLimit)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateAddMessageListener(isolate: MutPtr, callback: MessageCallback): Boolean =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateAddMessageListener(isolate.rawAddress.toString(), 0L.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateAddMessageListenerWithErrorLevel(isolate: MutPtr, callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateAddGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8IsolateRemoveGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateRemoveGcprologueCallback(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateAddGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8IsolateRemoveGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateRemoveGcepilogueCallback(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateNumberOfHeapSpaces(isolate: MutPtr): SizeT =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateNumberOfHeapSpaces(isolate.rawAddress.toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetHeapSpaceStatistics(isolate: MutPtr, spaceStatistics: MutPtr, index: SizeT): Boolean =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateGetHeapSpaceStatistics(isolate.rawAddress.toString(), spaceStatistics.rawAddress.toString(), index.toLong().toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetHeapCodeAndMetadataStatistics(isolate: MutPtr, codeStatistics: MutPtr): Boolean =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(isolate.rawAddress.toString(), codeStatistics.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateAddNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, data: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateAddNearHeapLimitCallback(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateRemoveNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, heapLimit: ULong) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateRemoveNearHeapLimitCallback(isolate.rawAddress.toString(), 0L.toString(), heapLimit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetOomerrorHandler(isolate: MutPtr, callback: OomErrorCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetOomerrorHandler(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: MutPtr, changeInBytes: Long): Long =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(isolate.rawAddress.toString(), changeInBytes.toString()).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCppHeap(isolate: MutPtr): MutPtr =
    if (isolateNapiAvailable) MutPtr(wasmV8IsolateV8IsolateGetCppHeap(isolate.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateSetPrepareStackTraceCallback(isolate: MutPtr, callback: PrepareStackTraceCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetPrepareStackTraceCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetPromiseHook(isolate: MutPtr, hook: PromiseHook) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetPromiseHook(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetPromiseRejectCallback(isolate: MutPtr, callback: PromiseRejectCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetPromiseRejectCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetWasmAsyncResolvePromiseCallback(isolate: MutPtr, callback: WasmAsyncResolvePromiseCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetAllowWasmCodeGenerationCallback(isolate: MutPtr, callback: AllowWasmCodeGenerationCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostInitializeImportMetaObjectCallback(isolate: MutPtr, callback: HostInitializeImportMetaObjectCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostImportModuleDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleDynamicallyCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleWithPhaseDynamicallyCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostCreateShadowRealmContextCallback(isolate: MutPtr, callback: V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetUseCounterCallback(isolate: MutPtr, callback: UseCounterCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetUseCounterCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateRequestInterrupt(isolate: ConstPtr, callback: InterruptCallback, data: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateRequestInterrupt(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateTerminateExecution(isolate: ConstPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateTerminateExecution(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateIsExecutionTerminating(isolate: ConstPtr): Boolean =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateIsExecutionTerminating(isolate.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateCancelTerminateExecution(isolate: ConstPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateCancelTerminateExecution(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetMicrotasksPolicy(isolate: ConstPtr): MicrotasksPolicy =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateSetMicrotasksPolicy(isolate: MutPtr, policy: MicrotasksPolicy) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetMicrotasksPolicy(isolate.rawAddress.toString(), policy.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolatePerformMicrotaskCheckpoint(isolate: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolatePerformMicrotaskCheckpoint(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateEnqueueMicrotask(isolate: MutPtr, function: ConstPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateEnqueueMicrotask(isolate.rawAddress.toString(), function.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetAllowAtomicsWait(isolate: MutPtr, allow: Boolean) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetAllowAtomicsWait(isolate.rawAddress.toString(), allow)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetWasmStreamingCallback(isolate: MutPtr, callback: V8IsolateSetWasmStreamingCallbackCallbackCallback) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateSetWasmStreamingCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateDateTimeConfigurationChangeNotification(isolate: MutPtr, timeZoneDetection: TimeZoneDetection) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateDateTimeConfigurationChangeNotification(isolate.rawAddress.toString(), timeZoneDetection.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateHasPendingBackgroundTasks(isolate: ConstPtr): Boolean =
    if (isolateNapiAvailable) wasmV8IsolateV8IsolateHasPendingBackgroundTasks(isolate.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateRequestGarbageCollectionForTesting(isolate: MutPtr, type: ULong) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8IsolateRequestGarbageCollectionForTesting(isolate.rawAddress.toString(), type.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8HeapProfilerTakeHeapSnapshot(isolate: MutPtr, callback: V8HeapProfilerTakeHeapSnapshotCallbackCallback, arg: MutPtr) {
    if (isolateNapiAvailable) {
        wasmV8IsolateV8HeapProfilerTakeHeapSnapshot(isolate.rawAddress.toString(), 0L.toString(), arg.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
