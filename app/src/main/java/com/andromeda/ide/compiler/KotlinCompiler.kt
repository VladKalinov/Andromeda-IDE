package com.andromeda.ide.compiler

import android.content.Context
import com.andromeda.ide.models.Project
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.InputStreamReader

class KotlinCompiler(private val context: Context) {
    
    companion object {
        private const val KOTLIN_COMPILER_VERSION = "2.0.0"
        private const val ANDROID_SDK_VERSION = "34"
    }
    
    data class CompilationResult(
        val success: Boolean,
        val output: String,
        val errors: String,
        val apkPath: String? = null
    )
    
    suspend fun compileProject(project: Project): CompilationResult = withContext(Dispatchers.IO) {
        try {
            val projectDir = project.getProjectDir()
            if (!projectDir.exists()) {
                return@withContext CompilationResult(
                    success = false,
                    output = "",
                    errors = "Project directory does not exist"
                )
            }
            
            // Check if gradle wrapper exists
            val gradlewFile = File(projectDir, "gradlew")
            if (!gradlewFile.exists()) {
                return@withContext CompilationResult(
                    success = false,
                    output = "",
                    errors = "Gradle wrapper not found. Please ensure project is properly set up."
                )
            }
            
            // Make gradlew executable
            try {
                Runtime.getRuntime().exec("chmod +x ${gradlewFile.absolutePath}").waitFor()
            } catch (e: Exception) {
                // Ignore if cannot set executable
            }
            
            // Run gradle build
            val processBuilder = ProcessBuilder(
                "./gradlew", "assembleDebug"
            ).directory(projectDir)
            
            processBuilder.redirectErrorStream(true)
            
            val process = processBuilder.start()
            
            val outputReader = InputStreamReader(process.inputStream)
            val output = StringBuilder()
            val error = StringBuilder()
            
            var char: Int
            while (outputReader.read().also { char = it } != -1) {
                val charStr = char.toChar().toString()
                output.append(charStr)
                
                // Check for errors in output
                if (charStr.contains("error", ignoreCase = true) || 
                    charStr.contains("FAILED", ignoreCase = true)) {
                    error.append(charStr)
                }
            }
            
            val exitCode = process.waitFor()
            
            val apkFile = File(projectDir, "build/outputs/apk/debug/app-debug.apk")
            val apkPath = if (apkFile.exists()) apkFile.absolutePath else null
            
            CompilationResult(
                success = exitCode == 0 && apkPath != null,
                output = output.toString(),
                errors = if (error.isNotEmpty()) error.toString() else extractErrors(output.toString()),
                apkPath = apkPath
            )
            
        } catch (e: Exception) {
            CompilationResult(
                success = false,
                output = "",
                errors = "Compilation error: ${e.message}"
            )
        }
    }
    
    suspend fun cleanProject(project: Project): Boolean = withContext(Dispatchers.IO) {
        try {
            val projectDir = project.getProjectDir()
            val gradlewFile = File(projectDir, "gradlew")
            
            if (!gradlewFile.exists()) return@withContext false
            
            val processBuilder = ProcessBuilder(
                "./gradlew", "clean"
            ).directory(projectDir)
            
            val process = processBuilder.start()
            val exitCode = process.waitFor()
            
            exitCode == 0
        } catch (e: Exception) {
            false
        }
    }
    
    suspend fun validateProject(project: Project): Result<String> = withContext(Dispatchers.IO) {
        try {
            val projectDir = project.getProjectDir()
            
            if (!projectDir.exists()) {
                return@withContext Result.failure(Exception("Project directory does not exist"))
            }
            
            // Check required files
            val requiredFiles = listOf(
                "build.gradle.kts",
                "src/main/AndroidManifest.xml"
            )
            
            val missingFiles = requiredFiles.filter { !File(projectDir, it).exists() }
            
            if (missingFiles.isNotEmpty()) {
                return@withContext Result.failure(Exception("Missing required files: ${missingFiles.joinToString()}"))
            }
            
            // Check build.gradle.kts content
            val buildFile = File(projectDir, "build.gradle.kts")
            val buildContent = buildFile.readText()
            
            if (!buildContent.contains("com.android.application") && 
                !buildContent.contains("com.android.library")) {
                return@withContext Result.failure(Exception("Invalid build.gradle.kts: missing Android plugin"))
            }
            
            if (!buildContent.contains("kotlin-android")) {
                return@withContext Result.failure(Exception("Invalid build.gradle.kts: missing Kotlin plugin"))
            }
            
            Result.success("Project structure is valid")
            
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private fun extractErrors(output: String): String {
        val errorLines = output.lines()
            .filter { line ->
                line.contains("error", ignoreCase = true) ||
                line.contains("FAILED", ignoreCase = true) ||
                line.contains("exception", ignoreCase = true) ||
                line.contains("warning", ignoreCase = true) && line.contains("error", ignoreCase = true)
            }
        
        return errorLines.joinToString("\n")
    }
    
    suspend fun getBuildTasks(project: Project): List<String> = withContext(Dispatchers.IO) {
        try {
            val projectDir = project.getProjectDir()
            val gradlewFile = File(projectDir, "gradlew")
            
            if (!gradlewFile.exists()) return@withContext emptyList()
            
            val processBuilder = ProcessBuilder(
                "./gradlew", "tasks", "--all"
            ).directory(projectDir)
            
            val process = processBuilder.start()
            val output = process.inputStream.bufferedReader().readText()
            process.waitFor()
            
            // Parse tasks from output
            val tasks = output.lines()
                .filter { it.matches(Regex("^\\w+.*-.*")) }
                .map { it.trim() }
            
            tasks
            
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    suspend fun installApk(project: Project, apkPath: String): Result<String> = withContext(Dispatchers.IO) {
        try {
            // This would require ADB to be available
            // For now, return the path where the APK would be installed from
            Result.success("APK ready for installation: $apkPath")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun generateProjectStructure(project: Project): Result<String> = withContext(Dispatchers.IO) {
        try {
            val projectDir = project.getProjectDir()
            val structure = StringBuilder()
            
            fun printTree(file: File, prefix: String = "", isLast: Boolean = true) {
                val connector = if (prefix.isEmpty()) "" else if (isLast) "└── " else "├── "
                structure.append("$prefix$connector${file.name}\n")
                
                if (file.isDirectory) {
                    val children = file.listFiles()?.sorted() ?: emptyArray()
                    val newPrefix = prefix + if (isLast) "    " else "│   "
                    
                    children.forEachIndexed { index, child ->
                        printTree(child, newPrefix, index == children.size - 1)
                    }
                }
            }
            
            printTree(projectDir)
            Result.success(structure.toString())
            
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
