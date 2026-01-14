package com.andromeda.ide.editor

import android.content.Context
import android.util.AttributeSet
import android.view.ViewGroup
import android.widget.LinearLayout
import com.andromeda.ide.utils.FileManager
import io.github.rosemoe.code.editor.CodeEditor
import io.github.rosemoe.code.editor.langs.languages.KotlinLanguage
import io.github.rosemoe.code.editor.langs.languages.JavaLanguage
import io.github.rosemoe.code.editor.langs.languages.XmlLanguage
import io.github.rosemoe.code.editor.langs.languages.JsonLanguage
import java.io.File

class CodeEditorView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {
    
    private val editor: CodeEditor
    private var currentFile: File? = null
    private var isModified = false
    
    init {
        orientation = VERTICAL
        layoutParams = LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        
        editor = CodeEditor(context).apply {
            layoutParams = LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
                1f
            )
            setLineNumbersEnabled(true)
            setHighlightCurrentLine(true)
            setAutoCompletionEnabled(true)
            setPinchZoomEnabled(true)
            
            // Register languages
            registerLanguage(KotlinLanguage())
            registerLanguage(JavaLanguage())
            registerLanguage(XmlLanguage())
            registerLanguage(JsonLanguage())
        }
        
        addView(editor)
        
        // Set up text change listener
        editor.addOnTextChangedListener { _, _, _ ->
            isModified = true
        }
    }
    
    fun loadFile(file: File): Result<Unit> {
        return try {
            if (!file.exists()) {
                return Result.failure(Exception("File does not exist"))
            }
            
            if (file.isDirectory) {
                return Result.failure(Exception("Cannot open directory"))
            }
            
            val contentResult = FileManager.getFileContent(file)
            if (contentResult.isFailure) {
                return Result.failure(contentResult.exceptionOrNull()!!)
            }
            
            currentFile = file
            isModified = false
            
            // Set content
            editor.setText(contentResult.getOrNull()!!)
            
            // Detect and set language
            detectAndSetLanguage(file)
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun saveFile(): Result<Unit> {
        return try {
            val file = currentFile ?: return Result.failure(Exception("No file loaded"))
            
            if (!file.exists()) {
                return Result.failure(Exception("File no longer exists"))
            }
            
            val content = editor.text.toString()
            val saveResult = FileManager.saveFileContent(file, content)
            
            if (saveResult.isSuccess) {
                isModified = false
            }
            
            saveResult
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun saveFileAs(file: File): Result<Unit> {
        return try {
            val content = editor.text.toString()
            val saveResult = FileManager.saveFileContent(file, content)
            
            if (saveResult.isSuccess) {
                currentFile = file
                isModified = false
                detectAndSetLanguage(file)
            }
            
            saveResult
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun getCurrentFile(): File? = currentFile
    
    fun isModified(): Boolean = isModified
    
    fun canUndo(): Boolean = editor.canUndo()
    
    fun canRedo(): Boolean = editor.canRedo()
    
    fun undo() {
        if (editor.canUndo()) {
            editor.undo()
        }
    }
    
    fun redo() {
        if (editor.canRedo()) {
            editor.redo()
        }
    }
    
    fun cut() {
        editor.cut()
    }
    
    fun copy() {
        editor.copy()
    }
    
    fun paste() {
        editor.paste()
    }
    
    fun selectAll() {
        editor.selectAll()
    }
    
    fun find(text: String) {
        editor.find(text)
    }
    
    fun replace(oldText: String, newText: String) {
        editor.replace(oldText, newText)
    }
    
    fun goToLine(line: Int) {
        editor.goToLine(line)
    }
    
    fun setFontSize(size: Float) {
        editor.textSize = size
    }
    
    fun setTheme(isDark: Boolean) {
        // You can implement theme switching here
        // For now, we'll use the default theme
    }
    
    fun getLineCount(): Int {
        return editor.lineCount
    }
    
    fun getCurrentLine(): Int {
        return editor.cursor.rightLine + 1
    }
    
    fun getCurrentColumn(): Int {
        return editor.cursor.rightColumn + 1
    }
    
    fun setText(text: String) {
        editor.setText(text)
    }
    
    fun getText(): String {
        return editor.text.toString()
    }
    
    private fun detectAndSetLanguage(file: File) {
        val extension = FileManager.getFileExtension(file)
        
        when (extension) {
            "kt" -> editor.setLanguage(KotlinLanguage())
            "java" -> editor.setLanguage(JavaLanguage())
            "xml" -> editor.setLanguage(XmlLanguage())
            "json" -> editor.setLanguage(JsonLanguage())
            else -> editor.setLanguage(null) // Plain text
        }
    }
    
    fun hasUnsavedChanges(): Boolean {
        return isModified && currentFile != null
    }
    
    fun closeFile(): Boolean {
        return if (!isModified || hasUnsavedChanges()) {
            currentFile = null
            isModified = false
            editor.setText("")
            true
        } else {
            false
        }
    }
    
    fun insertText(text: String) {
        editor.insertText(text, 0)
    }
    
    fun setReadOnly(readOnly: Boolean) {
        editor.isEnabled = !readOnly
    }
    
    fun isReadOnly(): Boolean = !editor.isEnabled
}
