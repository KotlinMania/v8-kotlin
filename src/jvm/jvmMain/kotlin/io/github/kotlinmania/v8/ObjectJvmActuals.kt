@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.v8.support.MaybeBool

private object ObjectJniBridge {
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
        val stream = ObjectJniBridge::class.java.classLoader?.getResourceAsStream(resourcePath)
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
    external fun v8ObjectV8ObjectNew(isolate: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectNewWithPrototypeAndProperties(isolate: Long, prototypeOrNull: Long, names: Long, values: Long, length: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGet(thisRef: Long, context: Long, key: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetWithReceiver(thisRef: Long, context: Long, key: Long, receiver: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetIndex(thisRef: Long, context: Long, index: Int): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetPrototype(thisRef: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetConstructorName(thisRef: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetIdentityHash(thisRef: Long): Int

    @JvmStatic
    external fun v8ObjectV8ObjectGetCreationContext(thisRef: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectInternalFieldCount(thisRef: Long): Int

    @JvmStatic
    external fun v8ObjectV8ObjectGetInternalField(thisRef: Long, index: Int): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetAlignedPointerFromInternalField(thisRef: Long, index: Int, tag: Short): Long

    @JvmStatic
    external fun v8ObjectV8ObjectSetAlignedPointerInInternalField(thisRef: Long, index: Int, value: Long, tag: Short)

    @JvmStatic
    external fun v8ObjectV8ObjectSetInternalField(thisRef: Long, index: Int, data: Long)

    @JvmStatic
    external fun v8ObjectV8ObjectGetPrivate(thisRef: Long, context: Long, key: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetPropertyAttributes(thisRef: Long, context: Long, key: Long, out: Long)

    @JvmStatic
    external fun v8ObjectV8ObjectGetOwnPropertyDescriptor(thisRef: Long, context: Long, key: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectPreviewEntries(thisRef: Long, isKeyValue: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetRealNamedProperty(thisRef: Long, context: Long, key: Long): Long

    @JvmStatic
    external fun v8ObjectV8ObjectGetRealNamedPropertyAttributes(thisRef: Long, context: Long, key: Long, out: Long)

    @JvmStatic
    external fun v8ObjectV8ObjectWrap(isolate: Long, wrapper: Long, value: Long, tag: Short)

    @JvmStatic
    external fun v8ObjectV8ObjectUnwrap(isolate: Long, wrapper: Long, tag: Short): Long

    @JvmStatic
    external fun v8ObjectV8ObjectIsApiWrapper(thisRef: Long): Boolean

    @JvmStatic
    external fun v8ObjectV8ArrayNew(isolate: Long, length: Int): Long

    @JvmStatic
    external fun v8ObjectV8ArrayNewWithElements(isolate: Long, elements: Long, length: Long): Long

    @JvmStatic
    external fun v8ObjectV8ArrayLength(array: Long): Int

    @JvmStatic
    external fun v8ObjectV8MapNew(isolate: Long): Long

    @JvmStatic
    external fun v8ObjectV8MapClear(thisRef: Long)

    @JvmStatic
    external fun v8ObjectV8MapGet(thisRef: Long, context: Long, key: Long): Long

    @JvmStatic
    external fun v8ObjectV8MapSet(thisRef: Long, context: Long, key: Long, value: Long): Long

    @JvmStatic
    external fun v8ObjectV8MapSize(map: Long): Long

    @JvmStatic
    external fun v8ObjectV8MapAsArray(thisRef: Long): Long

    @JvmStatic
    external fun v8ObjectV8SetNew(isolate: Long): Long

    @JvmStatic
    external fun v8ObjectV8SetClear(thisRef: Long)

    @JvmStatic
    external fun v8ObjectV8SetAdd(thisRef: Long, context: Long, key: Long): Long

    @JvmStatic
    external fun v8ObjectV8SetSize(map: Long): Long

    @JvmStatic
    external fun v8ObjectV8SetAsArray(thisRef: Long): Long
}

public actual fun v8ObjectNew(isolate: MutPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectNew(isolate.rawAddress))

public actual fun v8ObjectNewWithPrototypeAndProperties(isolate: MutPtr, prototypeOrNull: ConstPtr, names: ConstPtr, values: ConstPtr, length: ULong): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectNewWithPrototypeAndProperties(isolate.rawAddress, prototypeOrNull.rawAddress, names.rawAddress, values.rawAddress, length.toLong()))

public actual fun v8ObjectSetAccessor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, getter: AccessorNameGetterCallback, setter: AccessorNameSetterCallback?, dataOrNull: ConstPtr, attr: PropertyAttribute): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGet(thisRef.rawAddress, context.rawAddress, key.rawAddress))

public actual fun v8ObjectGetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, receiver: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetWithReceiver(thisRef.rawAddress, context.rawAddress, key.rawAddress, receiver.rawAddress))

public actual fun v8ObjectGetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetIndex(thisRef.rawAddress, context.rawAddress, index.toInt()))

public actual fun v8ObjectGetPrototype(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetPrototype(thisRef.rawAddress))

public actual fun v8ObjectSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetWithReceiver(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, receiver: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetPrototype(thisRef: ConstPtr, context: ConstPtr, prototype: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetConstructorName(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetConstructorName(thisRef.rawAddress))

public actual fun v8ObjectCreateDataProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDefineOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr, attr: PropertyAttribute): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDefineProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, desc: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetIdentityHash(thisRef: ConstPtr): Int =
    ObjectJniBridge.v8ObjectV8ObjectGetIdentityHash(thisRef.rawAddress)

public actual fun v8ObjectGetCreationContext(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetCreationContext(thisRef.rawAddress))

public actual fun v8ObjectGetOwnPropertyNames(thisRef: ConstPtr, context: ConstPtr, filter: PropertyFilter, keyConversion: KeyConversionMode): ConstPtr =
    ConstPtr(0L)

public actual fun v8ObjectGetPropertyNames(thisRef: ConstPtr, context: ConstPtr, mode: KeyCollectionMode, propertyFilter: PropertyFilter, indexFilter: IndexFilter, keyConversion: KeyConversionMode): ConstPtr =
    ConstPtr(0L)

public actual fun v8ObjectHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectHasIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectHasOwnProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDeleteIndex(thisRef: ConstPtr, context: ConstPtr, index: UInt): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectInternalFieldCount(thisRef: ConstPtr): Int =
    ObjectJniBridge.v8ObjectV8ObjectInternalFieldCount(thisRef.rawAddress)

public actual fun v8ObjectGetInternalField(thisRef: ConstPtr, index: Int): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetInternalField(thisRef.rawAddress, index))

public actual fun v8ObjectGetAlignedPointerFromInternalField(thisRef: ConstPtr, index: Int, tag: UShort): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetAlignedPointerFromInternalField(thisRef.rawAddress, index, tag.toShort()))

public actual fun v8ObjectSetAlignedPointerInInternalField(thisRef: ConstPtr, index: Int, value: ConstPtr, tag: UShort) {
    ObjectJniBridge.v8ObjectV8ObjectSetAlignedPointerInInternalField(thisRef.rawAddress, index, value.rawAddress, tag.toShort())
}

public actual fun v8ObjectSetIntegrityLevel(thisRef: ConstPtr, context: ConstPtr, level: IntegrityLevel): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectSetInternalField(thisRef: ConstPtr, index: Int, data: ConstPtr) {
    ObjectJniBridge.v8ObjectV8ObjectSetInternalField(thisRef.rawAddress, index, data.rawAddress)
}

public actual fun v8ObjectGetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetPrivate(thisRef.rawAddress, context.rawAddress, key.rawAddress))

public actual fun v8ObjectSetPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectDeletePrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectHasPrivate(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    ObjectJniBridge.v8ObjectV8ObjectGetPropertyAttributes(thisRef.rawAddress, context.rawAddress, key.rawAddress, out.rawAddress)
}

public actual fun v8ObjectGetOwnPropertyDescriptor(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetOwnPropertyDescriptor(thisRef.rawAddress, context.rawAddress, key.rawAddress))

public actual fun v8ObjectPreviewEntries(thisRef: ConstPtr, isKeyValue: MutPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectPreviewEntries(thisRef.rawAddress, isKeyValue.rawAddress))

public actual fun v8ObjectGetRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ObjectGetRealNamedProperty(thisRef.rawAddress, context.rawAddress, key.rawAddress))

public actual fun v8ObjectHasRealNamedProperty(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8ObjectGetRealNamedPropertyAttributes(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, out: MutPtr) {
    ObjectJniBridge.v8ObjectV8ObjectGetRealNamedPropertyAttributes(thisRef.rawAddress, context.rawAddress, key.rawAddress, out.rawAddress)
}

public actual fun v8ObjectWrap(isolate: ConstPtr, wrapper: ConstPtr, value: ConstPtr, tag: UShort) {
    ObjectJniBridge.v8ObjectV8ObjectWrap(isolate.rawAddress, wrapper.rawAddress, value.rawAddress, tag.toShort())
}

public actual fun v8ObjectUnwrap(isolate: ConstPtr, wrapper: ConstPtr, tag: UShort): MutPtr =
    MutPtr(ObjectJniBridge.v8ObjectV8ObjectUnwrap(isolate.rawAddress, wrapper.rawAddress, tag.toShort()))

public actual fun v8ObjectIsApiWrapper(thisRef: ConstPtr): Boolean =
    ObjectJniBridge.v8ObjectV8ObjectIsApiWrapper(thisRef.rawAddress)

public actual fun v8ArrayNew(isolate: MutPtr, length: Int): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ArrayNew(isolate.rawAddress, length))

public actual fun v8ArrayNewWithElements(isolate: MutPtr, elements: ConstPtr, length: ULong): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8ArrayNewWithElements(isolate.rawAddress, elements.rawAddress, length.toLong()))

public actual fun v8ArrayLength(array: ConstPtr): UInt =
    ObjectJniBridge.v8ObjectV8ArrayLength(array.rawAddress).toUInt()

public actual fun v8MapNew(isolate: MutPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8MapNew(isolate.rawAddress))

public actual fun v8MapClear(thisRef: ConstPtr) {
    ObjectJniBridge.v8ObjectV8MapClear(thisRef.rawAddress)
}

public actual fun v8MapGet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8MapGet(thisRef.rawAddress, context.rawAddress, key.rawAddress))

