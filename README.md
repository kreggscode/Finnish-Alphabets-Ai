# 🇫🇮 Finnish Alphabets AI

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Language](https://img.shields.io/badge/Language-Kotlin-blue.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.finnishalphabets)

> **Learn Finnish Language with AI-Powered Assistance** 🤖

A premium Android application for learning the Finnish language, featuring AI chat, object scanning, pronunciation guides, and comprehensive cultural content.

---

## ✨ Features

### 🔤 **Finnish Alphabets**
- Complete 29-letter Finnish alphabet (A-Ö including Å, Ä, Ö)
- Interactive letter cards with pronunciation guides
- Example words with English translations
- Text-to-Speech for authentic pronunciation
- Beautiful bottom sheet details for each letter

### 📸 **AI-Powered Scanner**
- Real-time object detection using **Google ML Kit**
- Instant Finnish translation of scanned objects
- Dual pronunciation (Finnish & English)
- Camera permission handling with elegant UI
- On-device processing for privacy

### 💬 **AI Chat Assistant**
- Powered by **Pollinations AI** (temperature=1.0)
- Specialized Finnish language teacher
- Conversation history (last 5 messages for context)
- Fallback responses for offline mode
- Beautiful chat bubbles with glassmorphic design

### 🗣️ **Text-to-Speech**
- Native Finnish pronunciation
- Available on all screens
- Speaker buttons everywhere
- Supports both Finnish and English

### 🏛️ **Finnish Culture**
- **30+ Common Words** organized by category
- **History**: Independence, Kalevala epic, Midnight sun
- **Cuisine**: Karjalanpiirakka, Korvapuusti, Salmiakki
- **Traditions**: Sauna culture, Midsummer, Sisu spirit
- **Grammar**: 15 cases, vowel harmony, no articles
- Tabbed interface for easy navigation

### 🎨 **Premium UI/UX**
- **Glassmorphic Design** with frosted glass effects
- **Floating Navigation Bar** (hidden on Chat screen)
- **Dark/Light Mode** toggle
- **Edge-to-Edge** display with transparent system bars
- **Animated Gradient Buttons** with spring physics
- **Smooth Animations** (400ms transitions)
- **24dp Rounded Corners** throughout

---

## 🛠️ Tech Stack

### **Architecture**
- **MVVM** (Model-View-ViewModel)
- **Clean Architecture** with repository pattern
- **Jetpack Compose** for modern declarative UI
- **Kotlin Coroutines** for asynchronous operations
- **StateFlow** for reactive state management

### **Dependency Injection**
- **Hilt/Dagger** for DI
- **KSP** (Kotlin Symbol Processing) - NOT KAPT

### **Networking**
- **Ktor Client** for HTTP requests
- **Kotlinx Serialization** for JSON parsing
- **Pollinations AI** integration (temperature=1.0)

### **Machine Learning**
- **Google ML Kit** for object detection
- **ML Kit Text Recognition** ready for future features
- On-device processing for privacy

### **Camera**
- **CameraX** for modern camera API
- **Accompanist Permissions** for runtime permissions

### **Local Storage**
- **DataStore** for preferences
- Local conversation history

### **UI Components**
- **Material Design 3**
- **Compose Navigation**
- **Custom Premium Components**:
  - GlassmorphicCard
  - AnimatedGradientButton
  - PremiumCard
  - StatCard
  - PulsingIcon
  - AnimatedProgressBar

---

## 📱 Screenshots

| Home Screen | Alphabets | Scanner | AI Chat | Culture |
|------------|-----------|---------|---------|---------|
| ![Home](docs/screenshots/home.png) | ![Alphabets](docs/screenshots/alphabets.png) | ![Scanner](docs/screenshots/scanner.png) | ![Chat](docs/screenshots/chat.png) | ![Culture](docs/screenshots/culture.png) |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17+
- Android SDK 26+
- Kotlin 1.9.20+

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kreggscode/Finnish-Alphabets-Ai.git
cd Finnish-Alphabets-Ai
```

2. **Open in Android Studio**
```bash
# Open the project in Android Studio
# Wait for Gradle sync to complete
```

3. **Build and Run**
```bash
# Click Run button or use:
./gradlew installDebug
```

---

## 📦 Dependencies

```kotlin
// Core
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
implementation("androidx.activity:activity-compose:1.8.1")

// Compose
implementation(platform("androidx.compose:compose-bom:2023.10.01"))
implementation("androidx.compose.material3:material3")
implementation("androidx.navigation:navigation-compose:2.7.5")

// Hilt DI
implementation("com.google.dagger:hilt-android:2.48")
ksp("com.google.dagger:hilt-android-compiler:2.48")

// Ktor
implementation("io.ktor:ktor-client-android:2.3.6")
implementation("io.ktor:ktor-client-content-negotiation:2.3.6")

// ML Kit
implementation("com.google.mlkit:object-detection:17.0.1")

// CameraX
implementation("androidx.camera:camera-camera2:1.3.1")
implementation("androidx.camera:camera-lifecycle:1.3.1")
```

---

## 🎨 Design System

### Color Palette
```kotlin
// Finnish Blue & White theme
val FinnishBlue = Color(0xFF003580)
val NordicTeal = Color(0xFF14B8A6)
val AuroraGreen = Color(0xFF10B981)
val IceBlue = Color(0xFF60A5FA)

// Gradients
val GradientStart = Color(0xFF0EA5E9) // Sky Blue
val GradientMid = Color(0xFF3B82F6)   // Finnish Blue
val GradientEnd = Color(0xFF6366F1)   // Indigo
```

### Typography
- **Display**: Bold, 36-57sp
- **Headline**: Bold, 24-32sp
- **Title**: SemiBold, 16-22sp
- **Body**: Normal, 12-16sp

### Spacing
- **Padding**: 20dp standard
- **Gaps**: 12-20dp
- **Corners**: 16-24dp rounded

---

## 🔑 Key Implementation Details

### Pollinations AI Integration
```kotlin
// CRITICAL: Temperature MUST be 1.0
val request = ChatRequest(
    model = "openai",
    messages = allMessages,
    temperature = 1.0, // Balanced responses
    max_tokens = 500
)
```

### Floating Navigation Bar
- Truly floating with no background padding
- Glassmorphic effect with blur
- Hidden on Chat screen for keyboard handling
- Gradient border for premium look

### Back Handler
```kotlin
BackHandler {
    if (currentRoute != Screen.Home.route) {
        navController.navigate(Screen.Home.route)
    }
}
```

### Edge-to-Edge Design
```kotlin
WindowCompat.setDecorFitsSystemWindows(window, false)
```

---

## 📄 Documentation

- **Landing Page**: [docs/index.html](docs/index.html)
- **Privacy Policy**: [docs/privacy.html](docs/privacy.html)
- **Terms & Conditions**: [docs/terms.html](docs/terms.html)

---

## 🌐 Links

- **Play Store**: [Download App](https://play.google.com/store/apps/details?id=com.kreggscode.finnishalphabets)
- **Website**: [Finnish Alphabets AI](https://kreggscode.github.io/Finnish-Alphabets-Ai/)
- **GitHub**: [Source Code](https://github.com/kreggscode/Finnish-Alphabets-Ai)

---

## 👨‍💻 Developer

**KreggsCode**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- **Pollinations AI** for free AI chat API
- **Google ML Kit** for object detection
- **Finnish Language Community** for cultural insights
- **Material Design 3** for design guidelines

---

## 🔮 Future Features

- [ ] Interactive alphabet tracing
- [ ] Quiz mode with flashcards
- [ ] Vocabulary builder with spaced repetition
- [ ] Offline dictionary
- [ ] Achievement system
- [ ] Progress tracking
- [ ] Audio lessons
- [ ] Grammar exercises

---

## 🐛 Bug Reports

Found a bug? Please open an issue on [GitHub](https://github.com/kreggscode/Finnish-Alphabets-Ai/issues) or email kreg9da@gmail.com

---

## ⭐ Show Your Support

If you like this project, please give it a ⭐ on GitHub and share it with others learning Finnish!

---

**Made with ❤️ by KreggsCode**

*Tervetuloa! Welcome to Finnish!* 🇫🇮
