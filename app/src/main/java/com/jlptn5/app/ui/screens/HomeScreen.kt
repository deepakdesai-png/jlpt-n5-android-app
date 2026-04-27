package com.jlptn5.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jlptn5.app.data.model.StudyProgress
import com.jlptn5.app.ui.components.CategoryCard
import com.jlptn5.app.ui.theme.GrammarColor
import com.jlptn5.app.ui.theme.HiraganaColor
import com.jlptn5.app.ui.theme.KanjiColor
import com.jlptn5.app.ui.theme.KatakanaColor
import com.jlptn5.app.ui.theme.VocabularyColor
import com.jlptn5.app.viewmodel.StudyViewModel

@Composable
fun HomeScreen(
    viewModel: StudyViewModel,
    onNavigateToHiragana: () -> Unit,
    onNavigateToKatakana: () -> Unit,
    onNavigateToVocabulary: () -> Unit,
    onNavigateToKanji: () -> Unit,
    onNavigateToGrammar: () -> Unit
) {
    val hiraganaProgress by viewModel.hiraganaProgress.collectAsState()
    val katakanaProgress by viewModel.katakanaProgress.collectAsState()
    val vocabProgress by viewModel.vocabularyProgress.collectAsState()
    val kanjiProgress by viewModel.kanjiProgress.collectAsState()
    val grammarProgress by viewModel.grammarProgress.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Text(
                    text = "JLPT N5 Study",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Master the basics of Japanese",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Text(
                text = "Writing Systems",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        item {
            CategoryCard(
                title = "Hiragana",
                icon = "あ",
                subtitle = "Basic Japanese alphabet - 71 characters",
                color = HiraganaColor,
                progress = hiraganaProgress,
                onClick = onNavigateToHiragana
            )
        }

        item {
            CategoryCard(
                title = "Katakana",
                icon = "ア",
                subtitle = "Used for foreign words - 71 characters",
                color = KatakanaColor,
                progress = katakanaProgress,
                onClick = onNavigateToKatakana
            )
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Language Skills",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            CategoryCard(
                title = "Vocabulary",
                icon = "言",
                subtitle = "Essential words for daily life",
                color = VocabularyColor,
                progress = vocabProgress,
                onClick = onNavigateToVocabulary
            )
        }

        item {
            CategoryCard(
                title = "Kanji",
                icon = "漢",
                subtitle = "100 essential kanji characters",
                color = KanjiColor,
                progress = kanjiProgress,
                onClick = onNavigateToKanji
            )
        }

        item {
            CategoryCard(
                title = "Grammar",
                icon = "文",
                subtitle = "Core sentence patterns",
                color = GrammarColor,
                progress = grammarProgress,
                onClick = onNavigateToGrammar
            )
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
