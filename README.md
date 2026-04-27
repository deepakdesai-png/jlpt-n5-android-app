# JLPT N5 Study - Android App

A comprehensive Android application for studying Japanese Language Proficiency Test (JLPT) N5 content. Built with Kotlin and Jetpack Compose using Material Design 3.

## Features

### Writing Systems
- **Hiragana** - Learn all 71 hiragana characters organized by rows (vowels, K-row, S-row, etc.) with dakuten and handakuten
- **Katakana** - Learn all 71 katakana characters with the same organized structure

### Language Skills
- **Vocabulary** - 166+ essential JLPT N5 words across 12 categories (Greetings, Numbers, Time, People, Places, Food, Verbs, Adjectives, Nature, Body, Transport, Objects, Colors, Directions)
- **Kanji** - 100 essential kanji characters with on'yomi/kun'yomi readings, meanings, stroke counts, and usage examples
- **Grammar** - 20 core grammar patterns with explanations and example sentences

### Study Modes
- **Flashcards** - Interactive flip cards with animated transitions for all categories
- **Quiz Mode** - Multiple choice quizzes with 10 questions, progress tracking, and score reporting
- **Progress Tracking** - Track learning progress and quiz accuracy across all categories with DataStore persistence

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose with Material Design 3
- **Architecture**: MVVM (Model-View-ViewModel)
- **Navigation**: Navigation Compose
- **State Management**: StateFlow + ViewModel
- **Local Storage**: DataStore Preferences
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 34 (Android 14)

## Project Structure

```
app/src/main/java/com/jlptn5/app/
├── MainActivity.kt              # App entry point with navigation
├── data/
│   ├── model/Models.kt          # Data classes
│   ├── content/                  # Static JLPT N5 content
│   │   ├── HiraganaData.kt
│   │   ├── KatakanaData.kt
│   │   ├── VocabularyData.kt
│   │   ├── KanjiData.kt
│   │   └── GrammarData.kt
│   └── repository/
│       └── ProgressRepository.kt # DataStore-backed progress
├── ui/
│   ├── theme/                    # Material3 theming
│   ├── navigation/Navigation.kt # Route definitions
│   ├── components/               # Reusable composables
│   └── screens/                  # Screen composables
│       ├── HomeScreen.kt
│       ├── KanaScreen.kt
│       ├── VocabularyScreen.kt
│       ├── KanjiScreen.kt
│       ├── GrammarScreen.kt
│       ├── FlashcardScreen.kt
│       ├── QuizScreen.kt
│       └── ProgressScreen.kt
└── viewmodel/
    └── StudyViewModel.kt         # Business logic
```

## Building

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 34

### Build Commands
```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run lint checks
./gradlew lint
```

## Screenshots

The app features:
- A clean home dashboard with category cards and progress indicators
- Grid-based kana character displays organized by row
- Vocabulary lists grouped by category with expandable example sentences
- Kanji detail pages with readings and examples
- Animated flashcards with flip transitions
- Interactive multiple-choice quizzes
- Comprehensive progress tracking across all categories

## License

This project is for educational purposes.
