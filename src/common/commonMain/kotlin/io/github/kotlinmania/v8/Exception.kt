// port-lint: source exception.rs
package io.github.kotlinmania.v8

import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.writeBytes
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.v8.handle.Local
import io.github.kotlinmania.v8.scope.PinScope
import io.github.kotlinmania.v8.support.MaybeBool

public fun interface FnCallback {
    public operator fun invoke(arg0: ConstPtr): ConstPtr
}

public expect fun v8MessageGet(thisRef: ConstPtr): ConstPtr

public expect fun v8MessageGetSourceLine(thisRef: ConstPtr, context: ConstPtr): ConstPtr

public expect fun v8MessageGetScriptResourceName(thisRef: ConstPtr): ConstPtr

public expect fun v8MessageGetLineNumber(thisRef: ConstPtr, context: ConstPtr): Int

public expect fun v8MessageGetStartPosition(thisRef: ConstPtr): Int

public expect fun v8MessageGetEndPosition(thisRef: ConstPtr): Int

public expect fun v8MessageGetWasmFunctionIndex(thisRef: ConstPtr): Int

public expect fun v8MessageErrorLevel(thisRef: ConstPtr): Int

public expect fun v8MessageGetStartColumn(thisRef: ConstPtr): Int

public expect fun v8MessageGetEndColumn(thisRef: ConstPtr): Int

public expect fun v8MessageIsSharedCrossOrigin(thisRef: ConstPtr): Boolean

public expect fun v8MessageIsOpaque(thisRef: ConstPtr): Boolean

public expect fun v8MessageGetStackTrace(thisRef: ConstPtr): ConstPtr

public expect fun v8StackTraceCurrentStackTrace(isolate: MutPtr, frameLimit: Int): ConstPtr

public expect fun v8StackTraceCurrentScriptNameOrSourceUrl(isolate: MutPtr): ConstPtr

public expect fun v8StackTraceGetFrameCount(thisRef: ConstPtr): Int

public expect fun v8StackTraceGetFrame(thisRef: ConstPtr, isolate: MutPtr, index: UInt): ConstPtr

public expect fun v8StackFrameGetLineNumber(thisRef: ConstPtr): Int

public expect fun v8StackFrameGetColumn(thisRef: ConstPtr): Int

public expect fun v8StackFrameGetScriptId(thisRef: ConstPtr): Int

public expect fun v8StackFrameGetScriptName(thisRef: ConstPtr): ConstPtr

public expect fun v8StackFrameGetScriptNameOrSourceUrl(thisRef: ConstPtr): ConstPtr

public expect fun v8StackFrameGetScriptSource(thisRef: ConstPtr): ConstPtr

public expect fun v8StackFrameGetScriptSourceMappingUrl(thisRef: ConstPtr): ConstPtr

public expect fun v8StackFrameGetFunctionName(thisRef: ConstPtr): ConstPtr

public expect fun v8StackFrameIsEval(thisRef: ConstPtr): Boolean

public expect fun v8StackFrameIsConstructor(thisRef: ConstPtr): Boolean

public expect fun v8StackFrameIsWasm(thisRef: ConstPtr): Boolean

public expect fun v8StackFrameIsUserJavaScript(thisRef: ConstPtr): Boolean

public expect fun v8ExceptionError(message: ConstPtr): ConstPtr

public expect fun v8ExceptionRangeError(message: ConstPtr): ConstPtr

public expect fun v8ExceptionReferenceError(message: ConstPtr): ConstPtr

public expect fun v8ExceptionSyntaxError(message: ConstPtr): ConstPtr

public expect fun v8ExceptionTypeError(message: ConstPtr): ConstPtr

public expect fun v8ExceptionCreateMessage(isolate: MutPtr, exception: ConstPtr): ConstPtr

public expect fun v8ExceptionGetStackTrace(exception: ConstPtr): ConstPtr

public expect fun v8ExceptionCaptureStackTrace(context: ConstPtr, obj: ConstPtr): MaybeBool

/**
 * Grab a snapshot of the current JavaScript execution stack.
 */
public fun StackTrace.Companion.currentStackTrace(scope: PinScope, frameLimit: Int): Local<StackTrace>? {
    val frameLimit1 = (frameLimit.tryInto().ok() ?: return null)
    return scope.castLocal({ sd ->
        v8StackTraceCurrentStackTrace(sd.getIsolatePtr(), frameLimit1)
    })
}

