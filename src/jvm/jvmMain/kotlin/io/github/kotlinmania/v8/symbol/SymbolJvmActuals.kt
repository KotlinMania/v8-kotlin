@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.symbol

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object SymbolJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "v8_jni.dll"
                "macos" -> "libv8_jni.dylib"
                else -> "libv8_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) continue
            val candidate = java.io.File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val resourcePath = "io/github/kotlinmania/v8/native/$hostPlatform-$hostArch/$libFileName"
        val stream = SymbolJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted = java.nio.file.Files.createTempFile("v8_jni-", suffix).toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
        }
        System.loadLibrary("v8_jni")
    }

    @JvmStatic
    external fun v8SymbolV8SymbolNew(isolate: Long, description: Long): Long

    @JvmStatic
    external fun v8SymbolV8SymbolFor(isolate: Long, description: Long): Long

    @JvmStatic
    external fun v8SymbolV8SymbolForApi(isolate: Long, description: Long): Long

    @JvmStatic
    external fun v8SymbolV8SymbolDescription(thisRef: Long, isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetHasInstanceExternV8SymbolGetHasInstance(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetIteratorExternV8SymbolGetIterator(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetMatchExternV8SymbolGetMatch(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetReplaceExternV8SymbolGetReplace(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetSearchExternV8SymbolGetSearch(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetSplitExternV8SymbolGetSplit(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetToStringTagExternV8SymbolGetToStringTag(isolate: Long): Long

    @JvmStatic
    external fun v8SymbolGetUnscopablesExternV8SymbolGetUnscopables(isolate: Long): Long
}

public actual fun v8SymbolNew(isolate: MutPtr, description: ConstPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolV8SymbolNew(isolate.rawAddress, description.rawAddress))

public actual fun v8SymbolFor(isolate: MutPtr, description: ConstPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolV8SymbolFor(isolate.rawAddress, description.rawAddress))

public actual fun v8SymbolForApi(isolate: MutPtr, description: ConstPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolV8SymbolForApi(isolate.rawAddress, description.rawAddress))

public actual fun v8SymbolDescription(thisRef: ConstPtr, isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolV8SymbolDescription(thisRef.rawAddress, isolate.rawAddress))

internal actual fun getAsyncIteratorExternV8SymbolGetAsyncIterator(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetAsyncIteratorExternV8SymbolGetAsyncIterator(isolate.rawAddress))

internal actual fun getHasInstanceExternV8SymbolGetHasInstance(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetHasInstanceExternV8SymbolGetHasInstance(isolate.rawAddress))

internal actual fun getIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetIsConcatSpreadableExternV8SymbolGetIsConcatSpreadable(isolate.rawAddress))

internal actual fun getIteratorExternV8SymbolGetIterator(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetIteratorExternV8SymbolGetIterator(isolate.rawAddress))

internal actual fun getMatchExternV8SymbolGetMatch(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetMatchExternV8SymbolGetMatch(isolate.rawAddress))

internal actual fun getReplaceExternV8SymbolGetReplace(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetReplaceExternV8SymbolGetReplace(isolate.rawAddress))

internal actual fun getSearchExternV8SymbolGetSearch(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetSearchExternV8SymbolGetSearch(isolate.rawAddress))

internal actual fun getSplitExternV8SymbolGetSplit(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetSplitExternV8SymbolGetSplit(isolate.rawAddress))

internal actual fun getToPrimitiveExternV8SymbolGetToPrimitive(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetToPrimitiveExternV8SymbolGetToPrimitive(isolate.rawAddress))

internal actual fun getToStringTagExternV8SymbolGetToStringTag(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetToStringTagExternV8SymbolGetToStringTag(isolate.rawAddress))

internal actual fun getUnscopablesExternV8SymbolGetUnscopables(isolate: MutPtr): ConstPtr =
    ConstPtr(SymbolJniBridge.v8SymbolGetUnscopablesExternV8SymbolGetUnscopables(isolate.rawAddress))
