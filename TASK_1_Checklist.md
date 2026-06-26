# Task 1 - Interactive Checklist & Quick Start Guide

## 🎯 Task 1 Completion Checklist

### Phase 1: Software Installation ⚙️

#### Java Development Kit (JDK)
- [ ] Download JDK 11+ from Oracle or OpenJDK
- [ ] Install JDK
- [ ] Set JAVA_HOME environment variable
  - Windows: System Properties > Environment Variables > New > JAVA_HOME
  - Value: `C:\Program Files\Java\jdk-xx`
- [ ] Verify: Open PowerShell and run `java -version`
- [ ] Verify: Run `javac -version`

#### Android Studio
- [ ] Download Android Studio from developer.android.com
- [ ] Run installer and complete setup wizard
- [ ] Accept Android SDK License Agreement
- [ ] Installation complete notification appears

#### Android SDKs & Tools
- [ ] Open Android Studio
- [ ] Tools > SDK Manager
- [ ] Install: Android SDK Platform (Latest Stable)
- [ ] Install: Android SDK Build Tools
- [ ] Install: Android SDK Platform Tools
- [ ] Install: Android Emulator
- [ ] Install: Google Play Services
- [ ] Click "Apply" and wait for installation

#### Git Installation
- [ ] Download Git from git-scm.com
- [ ] Run installer (accept defaults)
- [ ] Verify: Open PowerShell and run `git --version`
- [ ] Configure Git:
  ```powershell
  git config --global user.name "Your Full Name"
  git config --global user.email "your.email@gmail.com"
  ```
- [ ] Verify configuration: `git config --global --list`

---

### Phase 2: GitHub Account & SSH Setup 🔗

- [ ] Create GitHub account at github.com
- [ ] Verify email address
- [ ] (Optional) Generate SSH Key:
  ```powershell
  ssh-keygen -t ed25519 -C "your.email@gmail.com"
  ```
- [ ] (Optional) Add SSH key to GitHub Settings > SSH and GPG Keys
- [ ] Create new repository named `android-learning`
  - [ ] Public repository
  - [ ] Add .gitignore: Android template
  - [ ] Add README.md

---

### Phase 3: Android Studio Configuration 🔧

#### First Project Setup
- [ ] Open Android Studio (Welcome screen)
- [ ] Click "New Android Studio Project"
- [ ] Select "Empty Activity" template
- [ ] Configure project:
  - [ ] Name: `AndroidLearning`
  - [ ] Package name: `com.example.androidlearning`
  - [ ] Save location: C:\Android\AndroidLearning
  - [ ] Language: Kotlin
  - [ ] Minimum SDK: API 24 (Android 7.0)
  - [ ] Click "Finish"

#### Emulator Setup
- [ ] Wait for project to sync
- [ ] Tools > Device Manager
- [ ] Click "Create Device"
- [ ] Select: Pixel 6a
- [ ] Select: Latest Android Version (API 34+)
- [ ] Click "Next" > "Finish"
- [ ] Start emulator (play button)
- [ ] Wait for emulator to boot (~2-3 minutes)

#### First Run
- [ ] In Android Studio: Run > Run 'app'
- [ ] Select your emulator
- [ ] Click "OK"
- [ ] Wait for app to build and deploy
- [ ] Verify: "Hello Android" or default text appears on emulator
- [ ] Successfully running app ✅

---

### Phase 4: Git & GitHub Integration 📦

#### Initialize Local Repository
- [ ] Open PowerShell in AndroidLearning project folder
- [ ] Run: `git init`
- [ ] Create .gitignore file with Android template content
- [ ] Run: `git add .`
- [ ] Run: `git commit -m "[Day 1] Initial Android project setup"`
- [ ] Add remote: `git remote add origin https://github.com/YOUR_USERNAME/android-learning.git`
- [ ] Rename branch: `git branch -M main`
- [ ] Push to GitHub: `git push -u origin main`
- [ ] Verify on GitHub.com - files appear in your repository

#### Add More Commits
- [ ] Create `SETUP_GUIDE.md` in project root
- [ ] Add documentation content
- [ ] Run: `git add SETUP_GUIDE.md`
- [ ] Run: `git commit -m "[Day 2] Add comprehensive setup documentation"`
- [ ] Run: `git push`
- [ ] Verify changes on GitHub

---

### Phase 5: Environment Familiarization 📚

