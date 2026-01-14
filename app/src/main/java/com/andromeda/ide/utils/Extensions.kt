package com.andromeda.ide.utils

import android.content.Context
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

// Extension functions for common operations

fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

suspend fun Context.showDialog(
    title: String,
    message: String,
    positiveText: String = "OK",
    negativeText: String? = null,
    neutralText: String? = null
): Int = suspendCancellableCoroutine { continuation ->
    val builder = AlertDialog.Builder(this)
        .setTitle(title)
        .setMessage(message)
        .setPositiveButton(positiveText) { _, _ ->
            continuation.resume(1) // Positive
        }
    
    negativeText?.let {
        builder.setNegativeButton(it) { _, _ ->
            continuation.resume(2) // Negative
        }
    }
    
    neutralText?.let {
        builder.setNeutralButton(it) { _, _ ->
            continuation.resume(3) // Neutral
        }
    }
    
    val dialog = builder.show()
    
    continuation.invokeOnCancellation {
        dialog.dismiss()
    }
}

fun String.isValidProjectName(): Boolean {
    return this.isNotBlank() && 
           this.matches(Regex("^[a-zA-Z][a-zA-Z0-9_]*$")) &&
           this.length >= 3
}

fun String.isValidPackageName(): Boolean {
    return this.matches(Regex("^[a-z]+(\\.[a-z][a-z0-9_]*)*$"))
}

fun File.ensureExists(): Boolean {
    return if (exists()) {
        isDirectory
    } else {
        mkdirs()
    }
}

// Result extension for handling success/failure more easily
suspend fun <T> Result<T>.onSuccessSuspend(action: suspend (T) -> Unit): Result<T> {
    if (isSuccess) {
        action(getOrNull()!!)
    }
    return this
}

suspend fun <T> Result<T>.onFailureSuspend(action: suspend (Throwable) -> Unit): Result<T> {
    if (isFailure) {
        action(exceptionOrNull()!!)
    }
    return this
}

// Common file extensions
val String.isKotlinFile: Boolean
    get() = endsWith(".kt", ignoreCase = true)

val String.isJavaFile: Boolean
    get() = endsWith(".java", ignoreCase = true)

val String.isXmlFile: Boolean
    get() = endsWith(".xml", ignoreCase = true)

val String.isGradleFile: Boolean
    get() = endsWith(".gradle", ignoreCase = true) || endsWith(".gradle.kts", ignoreCase = true)

val String.isTextFile: Boolean
    get() = isKotlinFile || isJavaFile || isXmlFile || isGradleFile || 
            endsWith(".txt", ignoreCase = true) || 
            endsWith(".md", ignoreCase = true) ||
            endsWith(".json", ignoreCase = true)
