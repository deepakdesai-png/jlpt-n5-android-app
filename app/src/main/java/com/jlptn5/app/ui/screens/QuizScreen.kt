package com.jlptn5.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jlptn5.app.data.model.StudyCategory
import com.jlptn5.app.ui.components.QuizOptionButton
import com.jlptn5.app.ui.theme.CorrectGreen
import com.jlptn5.app.viewmodel.StudyViewModel
import kotlinx.coroutines.delay

@Composable
fun QuizScreen(
    category: String,
    viewModel: StudyViewModel
) {
    val studyCategory = StudyCategory.entries.find { it.name == category } ?: StudyCategory.VOCABULARY
    val questions by viewModel.quizQuestions.collectAsState()
    val currentIndex by viewModel.currentQuizIndex.collectAsState()
    val score by viewModel.quizScore.collectAsState()
    val isFinished by viewModel.quizFinished.collectAsState()

    LaunchedEffect(category) {
        viewModel.generateQuiz(studyCategory)
    }

    if (questions.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading quiz...")
        }
        return
    }

    if (isFinished) {
        QuizResultScreen(
            score = score,
            total = questions.size,
            category = studyCategory,
            onRetry = { viewModel.generateQuiz(studyCategory) }
        )
        return
    }

    val currentQuestion = questions[currentIndex]
    var selectedAnswer by remember(currentIndex) { mutableStateOf<String?>(null) }
    var showResult by remember(currentIndex) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "${studyCategory.displayName} Quiz",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = (currentIndex + 1).toFloat() / questions.size,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        )

        Text(
            text = "Question ${currentIndex + 1} of ${questions.size}",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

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
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = currentQuestion.question,
                    fontSize = if (currentQuestion.question.length <= 4) 48.sp else 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            currentQuestion.options.forEach { option ->
                val isCorrectAnswer = option == currentQuestion.correctAnswer
                QuizOptionButton(
                    text = option,
                    isSelected = option == selectedAnswer,
                    isCorrect = if (showResult) isCorrectAnswer else null,
                    onClick = {
                        if (!showResult) {
                            selectedAnswer = option
                            showResult = true
                        }
                    }
                )
            }
        }

        if (showResult) {
            LaunchedEffect(currentIndex) {
                delay(1500)
                val isCorrect = selectedAnswer == currentQuestion.correctAnswer
                viewModel.answerQuestion(studyCategory, isCorrect)
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (selectedAnswer == currentQuestion.correctAnswer) "Correct!" else "Wrong! Answer: ${currentQuestion.correctAnswer}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (selectedAnswer == currentQuestion.correctAnswer) CorrectGreen else MaterialTheme.colorScheme.error,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun QuizResultScreen(
    score: Int,
    total: Int,
    category: StudyCategory,
    onRetry: () -> Unit
) {
    val percentage = if (total > 0) (score * 100) / total else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            Icons.Default.CheckCircle,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = CorrectGreen
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Quiz Complete!",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "$score / $total",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "$percentage% correct",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = when {
                percentage >= 90 -> "Excellent! You're mastering ${category.displayName}!"
                percentage >= 70 -> "Great job! Keep practicing!"
                percentage >= 50 -> "Good effort! Review and try again."
                else -> "Keep studying! You'll improve with practice."
            },
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRetry,
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null)
            Spacer(modifier = Modifier.padding(4.dp))
            Text("Try Again")
        }
    }
}
