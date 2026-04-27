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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jlptn5.app.data.model.StudyProgress
import com.jlptn5.app.ui.theme.GrammarColor
import com.jlptn5.app.ui.theme.HiraganaColor
import com.jlptn5.app.ui.theme.KanjiColor
import com.jlptn5.app.ui.theme.KatakanaColor
import com.jlptn5.app.ui.theme.VocabularyColor
import com.jlptn5.app.viewmodel.StudyViewModel

@Composable
fun ProgressScreen(viewModel: StudyViewModel) {
    val hiraganaProgress by viewModel.hiraganaProgress.collectAsState()
    val katakanaProgress by viewModel.katakanaProgress.collectAsState()
    val vocabProgress by viewModel.vocabularyProgress.collectAsState()
    val kanjiProgress by viewModel.kanjiProgress.collectAsState()
    val grammarProgress by viewModel.grammarProgress.collectAsState()

    var showResetDialog by remember { mutableStateOf(false) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset All Progress?") },
            text = { Text("This will clear all your learning progress. This action cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.resetAllProgress()
                        showResetDialog = false
                    }
                ) {
                    Text("Reset", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Your Progress",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Track your JLPT N5 study journey",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        item {
            OverallProgressCard(
                hiragana = hiraganaProgress,
                katakana = katakanaProgress,
                vocabulary = vocabProgress,
                kanji = kanjiProgress,
                grammar = grammarProgress
            )
        }

        item { ProgressDetailCard("Hiragana", hiraganaProgress, HiraganaColor) }
        item { ProgressDetailCard("Katakana", katakanaProgress, KatakanaColor) }
        item { ProgressDetailCard("Vocabulary", vocabProgress, VocabularyColor) }
        item { ProgressDetailCard("Kanji", kanjiProgress, KanjiColor) }
        item { ProgressDetailCard("Grammar", grammarProgress, GrammarColor) }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
                onClick = { showResetDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Reset All Progress", color = MaterialTheme.colorScheme.error)
            }
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun OverallProgressCard(
    hiragana: StudyProgress,
    katakana: StudyProgress,
    vocabulary: StudyProgress,
    kanji: StudyProgress,
    grammar: StudyProgress
) {
    val totalLearned = hiragana.learnedItems + katakana.learnedItems +
            vocabulary.learnedItems + kanji.learnedItems + grammar.learnedItems
    val totalItems = hiragana.totalItems + katakana.totalItems +
            vocabulary.totalItems + kanji.totalItems + grammar.totalItems
    val overallProgress = if (totalItems > 0) totalLearned.toFloat() / totalItems else 0f

    val totalCorrect = hiragana.correctAnswers + katakana.correctAnswers +
            vocabulary.correctAnswers + kanji.correctAnswers + grammar.correctAnswers
    val totalAnswers = hiragana.totalAnswers + katakana.totalAnswers +
            vocabulary.totalAnswers + kanji.totalAnswers + grammar.totalAnswers
    val overallAccuracy = if (totalAnswers > 0) totalCorrect.toFloat() / totalAnswers else 0f

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = "Overall Progress",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$totalLearned",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "of $totalItems learned",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${(overallAccuracy * 100).toInt()}%",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "quiz accuracy",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = overallProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
            )
            Text(
                text = "${(overallProgress * 100).toInt()}% complete",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun ProgressDetailCard(
    title: String,
    progress: StudyProgress,
    color: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
                Text(
                    text = "${progress.learnedItems}/${progress.totalItems}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = progress.progressPercent,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = color,
                trackColor = color.copy(alpha = 0.15f)
            )
            if (progress.totalAnswers > 0) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Quiz: ${progress.correctAnswers}/${progress.totalAnswers} correct (${(progress.accuracyPercent * 100).toInt()}%)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
