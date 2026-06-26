# Task 1 - Quick Reference Card

## 📱 Environment Setup (Days 1-2) - Quick Guide

---

## What to Install (In Order)

| # | Software | Version | Download Link |
|---|----------|---------|----------------|
| 1 | Java JDK | 11+ | https://www.oracle.com/java/technologies/downloads/ |
| 2 | Android Studio | Latest | https://developer.android.com/studio |
| 3 | Git | Latest | https://git-scm.com/downloads |
| 4 | GitHub Account | - | https://github.com/join |

**Installation Time:** ~1-2 hours

---

## Step-by-Step Quick Start

### Day 1: Installation

```
1. Install JDK
   ↓
2. Install Android Studio
   ↓
3. Install SDKs in Android Studio
   ↓
4. Create Android Emulator
   ↓
5. Test Emulator
```

### Day 2: First Project

```
1. Create new Android project
   ↓
2. Build project
   ↓
3. Run on emulator
   ↓
4. Set up GitHub repository
   ↓
5. Push code to GitHub
   ↓
6. Create GitHub README
```

---

## Key Folders

```
C:\Program Files\Java\jdk-xx              ← Java location
C:\Program Files\Android\android-studio   ← Android Studio
C:\Users\YourName\AppData\Local\Android   ← SDK location
C:\Android\                                ← Android projects
```

---

## Essential Git Commands

```powershell
# First time setup
git config --global user.name "Your Name"
git config --global user.email "your@email.com"

# In your project folder
git init
git add .
git commit -m "First commit message"
git remote add origin <GitHub-URL>
git push -u origin main

# Daily commits
git add .
git commit -m "[Day X] Description"
git push
```

---

## What You'll Create

| Item | Details |
|------|---------|
| **GitHub Repo** | `android-learning` - Public |
| **Android Project** | `AndroidLearning` - Kotlin |
| **First App** | Empty Activity with Hello World |
| **Emulator Device** | Pixel 6a, API 34+ |

---

## Success Indicators ✅

- [ ] `java -version` works in terminal
- [ ] Android Studio opens without errors
- [ ] Emulator boots and stays running
- [ ] First app displays on emulator
- [ ] GitHub repo has commits
- [ ] `git status` shows clean working directory

---

## Common Errors & Quick Fixes

| Error | Fix |
|-------|-----|
| "java not found" | Set JAVA_HOME environment variable |
| "SDK not found" | Open SDK Manager > Install missing SDKs |
| "Emulator won't start" | Enable Hyper-V or use lower API level |
| "Can't push to GitHub" | Check git remote: `git remote -v` |
| "Gradle sync fails" | File > Invalidate Caches > Restart |

---

## Essential Keyboard Shortcuts (Android Studio)

| Shortcut | Action |
|----------|--------|
| `Ctrl + Shift + O` | Optimize imports |
| `Ctrl + Alt + L` | Format code |
| `Shift + F10` | Run app on emulator |
| `Ctrl + D` | Duplicate line |
| `Ctrl + /` | Comment/uncomment |

---

## Project Structure You'll See

```
AndroidLearning/
├── app/
│   ├── src/main/
│   │   ├── java/ → MainActivity.kt
│   │   ├── res/ → Layouts & Resources
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

---

## Key Concepts to Know

1. **Activity** = One screen in Android app
2. **Layout** = XML file describing UI
3. **Manifest** = App configuration file
4. **Gradle** = Build automation tool
5. **SDK** = Software Development Kit (Android tools)
6. **Emulator** = Virtual Android device

---

## Deliverables Checklist

- [ ] TASK_1_SETUP_GUIDE.md - ✓ Created
- [ ] GitHub_Repository_Setup.md - ✓ Created  
- [ ] LinkedIn_Post_Template.md - ✓ Created
- [ ] TASK_1_Checklist.md - ✓ Created
- [ ] TASK_1_Quick_Reference.md - ✓ This file
- [ ] Android Project on GitHub - ⧖ To do
- [ ] First app running on emulator - ⧖ To do
- [ ] LinkedIn post published - ⧖ To do

---

## Daily Commit Pattern

```
[Day 1] Install Android Studio and create first project
[Day 2] Set up GitHub repository and deploy to emulator
```

---

## Resources at a Glance

- **Official Android Docs:** developer.android.com
- **Kotlin Guide:** kotlinlang.org
- **Git Basics:** git-scm.com/doc/en/v2
- **GitHub Help:** docs.github.com

---

## Time Estimates

| Task | Time |
|------|------|
| Software Installation | 45 min |
| Android Studio Config | 20 min |
| Create First Project | 10 min |
| Emulator Setup | 15 min |
| Git & GitHub Setup | 20 min |
| Documentation | 20 min |
| **TOTAL** | **~2 hours** |

---

## Environment Variables (Windows)

Set these if installations don't work:

```
JAVA_HOME = C:\Program Files\Java\jdk-xx
ANDROID_HOME = C:\Users\YourName\AppData\Local\Android\Sdk
```

Add to PATH:
```
%JAVA_HOME%\bin
%ANDROID_HOME%\platform-tools
%ANDROID_HOME%\tools
```

---

## Final Verification Command

Run this to verify everything is set up:

```powershell
Write-Host "Java: $(java -version 2>&1)"
Write-Host "Git: $(git --version)"
Write-Host "Android SDK path: $env:ANDROID_HOME"
Write-Host "Java Home: $env:JAVA_HOME"
```

---

## Next Steps After Task 1

→ **Days 3-5:** Study Activities, Fragments, Layouts
→ **Days 6-9:** Build your first real Android app
→ **Days 10+:** More complex projects

---

**Task 1 Status:** Ready to Start 🚀
**Created:** June 27, 2026
