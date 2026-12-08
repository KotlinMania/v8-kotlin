@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

// The host must provide the C companion wrapper exports in import module v8.
public actual fun v8ModuleGetStatus(thisRef: ConstPtr): ModuleStatus =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetStatus")

public actual fun v8ModuleGetException(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetException")

public actual fun v8ModuleGetModuleRequests(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetModuleRequests")

public actual fun v8ModuleSourceOffsetToLocation(thisRef: ConstPtr, offset: Int, out: MutPtr) {
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleSourceOffsetToLocation")
}

public actual fun v8ModuleGetModuleNamespace(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetModuleNamespace")

public actual fun v8ModuleGetIdentityHash(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetIdentityHash")

public actual fun v8ModuleScriptId(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleScriptId")

public actual fun v8ModuleInstantiateModule(thisRef: ConstPtr, context: ConstPtr, cb: ResolveModuleCallback, sourceCallback: ResolveSourceCallback?): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleInstantiateModule")

public actual fun v8ModuleEvaluate(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleEvaluate")

public actual fun v8ModuleIsGraphAsync(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleIsGraphAsync")

public actual fun v8ModuleIsSourceTextModule(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleIsSourceTextModule")

public actual fun v8ModuleIsSyntheticModule(thisRef: ConstPtr): Boolean =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleIsSyntheticModule")

public actual fun v8ModuleCreateSyntheticModule(isolate: ConstPtr, moduleName: ConstPtr, exportNamesLen: ULong, exportNamesRaw: ConstPtr, evaluationSteps: SyntheticModuleEvaluationSteps): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleCreateSyntheticModule")

public actual fun v8ModuleSetSyntheticModuleExport(thisRef: ConstPtr, isolate: ConstPtr, exportName: ConstPtr, exportValue: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleSetSyntheticModuleExport")

public actual fun v8ModuleGetUnboundModuleScript(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetUnboundModuleScript")

public actual fun v8LocationGetLineNumber(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8LocationGetLineNumber")

public actual fun v8LocationGetColumnNumber(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8LocationGetColumnNumber")

public actual fun v8ModuleRequestGetSpecifier(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleRequestGetSpecifier")

public actual fun v8ModuleRequestGetPhase(thisRef: ConstPtr): ModuleImportPhase =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleRequestGetPhase")

public actual fun v8ModuleRequestGetSourceOffset(thisRef: ConstPtr): Int =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleRequestGetSourceOffset")

public actual fun v8ModuleRequestGetImportAttributes(thisRef: ConstPtr): ConstPtr =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleRequestGetImportAttributes")

public actual fun v8ModuleGetStalledTopLevelAwaitMessage(thisRef: ConstPtr, isolate: ConstPtr, outVec: MutPtr, vecLen: ULong): ULong =
    throw UnsupportedOperationException("WasmWasi FFI requires a host memory/callback/aggregate or variadic ABI adapter for v8ModuleV8ModuleGetStalledTopLevelAwaitMessage")
