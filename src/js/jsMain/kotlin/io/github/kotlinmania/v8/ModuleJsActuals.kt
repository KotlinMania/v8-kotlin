@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

private val moduleNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_v8 !== 'undefined') return globalThis.__km_napi_v8; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/v8-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['v8_native.node', 'build/node-ffi/v8_native.node', 'build/node-ffi/release/v8_native.node', 'build/node-ffi/debug/v8_native.node', 'src/js/node-v8/build/Release/v8_native.node', 'src/js/node-v8/build/Debug/v8_native.node', 'src/js/node-v8/dist/build/Release/v8_native.node', 'src/js/node-v8/dist/build/Debug/v8_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_v8 = null; return null; })()")

public actual fun v8ModuleGetStatus(thisRef: ConstPtr): ModuleStatus =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetException(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleGetException(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetModuleRequests(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleGetModuleRequests(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleSourceOffsetToLocation(thisRef: ConstPtr, offset: Int, out: MutPtr) {
    if (moduleNapiAddon != null) {
        moduleNapiAddon.v8ModuleV8ModuleSourceOffsetToLocation(thisRef.rawAddress.toString(), offset, out.rawAddress.toString())
    } else {
        throw UnsupportedOperationException("Native FFI addon is not available")
    }
}

public actual fun v8ModuleGetModuleNamespace(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleGetModuleNamespace(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetIdentityHash(thisRef: ConstPtr): Int =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleGetIdentityHash(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleScriptId(thisRef: ConstPtr): Int =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleScriptId(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleInstantiateModule(thisRef: ConstPtr, context: ConstPtr, cb: ResolveModuleCallback, sourceCallback: ResolveSourceCallback?): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleEvaluate(thisRef: ConstPtr, context: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleEvaluate(thisRef.rawAddress.toString(), context.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleIsGraphAsync(thisRef: ConstPtr): Boolean =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleIsGraphAsync(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleIsSourceTextModule(thisRef: ConstPtr): Boolean =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleIsSourceTextModule(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleIsSyntheticModule(thisRef: ConstPtr): Boolean =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleIsSyntheticModule(thisRef.rawAddress.toString()) as Boolean) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleCreateSyntheticModule(isolate: ConstPtr, moduleName: ConstPtr, exportNamesLen: ULong, exportNamesRaw: ConstPtr, evaluationSteps: SyntheticModuleEvaluationSteps): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleCreateSyntheticModule(isolate.rawAddress.toString(), moduleName.rawAddress.toString(), exportNamesLen.toLong().toString(), exportNamesRaw.rawAddress.toString(), 0L.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleSetSyntheticModuleExport(thisRef: ConstPtr, isolate: ConstPtr, exportName: ConstPtr, exportValue: ConstPtr): MaybeBool =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetUnboundModuleScript(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleGetUnboundModuleScript(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8LocationGetLineNumber(thisRef: ConstPtr): Int =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8LocationGetLineNumber(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8LocationGetColumnNumber(thisRef: ConstPtr): Int =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8LocationGetColumnNumber(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetSpecifier(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleRequestGetSpecifier(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetPhase(thisRef: ConstPtr): ModuleImportPhase =
    throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetSourceOffset(thisRef: ConstPtr): Int =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleRequestGetSourceOffset(thisRef.rawAddress.toString()) as Int) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleRequestGetImportAttributes(thisRef: ConstPtr): ConstPtr =
    if (moduleNapiAddon != null) ConstPtr((moduleNapiAddon.v8ModuleV8ModuleRequestGetImportAttributes(thisRef.rawAddress.toString()) as kotlin.String).toLong()) else throw UnsupportedOperationException("Native FFI addon is not available")

public actual fun v8ModuleGetStalledTopLevelAwaitMessage(thisRef: ConstPtr, isolate: ConstPtr, outVec: MutPtr, vecLen: ULong): ULong =
    if (moduleNapiAddon != null) (moduleNapiAddon.v8ModuleV8ModuleGetStalledTopLevelAwaitMessage(thisRef.rawAddress.toString(), isolate.rawAddress.toString(), outVec.rawAddress.toString(), vecLen.toLong().toString()) as kotlin.String).toULong() else throw UnsupportedOperationException("Native FFI addon is not available")
