# Task 1: Android Development Environment Setup (Days 1-2)

## Objective
- Install and configure Android Studio
- Install necessary SDKs and tools (Java/Kotlin, Gradle)
- Set up Git and create a GitHub account
- Familiarize with Android Studio interface and basic features

---

## Phase 1: Prerequisites Installation

### 1. Install Java Development Kit (JDK)
- Download JDK 11 or higher from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
- Set JAVA_HOME environment variable
- Verify installation: `java -version`

### 2. Install Android Studio
- Download from [developer.android.com](https://developer.android.com/studio)
- Run installer and follow setup wizard
- Choose Standard installation
- Accept all licenses when prompted

### 3. Install Android SDKs and Tools
In Android Studio:
1. Open SDK Manager (Tools > SDK Manager)
2. Install the following:
   - Android SDK Platform (latest stable)
   - Android SDK Build Tools
   - Android SDK Platform Tools
   - Android Emulator
   - Google Play Services

### 4. Install and Configure Git
- Download from [git-scm.com](https://git-scm.com)
- Configure Git:
  ```bash
  git config --global user.name "Your Name"
  git config --global user.email "your.email@example.com"
  ```
- Verify: `git --version`

### 5. GitHub Account Setup
- Create account at [github.com](https://github.com)
- Generate SSH key (optional but recommended):
  ```bash
  ssh-keygen -t ed25519 -C "your.email@example.com"
  ```
- Add SSH key to GitHub account settings

---

## Phase 2: Android Studio Configuration

### Configure Android Studio
1. **Set up Emulator:**
   - Tools > Device Manager > Create Virtual Device
   - Select Pixel device and latest Android version
   - Start emulator to verify functionality

2. **Install Plugins:**
   - File > Settings > Plugins
   - Search and install: Kotlin, Git, GitHub

3. **Explore IDE Features:**
   - Project structure and file organization
   - Build.gradle files (Project and Module level)
   - AndroidManifest.xml basics
   - Layout and drawable resource folders

### Gradle Configuration
- Understand build.gradle.kts (or build.gradle)
- Key sections:
  - Dependencies
  - Android plugins
  - Versions and SDK targets
  - Build variants

---

## Phase 3: First Android Project Setup

### Create Your First Project
1. File > New > New Android Project
2. Select "Empty Activity" template
3. Project configuration:
   - Name: `AndroidLearning`
   - Package: `com.example.androidlearning`
   - Language: Kotlin
   - Minimum SDK: API 24 (Android 7.0)

### Project Structure Overview
```
AndroidLearning/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/androidlearning/
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   └── drawable/
│   │   │   └── AndroidManifest.xml
│   ├── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

### First Run
1. Build > Make Project
2. Run > Run 'app'
3. Select emulator and verify app launches

---

## Phase 4: Git & GitHub Setup

### Initialize Git Repository
```bash
cd AndroidLearning
git init
git add .
git commit -m "Initial commit: Android development environment setup"
```

### Create GitHub Repository
1. Go to github.com and create new repository: `android-learning`
2. Don't initialize with README (we'll push from local)
3. Connect local repo:
   ```bash
   git remote add origin https://github.com/YOUR_USERNAME/android-learning.git
   git branch -M main
   git push -u origin main
   ```

### Add .gitignore
Create `.gitignore` in project root:
```
build/
.gradle/
.idea/
*.iml
*.apk
*.aar
local.properties
captures/
```

---

## Checklist: Completion Verification

- [ ] JDK installed and JAVA_HOME configured
- [ ] Android Studio installed and configured
- [ ] Android SDK, Build Tools, Emulator installed
- [ ] Git installed and configured with user name/email
- [ ] GitHub account created
- [ ] Android emulator tested and working
- [ ] First Android project created successfully
- [ ] Project builds without errors
- [ ] Project runs on emulator
- [ ] GitHub repository created and initialized
- [ ] Initial commit pushed to GitHub
- [ ] README.md created with project description

---

## Android Fundamentals Overview (Days 3-5 Preview)

### Key Concepts to Study
1. **Activities** - Single screens in Android app
2. **Fragments** - Reusable components within Activities
3. **Layouts** - XML files defining UI structure
4. **Resources** - Strings, colors, dimensions, drawables
5. **Lifecycle** - onCreate(), onStart(), onResume(), onPause(), onStop(), onDestroy()

### Recommended Learning Path
- Day 1-2: Environment setup (THIS TASK)
- Day 3-4: Study Android fundamentals and create Hello World app
- Day 5: Build simple calculator or to-do app

---

## Resources
- [Android Developer Official Documentation](https://developer.android.com/docs)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Android Studio User Guide](https://developer.android.com/studio/intro)

---

## Notes
- Keep Android Studio and SDKs updated
- Use virtual device initially; physical device can be used later
- Join Android developer communities for support
