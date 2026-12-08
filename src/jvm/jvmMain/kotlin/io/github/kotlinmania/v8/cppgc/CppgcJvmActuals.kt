@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8.cppgc

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

private object CppgcJniBridge {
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
        val stream = CppgcJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8CppgcCppgcInitializeProcess(platform: Long)

    @JvmStatic
    external fun v8CppgcCppgcShutdownProcess()

    @JvmStatic
    external fun v8CppgcV8CppHeapCreate(platform: Long, markingSupport: Byte, sweepingSupport: Byte): Long

    @JvmStatic
    external fun v8CppgcV8CppHeapTerminate(heap: Long)

    @JvmStatic
    external fun v8CppgcV8CppHeapDelete(heap: Long)

    @JvmStatic
    external fun v8CppgcCppgcMakeGarbageCollectable(heap: Long, size: Long, alignment: Long): Long

    @JvmStatic
    external fun v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: Long)

    @JvmStatic
    external fun v8CppgcCppgcHeapCollectGarbageForTesting(heap: Long, stackState: Int)

    @JvmStatic
    external fun v8CppgcCppgcVisitorTraceMember(visitor: Long, member: Long)

    @JvmStatic
    external fun v8CppgcCppgcVisitorTraceWeakMember(visitor: Long, member: Long)

    @JvmStatic
    external fun v8CppgcCppgcVisitorTraceTracedReference(visitor: Long, reference: Long)

    @JvmStatic
    external fun v8CppgcCppgcMemberConstruct(member: Long, obj: Long)

    @JvmStatic
    external fun v8CppgcCppgcMemberDestruct(member: Long)

    @JvmStatic
    external fun v8CppgcCppgcMemberGet(member: Long): Long

    @JvmStatic
    external fun v8CppgcCppgcMemberAssign(member: Long, other: Long)

    @JvmStatic
    external fun v8CppgcCppgcWeakMemberConstruct(member: Long, obj: Long)

    @JvmStatic
    external fun v8CppgcCppgcWeakMemberDestruct(member: Long)

    @JvmStatic
    external fun v8CppgcCppgcWeakMemberGet(member: Long): Long

    @JvmStatic
    external fun v8CppgcCppgcWeakMemberAssign(member: Long, other: Long)

    @JvmStatic
    external fun v8CppgcCppgcPersistentConstruct(obj: Long): Long

    @JvmStatic
    external fun v8CppgcCppgcPersistentDestruct(thisRef: Long)

    @JvmStatic
    external fun v8CppgcCppgcPersistentAssign(thisRef: Long, ptr: Long)

    @JvmStatic
    external fun v8CppgcCppgcPersistentGet(thisRef: Long): Long

    @JvmStatic
    external fun v8CppgcCppgcWeakPersistentConstruct(obj: Long): Long

    @JvmStatic
    external fun v8CppgcCppgcWeakPersistentDestruct(thisRef: Long)

    @JvmStatic
    external fun v8CppgcCppgcWeakPersistentAssign(thisRef: Long, ptr: Long)

    @JvmStatic
    external fun v8CppgcCppgcWeakPersistentGet(thisRef: Long): Long
}

public actual fun cppgcInitializeProcess(platform: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcInitializeProcess(platform.rawAddress)
}

public actual fun cppgcShutdownProcess() {
    CppgcJniBridge.v8CppgcCppgcShutdownProcess()
}

public actual fun v8CppHeapCreate(platform: MutPtr, markingSupport: MarkingType, sweepingSupport: SweepingType): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcV8CppHeapCreate(platform.rawAddress, markingSupport.toByte(), sweepingSupport.toByte()))

public actual fun v8CppHeapTerminate(heap: MutPtr) {
    CppgcJniBridge.v8CppgcV8CppHeapTerminate(heap.rawAddress)
}

public actual fun v8CppHeapDelete(heap: MutPtr) {
    CppgcJniBridge.v8CppgcV8CppHeapDelete(heap.rawAddress)
}

public actual fun cppgcMakeGarbageCollectable(heap: MutPtr, size: ULong, alignment: ULong): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcMakeGarbageCollectable(heap.rawAddress, size.toLong(), alignment.toLong()))

public actual fun cppgcHeapEnableDetachedGarbageCollectionsForTesting(heap: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcHeapEnableDetachedGarbageCollectionsForTesting(heap.rawAddress)
}

public actual fun cppgcHeapCollectGarbageForTesting(heap: MutPtr, stackState: EmbedderStackState) {
    CppgcJniBridge.v8CppgcCppgcHeapCollectGarbageForTesting(heap.rawAddress, stackState.toInt())
}

public actual fun cppgcVisitorTraceMember(visitor: MutPtr, member: ConstPtr) {
    CppgcJniBridge.v8CppgcCppgcVisitorTraceMember(visitor.rawAddress, member.rawAddress)
}

public actual fun cppgcVisitorTraceWeakMember(visitor: MutPtr, member: ConstPtr) {
    CppgcJniBridge.v8CppgcCppgcVisitorTraceWeakMember(visitor.rawAddress, member.rawAddress)
}

public actual fun cppgcVisitorTraceTracedReference(visitor: MutPtr, reference: ConstPtr) {
    CppgcJniBridge.v8CppgcCppgcVisitorTraceTracedReference(visitor.rawAddress, reference.rawAddress)
}

public actual fun cppgcMemberConstruct(member: MutPtr, obj: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcMemberConstruct(member.rawAddress, obj.rawAddress)
}

public actual fun cppgcMemberDestruct(member: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcMemberDestruct(member.rawAddress)
}

public actual fun cppgcMemberGet(member: ConstPtr): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcMemberGet(member.rawAddress))

public actual fun cppgcMemberAssign(member: MutPtr, other: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcMemberAssign(member.rawAddress, other.rawAddress)
}

public actual fun cppgcWeakMemberConstruct(member: MutPtr, obj: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcWeakMemberConstruct(member.rawAddress, obj.rawAddress)
}

public actual fun cppgcWeakMemberDestruct(member: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcWeakMemberDestruct(member.rawAddress)
}

public actual fun cppgcWeakMemberGet(member: ConstPtr): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcWeakMemberGet(member.rawAddress))

public actual fun cppgcWeakMemberAssign(member: MutPtr, other: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcWeakMemberAssign(member.rawAddress, other.rawAddress)
}

public actual fun cppgcPersistentConstruct(obj: MutPtr): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcPersistentConstruct(obj.rawAddress))

public actual fun cppgcPersistentDestruct(thisRef: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcPersistentDestruct(thisRef.rawAddress)
}

public actual fun cppgcPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcPersistentAssign(thisRef.rawAddress, ptr.rawAddress)
}

public actual fun cppgcPersistentGet(thisRef: ConstPtr): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcPersistentGet(thisRef.rawAddress))

public actual fun cppgcWeakPersistentConstruct(obj: MutPtr): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcWeakPersistentConstruct(obj.rawAddress))

public actual fun cppgcWeakPersistentDestruct(thisRef: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcWeakPersistentDestruct(thisRef.rawAddress)
}

public actual fun cppgcWeakPersistentAssign(thisRef: MutPtr, ptr: MutPtr) {
    CppgcJniBridge.v8CppgcCppgcWeakPersistentAssign(thisRef.rawAddress, ptr.rawAddress)
}

public actual fun cppgcWeakPersistentGet(thisRef: ConstPtr): MutPtr =
    MutPtr(CppgcJniBridge.v8CppgcCppgcWeakPersistentGet(thisRef.rawAddress))
