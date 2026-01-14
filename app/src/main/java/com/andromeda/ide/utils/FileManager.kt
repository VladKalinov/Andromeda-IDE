package com.andromeda.ide.utils

import com.andromeda.ide.models.FileItem
import java.io.File

class FileManager {
    
    companion object {
        
        fun getFiles(directory: File): List<FileItem> {
            return directory.listFiles()?.map { FileItem.fromFile(it) }?.sortedWith(
                compareBy<FileItem> { !it.isDirectory }.thenBy { it.name }
            ) ?: emptyList()
        }
        
        fun getFileContent(file: File): Result<String> {
            return try {
                if (!file.exists()) {
                    Result.failure(Exception("File does not exist"))
                } else if (file.isDirectory) {
                    Result.failure(Exception("Cannot read directory"))
                } else {
                    Result.success(file.readText())
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun saveFileContent(file: File, content: String): Result<Unit> {
            return try {
                if (file.isDirectory) {
                    Result.failure(Exception("Cannot write to directory"))
                } else {
                    file.parentFile?.mkdirs()
                    file.writeText(content)
                    Result.success(Unit)
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun createFile(directory: File, name: String): Result<File> {
            return try {
                if (!directory.exists() || !directory.isDirectory) {
                    return Result.failure(Exception("Invalid directory"))
                }
                
                val newFile = File(directory, name)
                if (newFile.exists()) {
                    return Result.failure(Exception("File already exists"))
                }
                
                if (name.endsWith("/")) {
                    newFile.mkdirs()
                } else {
                    newFile.parentFile?.mkdirs()
                    newFile.createNewFile()
                }
                
                Result.success(newFile)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun deleteFile(file: File): Result<Unit> {
            return try {
                if (!file.exists()) {
                    Result.failure(Exception("File does not exist"))
                }
                
                val success = if (file.isDirectory) {
                    file.deleteRecursively()
                } else {
                    file.delete()
                }
                
                if (success) {
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Failed to delete file"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun renameFile(file: File, newName: String): Result<File> {
            return try {
                if (!file.exists()) {
                    return Result.failure(Exception("File does not exist"))
                }
                
                val newFile = File(file.parentFile, newName)
                if (newFile.exists()) {
                    return Result.failure(Exception("File with name '$newName' already exists"))
                }
                
                if (file.renameTo(newFile)) {
                    Result.success(newFile)
                } else {
                    Result.failure(Exception("Failed to rename file"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun copyFile(source: File, destination: File): Result<File> {
            return try {
                if (!source.exists()) {
                    return Result.failure(Exception("Source file does not exist"))
                }
                
                if (destination.exists()) {
                    return Result.failure(Exception("Destination file already exists"))
                }
                
                destination.parentFile?.mkdirs()
                
                if (source.isDirectory) {
                    source.copyRecursively(destination)
                } else {
                    source.copyTo(destination)
                }
                
                Result.success(destination)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun moveFile(source: File, destination: File): Result<File> {
            return try {
                val copyResult = copyFile(source, destination)
                if (copyResult.isFailure) {
                    return copyResult
                }
                
                if (deleteFile(source).isSuccess) {
                    Result.success(destination)
                } else {
                    Result.failure(Exception("Failed to delete source after copy"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        fun searchFiles(directory: File, query: String, recursive: Boolean = true): List<File> {
            val results = mutableListOf<File>()
            
            fun search(dir: File) {
                dir.listFiles()?.forEach { file ->
                    if (file.isFile && file.name.contains(query, ignoreCase = true)) {
                        results.add(file)
                    }
                    if (file.isDirectory && recursive) {
                        search(file)
                    }
                }
            }
            
            if (directory.exists() && directory.isDirectory) {
                search(directory)
            }
            
            return results
        }
        
        fun getFileExtension(file: File): String {
            return if (file.isFile) {
                file.extension.lowercase()
            } else {
                ""
            }
        }
        
        fun isTextFile(file: File): Boolean {
            val textExtensions = setOf(
                "kt", "java", "xml", "json", "txt", "md", "gradle", "properties", "yaml", "yml",
                "html", "css", "js", "ts", "cpp", "c", "h", "py", "rb", "php"
            )
            return textExtensions.contains(getFileExtension(file))
        }
        
        fun getReadableSize(size: Long): String {
            val kb = 1024L
            val mb = kb * 1024
            val gb = mb * 1024
            
            return when {
                size >= gb -> String.format("%.2f GB", size.toFloat() / gb)
                size >= mb -> String.format("%.2f MB", size.toFloat() / mb)
                size >= kb -> String.format("%.2f KB", size.toFloat() / kb)
                else -> "$size bytes"
            }
        }
        
        fun createDirectoryIfNotExists(dir: File): Boolean {
            return if (dir.exists()) {
                dir.isDirectory
            } else {
                dir.mkdirs()
            }
        }
        
        fun listAvailableTemplates(): List<String> {
            return listOf(
                "Basic Activity",
                "Compose Activity",
                "Empty Project",
                "Library"
            )
        }
    }
}
