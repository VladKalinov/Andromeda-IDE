#!/bin/bash

# Andromeda IDE - Setup Script
# This script prepares the project for development

set -e

echo "🚀 Setting up Andromeda IDE..."

# Check if git is installed
if ! command -v git &> /dev/null; then
    echo "❌ Git is not installed. Please install Git first."
    exit 1
fi

# Check if Android Studio is available
if ! command -v studio &> /dev/null && [ ! -d "/Applications/Android Studio.app" ] && [ ! -d "/usr/local/android-studio" ]; then
    echo "⚠️  Android Studio not found in common locations."
    echo "Please ensure Android Studio is installed before proceeding."
fi

# Initialize git repository if not already initialized
if [ ! -d ".git" ]; then
    echo "📦 Initializing Git repository..."
    git init
    git add .
    git commit -m "Initial commit: Andromeda IDE base structure"
fi

# Create necessary directories
echo "📁 Creating directory structure..."
mkdir -p .github/ISSUE_TEMPLATE

# Make gradlew executable (if it exists)
if [ -f "gradlew" ]; then
    echo "🔧 Making gradlew executable..."
    chmod +x gradlew
fi

# Create local.properties if it doesn't exist (placeholder)
if [ ! -f "local.properties" ]; then
    echo "📝 Creating local.properties template..."
    cat > local.properties << EOF
# Android SDK location
# sdk.dir=/path/to/android/sdk

# Example:
# sdk.dir=/Users/username/Library/Android/sdk
# sdk.dir=C:\\Users\\username\\AppData\\Local\\Android\\Sdk
EOF
fi

# Create a simple development script
cat > dev.sh << 'EOF'
#!/bin/bash
# Development helper script

echo "Andromeda IDE - Development Helper"
echo "=================================="

if [ "$1" = "build" ]; then
    echo "Building project..."
    ./gradlew assembleDebug
elif [ "$1" = "test" ]; then
    echo "Running tests..."
    ./gradlew test
elif [ "$1" = "install" ]; then
    echo "Installing to device..."
    ./gradlew installDebug
elif [ "$1" = "clean" ]; then
    echo "Cleaning build..."
    ./gradlew clean
else
    echo "Usage: ./dev.sh [build|test|install|clean]"
    echo ""
    echo "Commands:"
    echo "  build    - Build the debug APK"
    echo "  test     - Run unit tests"
    echo "  install  - Install to connected device"
    echo "  clean    - Clean build directory"
fi
EOF

chmod +x dev.sh

echo ""
echo "✅ Setup complete!"
echo ""
echo "Next steps:"
echo "1. Open the project in Android Studio"
echo "2. Sync Gradle if prompted"
echo "3. Connect an Android device or start an emulator"
echo "4. Run: ./dev.sh build"
echo ""
echo "For GitHub setup:"
echo "1. Create a new repository on GitHub"
echo "2. Run: git remote add origin <your-repo-url>"
echo "3. Run: git push -u origin main"
echo ""
echo "Happy coding! 🎉"