#### Android Studio IDE Tour
- [ ] Understand project structure (left panel)
- [ ] Locate MainActivity.kt
- [ ] Locate activity_main.xml (layout file)
- [ ] Locate strings.xml (resources)
- [ ] Open Logcat (View > Tool Windows > Logcat)
- [ ] View build output in Build panel
- [ ] Explore Run > Edit Configurations

#### Build System Understanding
- [ ] Open app/build.gradle.kts
- [ ] Understand: android { } block
- [ ] Understand: dependencies { } block
- [ ] Check: compileSdk, targetSdk, minSdk versions
- [ ] Check: dependencies list (androidx, kotlin-stdlib, etc.)

#### Android Fundamentals Review (Preparation)
- [ ] Read: Activities overview on Android Developer site
- [ ] Read: Fragments overview on Android Developer site
- [ ] Read: Layouts and resources overview
- [ ] Understand basic Android app structure

---

## 📋 Deliverables Checklist

### Environment Setup ✅
- [ ] Android Studio installed and configured
- [ ] All SDKs and tools installed
- [ ] Emulator created and tested
- [ ] Java/Kotlin development environment ready

### Project Initialization ✅
- [ ] First Android project created
- [ ] Project builds successfully
- [ ] App runs on emulator
- [ ] Project structure understood

### GitHub Repository ✅
- [ ] Repository created: `android-learning`
- [ ] Remote configured and linked
- [ ] Initial commit pushed
- [ ] SETUP_GUIDE.md committed
- [ ] README.md created with project info

### Documentation & Social ✅
- [ ] Comprehensive setup guide written
- [ ] GitHub setup documented
- [ ] LinkedIn post draft created
- [ ] Daily learning notes started

---

## 🚀 Quick Start Commands

### Windows PowerShell (Run in project directory)

```powershell
# Verify Java installation
java -version

# Verify Git installation
git --version

# Initialize Git in Android project
git init

# Configure Git (one-time)
git config --global user.name "Your Name"
git config --global user.email "your.email@gmail.com"

# Create first commit
git add .
git commit -m "[Day 1] Initial Android project setup"

# Connect to GitHub remote
git remote add origin https://github.com/YOUR_USERNAME/android-learning.git

# Rename to main branch
git branch -M main

# Push to GitHub
git push -u origin main

# Verify connection
git remote -v
```

---

## 🐛 Troubleshooting

### Issue: "java: command not found"
**Solution:** 
- Set JAVA_HOME environment variable
- Restart PowerShell/IDE after setting environment variable

### Issue: Android Studio won't open
**Solution:**
- Restart computer
- Check system requirements met
- Reinstall Android Studio

### Issue: Emulator won't start
**Solution:**
- Enable Hyper-V on Windows (if available)
- Reduce emulator RAM in Device Manager
- Use Android 10 or 11 API level instead of latest

### Issue: "Failed to push to GitHub"
**Solution:**
- Verify remote URL: `git remote -v`
- Verify GitHub credentials are correct
- Use SSH key or personal access token instead of password

### Issue: Build fails with "SDK not found"
**Solution:**
- Open SDK Manager again
- Ensure correct SDK versions are installed
- Check that you selected same API level for project and emulator

---

## ⏱️ Estimated Time

- Software Installation: 30-45 minutes
- Android Studio Setup: 15-20 minutes
- First Project Creation: 10 minutes
- Emulator Setup & Testing: 10-15 minutes
- Git & GitHub Setup: 15-20 minutes
- Documentation & Posts: 15-20 minutes

**Total: ~2-3 hours**

---

## 📞 Support Resources

- **Android Developer Official Docs:** https://developer.android.com/
- **Android Studio Help:** https://developer.android.com/studio/intro
- **Kotlin Documentation:** https://kotlinlang.org/docs/
- **Git Documentation:** https://git-scm.com/doc
- **GitHub Help:** https://docs.github.com/

---

## ✅ Task 1 Success Criteria

You have successfully completed Task 1 when:

✅ Android Studio is installed and emulator works
✅ First Android app runs on emulator without errors
✅ GitHub repository is created with initial commits
✅ Setup documentation is complete
✅ LinkedIn post is drafted (ready to publish)
✅ You understand basic Android project structure
✅ Git workflow is functioning correctly

---

**Start Date:** June 27, 2026
**Target Completion:** June 28, 2026 (or as needed)
**Status:** Ready to Begin 🚀