public actual fun v8MapSet(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr, value: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8MapSet(thisRef.rawAddress, context.rawAddress, key.rawAddress, value.rawAddress))

public actual fun v8MapHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8MapDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8MapSize(map: ConstPtr): ULong =
    ObjectJniBridge.v8ObjectV8MapSize(map.rawAddress).toULong()

public actual fun v8MapAsArray(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8MapAsArray(thisRef.rawAddress))

public actual fun v8SetNew(isolate: MutPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8SetNew(isolate.rawAddress))

public actual fun v8SetClear(thisRef: ConstPtr) {
    ObjectJniBridge.v8ObjectV8SetClear(thisRef.rawAddress)
}

public actual fun v8SetAdd(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8SetAdd(thisRef.rawAddress, context.rawAddress, key.rawAddress))

public actual fun v8SetHas(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8SetDelete(thisRef: ConstPtr, context: ConstPtr, key: ConstPtr): MaybeBool =
    null as MaybeBool

public actual fun v8SetSize(map: ConstPtr): ULong =
    ObjectJniBridge.v8ObjectV8SetSize(map.rawAddress).toULong()

public actual fun v8SetAsArray(thisRef: ConstPtr): ConstPtr =
    ConstPtr(ObjectJniBridge.v8ObjectV8SetAsArray(thisRef.rawAddress))
