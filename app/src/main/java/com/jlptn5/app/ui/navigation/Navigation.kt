package com.jlptn5.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String) {
    data object Home : Screen("home", "Home")
    data object Hiragana : Screen("hiragana", "Hiragana")
    data object Katakana : Screen("katakana", "Katakana")
    data object Vocabulary : Screen("vocabulary", "Vocabulary")
    data object VocabularyCategory : Screen("vocabulary/{category}", "Vocabulary") {
        fun createRoute(category: String) = "vocabulary/$category"
    }
    data object Kanji : Screen("kanji", "Kanji")
    data object KanjiDetail : Screen("kanji/{kanjiId}", "Kanji Detail") {
        fun createRoute(kanjiId: Int) = "kanji/$kanjiId"
    }
    data object Grammar : Screen("grammar", "Grammar")
    data object GrammarDetail : Screen("grammar/{grammarId}", "Grammar Detail") {
        fun createRoute(grammarId: Int) = "grammar/$grammarId"
    }
    data object Flashcards : Screen("flashcards/{category}", "Flashcards") {
        fun createRoute(category: String) = "flashcards/$category"
    }
    data object Quiz : Screen("quiz/{category}", "Quiz") {
        fun createRoute(category: String) = "quiz/$category"
    }
    data object Progress : Screen("progress", "Progress")
}

data class BottomNavItem(
    val screen: Screen,
    val icon: ImageVector,
    val label: String
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, Icons.Default.Home, "Home"),
    BottomNavItem(Screen.Vocabulary, Icons.Default.Book, "Words"),
    BottomNavItem(Screen.Kanji, Icons.Default.School, "Kanji"),
    BottomNavItem(Screen.Grammar, Icons.Default.Quiz, "Grammar"),
    BottomNavItem(Screen.Progress, Icons.Default.Timeline, "Progress")
)
