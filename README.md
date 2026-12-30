# Brain Arena (Brain Mathing)

An Android math quiz game built with **Jetpack Compose**, **Material 3**, **Navigation Compose**, and **Firebase** (Authentication & Cloud Firestore). Players solve timed 3-operand arithmetic expressions while tracking their score and competing against their previous highest score.

---

## Features

- **Authentication & Guest Mode**
  - Sign up with full name, email, and password (`Registration` screen).
  - Sign in with email and password (`Login` screen).
  - Auto-skips the login screen on launch when a Firebase user session is active.
  - **Play as guest** option to jump straight into gameplay.
- **Timed Math Gameplay**
  - Randomly generated 3-number expressions (`1`–`8`) with two operators from `+`, `−`, `×`, `÷`.
  - Operator precedence (`×` and `÷` evaluated before `+` and `−`) via `generateRandomQuestion()`.
  - 30-second countdown timer per question (`LaunchedEffect` loop).
  - 3 lives per round — wrong answers or timeouts cost 1 life.
  - +10 points per correct answer.
  - Answer submission via either the **SUBMIT ANSWER** button or the keyboard **Done** IME action.
- **Score Tracking & Cloud Sync**
  - Stores user profiles (`username`, `email`, `Score`) in Cloud Firestore under the `brain_Arena_Users` collection.
  - Displays the user's previous highest score during gameplay and on the Game Over summary screen.
  - **Play Again** restarts the game cleanly by popping the Score screen off the back stack.

---

## Screens & Navigation Flow

Navigation is managed in `gameNavigation.kt` using routes defined by the `GameScreen` enum:

```text
  [App Launch]
       │
       ├── currentUser != null ──► Selection ──► Game ──► Score/{score}/{highest_score}
       │                              │                      │
       │                           (Logout)             (Play Again)
       │                              ▼                      │
       └── currentUser == null ──► Login ◄───────────────────┘
                                      │     (Game route)
                                      ├── Register ──► Registration ──► Selection
                                      └── Play as guest ──────────────► Selection
```

| Screen | File | Responsibility |
| --- | --- | --- |
| **Login** | `userInterface/Login.kt` | Email/password sign-in, navigation to Registration, and Play as guest |
| **Registration** | `userInterface/Registration.kt` | Account creation with validation and Firestore user document creation |
| **Selection** | `userInterface/Selection.kt` | Start game and Logout (enabled when authenticated) |
| **Game** | `userInterface/Game.kt` | Lives, timer, score, previous highest score, question display, answer input, and submit button |
| **Score** | `userInterface/Score.kt` | Game Over display, final score vs. previous highest score, Firestore update, and Play Again |

---

## Tech Stack

| Layer | Technology |
| --- | --- |
| Language | Kotlin `2.5.0` |
| UI | Jetpack Compose (BOM `2026.02.01`), Material 3, Material Icons Core `1.7.8` |
| Navigation | Navigation Compose `2.10.2` |
| Backend | Firebase Authentication `25.0.0`, Cloud Firestore `27.3.0` |
| Build | Android Gradle Plugin `9.5.3`, Gradle Version Catalog (`gradle/libs.versions.toml`) |
| SDK & Java | `minSdk 24`, `targetSdk 37`, `compileSdk 37`, Java `11` |

---

## Project Structure

```text
app/src/main/java/com/logicaltraveler/brainarena/
├── MainActivity.kt                  # Edge-to-edge setup, BrainArenaTheme, hosts gameNavigation()
├── Components/
│   └── Components.kt                # Reusable InputField, CredBtns, and TextDivider composables
├── Logic/
│   ├── GameLogic.kt                 # Question generation, BODMAS-style evaluation, answer checking
│   ├── MathOperator.kt              # MathsOperator enum (+, −, ×, ÷)
│   └── MathsQuestion.kt             # Data model & display formatter
├── Navigation/
│   ├── GameScreen.kt                # Screen route enum
│   └── gameNavigation.kt            # NavHost and auth-aware start destination
├── ui/theme/
│   ├── Color.kt                     # App color palette
│   ├── Theme.kt                     # BrainArenaTheme (dynamic color support on Android 12+)
│   └── Type.kt                      # Typography definitions
└── userInterface/
    ├── Login.kt
    ├── Registration.kt
    ├── Selection.kt
    ├── Game.kt                      # Includes Game, sub-UI cards, and SubmitAnswerButton
    └── Score.kt
```

---

## Firestore Data Model

Collection: `brain_Arena_Users`  
Document ID: Firebase Auth `uid`

```json
{
  "username": "Player Name",
  "email": "player@example.com",
  "Score": "0"
}
```

---

## Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/ShivamPrajapati-7/Brain_Arena.git
   cd Brain_Arena
   ```
2. **Configure Firebase**
   - Create a project in the [Firebase Console](https://console.firebase.google.com/).
   - Enable **Authentication** (Email/Password sign-in method) and **Cloud Firestore**.
   - Register an Android app using package name `com.example.brainarena` (matching `applicationId` in `app/build.gradle.kts`).
   - Download `google-services.json` and place it in `app/`.
3. **Build & Run**
   - Open the project in Android Studio, sync Gradle, and run the `app` configuration on an emulator or device running Android 7.0 (API 24) or higher.
   - Or from the command line:
     ```bash
     ./gradlew assembleDebug
     ```

---

## Notes & Known Issues

- **High score update bug:** In `Score.kt`, when `Highest_score < Score`, the Firestore call currently writes `Highest_score` instead of the new `Score`.
- **Guest Firestore calls:** `Game.kt` and `Score.kt` read/update `brain_Arena_Users/{uid}` using `auth.currentUser?.uid.toString()` even when no user is signed in.
- **Loading state:** `isLoading` is not reset on Firebase login/registration failures or empty-field validation in `Registration.kt`.
- **Integer math:** `GameLogic.kt` evaluates arithmetic with integer division (returning `0` on division by zero).
- **Redundant dependency:** `app/build.gradle.kts` declares both `androidx-compose-material3` (from the Compose BOM) and an explicit `androidx-material3` (`1.5.0`) entry.
- **App naming:** The Gradle project name is **Brain Arena**, while `app/src/main/res/values/strings.xml` sets the launcher label to **Brain Mathing**.
