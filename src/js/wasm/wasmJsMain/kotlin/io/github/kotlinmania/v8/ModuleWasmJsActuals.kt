@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

@JsFun("() => { if (typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8 !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_v8 = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_v8 = null; return false; } try { globalThis.__km_napi_v8 = req('@kotlinmania/v8-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_v8 = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_v8 = null; return false; }")
private external fun initModuleNapiAddon(): Boolean

private val moduleNapiAvailable: Boolean = initModuleNapiAddon()

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleGetException(p0)")
private external fun wasmV8ModuleV8ModuleGetException(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleGetModuleRequests(p0)")
private external fun wasmV8ModuleV8ModuleGetModuleRequests(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2) => globalThis.__km_napi_v8.v8ModuleV8ModuleSourceOffsetToLocation(p0, p1, p2)")
private external fun wasmV8ModuleV8ModuleSourceOffsetToLocation(p0: kotlin.String, p1: Int, p2: kotlin.String)

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleGetModuleNamespace(p0)")
private external fun wasmV8ModuleV8ModuleGetModuleNamespace(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleGetIdentityHash(p0)")
private external fun wasmV8ModuleV8ModuleGetIdentityHash(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleScriptId(p0)")
private external fun wasmV8ModuleV8ModuleScriptId(p0: kotlin.String): Int

@JsFun("(p0, p1) => globalThis.__km_napi_v8.v8ModuleV8ModuleEvaluate(p0, p1)")
private external fun wasmV8ModuleV8ModuleEvaluate(p0: kotlin.String, p1: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleIsGraphAsync(p0)")
private external fun wasmV8ModuleV8ModuleIsGraphAsync(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleIsSourceTextModule(p0)")
private external fun wasmV8ModuleV8ModuleIsSourceTextModule(p0: kotlin.String): Boolean

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleIsSyntheticModule(p0)")
private external fun wasmV8ModuleV8ModuleIsSyntheticModule(p0: kotlin.String): Boolean

@JsFun("(p0, p1, p2, p3, p4) => globalThis.__km_napi_v8.v8ModuleV8ModuleCreateSyntheticModule(p0, p1, p2, p3, p4)")
private external fun wasmV8ModuleV8ModuleCreateSyntheticModule(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String, p4: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleGetUnboundModuleScript(p0)")
private external fun wasmV8ModuleV8ModuleGetUnboundModuleScript(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8LocationGetLineNumber(p0)")
private external fun wasmV8ModuleV8LocationGetLineNumber(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8LocationGetColumnNumber(p0)")
private external fun wasmV8ModuleV8LocationGetColumnNumber(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleRequestGetSpecifier(p0)")
private external fun wasmV8ModuleV8ModuleRequestGetSpecifier(p0: kotlin.String): kotlin.String

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleRequestGetSourceOffset(p0)")
private external fun wasmV8ModuleV8ModuleRequestGetSourceOffset(p0: kotlin.String): Int

@JsFun("(p0) => globalThis.__km_napi_v8.v8ModuleV8ModuleRequestGetImportAttributes(p0)")
private external fun wasmV8ModuleV8ModuleRequestGetImportAttributes(p0: kotlin.String): kotlin.String

@JsFun("(p0, p1, p2, p3) => globalThis.__km_napi_v8.v8ModuleV8ModuleGetStalledTopLevelAwaitMessage(p0, p1, p2, p3)")
private external fun wasmV8ModuleV8ModuleGetStalledTopLevelAwaitMessage(p0: kotlin.String, p1: kotlin.String, p2: kotlin.String, p3: kotlin.String): kotlin.String

public actual fun v8ModuleGetStatus(thisRef: ConstPtr): ModuleStatus =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetException(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleGetException(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetModuleRequests(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleGetModuleRequests(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleSourceOffsetToLocation(thisRef: ConstPtr, offset: Int, out: MutPtr) {
    if (moduleNapiAvailable) {
        wasmV8ModuleV8ModuleSourceOffsetToLocation(thisRef.rawAddress.toString(), offset, out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ModuleGetModuleNamespace(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleGetModuleNamespace(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetIdentityHash(thisRef: ConstPtr): Int =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleGetIdentityHash(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleScriptId(thisRef: ConstPtr): Int =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleScriptId(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleInstantiateModule(thisRef: ConstPtr, context: ConstPtr, cb: ResolveModuleCallback, sourceCallback: ResolveSourceCallback?): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleEvaluate(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleEvaluate(thisRef.rawAddress.toString(), context.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleIsGraphAsync(thisRef: ConstPtr): Boolean =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleIsGraphAsync(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleIsSourceTextModule(thisRef: ConstPtr): Boolean =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleIsSourceTextModule(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleIsSyntheticModule(thisRef: ConstPtr): Boolean =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleIsSyntheticModule(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleCreateSyntheticModule(isolate: ConstPtr, moduleName: ConstPtr, exportNamesLen: ULong, exportNamesRaw: ConstPtr, evaluationSteps: SyntheticModuleEvaluationSteps): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleCreateSyntheticModule(isolate.rawAddress.toString(), moduleName.rawAddress.toString(), exportNamesLen.toLong().toString(), exportNamesRaw.rawAddress.toString(), 0L.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleSetSyntheticModuleExport(thisRef: ConstPtr, isolate: ConstPtr, exportName: ConstPtr, exportValue: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetUnboundModuleScript(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleGetUnboundModuleScript(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8LocationGetLineNumber(thisRef: ConstPtr): Int =
    if (moduleNapiAvailable) wasmV8ModuleV8LocationGetLineNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8LocationGetColumnNumber(thisRef: ConstPtr): Int =
    if (moduleNapiAvailable) wasmV8ModuleV8LocationGetColumnNumber(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetSpecifier(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleRequestGetSpecifier(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetPhase(thisRef: ConstPtr): ModuleImportPhase =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetSourceOffset(thisRef: ConstPtr): Int =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleRequestGetSourceOffset(thisRef.rawAddress.toString()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetImportAttributes(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAvailable) ConstPtr(wasmV8ModuleV8ModuleRequestGetImportAttributes(thisRef.rawAddress.toString()).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetStalledTopLevelAwaitMessage(thisRef: ConstPtr, isolate: ConstPtr, outVec: MutPtr, vecLen: ULong): ULong =
    if (moduleNapiAvailable) wasmV8ModuleV8ModuleGetStalledTopLevelAwaitMessage(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), outVec.rawAddress.toString(), vecLen.toLong().toString()).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")
