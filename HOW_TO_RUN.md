# How to Open and Run Task 2 Project in Android Studio

## Quick Start Guide

### Step 1: Clone the Repository
```bash
git clone https://github.com/tikkurudru1215-cell/task-2.git
cd task-2
```

### Step 2: Open in Android Studio
1. **Open Android Studio**
2. Click **File** → **Open** (or **Open Project**)
3. Navigate to the project folder and select it
4. Click **Open**
5. Wait for Gradle sync to complete (you'll see a progress bar at the bottom)

### Step 3: Wait for Gradle Sync
- Android Studio will automatically download dependencies
- You'll see "Gradle sync finished" message when complete
- This may take 2-5 minutes on first run

### Step 4: Run the Application

#### Option A: Using Run Button (Easiest)
1. Click the **▶ Run** button in the toolbar
2. Select a device or emulator from the list:
   - **Connected Device**: If you have an Android phone connected
   - **Create Virtual Device**: To create an emulator
3. Click **OK**
4. Wait for the app to build and launch (2-3 minutes first time)

#### Option B: Using Keyboard Shortcut
- Press **Shift + F10** to run the app

#### Option C: Using Menu
1. Click **Run** → **Run 'app'**
2. Select your device/emulator
3. Click **OK**

### Step 5: Test the App
Once the app launches on your device/emulator:

1. **Main Screen**: You'll see "Welcome to UI/UX Design Task!"
   - Click **Login** button → Opens Login screen
   - Click **Sign Up** button → Opens Sign Up screen
   - Click **View Profile** button → Opens Profile screen

2. **Login Screen**:
   - Enter email and password
   - Click **Login** to see success message
   - Click **Sign Up** link to go to registration

3. **Sign Up Screen**:
   - Fill all fields (Name, Email, Password, Confirm Password)
   - Passwords must match
   - Click **Sign Up** to complete registration

4. **Profile Screen**:
   - View user profile information
   - Click **Edit Profile** to see feature prompt
   - Click **Logout** to exit

## Alternative: Command Line Build & Run

```bash
# Build the project
cd project-folder
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Launch the app
./gradlew runApp
```

## Troubleshooting

### "Gradle sync failed"
- Click **File** → **Sync Now**
- Check internet connection
- Delete `.gradle` folder and try again

### "No connected device"
- Option 1: Connect Android phone via USB (enable USB debugging)
- Option 2: Create Android Virtual Device (AVD):
  - Click **Tools** → **Device Manager**
  - Click **Create Device**
  - Select a phone model and API level 24 or higher
  - Click **Create**

### "Build failed"
- Click **Build** → **Clean Project**
- Click **Build** → **Rebuild Project**
- Ensure Java 1.8+ is installed

### "SDK not installed"
- Click **Tools** → **SDK Manager**
- Install API level 33 and above
- Install Android SDK Platform-Tools

## Project Structure
```
task-2/
├── app/                          # Main app module
│   ├── src/
│   │   └── main/
│   │       ├── java/             # Kotlin source code
│   │       │   └── com/example/uiuxapp/
│   │       │       ├── MainActivity.kt
│   │       │       ├── LoginActivity.kt
│   │       │       ├── SignUpActivity.kt
│   │       │       └── ProfileActivity.kt
│   │       ├── res/              # Resources (layouts, colors, strings)
│   │       │   ├── layout/       # Activity layouts
│   │       │   ├── values/       # Colors, strings, styles
│   │       │   ├── drawable/     # Vector drawables
│   │       │   └── values-night/ # Dark mode
│   │       └── AndroidManifest.xml
│   └── build.gradle              # App-level build config
├── build.gradle                  # Project-level build config
├── settings.gradle               # Project settings
├── gradlew                        # Gradle wrapper (Unix/Linux)
├── gradlew.bat                    # Gradle wrapper (Windows)
├── gradle.properties              # Gradle properties
└── TASK_2_README.md              # Main documentation
```

## Key Files to Explore

### Activities (Java/Kotlin files)
- **MainActivity.kt**: App entry point with navigation buttons
- **LoginActivity.kt**: Login form with validation
- **SignUpActivity.kt**: Registration form with password matching
- **ProfileActivity.kt**: User profile display

### Layouts (XML files)
- **activity_main.xml**: Main screen with buttons
- **activity_login.xml**: Login form layout
- **activity_signup.xml**: Sign up form layout
- **activity_profile.xml**: Profile information display

### Resources
- **colors.xml**: App color definitions
- **strings.xml**: Text strings for localization
- **styles.xml**: UI component styles
- **drawable/**: Vector icons and graphics

## Understanding the UI Design

### Color Scheme
- **Primary Color (Purple)**: #FF6200EE - Main brand color
- **Secondary Color (Teal)**: #FF03DAC5 - Secondary actions
- **Accent Color (Deep Orange)**: #FFFF5722 - Special actions
- **Error Color (Red)**: #FFB00020 - Logout and errors

### Material Design Components Used
- Material Buttons (56dp height)
- TextInputLayout with hints
- CardView for elevated content
- ScrollView for overflow content
- Vector drawables for icons

### Responsive Features
- Layouts work on phones and tablets
- Proper padding and margins
- Dynamic sizing with match_parent/wrap_content
- Orientation support (portrait/landscape)

## Testing Features

### Manual Testing Checklist
- [ ] Login with email/password
- [ ] Sign up with form validation
- [ ] Navigate between screens
- [ ] View profile information
- [ ] Test dark mode (if device supports)
- [ ] Rotate device to test landscape
- [ ] Test on different screen sizes

### Form Validation Examples
1. **Login**: Required fields (email, password)
2. **Sign Up**: All fields required + password match verification
3. **Feedback**: Toast messages for user actions

## Next Steps

After running the app successfully:
1. Explore the code structure
2. Modify colors in `colors.xml` to customize theme
3. Edit strings in `strings.xml` for different language
4. Add new screens by creating new Activities and Layouts
5. Implement navigation patterns
6. Add database integration

## Support Resources

- **Android Documentation**: https://developer.android.com
- **Material Design**: https://material.io/design
- **Kotlin Documentation**: https://kotlinlang.org
- **Android Studio Help**: https://developer.android.com/studio/intro

## Tips for Success

1. **First Build Takes Time**: Initial gradle sync downloads ~1GB of dependencies
2. **Use Emulator or Real Device**: Either works, real devices are faster
3. **Read Error Messages**: They usually tell you exactly what's wrong
4. **Search Stack Overflow**: For specific error messages
5. **Check Android Studio Logcat**: Debug console shows app output and errors

---

**Happy Coding!** 🚀

For questions or issues, refer to TASK_2_README.md for detailed project information.
