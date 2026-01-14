# 🚀 Быстрый старт с Andromeda IDE

## Для пользователей

### 1. Установка
- Скачайте `app-debug.apk` из [Releases](https://github.com/YOUR_USERNAME/Andromeda_Ide/releases)
- Установите на Android устройство (требуется Android 9.0+)
- При первом запуске предоставьте разрешения на доступ к файлам

### 2. Создание первого проекта
1. Откройте Andromeda IDE
2. Нажмите "Create New"
3. Выберите шаблон "Basic Activity"
4. Введите имя проекта (например, "MyFirstApp")
5. Нажмите "Create"

### 3. Редактирование кода
1. В меню проекта выберите "Open Files"
2. Выберите `MainActivity.kt`
3. Измените текст в `TextView`
4. Нажмите "Save"

### 4. Сборка APK
1. В меню проекта выберите "Build"
2. Дождитесь завершения сборки
3. APK появится в папке проекта

## Для разработчиков

### Настройка окружения

```bash
# 1. Клонируйте репозиторий
   git clone https://github.com/YOUR_USERNAME/Andromeda_Ide.git
cd Andromeda_Ide

# 2. Запустите скрипт настройки
chmod +x setup.sh
./setup.sh

# 3. Откройте в Android Studio
# File > Open > Выберите проект
```

### Запуск приложения

```bash
# Сборка debug APK
./dev.sh build

# Запуск тестов
./dev.sh test

# Установка на устройство (если подключено)
./dev.sh install

# Очистка сборки
./dev.sh clean
```

### Структура проекта

```
Andromeda_Ide/
├── app/src/main/java/com/andromeda/ide/
│   ├── models/      # Модели данных
│   ├── utils/       # Утилиты (ProjectManager, FileManager)
│   ├── editor/      # Редактор кода
│   ├── compiler/    # Компилятор Kotlin
│   └── ui/          # UI компоненты
├── .github/         # GitHub Actions и шаблоны
├── setup.sh         # Скрипт настройки
└── dev.sh           # Скрипт разработки
```

### GitHub Actions

При push/PR автоматически:
- ✅ Собирается APK
- ✅ Запускаются тесты
- ✅ Создается Release (для main ветки)

### Как внести вклад

1. Создайте ветку: `git checkout -b feature/your-feature`
2. Внесите изменения
3. Запустите тесты: `./dev.sh test`
4. Создайте Pull Request

См. [CONTRIBUTING.md](CONTRIBUTING.md) для подробностей.

## 📚 Полезные ссылки

- [Полная документация](README.md)
- [CONTRIBUTING.md](CONTRIBUTING.md) - правила вклада
- [GitHub Issues](https://github.com/YOUR_USERNAME/Andromeda_Ide/issues) - баги и фичи
- [Discussions](https://github.com/YOUR_USERNAME/Andromeda_Ide/discussions) - обсуждения

## 🆘 Нужна помощь?

- Откройте [Issue](https://github.com/YOUR_USERNAME/Andromeda_Ide/issues/new/choose)
- Проверьте [обсуждения](https://github.com/YOUR_USERNAME/Andromeda_Ide/discussions)
- Прочтите [CONTRIBUTING.md](CONTRIBUTING.md)

---

**Готовы начать?** 🚀

Выберите свой путь:
- **Пользователь**: Скачайте APK и начните создавать!
- **Разработчик**: Запустите `./setup.sh` и вносите изменения!