/**
 * Returns the first valid script name or source URL starting at the top of
 * the JS stack. The returned string is either an empty handle if no script
 * name/url was found or a non-zero-length string.
 *
 * This method is equivalent to calling StackTrace.CurrentStackTrace and
 * walking the resulting frames from the beginning until a non-empty script
 * name/url is found. The difference is that this method won't allocate
 * a stack trace.
 */
public fun StackTrace.Companion.currentScriptNameOrSourceUrl(scope: PinScope): Local<String>? =
    scope.castLocal({ sd ->
        v8StackTraceCurrentScriptNameOrSourceUrl(sd.getIsolatePtr())
    })

/**
 * Returns the number of StackFrames.
 */
public fun StackTrace.getFrameCount(): Int = v8StackTraceGetFrameCount(this)

/**
 * Returns a StackFrame at a particular index.
 */
public fun StackTrace.getFrame(scope: PinScope, index: Int): Local<StackFrame>? =
    scope.castLocal({ sd ->
        v8StackTraceGetFrame(this, sd.getIsolatePtr(), index.toUInt())
    })

/**
 * Returns the number, 1-based, of the line for the associated function call.
 * This method will return Message.kNoLineNumberInfo if it is unable to
 * retrieve the line number, or if kLineNumber was not passed as an option
 * when capturing the StackTrace.
 */
public fun StackFrame.getLineNumber(): Int = v8StackFrameGetLineNumber(this)

/**
 * Returns the 1-based column offset on the line for the associated function
 * call.
 * This method will return Message.kNoColumnInfo if it is unable to retrieve
 * the column number, or if kColumnOffset was not passed as an option when
 * capturing the StackTrace.
 */
public fun StackFrame.getColumn(): Int = v8StackFrameGetColumn(this)

/**
 * Returns the id of the script for the function for this StackFrame.
 * This method will return Message.kNoScriptIdInfo if it is unable to
 * retrieve the script id, or if kScriptId was not passed as an option when
 * capturing the StackTrace.
 */
public fun StackFrame.getScriptId(): Int = v8StackFrameGetScriptId(this)

/**
 * Returns the name of the resource that contains the script for the
 * function for this StackFrame.
 */
public fun StackFrame.getScriptName(scope: PinScope): Local<String>? = scope.castLocal({ v8StackFrameGetScriptName(this) })

/**
 * Returns the name of the resource that contains the script for the
 * function for this StackFrame or sourceURL value if the script name
 * is undefined and its source ends with //# sourceURL=... string or
 * deprecated //@ sourceURL=... string.
 */
public fun StackFrame.getScriptNameOrSourceUrl(scope: PinScope): Local<String>? = scope.castLocal({ v8StackFrameGetScriptNameOrSourceUrl(this) })

/**
 * Returns the source of the script for the function for this StackFrame.
 */
public fun StackFrame.getScriptSource(scope: PinScope): Local<String>? = scope.castLocal({ v8StackFrameGetScriptSource(this) })

/**
 * Returns the source mapping URL (if one is present) of the script for
 * the function for this StackFrame.
 */
public fun StackFrame.getScriptSourceMappingUrl(scope: PinScope): Local<String>? = scope.castLocal({ v8StackFrameGetScriptSourceMappingUrl(this) })

/**
 * Returns the name of the function associated with this stack frame.
 */
public fun StackFrame.getFunctionName(scope: PinScope): Local<String>? = scope.castLocal({ v8StackFrameGetFunctionName(this) })

/**
 * Returns whether or not the associated function is compiled via a call to
 * eval().
 */
public fun StackFrame.isEval(): Boolean = v8StackFrameIsEval(this)

/**
 * Returns whether or not the associated function is called as a
 * constructor via "new".
 */
public fun StackFrame.isConstructor(): Boolean = v8StackFrameIsConstructor(this)

/**
 * Returns whether or not the associated functions is defined in wasm.
 */
public fun StackFrame.isWasm(): Boolean = v8StackFrameIsWasm(this)

/**
 * Returns whether or not the associated function is defined by the user.
 */
public fun StackFrame.isUserJavascript(): Boolean = v8StackFrameIsUserJavaScript(this)

public fun Message.get(scope: PinScope): Local<String> = scope.castLocal({ v8MessageGet(this) }).unwrap()

/**
 * Exception stack trace. By default stack traces are not captured for
 * uncaught exceptions. SetCaptureStackTraceForUncaughtExceptions allows
 * to change this option.
 */
public fun Message.getStackTrace(scope: PinScope): Local<StackTrace>? = scope.castLocal({ v8MessageGetStackTrace(this) })

public fun Message.getSourceLine(scope: PinScope): Local<String>? =
    scope.castLocal({ sd ->
        v8MessageGetSourceLine(this, sd.getCurrentContext())
    })

