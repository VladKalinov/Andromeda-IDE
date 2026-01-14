# Andromeda IDE - Android IDE на Kotlin

<p align="center">
  <a href="https://github.com/YOUR_USERNAME/Andromeda_Ide/actions/workflows/build.yml">
    <img src="https://github.com/YOUR_USERNAME/Andromeda_Ide/actions/workflows/build.yml/badge.svg" alt="Build Status">
  </a>
  <a href="https://github.com/YOUR_USERNAME/Andromeda_Ide/blob/main/LICENSE">
    <img src="https://img.shields.io/github/license/YOUR_USERNAME/Andromeda_Ide" alt="License">
  </a>
  <a href="https://github.com/YOUR_USERNAME/Andromeda_Ide/releases">
    <img src="https://img.shields.io/github/v/release/YOUR_USERNAME/Andromeda_Ide" alt="Release">
  </a>
</p>

> **⚠️ Важно:** Замените `YOUR_USERNAME` на ваше имя пользователя GitHub!


Базовая Android IDE с поддержкой Android 9-16.1, написанная на Kotlin.

## 🚀 Основные возможности

- **Редактор кода** с поддержкой Kotlin, Java, XML
- **Создание проектов** Android с разными шаблонами
- **Компиляция Kotlin** через Gradle
- **Файловый менеджер** для навигации по проекту
- **Поддержка Android 9+** (API 28+)

## 📋 Требования

- Android 9.0 (API 28) или выше
- Разрешения на чтение/запись файлов
- Доступ к внешнему хранилищу

## 🏗️ Структура проекта

```
Andromeda_Ide/
├── build.gradle.kts          # Root build file
├── settings.gradle.kts       # Project settings
├── app/
│   ├── build.gradle.kts      # App module build file
│   └── src/
│       ├── main/
│           ├── AndroidManifest.xml
│           ├── java/com/andromeda/ide/
│           │   ├── models/           # Data models
│           │   │   └── Project.kt
│           │   ├── utils/            # Utilities
│           │   │   ├── ProjectManager.kt
│           │   │   ├── FileManager.kt
│           │   │   ├── GradleWrapper.kt
│           │   │   └── Extensions.kt
│           │   ├── editor/           # Code editor
│           │   │   └── CodeEditorView.kt
│           │   ├── compiler/         # Kotlin compiler
│           │   │   └── KotlinCompiler.kt
│           │   └── ui/               # UI components
│           │       └── MainActivity.kt
│           └── res/                  # Resources
│               ├── values/
│               │   ├── strings.xml
│               │   ├── colors.xml
│               │   └── styles.xml
│               └── layout/           # XML layouts (optional)
```

## 🛠️ Технологии

- **Kotlin 2.0.0** - основной язык разработки
- **Android SDK 34** - целевая платформа
- **AndroidX** - современные библиотеки
- **Coroutines** - асинхронные операции
- **Rosemoe Code Editor** - редактор кода
- **Gradle** - система сборки

## 📱 Поддержка версий Android

- ✅ Android 9.0 (API 28) - минимальная
- ✅ Android 10 (API 29)
- ✅ Android 11 (API 30)
- ✅ Android 12 (API 31-32)
- ✅ Android 13 (API 33)
- ✅ Android 14 (API 34)
- ✅ Android 15 (API 35)
- ✅ Android 16 (API 36)

## 🎯 Поддерживаемые шаблоны проектов

1. **Empty Project** - Пустой проект с базовой структурой
2. **Basic Activity** - Простое Android приложение с Activity
3. **Compose Activity** - Современное приложение на Jetpack Compose
4. **Library** - Android библиотека

## 📝 Форматы файлов

- `.kt` - Kotlin source files
- `.java` - Java source files
- `.xml` - Android manifests, layouts, resources
- `.gradle`, `.gradle.kts` - Gradle build files
- `.json`, `.txt`, `.md` - Текстовые файлы

## 🚀 Как использовать

### Создание проекта

1. Запустите приложение
2. Выберите "Create New"
3. Выберите шаблон проекта
4. Введите имя проекта
5. Проект будет создан в `/storage/emulated/0/AndromedaProjects/`

### Редактирование кода

1. Откройте проект
2. Выберите файл из списка
3. Редактируйте код в диалоговом окне
4. Нажмите "Save" для сохранения

### Сборка проекта

1. Откройте проект
2. Нажмите "Build"
3. Дождитесь завершения компиляции
4. APK будет создан в `build/outputs/apk/debug/`

## ⚠️ Ограничения

- **Gradle Wrapper**: Требует установки Gradle на устройстве
- **Компиляция**: Может требовать много ресурсов
- **Файловая система**: Ограничен доступ к внешнему хранилищу
- **UI**: Базовый интерфейс на диалогах

## 🔧 Предполагаемые улучшения

- [ ] Полноценный UI с навигацией
- [ ] Поддержка Jetpack Compose Preview
- [ ] Интеграция с ADB для установки
- [ ] Автодополнение кода
- [ ] Подсветка синтаксиса
- [ ] Git интеграция
- [ ] Поддержка нескольких открытых файлов
- [ ] Темная/светлая тема

## 📦 Зависимости

```kotlin
// Android Core
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat:1.6.1")
implementation("com.google.android.material:material:1.11.0")

// Code Editor
implementation("io.github.rosemoe:code-editor:2.0.0")
implementation("io.github.rosemoe:code-editor-languages:2.0.0")

// Kotlin
implementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.0")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

// Utilities
implementation("commons-io:commons-io:2.15.1")
implementation("com.google.code.gson:gson:2.10.1")
```

## 📄 Лицензия

Это учебный проект для демонстрации возможностей Android разработки.

## 🚀 Быстрый старт

### Для пользователей

1. Скачайте последний APK из [Releases](https://github.com/yourusername/Andromeda_Ide/releases)
2. Установите на Android устройство (9.0+)
3. Предоставьте разрешения на доступ к файлам
4. Начните создавать проекты!

### Для разработчиков

1. Клонируйте репозиторий:
   ```bash
   git clone https://github.com/yourusername/Andromeda_Ide.git
   cd Andromeda_Ide
   ```

2. Запустите скрипт настройки:
   ```bash
   chmod +x setup.sh
   ./setup.sh
   ```

3. Откройте в Android Studio и запустите!

## 🔄 Автоматическая сборка (GitHub Actions)

Проект настроен для автоматической сборки при каждом push/PR:

- **Сборка**: Автоматически компилирует APK
- **Тесты**: Запускает unit тесты
- **Релизы**: Создает GitHub Release с APK
- **Артефакты**: APK доступен для скачивания после сборки

### Статусы сборки
- ✅ Main branch: Стабильная версия
- ✅ Develop branch: Версия для разработки
- ✅ Pull Requests: Проверка перед слиянием

## 🤝 Вклад

Добро пожаловать в мир Andromeda IDE! 🚀

Хотите помочь проекту? См. [CONTRIBUTING.md](CONTRIBUTING.md) для подробностей.
