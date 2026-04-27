package com.jlptn5.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jlptn5.app.data.model.KanaCharacter
import com.jlptn5.app.data.model.StudyCategory
import com.jlptn5.app.ui.components.JapaneseCharacterCard
import com.jlptn5.app.ui.components.SectionHeader
import com.jlptn5.app.viewmodel.StudyViewModel

@Composable
fun KanaScreen(
    title: String,
    characters: List<KanaCharacter>,
    category: StudyCategory,
    accentColor: Color,
    viewModel: StudyViewModel,
    onStartQuiz: () -> Unit,
    onStartFlashcards: () -> Unit
) {
    val learnedIds by viewModel.run {
        when (category) {
            StudyCategory.HIRAGANA -> hiraganaProgress
            StudyCategory.KATAKANA -> katakanaProgress
            else -> hiraganaProgress
        }
    }.collectAsState()

    val groupedCharacters = characters.groupBy { it.row }

    LazyVerticalGrid(
        columns = GridCells.Fixed(5),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(span = { GridItemSpan(5) }) {
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
                Text(
                    text = "${characters.size} characters",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onStartFlashcards,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Flashcards")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    OutlinedButton(
                        onClick = onStartQuiz,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Quiz")
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        groupedCharacters.forEach { (row, chars) ->
            item(span = { GridItemSpan(5) }) {
                SectionHeader(title = row)
            }
            items(chars) { kana ->
                JapaneseCharacterCard(
                    character = kana.character,
                    reading = kana.romaji,
                    isLearned = false,
                    onClick = {
                        viewModel.markLearned(category, kana.character)
                    },
                    accentColor = accentColor
                )
            }
        }

        item(span = { GridItemSpan(5) }) {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
