package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.binding.v8BuildNumber
import io.github.kotlinmania.v8.binding.v8MajorVersion
import io.github.kotlinmania.v8.binding.v8MinorVersion
import io.github.kotlinmania.v8.binding.v8PatchLevel
import io.github.kotlinmania.v8.binding.v8TypedArrayMaxSizeInHeap
import io.github.kotlinmania.v8.binding.v8VersionString

/**
 * https://v8.dev/docs/version-numbers
 */
public val MAJOR_VERSION: UInt = v8MajorVersion

/**
 * https://v8.dev/docs/version-numbers
 */
public val MINOR_VERSION: UInt = v8MinorVersion

/**
 * https://v8.dev/docs/version-numbers
 */
public val BUILD_NUMBER: UInt = v8BuildNumber

/**
 * https://v8.dev/docs/version-numbers
 */
public val PATCH_LEVEL: UInt = v8PatchLevel

public val TYPED_ARRAY_MAX_SIZE_IN_HEAP: Int = v8TypedArrayMaxSizeInHeap.toInt()

/**
 * https://v8.dev/docs/version-numbers
 */
public val VERSION_STRING: String =
    run {
        val matchVal = v8VersionString.toStr()
        when (matchVal) { is Result.Ok<*, *> -> {
            val v = matchVal.okValue()
            v
        }; is Result.Err<*, *> -> {
            error("Unable to convert CStr to &str??")
        } }
    }
