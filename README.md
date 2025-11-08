# 🇫🇷 French Alphabets AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets)

> Learn French alphabet intelligently with AI! Master the 5 accent marks (é, è, à, ç, ê) and perfect your pronunciation.

[Download on Google Play](https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets) | [View Documentation](https://kreggscode.github.io/French-Alphabets-Ai/)

---

## ✨ Features

- 🎨 **Stunning Glassmorphism UI** - French flag aesthetics with Material Design 3
- 🤖 **AI-Powered Learning** - Pollinations AI with temperature=1.0 for creative responses
- 📷 **Object Scanner** - Real-time French translations using ML Kit
- 🗣️ **Text-to-Speech** - Native French pronunciation for every word
- 📚 **26-Letter Alphabet** - Complete with all accent variations
- 🎯 **5 Accent Marks** - Master é, è, à, ç, ê, and more
- 🔊 **37 Phonetic Sounds** - Complete IPA pronunciation guide
- 🌓 **Dark/Light Themes** - Seamless theme switching
- 💬 **AI Chat Assistant** - Ask questions about French language
- 🎯 **Interactive Quizzes** - Practice and test your knowledge

---

## 🔤 The French Alphabet & Accents

**26 Letters:** A B C D E F G H I J K L M N O P Q R S T U V W X Y Z

### 5 French Accent Marks (Les Accents)

1. **Acute (´):** é - only on E, sounds like "ay"
2. **Grave (`):** è, à, ù - on E, A, U
3. **Circumflex (^):** â, ê, î, ô, û - on all vowels, "etymological tombstone"
4. **Trema (¨):** ë, ï, ü - separates vowel sounds (Noël, naïve)
5. **Cedilla (¸):** ç - makes C soft before a, o, u (français, garçon)

---

## 🏗️ Tech Stack

- **Language:** Kotlin 100%
- **UI Framework:** Jetpack Compose with Material Design 3
- **Architecture:** MVVM with Clean Architecture
- **Database:** Room for local data persistence
- **AI Integration:** Pollinations AI (temperature=1.0)
- **ML Kit:** Object Detection & Translation
- **Camera:** CameraX for real-time scanning
- **TTS:** Android TextToSpeech with French locale
- **Theme:** DataStore for persistent theme preferences
- **Networking:** Retrofit + OkHttp + Gson

---

## 📱 Screenshots

### Home Screen
Beautiful glassmorphism cards with French flag colors showcasing 10+ learning categories.

### Alphabet Screen
All 26 letters with accent variations, IPA pronunciation, and audio playback.

### Accents Screen
Detailed explanations of all 5 French accent marks with examples and history.

### Scanner Screen
Real-time object detection with French translations and pronunciation.

### Chat Screen
AI-powered assistant for answering French language questions.

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 26 (Android 8.0) or higher
- Kotlin 1.9.20+

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kreggscode/French-Alphabets-Ai.git
cd French-Alphabets-Ai
```

2. **Open in Android Studio**
- Open Android Studio
- Select "Open an Existing Project"
- Navigate to the cloned directory

3. **Build and Run**
- Wait for Gradle sync to complete
- Connect an Android device or start an emulator
- Click Run ▶️

---

## 📖 Project Structure

```
app/
├── src/main/
│   ├── java/com/kreggscode/frenchalphabets/
│   │   ├── data/
│   │   │   ├── local/          # Room database, DAOs
│   │   │   ├── model/          # Data models
│   │   │   ├── remote/         # Pollinations AI service
│   │   │   └── repository/     # Data repositories
│   │   ├── ui/
│   │   │   ├── navigation/     # Navigation setup
│   │   │   ├── screens/        # Compose screens
│   │   │   ├── theme/          # Material Design 3 theme
│   │   │   └── viewmodel/      # ViewModels
│   │   ├── FrenchAlphabetsApp.kt
│   │   └── MainActivity.kt
│   └── res/                    # Resources
└── build.gradle.kts
```

---

## 🎯 Key Features Explained

### Glassmorphism UI
- Translucent frosted glass cards with backdrop blur
- French flag colors (blue #0055A4, white, red #EF4135)
- Smooth animations and transitions
- Edge-to-edge immersive experience

### AI Integration (Temperature = 1.0)
- **Pollinations AI** base URL: `https://text.pollinations.ai/`
- Temperature set to **1.0** for creative, detailed responses
- Context-aware queries for letters, accents, and words
- Persistent chat history using Room database

### ML Kit Scanner
- Real-time object detection using Google ML Kit
- Automatic French translation of detected objects
- IPA pronunciation for all French words
- Related vocabulary suggestions

### French TTS
- Native French pronunciation using `Locale.FRENCH`
- Speech rate: 0.85 (slightly slower for learning)
- Speak button beside every French text element
- Stop button when audio is playing

---

## 🌐 API Integration

### Pollinations AI
```kotlin
// Example API call with temperature=1.0
val request = ChatRequest(
    model = "openai",
    messages = listOf(
        Message(role = "system", content = "You are a French language teacher."),
        Message(role = "user", content = "Explain the acute accent é")
    ),
    temperature = 1.0f,  // CRITICAL: Set to 1.0
    max_tokens = 1000
)
```

---

## 📚 Learning Content

### Pre-populated Data
- **26 Letters** with IPA pronunciation
- **5 Accent Marks** with detailed explanations
- **200+ French Words** across multiple categories
- **50+ Common Phrases** with formality levels
- **Nasal Sounds** guide (an, en, on, un)
- **Numbers 1-100** with French counting system

---

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)
- Play Store: [French Alphabets AI](https://play.google.com/store/apps/details?id=com.kreggscode.frenchalphabets)

---

## 🙏 Acknowledgments

- **Pollinations AI** for providing free AI API access
- **Google ML Kit** for object detection capabilities
- **Material Design 3** for beautiful UI components
- **Jetpack Compose** for modern Android UI development

---

## 📞 Support

For support, email kreg9da@gmail.com or open an issue on GitHub.

---

**Made with ❤️ and Kotlin | Fait avec amour et Kotlin**

🇫🇷 Bonne chance avec votre apprentissage du français! 🇫🇷
