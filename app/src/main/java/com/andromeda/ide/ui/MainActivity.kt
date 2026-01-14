package com.andromeda.ide.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import com.andromeda.ide.compiler.KotlinCompiler
import com.andromeda.ide.editor.CodeEditorView
import com.andromeda.ide.models.Project
import com.andromeda.ide.models.ProjectTemplate
import com.andromeda.ide.models.ProjectType
import com.andromeda.ide.utils.FileManager
import com.andromeda.ide.utils.ProjectManager
import kotlinx.coroutines.launch
import java.io.File

class MainActivity : AppCompatActivity() {
    
    private lateinit var editorView: CodeEditorView
    private lateinit var compiler: KotlinCompiler
    
    private var currentProject: Project? = null
    private var currentFile: File? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize compiler
        compiler = KotlinCompiler(this)
        
        // Check and request permissions
        if (!PermissionManager.hasStoragePermission(this)) {
            PermissionManager.requestStoragePermission(this)
        } else {
            // Permissions granted, proceed with setup
            setupUI()
            checkProjects()
        }
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        
        if (PermissionManager.handlePermissionResult(requestCode, permissions, grantResults)) {
            setupUI()
            checkProjects()
        } else {
            showToast("Storage permission is required for the IDE to work properly")
            finish()
        }
    }
    
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        if (PermissionManager.handleActivityResult(requestCode, resultCode, data)) {
            setupUI()
            checkProjects()
        }
    }
    
    private fun setupUI() {
        // For now, we'll create a simple UI programmatically
        // In a real app, you'd use XML layouts
        
        // This is a placeholder - the actual UI would be more complex
        // with navigation drawer, tabs, etc.
        
        showWelcomeDialog()
    }
    
    private fun showWelcomeDialog() {
        val templates = listOf(
            ProjectTemplate("Empty Project", ProjectType.EMPTY, "Start from scratch"),
            ProjectTemplate("Basic Activity", ProjectType.BASIC_ACTIVITY, "Simple Android app"),
            ProjectTemplate("Compose Activity", ProjectType.COMPOSE_ACTIVITY, "Modern Jetpack Compose"),
            ProjectTemplate("Library", ProjectType.LIBRARY, "Android library module")
        )
        
        val templateNames = templates.map { "${it.name} - ${it.description}" }.toTypedArray()
        
        AlertDialog.Builder(this)
            .setTitle("Andromeda IDE")
            .setMessage("Create a new project or open existing one?")
            .setPositiveButton("Create New") { _, _ ->
                showCreateProjectDialog(templates)
            }
            .setNegativeButton("Open Existing") { _, _ ->
                showOpenProjectDialog()
            }
            .setNeutralButton("Cancel", null)
            .show()
    }
    
    private fun showCreateProjectDialog(templates: List<ProjectTemplate>) {
        val templateNames = templates.map { "${it.name} - ${it.description}" }.toTypedArray()
        
        AlertDialog.Builder(this)
            .setTitle("Select Template")
            .setItems(templateNames) { _, which ->
                val selected = templates[which]
                showProjectNameDialog(selected)
            }
            .show()
    }
    
    private fun showProjectNameDialog(template: ProjectTemplate) {
        val input = android.widget.EditText(this).apply {
            hint = "Project Name"
            setText("MyApp")
        }
        
        AlertDialog.Builder(this)
            .setTitle("Project Name")
            .setView(input)
            .setPositiveButton("Create") { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    createProject(name, template)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun createProject(name: String, template: ProjectTemplate) {
        lifecycleScope.launch {
            try {
                val result = ProjectManager.createProject(name, template)
                
                if (result.isSuccess) {
                    currentProject = result.getOrNull()
                    Toast.makeText(this@MainActivity, "Project created: $name", Toast.LENGTH_SHORT).show()
                    
                    // Show project structure
                    currentProject?.let { project ->
                        showProjectStructure(project)
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Failed: ${result.exceptionOrNull()?.message}", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
    
    private fun showOpenProjectDialog() {
        val projects = ProjectManager.getProjects()
        
        if (projects.isEmpty()) {
            Toast.makeText(this, "No projects found", Toast.LENGTH_SHORT).show()
            showWelcomeDialog()
            return
        }
        
        val projectNames = projects.map { "${it.name} - ${it.path}" }.toTypedArray()
        
        AlertDialog.Builder(this)
            .setTitle("Select Project")
            .setItems(projectNames) { _, which ->
                currentProject = projects[which]
                showProjectStructure(currentProject!!)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun showProjectStructure(project: Project) {
        lifecycleScope.launch {
            val result = compiler.generateProjectStructure(project)
            
            if (result.isSuccess) {
                val structure = result.getOrNull() ?: ""
                
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Project: ${project.name}")
                    .setMessage(structure)
                    .setPositiveButton("Open Files") { _, _ ->
                        showFileList(project)
                    }
                    .setNegativeButton("Build") { _, _ ->
                        buildProject(project)
                    }
                    .setNeutralButton("Close", null)
                    .show()
            } else {
                Toast.makeText(this@MainActivity, "Cannot show structure", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun showFileList(project: Project) {
        val srcDir = project.getSrcDir()
        val files = FileManager.getFiles(srcDir)
        
        if (files.isEmpty()) {
            Toast.makeText(this, "No files in project", Toast.LENGTH_SHORT).show()
            return
        }
        
        val fileNames = files.map { 
            if (it.isDirectory) "📁 ${it.name}" else "📄 ${it.name}" 
        }.toTypedArray()
        
        AlertDialog.Builder(this)
            .setTitle("Select File")
            .setItems(fileNames) { _, which ->
                val selected = files[which]
                if (selected.isDirectory) {
                    // For simplicity, show files in subdirectory
                    val subFiles = FileManager.getFiles(File(selected.path))
                    // In real app, would navigate to subdirectory
                    Toast.makeText(this, "Subdirectories not fully supported yet", Toast.LENGTH_SHORT).show()
                } else {
                    openFile(File(selected.path))
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun openFile(file: File) {
        currentFile = file
        
        // In a real app, this would open the editor activity
        // For now, show a dialog with file content
        val contentResult = FileManager.getFileContent(file)
        
        if (contentResult.isSuccess) {
            val content = contentResult.getOrNull() ?: ""
            
            val editor = CodeEditorView(this)
            editor.loadFile(file)
            
            AlertDialog.Builder(this)
                .setTitle("Editing: ${file.name}")
                .setView(editor)
                .setPositiveButton("Save") { _, _ ->
                    val saveResult = editor.saveFile()
                    if (saveResult.isSuccess) {
                        Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "Save failed", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        } else {
            Toast.makeText(this, "Cannot open file", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun buildProject(project: Project) {
        lifecycleScope.launch {
            Toast.makeText(this@MainActivity, "Building...", Toast.LENGTH_SHORT).show()
            
            val result = compiler.compileProject(project)
            
            if (result.success) {
                Toast.makeText(this@MainActivity, "Build successful!", Toast.LENGTH_LONG).show()
                
                result.apkPath?.let { apkPath ->
                    showApkOptions(apkPath)
                }
            } else {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Build Failed")
                    .setMessage("Errors:\n${result.errors}\n\nOutput:\n${result.output.takeLast(500)}")
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }
    
    private fun showApkOptions(apkPath: String) {
        AlertDialog.Builder(this)
            .setTitle("APK Built Successfully")
            .setMessage("APK location: $apkPath")
            .setPositiveButton("Install") { _, _ ->
                lifecycleScope.launch {
                    val result = compiler.installApk(currentProject!!, apkPath)
                    Toast.makeText(this@MainActivity, result.getOrNull() ?: "Install failed", Toast.LENGTH_LONG).show()
                }
            }
            .setNegativeButton("Share") { _, _ ->
                // Share APK
                Toast.makeText(this, "Share functionality would go here", Toast.LENGTH_SHORT).show()
            }
            .setNeutralButton("OK", null)
            .show()
    }
    
    private fun checkProjects() {
        val projects = ProjectManager.getProjects()
        if (projects.isNotEmpty()) {
            Toast.makeText(this, "Found ${projects.size} existing project(s)", Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onBackPressed() {
        if (currentFile != null || currentProject != null) {
            AlertDialog.Builder(this)
                .setTitle("Exit IDE?")
                .setMessage("Are you sure you want to exit? Any unsaved changes will be lost.")
                .setPositiveButton("Exit") { _, _ ->
                    super.onBackPressed()
                }
                .setNegativeButton("Cancel", null)
                .show()
        } else {
            super.onBackPressed()
        }
    }
}