/**
 * Returns the resource name for the script from where the function causing
 * the error originates.
 */
public fun Message.getScriptResourceName(scope: PinScope): Local<Value>? = scope.castLocal({ v8MessageGetScriptResourceName(this) })

/**
 * Returns the number, 1-based, of the line where the error occurred.
 */
public fun Message.getLineNumber(scope: PinScope): Int? {
    val i = v8MessageGetLineNumber(this, scope.getCurrentContext())
    return if (i < 0) {
        null
    } else {
        i
    }
}

/**
 * Returns the index within the script of the first character where
 * the error occurred.
 */
public fun Message.getStartPosition(): Int = v8MessageGetStartPosition(this)

/**
 * Returns the index within the script of the last character where
 * the error occurred.
 */
public fun Message.getEndPosition(): Int = v8MessageGetEndPosition(this)

/**
 * Returns the Wasm function index where the error occurred. Returns -1 if
 * message is not from a Wasm script.
 */
public fun Message.getWasmFunctionIndex(): Int = v8MessageGetWasmFunctionIndex(this)

/**
 * Returns the error level of the message.
 */
public fun Message.errorLevel(): Int = v8MessageErrorLevel(this)

/**
 * Returns the index within the line of the first character where
 * the error occurred.
 */
public fun Message.getStartColumn(): Int = v8MessageGetStartColumn(this)

/**
 * Returns the index within the line of the last character where
 * the error occurred.
 */
public fun Message.getEndColumn(): Int = v8MessageGetEndColumn(this)

/**
 * Passes on the value set by the embedder when it fed the script from which
 * this Message was generated to V8.
 */
public fun Message.isSharedCrossOrigin(): Boolean = v8MessageIsSharedCrossOrigin(this)

public fun Message.isOpaque(): Boolean = v8MessageIsOpaque(this)

/**
 * Create new error objects by calling the corresponding error object
 * constructor with the message.
 */
public open class Exception {
    public companion object {
        public fun typeLayout(): TypeLayout<Exception> =
            object : TypeLayout<Exception> {
                override val alignBytes: Long = 1L
                override val sizeBytes: Long = 0L
                override fun readNative(addr: Long): Exception =
                    Exception()
                override fun writeNative(addr: Long, value: Exception) {
                }
                override fun readBytes(buf: ByteArray, offset: Int): Exception =
                    Exception()
                override fun writeBytes(buf: ByteArray, offset: Int, value: Exception) {
                }
            }

        public fun error(scope: PinScope, message: Local<String>): Local<Value> = Exception.newErrorWith(scope, message, ::v8ExceptionError)

        public fun rangeError(scope: PinScope, message: Local<String>): Local<Value> = Exception.newErrorWith(scope, message, ::v8ExceptionRangeError)

        public fun referenceError(scope: PinScope, message: Local<String>): Local<Value> = Exception.newErrorWith(scope, message, ::v8ExceptionReferenceError)

        public fun syntaxError(scope: PinScope, message: Local<String>): Local<Value> = Exception.newErrorWith(scope, message, ::v8ExceptionSyntaxError)

        public fun typeError(scope: PinScope, message: Local<String>): Local<Value> = Exception.newErrorWith(scope, message, ::v8ExceptionTypeError)

        /**
         * Internal helper to make the above error constructors less repetitive.
         */
        public fun newErrorWith(scope: PinScope, message: Local<String>, contructor: FnCallback): Local<Value> =
            run {
                scope.enter()
                val error = scope.castLocal({ (contructor)(message) }).unwrap()
                scope.exit()
                error
            }

        /**
         * Creates an error message for the given exception.
         * Will try to reconstruct the original stack trace from the exception value,
         * or capture the current stack trace if not available.
         */
        public fun createMessage(scope: PinScope, exception: Local<Value>): Local<Message> =
            scope.castLocal({ sd ->
                v8ExceptionCreateMessage(sd.getIsolatePtr(), exception)
            }).unwrap()

        /**
         * Returns the original stack trace that was captured at the creation time
         * of a given exception, or an empty handle if not available.
         */
        public fun getStackTrace(scope: PinScope, exception: Local<Value>): Local<StackTrace>? = scope.castLocal({ v8ExceptionGetStackTrace(exception) })

        /**
         * Captures the current stack trace and attaches it to the given object in the
         *  form of `stack` property.
         */
        public fun captureStackTrace(context: Local<Context>, obj: Local<Object>): Boolean? = v8ExceptionCaptureStackTrace(context, obj).into()
    }
}
