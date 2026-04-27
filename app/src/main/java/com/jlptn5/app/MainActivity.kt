package com.jlptn5.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jlptn5.app.data.content.HiraganaData
import com.jlptn5.app.data.content.KatakanaData
import com.jlptn5.app.data.model.StudyCategory
import com.jlptn5.app.ui.navigation.Screen
import com.jlptn5.app.ui.navigation.bottomNavItems
import com.jlptn5.app.ui.screens.FlashcardScreen
import com.jlptn5.app.ui.screens.GrammarDetailScreen
import com.jlptn5.app.ui.screens.GrammarScreen
import com.jlptn5.app.ui.screens.HomeScreen
import com.jlptn5.app.ui.screens.KanaScreen
import com.jlptn5.app.ui.screens.KanjiDetailScreen
import com.jlptn5.app.ui.screens.KanjiScreen
import com.jlptn5.app.ui.screens.ProgressScreen
import com.jlptn5.app.ui.screens.QuizScreen
import com.jlptn5.app.ui.screens.VocabularyCategoryScreen
import com.jlptn5.app.ui.screens.VocabularyScreen
import com.jlptn5.app.ui.theme.HiraganaColor
import com.jlptn5.app.ui.theme.JLPTN5Theme
import com.jlptn5.app.ui.theme.KatakanaColor
import com.jlptn5.app.viewmodel.StudyViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JLPTN5Theme(dynamicColor = false) {
                JLPTN5App()
            }
        }
    }
}

@Composable
fun JLPTN5App() {
    val navController = rememberNavController()
    val viewModel: StudyViewModel = viewModel()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToHiragana = { navController.navigate(Screen.Hiragana.route) },
                    onNavigateToKatakana = { navController.navigate(Screen.Katakana.route) },
                    onNavigateToVocabulary = { navController.navigate(Screen.Vocabulary.route) },
                    onNavigateToKanji = { navController.navigate(Screen.Kanji.route) },
                    onNavigateToGrammar = { navController.navigate(Screen.Grammar.route) }
                )
            }

            composable(Screen.Hiragana.route) {
                KanaScreen(
                    title = "Hiragana",
                    characters = HiraganaData.characters,
                    category = StudyCategory.HIRAGANA,
                    accentColor = HiraganaColor,
                    viewModel = viewModel,
                    onStartQuiz = { navController.navigate(Screen.Quiz.createRoute(StudyCategory.HIRAGANA.name)) },
                    onStartFlashcards = { navController.navigate(Screen.Flashcards.createRoute(StudyCategory.HIRAGANA.name)) }
                )
            }

            composable(Screen.Katakana.route) {
                KanaScreen(
                    title = "Katakana",
                    characters = KatakanaData.characters,
                    category = StudyCategory.KATAKANA,
                    accentColor = KatakanaColor,
                    viewModel = viewModel,
                    onStartQuiz = { navController.navigate(Screen.Quiz.createRoute(StudyCategory.KATAKANA.name)) },
                    onStartFlashcards = { navController.navigate(Screen.Flashcards.createRoute(StudyCategory.KATAKANA.name)) }
                )
            }

            composable(Screen.Vocabulary.route) {
                VocabularyScreen(
                    onNavigateToCategory = { category ->
                        navController.navigate(Screen.VocabularyCategory.createRoute(category))
                    },
                    onStartQuiz = { navController.navigate(Screen.Quiz.createRoute(StudyCategory.VOCABULARY.name)) },
                    onStartFlashcards = { navController.navigate(Screen.Flashcards.createRoute(StudyCategory.VOCABULARY.name)) }
                )
            }

            composable(
                Screen.VocabularyCategory.route,
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                VocabularyCategoryScreen(category = category)
            }

            composable(Screen.Kanji.route) {
                KanjiScreen(
                    onNavigateToDetail = { kanjiId ->
                        navController.navigate(Screen.KanjiDetail.createRoute(kanjiId))
                    },
                    onStartQuiz = { navController.navigate(Screen.Quiz.createRoute(StudyCategory.KANJI.name)) },
                    onStartFlashcards = { navController.navigate(Screen.Flashcards.createRoute(StudyCategory.KANJI.name)) }
                )
            }

            composable(
                Screen.KanjiDetail.route,
                arguments = listOf(navArgument("kanjiId") { type = NavType.IntType })
            ) { backStackEntry ->
                val kanjiId = backStackEntry.arguments?.getInt("kanjiId") ?: 1
                KanjiDetailScreen(kanjiId = kanjiId)
            }

            composable(Screen.Grammar.route) {
                GrammarScreen(
                    onNavigateToDetail = { grammarId ->
                        navController.navigate(Screen.GrammarDetail.createRoute(grammarId))
                    },
                    onStartQuiz = { navController.navigate(Screen.Quiz.createRoute(StudyCategory.GRAMMAR.name)) }
                )
            }

            composable(
                Screen.GrammarDetail.route,
                arguments = listOf(navArgument("grammarId") { type = NavType.IntType })
            ) { backStackEntry ->
                val grammarId = backStackEntry.arguments?.getInt("grammarId") ?: 1
                GrammarDetailScreen(grammarId = grammarId)
            }

            composable(
                Screen.Flashcards.route,
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                FlashcardScreen(category = category, viewModel = viewModel)
            }

            composable(
                Screen.Quiz.route,
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: ""
                QuizScreen(category = category, viewModel = viewModel)
            }

            composable(Screen.Progress.route) {
                ProgressScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
