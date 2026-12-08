@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.isolate

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.GCType
import io.github.kotlinmania.v8.support.SizeT

private val isolateNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8IsolateNew(params: ConstPtr): MutPtr =
    if (isolateNapiAddon != null) MutPtr((isolateNapiAddon.v8IsolateV8IsolateNew(params.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateDispose(thisRef: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateDispose(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetNumberOfDataSlots(thisRef: ConstPtr): UInt =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateGetNumberOfDataSlots(thisRef.rawAddress.toString()) as Int).toUInt() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetData(isolate: ConstPtr, slot: UInt): MutPtr =
    if (isolateNapiAddon != null) MutPtr((isolateNapiAddon.v8IsolateV8IsolateGetData(isolate.rawAddress.toString(), slot.toInt()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateSetData(isolate: ConstPtr, slot: UInt, data: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetData(isolate.rawAddress.toString(), slot.toInt(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateEnter(thisRef: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateEnter(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateExit(thisRef: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateExit(thisRef.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetCurrent(): MutPtr =
    if (isolateNapiAddon != null) MutPtr((isolateNapiAddon.v8IsolateV8IsolateGetCurrent() as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateMemoryPressureNotification(thisRef: MutPtr, level: UByte) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateMemoryPressureNotification(thisRef.rawAddress.toString(), level.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateClearKeptObjects(isolate: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateClearKeptObjects(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateLowMemoryNotification(isolate: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateLowMemoryNotification(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetHeapStatistics(thisRef: MutPtr, s: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateGetHeapStatistics(thisRef.rawAddress.toString(), s.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef: MutPtr, capture: Boolean, frameLimit: Int) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetCaptureStackTraceForUncaughtExceptions(thisRef.rawAddress.toString(), capture, frameLimit)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateAddMessageListener(isolate: MutPtr, callback: MessageCallback): Boolean =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateAddMessageListener(isolate.rawAddress.toString(), 0L.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateAddMessageListenerWithErrorLevel(isolate: MutPtr, callback: MessageCallback, messageLevels: MessageErrorLevel): Boolean =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateAddGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8IsolateRemoveGcprologueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateRemoveGcprologueCallback(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateAddGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr, gcTypeFilter: GCType) {
    throw UnsupportedOperationException("Native FFI addon is not available")
}

public actual fun v8IsolateRemoveGcepilogueCallback(isolate: MutPtr, callback: GcCallbackWithData, data: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateRemoveGcepilogueCallback(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateNumberOfHeapSpaces(isolate: MutPtr): SizeT =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateNumberOfHeapSpaces(isolate.rawAddress.toString()) as String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetHeapSpaceStatistics(isolate: MutPtr, spaceStatistics: MutPtr, index: SizeT): Boolean =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateGetHeapSpaceStatistics(isolate.rawAddress.toString(), spaceStatistics.rawAddress.toString(), index.toLong().toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetHeapCodeAndMetadataStatistics(isolate: MutPtr, codeStatistics: MutPtr): Boolean =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateGetHeapCodeAndMetadataStatistics(isolate.rawAddress.toString(), codeStatistics.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateAddNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, data: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateAddNearHeapLimitCallback(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateRemoveNearHeapLimitCallback(isolate: MutPtr, callback: NearHeapLimitCallback, heapLimit: ULong) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateRemoveNearHeapLimitCallback(isolate.rawAddress.toString(), 0L.toString(), heapLimit.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetOomerrorHandler(isolate: MutPtr, callback: OomErrorCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetOomerrorHandler(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateAdjustAmountOfExternalAllocatedMemory(isolate: MutPtr, changeInBytes: Long): Long =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateAdjustAmountOfExternalAllocatedMemory(isolate.rawAddress.toString(), changeInBytes.toString()) as String).toLong() else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateGetCppHeap(isolate: MutPtr): MutPtr =
    if (isolateNapiAddon != null) MutPtr((isolateNapiAddon.v8IsolateV8IsolateGetCppHeap(isolate.rawAddress.toString()) as String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateSetPrepareStackTraceCallback(isolate: MutPtr, callback: PrepareStackTraceCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetPrepareStackTraceCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetPromiseHook(isolate: MutPtr, hook: PromiseHook) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetPromiseHook(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetPromiseRejectCallback(isolate: MutPtr, callback: PromiseRejectCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetPromiseRejectCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetWasmAsyncResolvePromiseCallback(isolate: MutPtr, callback: WasmAsyncResolvePromiseCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetWasmAsyncResolvePromiseCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetAllowWasmCodeGenerationCallback(isolate: MutPtr, callback: AllowWasmCodeGenerationCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetAllowWasmCodeGenerationCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostInitializeImportMetaObjectCallback(isolate: MutPtr, callback: HostInitializeImportMetaObjectCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetHostInitializeImportMetaObjectCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostImportModuleDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleDynamicallyCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetHostImportModuleDynamicallyCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate: MutPtr, callback: RawHostImportModuleWithPhaseDynamicallyCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetHostImportModuleWithPhaseDynamicallyCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetHostCreateShadowRealmContextCallback(isolate: MutPtr, callback: V8IsolateSetHostCreateShadowRealmContextCallbackCallbackCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetHostCreateShadowRealmContextCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetUseCounterCallback(isolate: MutPtr, callback: UseCounterCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetUseCounterCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateRequestInterrupt(isolate: ConstPtr, callback: InterruptCallback, data: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateRequestInterrupt(isolate.rawAddress.toString(), 0L.toString(), data.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateTerminateExecution(isolate: ConstPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateTerminateExecution(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateIsExecutionTerminating(isolate: ConstPtr): Boolean =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateIsExecutionTerminating(isolate.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateCancelTerminateExecution(isolate: ConstPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateCancelTerminateExecution(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateGetMicrotasksPolicy(isolate: ConstPtr): MicrotasksPolicy =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateSetMicrotasksPolicy(isolate: MutPtr, policy: MicrotasksPolicy) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetMicrotasksPolicy(isolate.rawAddress.toString(), policy.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolatePerformMicrotaskCheckpoint(isolate: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolatePerformMicrotaskCheckpoint(isolate.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateEnqueueMicrotask(isolate: MutPtr, function: ConstPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateEnqueueMicrotask(isolate.rawAddress.toString(), function.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetAllowAtomicsWait(isolate: MutPtr, allow: Boolean) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetAllowAtomicsWait(isolate.rawAddress.toString(), allow)
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateSetWasmStreamingCallback(isolate: MutPtr, callback: V8IsolateSetWasmStreamingCallbackCallbackCallback) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateSetWasmStreamingCallback(isolate.rawAddress.toString(), 0L.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateDateTimeConfigurationChangeNotification(isolate: MutPtr, timeZoneDetection: TimeZoneDetection) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateDateTimeConfigurationChangeNotification(isolate.rawAddress.toString(), timeZoneDetection.toInt())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8IsolateHasPendingBackgroundTasks(isolate: ConstPtr): Boolean =
    if (isolateNapiAddon != null) (isolateNapiAddon.v8IsolateV8IsolateHasPendingBackgroundTasks(isolate.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8IsolateRequestGarbageCollectionForTesting(isolate: MutPtr, type: ULong) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8IsolateRequestGarbageCollectionForTesting(isolate.rawAddress.toString(), type.toLong().toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8HeapProfilerTakeHeapSnapshot(isolate: MutPtr, callback: V8HeapProfilerTakeHeapSnapshotCallbackCallback, arg: MutPtr) {
    if (isolateNapiAddon != null) {
        isolateNapiAddon.v8IsolateV8HeapProfilerTakeHeapSnapshot(isolate.rawAddress.toString(), 0L.toString(), arg.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}
