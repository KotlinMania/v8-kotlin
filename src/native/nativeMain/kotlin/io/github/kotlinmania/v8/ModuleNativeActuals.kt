@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.cinterop.v8ModuleV8LocationGetColumnNumber
import io.github.kotlinmania.v8.cinterop.v8ModuleV8LocationGetLineNumber
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleCreateSyntheticModule
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleEvaluate
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleGetException
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleGetIdentityHash
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleGetModuleNamespace
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleGetModuleRequests
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleGetStalledTopLevelAwaitMessage
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleGetUnboundModuleScript
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleIsGraphAsync
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleIsSourceTextModule
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleIsSyntheticModule
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleRequestGetImportAttributes
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleRequestGetSourceOffset
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleRequestGetSpecifier
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleScriptId
import io.github.kotlinmania.v8.cinterop.v8ModuleV8ModuleSourceOffsetToLocation
import io.github.kotlinmania.v8.support.MaybeBool
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun v8ModuleGetStatus(thisRef: ConstPtr): ModuleStatus =
    null as ModuleStatus

public actual fun v8ModuleGetException(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleGetException(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleGetModuleRequests(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleGetModuleRequests(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleSourceOffsetToLocation(thisRef: ConstPtr, offset: Int, out: MutPtr) {
    v8ModuleV8ModuleSourceOffsetToLocation(thisRef.rawAddress.toCPointer<ByteVar>(), offset, out.rawAddress.toCPointer<ByteVar>())
}

public actual fun v8ModuleGetModuleNamespace(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleGetModuleNamespace(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleGetIdentityHash(thisRef: ConstPtr): Int =
    v8ModuleV8ModuleGetIdentityHash(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleScriptId(thisRef: ConstPtr): Int =
    v8ModuleV8ModuleScriptId(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleInstantiateModule(thisRef: ConstPtr, context: ConstPtr, cb: ResolveModuleCallback, sourceCallback: ResolveSourceCallback?): MaybeBool =
    null as MaybeBool

public actual fun v8ModuleEvaluate(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleEvaluate(thisRef.rawAddress.toCPointer<ByteVar>(), context.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleIsGraphAsync(thisRef: ConstPtr): Boolean =
    v8ModuleV8ModuleIsGraphAsync(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleIsSourceTextModule(thisRef: ConstPtr): Boolean =
    v8ModuleV8ModuleIsSourceTextModule(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleIsSyntheticModule(thisRef: ConstPtr): Boolean =
    v8ModuleV8ModuleIsSyntheticModule(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleCreateSyntheticModule(isolate: ConstPtr, moduleName: ConstPtr, exportNamesLen: ULong, exportNamesRaw: ConstPtr, evaluationSteps: SyntheticModuleEvaluationSteps): ConstPtr =
    ConstPtr(v8ModuleV8ModuleCreateSyntheticModule(isolate.rawAddress.toCPointer<ByteVar>(), moduleName.rawAddress.toCPointer<ByteVar>(), exportNamesLen, exportNamesRaw.rawAddress.toCPointer<ByteVar>(), 0L.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleSetSyntheticModuleExport(thisRef: ConstPtr, isolate: ConstPtr, exportName: ConstPtr, exportValue: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ModuleGetUnboundModuleScript(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleGetUnboundModuleScript(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8LocationGetLineNumber(thisRef: ConstPtr): Int =
    v8ModuleV8LocationGetLineNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8LocationGetColumnNumber(thisRef: ConstPtr): Int =
    v8ModuleV8LocationGetColumnNumber(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleRequestGetSpecifier(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleRequestGetSpecifier(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleRequestGetPhase(thisRef: ConstPtr): ModuleImportPhase =
    null as ModuleImportPhase

public actual fun v8ModuleRequestGetSourceOffset(thisRef: ConstPtr): Int =
    v8ModuleV8ModuleRequestGetSourceOffset(thisRef.rawAddress.toCPointer<ByteVar>())

public actual fun v8ModuleRequestGetImportAttributes(thisRef: ConstPtr): ConstPtr =
    ConstPtr(v8ModuleV8ModuleRequestGetImportAttributes(thisRef.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun v8ModuleGetStalledTopLevelAwaitMessage(thisRef: ConstPtr, isolate: ConstPtr, outVec: MutPtr, vecLen: ULong): ULong =
    v8ModuleV8ModuleGetStalledTopLevelAwaitMessage(thisRef.rawAddress.toCPointer<ByteVar>(), isolate.rawAddress.toCPointer<ByteVar>(), outVec.rawAddress.toCPointer<ByteVar>(), vecLen)
