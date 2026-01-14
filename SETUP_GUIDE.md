# 🚀 Andromeda IDE - Полный гайд по настройке GitHub

Этот файл поможет вам быстро настроить репозиторий Andromeda IDE на GitHub и начать работу.

## ⚡ Быстрый старт (5 минут)

### 1️⃣ Создайте репозиторий на GitHub

1. Перейдите на [github.com/new](https://github.com/new)
2. Заполните форму:
   - **Repository name**: `Andromeda_Ide`
   - **Description**: `Basic Android IDE with Kotlin support for Android 9-16.1`
   - **Visibility**: Public или Private (на ваш выбор)
   - ✅ **Initialize with README** - СНИМИТЕ галочку!
   - ✅ **Add .gitignore** - СНИМИТЕ галочку!
   - ✅ **Choose license** - СНИМИТЕ галочку!
3. Нажмите **Create repository**

### 2️⃣ Настройте Git локально

```bash
# Перейдите в папку проекта
cd /путь/к/Andromeda_Ide

# Добавьте remote (ЗАМЕНИТЕ YOUR_USERNAME!)
git remote add origin https://github.com/YOUR_USERNAME/Andromeda_Ide.git

# Переименуйте ветку
git branch -M main

# Добавьте все файлы
git add .

# Создайте коммит
git commit -m "Initial commit: Andromeda IDE with full GitHub setup"

# Отправьте на GitHub
git push -u origin main
```

### 3️⃣ Проверьте GitHub Actions

1. Перейдите в репозиторий на GitHub
2. Нажмите **Actions** → **Build Android APK**
3. Должен запуститься workflow
4. Если зеленый ✅ - всё отлично!

### 4️⃣ Скачайте APK

После успешной сборки:
1. Перейдите в **Releases**
2. Скачайте `app-debug.apk`
3. Установите на Android устройство (9.0+)

## 📁 Что должно получиться

### Структура репозитория
```
Andromeda_Ide/
├── .github/
│   ├── workflows/
│   │   └── build.yml              # ✅ Автоматическая сборка
│   ├── ISSUE_TEMPLATE/
│   │   ├── bug_report.md          # ✅ Шаблон бага
│   │   └── feature_request.md     # ✅ Шаблон фичи
│   └── pull_request_template.md   # ✅ Шаблон PR
├── app/                            # ✅ Android приложение
│   ├── src/main/
│   │   ├── java/com/andromeda/ide/
│   │   │   ├── models/            # ✅ Модели данных
│   │   │   ├── utils/             # ✅ Утилиты
│   │   │   ├── editor/            # ✅ Редактор
│   │   │   ├── compiler/          # ✅ Компилятор
│   │   │   └── ui/                # ✅ UI компоненты
│   │   └── res/                   # ✅ Ресурсы
│   └── build.gradle.kts           # ✅ Конфигурация
├── build.gradle.kts               # ✅ Root build
├── settings.gradle.kts            # ✅ Настройки
├── .gitignore                     # ✅ Игнорирование
├── LICENSE                        # ✅ MIT License
├── README.md                      # ✅ Документация
├── QUICK_START.md                 # ✅ Быстрый старт
├── CONTRIBUTING.md                # ✅ Правила вклада
├── GITHUB_SETUP.md                # ✅ Настройка GitHub
├── DEPLOYMENT.md                  # ✅ Развертывание
├── SETUP_GUIDE.md                 # ✅ Этот файл
└── setup.sh                       # ✅ Скрипт настройки
```

## 🎯 Что делает каждый файл

| Файл | Назначение |
|------|------------|
| `.github/workflows/build.yml` | Автоматически собирает APK при push/PR |
| `setup.sh` | Настраивает проект, создает `dev.sh` |
| `dev.sh` | Удобные команды: build, test, install, clean |
| `README.md` | Основная документация на русском |
| `QUICK_START.md` | Быстрый старт для пользователей и разработчиков |
| `CONTRIBUTING.md` | Как вносить вклад в проект |
| `GITHUB_SETUP.md` | Подробная настройка GitHub |
| `DEPLOYMENT.md` | Полное развертывание и отладка |

## 🔧 После настройки

### Для пользователей
```bash
# 1. Скачать APK из Releases
# 2. Установить на Android 9+
# 3. Запустить приложение
# 4. Создать проект
# 5. Редактировать код
# 6. Собрать APK
```

### Для разработчиков
```bash
# 1. Клонировать репозиторий
git clone https://github.com/YOUR_USERNAME/Andromeda_Ide.git

# 2. Запустить настройку
cd Andromeda_Ide
chmod +x setup.sh
./setup.sh

# 3. Открыть в Android Studio
# File > Open > Выберите проект

# 4. Вносить изменения

# 5. Собрать и протестировать
./dev.sh build
./dev.sh test

# 6. Загрузить на GitHub
git add .
git commit -m "feat: your feature"
git push
```

## 🚨 Важные замечания

### Безопасность
- ❌ **НЕ** коммитьте `local.properties`
- ❌ **НЕ** коммитьте ключи/пароли
- ✅ Используйте GitHub Secrets для чувствительных данных

### Ссылки в документации
Во всех файлах замените `YOUR_USERNAME` на ваше имя пользователя GitHub:
- `https://github.com/YOUR_USERNAME/Andromeda_Ide/...`

### GitHub Actions Permissions
Если workflow не запускается:
1. Settings → Actions → General
2. Workflow permissions → Read and write permissions

## 📊 Метрики проекта

- **Android**: 9.0+ (API 28-36)
- **Язык**: Kotlin 2.0.0
- **SDK**: 34
- **Лицензия**: MIT
- **Размер APK**: ~5-10 MB

## 🎉 Готово!

После выполнения этих шагов у вас будет:
- ✅ Полностью настроенный GitHub репозиторий
- ✅ Автоматическая сборка APK
- ✅ Шаблоны для Issues и PR
- ✅ Полная документация
- ✅ Возможность скачивать и устанавливать APK

## 🆘 Нужна помощь?

- **Быстрый старт**: `QUICK_START.md`
- **GitHub настройка**: `GITHUB_SETUP.md`
- **Развертывание**: `DEPLOYMENT.md`
- **Вклад**: `CONTRIBUTING.md`
- **Issues**: [Создать Issue](https://github.com/YOUR_USERNAME/Andromeda_Ide/issues/new/choose)

---

**Удачи с Andromeda IDE!** 🚀

*Пусть ваш код всегда компилируется с первого раза!*
