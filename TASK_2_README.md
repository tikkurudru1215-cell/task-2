# TASK 2: Designing and Implementing UI/UX

## Overview
This is Task 2 (Days 10-18) of the 45-day Android Studio learning plan. This task focuses on designing and implementing professional UI/UX components for an Android application.

## Project Structure
```
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/uiuxapp/
│   │   │   │   ├── MainActivity.kt          (Main hub activity)
│   │   │   │   ├── LoginActivity.kt         (Login screen with form validation)
│   │   │   │   ├── SignUpActivity.kt        (Sign up screen with form validation)
│   │   │   │   └── ProfileActivity.kt       (User profile display)
│   │   │   ├── res/
│   │   │   │   ├── layout/                  (UI layouts)
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_login.xml
│   │   │   │   │   ├── activity_signup.xml
│   │   │   │   │   └── activity_profile.xml
│   │   │   │   ├── values/                  (Colors, strings, styles)
│   │   │   │   ├── drawable/                (Vector drawables and animations)
│   │   │   │   └── values-night/            (Dark theme support)
│   │   │   └── AndroidManifest.xml
│   │   └── test/                            (Unit tests)
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## Features Implemented

### 1. **Days 10-12: Design Preparation**
- ✅ Created wireframe-based layouts
- ✅ Researched Material Design principles
- ✅ Designed color scheme and typography
- ✅ Implemented responsive layouts

### 2. **Days 13-15: UI Components Implementation**
- ✅ **MainActivity**: Hub screen with navigation buttons
- ✅ **LoginActivity**: 
  - Email/Password input fields
  - Login validation
  - Link to Sign Up screen
  - Material Design TextInputLayout

- ✅ **SignUpActivity**:
  - Full name, email, password, confirm password fields
  - Form validation
  - Password match verification
  - Link to Login screen

- ✅ **ProfileActivity**:
  - User profile display with CardView
  - Name, email, phone, bio information
  - Edit Profile and Logout buttons
  - Responsive layout

### 3. **Days 16-18: Design Integration**
- ✅ Applied Material Design principles
- ✅ Consistent color scheme throughout the app
- ✅ Custom styles and themes (colors.xml, styles.xml)
- ✅ Dark mode support (values-night/)
- ✅ Responsive layouts for different screen sizes
- ✅ Vector drawables for icons
- ✅ Gradient backgrounds
- ✅ Proper spacing and padding

## UI/UX Highlights

### Color Scheme
- **Primary Color**: Purple (#FF6200EE)
- **Secondary Color**: Teal (#FF03DAC5)
- **Accent Color**: Deep Orange (#FFFF5722)
- **Background**: Light Gray (#FFF5F5F5)
- **Text Primary**: Dark Gray (#FF212121)
- **Text Secondary**: Medium Gray (#FF757575)

### Typography
- Headlines: 28sp, Bold, Primary Color
- Subtitles: 16sp, Secondary Text Color
- Body: 14sp, Primary Text Color

### Components Used
- `MaterialComponents` theme
- Material Design TextInputLayout
- CardView for profile information
- ScrollView for responsive scrolling
- LinearLayout for flexible layouts
- Custom drawable resources
- Material buttons with custom colors

## Technologies Used
- **Language**: Kotlin
- **Gradle Build System**: 8.0.0
- **Android SDK**: Compile SDK 33, Min SDK 24
- **UI Framework**: MaterialComponents 1.9.0
- **View Binding**: Enabled for type-safe views
- **Navigation**: Navigation Component (nav-graph support)

## How to Open and Run

### Prerequisites
- Android Studio 2022.1.1 or later
- Java 1.8+
- Android SDK 33
- Gradle 8.0.0

### Steps to Open in Android Studio
1. Open Android Studio
2. Click "Open" → Select project folder
3. Wait for Gradle sync to complete
4. Click **Run** (▶️) button or use `Shift + F10`

### Alternatively via Terminal
```bash
cd path/to/project
./gradlew assembleDebug      # Build APK
./gradlew installDebug       # Install on device/emulator
./gradlew runApp             # Run the app
```

## Build Instructions

```bash
# Clean and rebuild
./gradlew clean build

# Generate APK
./gradlew assembleDebug

# Run on connected device
./gradlew installDebug
./gradlew runApp
```

## Testing
The project includes basic activity testing. To run tests:
```bash
./gradlew test              # Unit tests
./gradlew connectedAndroidTest  # Instrumented tests
```

## Deliverables Completed
- ✅ GitHub repository with complete UI/UX implementation
- ✅ Well-documented code with comments
- ✅ Responsive layouts for different screen sizes
- ✅ Material Design adherence
- ✅ Dark mode support
- ✅ Professional color scheme and typography
- ✅ Form validation and user feedback (Toast messages)
- ✅ Navigation between screens

## Key Learnings (Days 10-18)

### Days 10-12: Design Preparation
- Material Design principles and guidelines
- Color theory and accessibility (WCAG compliance)
- Typography best practices
- Wireframing with layouts in Android

### Days 13-15: UI Implementation
- Creating complex layouts with constraint and linear layouts
- Working with EditText and TextInputLayout
- Button styling and handling click events
- CardView for elevation and shadows
- Navigation between activities

### Days 16-18: Design Integration
- Applying themes and styles globally
- Dark mode support (values-night directory)
- Creating responsive layouts for multiple screen sizes
- Vector drawables and custom icons
- Material components integration
- User feedback with Toast messages

## Next Steps (Task 3)
- Implement navigation with Navigation Component
- Add animations and transitions
- Integrate backend API calls
- Implement database storage
- Add advanced form validation
- Implement user authentication

## Author
45-Day Android Development Journey - Task 2
Date: 2026-06-28

## Resources Used
- Android Documentation: https://developer.android.com/docs
- Material Design: https://material.io/design
- Android Studio Tutorials: https://developer.android.com/studio
