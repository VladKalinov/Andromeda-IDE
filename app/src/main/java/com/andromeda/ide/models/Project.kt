package com.andromeda.ide.models

import java.io.File

data class Project(
    val name: String,
    val path: String,
    val sdkVersion: String = "34",
    val minSdk: Int = 28,
    val targetSdk: Int = 34,
    val packageName: String = "com.andromeda.project",
    val language: String = "kotlin"
) {
    fun getProjectDir(): File = File(path)
    
    fun getSrcDir(): File = File(path, "src/main/java/${packageName.replace(".", "/")}")
    
    fun getBuildFile(): File = File(path, "build.gradle.kts")
    
    fun isValid(): Boolean {
        return getProjectDir().exists() && getBuildFile().exists()
    }
}

data class ProjectTemplate(
    val name: String,
    val type: ProjectType,
    val description: String
)

enum class ProjectType {
    EMPTY,
    BASIC_ACTIVITY,
    COMPOSE_ACTIVITY,
    LIBRARY
}

data class FileItem(
    val name: String,
    val path: String,
    val isDirectory: Boolean,
    val extension: String = "",
    val size: Long = 0
) {
    companion object {
        fun fromFile(file: File): FileItem {
            return FileItem(
                name = file.name,
                path = file.absolutePath,
                isDirectory = file.isDirectory,
                extension = if (file.isFile) file.extension else "",
                size = if (file.isFile) file.length() else 0
            )
        }
    }
}
