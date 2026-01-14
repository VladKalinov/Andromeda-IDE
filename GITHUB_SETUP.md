# 📋 Инструкция по настройке GitHub репозитория

Этот файл поможет вам правильно настроить репозиторий Andromeda IDE на GitHub.

## 🚀 Быстрая настройка

### 1. Создайте новый репозиторий на GitHub

1. Перейдите на [github.com/new](https://github.com/new)
2. Название репозитория: `Andromeda_Ide`
3. Описание: `Basic Android IDE with Kotlin support for Android 9-16.1`
4. Выберите: **Public** или **Private**
5. ✅ Initialize with README (можно снять, у нас есть свой)
6. ✅ Add .gitignore (можно снять, у нас есть свой)
7. ✅ Choose license (можно снять, у нас есть свой)
8. Нажмите **Create repository**

### 2. Настройте локальный Git

```bash
# Перейдите в папку проекта
cd Andromeda_Ide

# Добавьте remote (замените YOUR_USERNAME)
git remote add origin https://github.com/YOUR_USERNAME/Andromeda_Ide.git

# Переименуйте основную ветку (если нужно)
git branch -M main

# Добавьте все файлы
git add .

# Создайте первый коммит
git commit -m "Initial commit: Andromeda IDE with full GitHub setup"

# Загрузите на GitHub
git push -u origin main
```

### 3. Настройте GitHub Actions

После первого push workflow автоматически запустится. Проверьте:
1. Перейдите в **Actions** в вашем репозитории
2. Должен быть workflow "Build Android APK"
3. Если он не запустился, проверьте файл `.github/workflows/build.yml`

### 4. Настройте ветки (опционально)

```bash
# Создайте develop ветку
git checkout -b develop
git push -u origin develop

# Настройте правила веток в GitHub:
# Settings > Branches > Add rule
# - Require pull request reviews
# - Require status checks
# - Require branches to be up to date
```

### 5. Настройте шаблоны

GitHub автоматически использует файлы из `.github/`:
- **Issues**: `.github/ISSUE_TEMPLATE/`
- **Pull Requests**: `.github/pull_request_template.md`

### 6. Проверьте badges в README

Обновите ссылки в `README.md`:
```markdown
# Замените на ваши ссылки
https://github.com/YOUR_USERNAME/Andromeda_Ide/actions
https://github.com/YOUR_USERNAME/Andromeda_Ide/blob/main/LICENSE
https://github.com/YOUR_USERNAME/Andromeda_Ide/releases
```

## 🎯 Что должно получиться

### Структура репозитория
```
Andromeda_Ide/
├── .github/
│   ├── workflows/
│   │   └── build.yml          # Автоматическая сборка
│   ├── ISSUE_TEMPLATE/
│   │   ├── bug_report.md      # Шаблон бага
│   │   └── feature_request.md # Шаблон фичи
│   └── pull_request_template.md # Шаблон PR
├── app/                        # Android приложение
│   ├── src/main/
│   │   ├── java/com/andromeda/ide/
│   │   └── res/
│   └── build.gradle.kts
├── build.gradle.kts           # Root build
├── settings.gradle.kts        # Project settings
├── .gitignore                 # Git ignore
├── LICENSE                    # MIT License
├── README.md                  # Основная документация
├── QUICK_START.md             # Быстрый старт
├── CONTRIBUTING.md            # Правила вклада
├── setup.sh                   # Скрипт настройки
└── dev.sh                     # Скрипт разработки (создается setup.sh)
```

### Автоматические функции

При каждом push/PR в main/develop:
- ✅ Сборка APK
- ✅ Запуск тестов
- ✅ Проверка кода
- ✅ Создание Release (для main)

### Ручные функции

- **Создать Release**: Вручную через GitHub UI
- **Запустить workflow**: Actions > Build Android APK > Run workflow
- **Посмотреть артефакты**: В каждом workflow run

## 🔧 Дополнительная настройка

### Secrets для GitHub Actions (опционально)

Если нужно подписывать APK:
1. Settings > Secrets and variables > Actions
2. Добавить:
   - `KEYSTORE`: base64 encoded keystore
   - `KEYSTORE_PASSWORD`: пароль
   - `KEY_ALIAS`: alias ключа
   - `KEY_PASSWORD`: пароль ключа

### GitHub Pages (опционально)

Для документации:
1. Settings > Pages
2. Source: Deploy from branch
3. Branch: main, folder: /docs

### Code Owners

Создайте `.github/CODEOWNERS`:
```
* @YOUR_USERNAME
```

## 🚨 Важные замечания

### Безопасность
- ❌ НЕ коммитьте `local.properties`
- ❌ НЕ коммитьте ключи/пароли
- ✅ Используйте GitHub Secrets для чувствительных данных

### Лицензия
- ✅ MIT License уже настроен
- ✅ Все вклады должны быть совместимы

### Issues & PR
- ✅ Используйте шаблоны
- ✅ Описывайте изменения подробно
- ✅ Тестируйте перед PR

## 🎉 После настройки

1. ✅ Репозиторий создан
2. ✅ GitHub Actions работает
3. ✅ Первый Release создан
4. ✅ Можно скачивать APK

### Следующие шаги

- [ ] Добавить описание в репозиторий
- [ ] Настроить Topics (теги)
- [ ] Добавить в проекты (Projects)
- [ ] Пригласить контрибьюторов
- [ ] Поделиться в соцсетях

## 📞 Поддержка

Если что-то не работает:
1. Проверьте логи Actions
2. Проверьте Permissions в Settings
3. Откройте Issue с меткой `setup`

---

**Готово!** 🚀

Теперь у вас есть полноценный GitHub репозиторий с:
- Автоматической сборкой
- Шаблонами для Issues/PR
- Документацией
- Лицензией
- Скриптами для разработки
