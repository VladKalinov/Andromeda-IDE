# 📦 Развертывание Andromeda IDE

Полная инструкция по развертыванию проекта на GitHub и использованию.

## 🎯 Быстрый старт (3 шага)

### Шаг 1: Подготовка файлов
```bash
# У вас уже есть все файлы!
# Проверьте структуру:
ls -la
```

### Шаг 2: Создание репозитория
1. Перейдите на [github.com/new](https://github.com/new)
2. Название: `Andromeda_Ide`
3. Создайте репозиторий

### Шаг 3: Загрузка на GitHub
```bash
# В терминале:
git remote add origin https://github.com/YOUR_USERNAME/Andromeda_Ide.git
git branch -M main
git add .
git commit -m "Initial commit"
git push -u origin main
```

**Готово!** GitHub Actions автоматически соберет APK.

## 📋 Полный список файлов

### Основные файлы
- ✅ `build.gradle.kts` - Конфигурация Gradle
- ✅ `settings.gradle.kts` - Настройки проекта
- ✅ `app/build.gradle.kts` - Конфигурация приложения
- ✅ `app/src/main/AndroidManifest.xml` - Манифест

### Код приложения
- ✅ `app/src/main/java/com/andromeda/ide/models/Project.kt`
- ✅ `app/src/main/java/com/andromeda/ide/utils/ProjectManager.kt`
- ✅ `app/src/main/java/com/andromeda/ide/utils/FileManager.kt`
- ✅ `app/src/main/java/com/andromeda/ide/utils/GradleWrapper.kt`
- ✅ `app/src/main/java/com/andromeda/ide/utils/Extensions.kt`
- ✅ `app/src/main/java/com/andromeda/ide/editor/CodeEditorView.kt`
- ✅ `app/src/main/java/com/andromeda/ide/compiler/KotlinCompiler.kt`
- ✅ `app/src/main/java/com/andromeda/ide/ui/MainActivity.kt`
- ✅ `app/src/main/java/com/andromeda/ide/ui/PermissionManager.kt`

### Ресурсы
- ✅ `app/src/main/res/values/strings.xml`
- ✅ `app/src/main/res/values/colors.xml`
- ✅ `app/src/main/res/values/styles.xml`
- ✅ `app/src/main/res/drawable/ic_launcher_background.xml`
- ✅ `app/src/main/res/drawable/ic_launcher_foreground.xml`
- ✅ `app/src/main/res/mipmap-*/ic_launcher.xml`

### GitHub
- ✅ `.github/workflows/build.yml` - CI/CD
- ✅ `.github/ISSUE_TEMPLATE/bug_report.md`
- ✅ `.github/ISSUE_TEMPLATE/feature_request.md`
- ✅ `.github/pull_request_template.md`

### Документация
- ✅ `README.md` - Основная документация
- ✅ `QUICK_START.md` - Быстрый старт
- ✅ `CONTRIBUTING.md` - Правила вклада
- ✅ `GITHUB_SETUP.md` - Настройка GitHub
- ✅ `DEPLOYMENT.md` - Этот файл

### Скрипты
- ✅ `setup.sh` - Настройка проекта
- ✅ `.gitignore` - Игнорирование файлов
- ✅ `LICENSE` - Лицензия MIT

## 🔄 Рабочий процесс

### Для пользователей
```
1. Скачать APK из Releases
2. Установить на Android 9+
3. Создать проект
4. Редактировать код
5. Собрать APK
```

### Для разработчиков
```
1. git clone
2. ./setup.sh
3. Открыть в Android Studio
4. Вносить изменения
5. ./dev.sh build
6. git push
```

### Автоматика (GitHub Actions)
```
1. Push/PR → Автоматическая сборка
2. Main branch → Release с APK
3. Все ветки → Тесты
```

## 🎯 Что делает каждый файл

### `setup.sh`
- Проверяет Git и Android Studio
- Инициализирует репозиторий
- Создает `dev.sh`
- Создает `local.properties` шаблон

### `dev.sh` (создается setup.sh)
- `./dev.sh build` - Собрать APK
- `./dev.sh test` - Запустить тесты
- `./dev.sh install` - Установить на устройство
- `./dev.sh clean` - Очистить сборку

### `.github/workflows/build.yml`
- Собирает APK при push/PR
- Запускает тесты
- Создает Release (для main)
- Сохраняет артефакты

## 🔧 Отладка

### Проблема: Сборка не запускается
```bash
# Проверьте workflow
cat .github/workflows/build.yml

# Проверьте permissions в GitHub
# Settings > Actions > General > Workflow permissions
```

### Проблема: Gradle ошибки
```bash
# Очистите кэш
./gradlew clean
./gradlew --stop

# Проверьте версии
cat app/build.gradle.kts
```

### Проблема: Разрешения на Android
- Проверьте `AndroidManifest.xml`
- Проверьте `PermissionManager.kt`
- Убедитесь, что Android 9+

## 📊 Метрики проекта

- **Поддержка**: Android 9-16.1 (API 28-36)
- **Язык**: Kotlin 2.0.0
- **SDK**: 34
- **Минимальный API**: 28
- **Лицензия**: MIT
- **Размер**: ~5-10 MB (APK)

## 🚀 После развертывания

### 1. Проверка
```bash
# Actions должны быть зелеными
# Releases должен появиться APK
```

### 2. Документация
- [ ] Обновить ссылки в README.md
- [ ] Добавить описание репозитория
- [ ] Настроить Topics

### 3. Сообщество
- [ ] Пригласить контрибьюторов
- [ ] Настроить Discussions
- [ ] Добавить в Projects

## 📞 Получение помощи

### Если застряли
1. Проверьте `QUICK_START.md`
2. Проверьте `CONTRIBUTING.md`
3. Проверьте `GITHUB_SETUP.md`
4. Откройте Issue

### Ресурсы
- [GitHub Docs](https://docs.github.com/)
- [Android Docs](https://developer.android.com/)
- [Kotlin Docs](https://kotlinlang.org/docs/)

---

**Удачи с Andromeda IDE!** 🎉

Пусть ваш код всегда компилируется с первого раза! ✨
