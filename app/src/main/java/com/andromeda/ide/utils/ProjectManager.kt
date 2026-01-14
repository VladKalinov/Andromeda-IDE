package com.andromeda.ide.utils

import com.andromeda.ide.models.Project
import com.andromeda.ide.models.ProjectTemplate
import com.andromeda.ide.models.ProjectType
import java.io.File

class ProjectManager {
    
    companion object {
        private const val PROJECTS_DIR = "AndromedaProjects"
        
        fun getProjectsDirectory(): File {
            val externalStorage = File("/storage/emulated/0")
            val projectsDir = File(externalStorage, PROJECTS_DIR)
            if (!projectsDir.exists()) {
                projectsDir.mkdirs()
            }
            return projectsDir
        }
        
        fun createProject(
            name: String,
            template: ProjectTemplate,
            packageName: String = "com.andromeda.$name"
        ): Result<Project> {
            return try {
                val projectsDir = getProjectsDirectory()
                val projectDir = File(projectsDir, name)
                
                if (projectDir.exists()) {
                    return Result.failure(Exception("Project already exists"))
                }
                
                projectDir.mkdirs()
                
                // Create basic project structure
                createProjectStructure(projectDir, packageName, template.type)
                
                val project = Project(
                    name = name,
                    path = projectDir.absolutePath,
                    packageName = packageName
                )
                
                Result.success(project)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
        
        private fun createProjectStructure(
            projectDir: File,
            packageName: String,
            type: ProjectType
        ) {
            // Create directories
            val srcDir = File(projectDir, "src/main/java/${packageName.replace(".", "/")}")
            srcDir.mkdirs()
            
            val resDir = File(projectDir, "src/main/res")
            resDir.mkdirs()
            
            val layoutDir = File(resDir, "layout")
            layoutDir.mkdirs()
            
            val valuesDir = File(resDir, "values")
            valuesDir.mkdirs()
            
            // Create AndroidManifest.xml
            createAndroidManifest(projectDir, packageName)
            
            // Create build.gradle.kts
            createBuildGradle(projectDir, packageName)
            
            // Create main activity based on template
            when (type) {
                ProjectType.BASIC_ACTIVITY -> createBasicActivity(srcDir, packageName)
                ProjectType.COMPOSE_ACTIVITY -> createComposeActivity(srcDir, packageName)
                ProjectType.LIBRARY -> createLibraryClass(srcDir, packageName)
                ProjectType.EMPTY -> createEmptyProject(srcDir, packageName)
            }
            
            // Create strings.xml
            createStringsXml(valuesDir)
        }
        
        private fun createAndroidManifest(projectDir: File, packageName: String) {
            val manifest = """<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="$packageName">

    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
    <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:theme="@style/Theme.AppCompat.Light.DarkActionBar">
        
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>"""
            
            File(projectDir, "src/main/AndroidManifest.xml").writeText(manifest)
        }
        
        private fun createBuildGradle(projectDir: File, packageName: String) {
            val buildGradle = """plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "$packageName"
    compileSdk = 34

    defaultConfig {
        applicationId = "$packageName"
        minSdk = 28
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity-ktx:1.8.2")
    
    // Compose (optional)
    implementation(platform("androidx.compose:compose-bom:2024.01.00"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
}
"""
            
            File(projectDir, "build.gradle.kts").writeText(buildGradle)
        }
        
        private fun createBasicActivity(srcDir: File, packageName: String) {
            val activity = """package $packageName

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }
        
        val textView = TextView(this).apply {
            text = "Welcome to Andromeda IDE!"
            textSize = 20f
            setPadding(0, 0, 0, 32)
        }
        
        val button = Button(this).apply {
            text = "Click me"
            setOnClickListener {
                textView.text = "Hello from Andromeda IDE!"
            }
        }
        
        layout.addView(textView)
        layout.addView(button)
        
        setContentView(layout)
    }
}"""
            
            File(srcDir, "MainActivity.kt").writeText(activity)
        }
        
        private fun createComposeActivity(srcDir: File, packageName: String) {
            val activity = """package $packageName

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting("Andromeda IDE")
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var clicked by remember { mutableStateOf(false) }
    
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (clicked) "Hello $name!" else "Welcome to $name",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { clicked = !clicked }) {
            Text("Click me")
        }
    }
}"""
            
            File(srcDir, "MainActivity.kt").writeText(activity)
        }
        
        private fun createLibraryClass(srcDir: File, packageName: String) {
            val library = """package $packageName

class AndromedaLibrary {
    companion object {
        fun hello(): String {
            return "Hello from Andromeda Library!"
        }
        
        fun version(): String {
            return "1.0.0"
        }
    }
}"""
            
            File(srcDir, "AndromedaLibrary.kt").writeText(library)
        }
        
        private fun createEmptyProject(srcDir: File, packageName: String) {
            val main = """package $packageName

fun main() {
    println("Andromeda IDE - Empty Project")
}"""
            
            File(srcDir, "Main.kt").writeText(main)
        }
        
        private fun createStringsXml(valuesDir: File) {
            val strings = """<resources>
    <string name="app_name">Andromeda Project</string>
</resources>"""
            
            File(valuesDir, "strings.xml").writeText(strings)
        }
        
        fun getProjects(): List<Project> {
            val projectsDir = getProjectsDirectory()
            return projectsDir.listFiles { file -> file.isDirectory && File(file, "build.gradle.kts").exists() }
                ?.map { dir ->
                    val name = dir.name
                    val packageName = extractPackageName(File(dir, "src/main/AndroidManifest.xml"))
                    Project(name, dir.absolutePath, packageName = packageName)
                } ?: emptyList()
        }
        
        private fun extractPackageName(manifestFile: File): String {
            return if (manifestFile.exists()) {
                val content = manifestFile.readText()
                val regex = """package="([^"]+)"""".toRegex()
                regex.find(content)?.groupValues?.get(1) ?: "com.andromeda.project"
            } else {
                "com.andromeda.project"
            }
        }
        
        fun deleteProject(project: Project): Boolean {
            return project.getProjectDir().deleteRecursively()
        }
        
        fun renameProject(project: Project, newName: String): Result<Project> {
            return try {
                val newDir = File(project.getProjectDir().parentFile, newName)
                if (newDir.exists()) {
                    return Result.failure(Exception("Project with name '$newName' already exists"))
                }
                
                if (project.getProjectDir().renameTo(newDir)) {
                    Result.success(project.copy(name = newName, path = newDir.absolutePath))
                } else {
                    Result.failure(Exception("Failed to rename project"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
