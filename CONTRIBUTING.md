# Contributing to Andromeda IDE

Thank you for your interest in contributing to Andromeda IDE! 🚀

## 📋 Table of Contents

- [Getting Started](#getting-started)
- [Development Setup](#development-setup)
- [Project Structure](#project-structure)
- [Coding Guidelines](#coding-guidelines)
- [Pull Request Process](#pull-request-process)
- [Reporting Issues](#reporting-issues)
- [Feature Requests](#feature-requests)

## Getting Started

Andromeda IDE is a basic Android IDE written in Kotlin, supporting Android 9-16.1. It's built for developers who want to code on the go!

### Prerequisites

- Android Studio 2023.1.1 or higher
- JDK 17
- Android SDK API 34
- Kotlin 2.0.0

## Development Setup

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/Andromeda_Ide.git
cd Andromeda_Ide
```

### 2. Open in Android Studio

Open the project in Android Studio. It should sync automatically with Gradle.

### 3. Build the Project

```bash
./gradlew build
```

### 4. Run the Application

- Connect an Android device (Android 9+ required) or start an emulator
- Run the `app` configuration from Android Studio
- Or use command line: `./gradlew installDebug`

## Project Structure

```
Andromeda_Ide/
├── .github/workflows/      # GitHub Actions workflows
├── app/
│   ├── src/main/
│   │   ├── java/com/andromeda/ide/
│   │   │   ├── models/     # Data models (Project, FileItem, etc.)
│   │   │   ├── utils/      # Utilities (ProjectManager, FileManager, etc.)
│   │   │   ├── editor/     # Code editor components
│   │   │   ├── compiler/   # Kotlin compiler integration
│   │   │   └── ui/         # UI components (MainActivity, PermissionManager)
│   │   └── res/            # Resources (icons, strings, styles)
│   └── build.gradle.kts    # App module build configuration
├── build.gradle.kts        # Root build configuration
├── settings.gradle.kts     # Project settings
├── README.md               # Project documentation
├── CONTRIBUTING.md         # This file
└── LICENSE                 # License information
```

## Coding Guidelines

### Kotlin Style Guide

- Follow the [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful variable and function names
- Add proper documentation for public APIs
- Use coroutines for asynchronous operations

### Project Structure

- **Models**: Keep data classes in `models/` package
- **Utils**: Utility functions and managers in `utils/` package
- **Editor**: Code editor components in `editor/` package
- **Compiler**: Compilation logic in `compiler/` package
- **UI**: Activities, fragments, and UI components in `ui/` package

### Error Handling

- Use `Result<T>` for operations that can fail
- Provide meaningful error messages
- Handle exceptions properly in coroutines

### Testing

- Write unit tests for utility functions
- Test edge cases in file operations
- Test project creation and compilation

## Pull Request Process

1. **Fork the Repository**
   - Fork the repository to your GitHub account
   - Clone your fork locally

2. **Create a Branch**
   ```bash
   git checkout -b feature/your-feature-name
   # or
   git checkout -b fix/your-bug-fix
   ```

3. **Make Your Changes**
   - Follow the coding guidelines
   - Write clear commit messages
   - Test your changes thoroughly

4. **Run Tests**
   ```bash
   ./gradlew test
   ./gradlew connectedAndroidTest
   ```

5. **Update Documentation**
   - Update README.md if needed
   - Add comments to complex code
   - Update this CONTRIBUTING.md if adding new processes

6. **Commit Your Changes**
   ```bash
   git add .
   git commit -m "feat: add new feature"  # or "fix: bug fix"
   ```

7. **Push to Your Fork**
   ```bash
   git push origin feature/your-feature-name
   ```

8. **Create Pull Request**
   - Go to the original repository
   - Click "New Pull Request"
   - Select your branch
   - Fill out the PR template
   - Wait for review

### Commit Message Format

Use [Conventional Commits](https://www.conventionalcommits.org/):

```
feat: add new file manager functionality
fix: resolve permission issue on Android 11
docs: update installation instructions
style: format code according to guidelines
refactor: improve compilation performance
test: add tests for project creation
chore: update dependencies
```

## Reporting Issues

When reporting issues, please include:

1. **Environment Information**
   - Android version
   - Device model
   - App version

2. **Steps to Reproduce**
   - Clear, numbered steps
   - Expected vs actual behavior

3. **Screenshots/Logs**
   - Screenshots of the issue
   - Logcat output if available

4. **Minimal Example**
   - If possible, provide a minimal project that reproduces the issue

## Feature Requests

We welcome feature requests! Please:

1. Check existing issues/requests first
2. Describe the feature clearly
3. Explain the use case
4. Suggest implementation approach if possible

## Development Workflow

### Branch Naming

- `feature/` - New features
- `fix/` - Bug fixes
- `docs/` - Documentation updates
- `refactor/` - Code refactoring
- `test/` - Test additions
- `chore/` - Maintenance tasks

### Code Review

All code goes through review:
- At least one maintainer must approve
- All CI checks must pass
- Documentation must be updated

### Release Process

1. Update version in `app/build.gradle.kts`
2. Update CHANGELOG.md
3. Create release branch
4. Tag release
5. GitHub Actions will build and create release

## Communication

- **Issues**: Use GitHub Issues for bugs and features
- **Discussions**: Use GitHub Discussions for questions
- **Pull Requests**: For code contributions

## License

By contributing, you agree that your contributions will be licensed under the MIT License.

## Questions?

Feel free to open an issue with the `question` label!

---

**Happy Coding!** 🎉
