# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a **Baubap technical challenge** for live coding interviews. The project is an Android authentication system built with Jetpack Compose, designed to evaluate Android development skills through a two-phase challenge:
- **Phase 1**: Implement core authentication (register/login/navigation to home screen) using ReqRes.in API
- **Phase 2**: Modernize tech stack (update Kotlin, migrate Gson → Kotlinx Serialization, implement type-safe navigation)

## Build Commands

```bash
# Build the project
./gradlew build

# Run unit tests
./gradlew test

# Run instrumented tests
./gradlew connectedAndroidTest

# Run a specific test class
./gradlew test --tests "com.baubap.challenge.ExampleUnitTest"

# Clean and build
./gradlew clean build

# Install debug build on device
./gradlew installDebug

# Run linter (if configured)
./gradlew lint
```

## Architecture

### State Management - Orbit MVI

The app uses **Orbit MVI** (Model-View-Intent) for state management:
- `AuthViewModel` (app/src/main/java/com/baubap/challenge/AuthViewModel.kt:26) is the single source of truth for authentication state
- State is defined in `AuthState` data class with `isLoading`, `user`, and `errorMessage`
- Side effects (`AuthSideEffect`) handle navigation and error display
- Use `intent {}` blocks in the ViewModel to define state transitions
- Use `reduce {}` to update state immutably
- Use `postSideEffect()` for one-time events like navigation

### Navigation Pattern

Current implementation uses **basic string-based navigation** in MainActivity:
- `AuthApp` composable (app/src/main/java/com/baubap/challenge/MainActivity.kt:33) manages navigation with `currentScreen` string variable
- Screens: "login", "register", "home"
- Navigation callbacks are passed as parameters to each screen composable
- **Note**: This should be migrated to Compose Navigation or Navigation 3 as part of Phase 2

### API Integration

- **Retrofit + OkHttp** for networking
- **Gson** for JSON serialization (will be migrated to Kotlinx Serialization in Phase 2)
- Base URL: `https://reqres.in/`
- API endpoints defined in `ApiService` interface (app/src/main/java/com/baubap/challenge/ApiService.kt:8)
- Singleton `ApiClient` (app/src/main/java/com/baubap/challenge/ApiClient.kt:7) provides configured Retrofit instance
- All network calls are suspend functions executed within ViewModel `intent {}` blocks

### Screen Organization

Screens are organized by feature:
- `app/src/main/java/com/baubap/challenge/login/presentation/LoginScreen.kt` - Login UI
- `app/src/main/java/com/baubap/challenge/register/presentation/RegisterScreen.kt` - Registration UI
- `app/src/main/java/com/baubap/challenge/HomeScreen.kt` - Home screen after authentication

### Data Models

- `AuthModels.kt` contains all API request/response models
- Models use simple data classes with Gson annotations (currently)
- `User` model in AuthViewModel represents authenticated user state

## Key Technical Details

### Versions
- Kotlin: 2.0.21 (should be updated to latest stable in Phase 2)
- Android Gradle Plugin: 8.11.1
- Compose BOM: 2025.10.00
- Orbit MVI: 10.0.0
- Retrofit: 3.0.0
- Min SDK: 24, Target SDK: 36

### ProGuard
- Minification is **enabled in debug builds** (unusual configuration at app/build.gradle.kts:23)
- This may affect debugging experience

### Error Handling
- Comprehensive error handling in AuthViewModel for network errors, API errors, and HTTP status codes
- Error messages are in Spanish
- Uses Gson to parse error responses from API

## Challenge-Specific Notes

### Phase 1 Success Criteria
To complete Phase 1, ensure:
1. User can register with ReqRes.in API and navigate to home screen
2. User can login with ReqRes.in API and navigate to home screen
3. AuthViewModel properly manages authentication state
4. Side effects trigger navigation correctly

### Phase 2 Migration Path
When starting Phase 2:
1. **Kotlin Update**: Update `kotlin = "2.0.21"` in gradle/libs.versions.toml
2. **Kotlinx Serialization**:
   - Add kotlinx.serialization plugin and dependency
   - Replace `@SerializedName` with `@SerialName`
   - Update ApiClient to use KotlinxSerializationConverterFactory
   - Remove Gson dependencies
3. **Navigation**:
   - Add Compose Navigation dependency
   - Create navigation graph with type-safe routes
   - Replace string-based navigation in AuthApp composable
   - Use NavController instead of callback parameters