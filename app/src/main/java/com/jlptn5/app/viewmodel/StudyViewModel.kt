package com.jlptn5.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jlptn5.app.data.content.GrammarData
import com.jlptn5.app.data.content.HiraganaData
import com.jlptn5.app.data.content.KanjiData
import com.jlptn5.app.data.content.KatakanaData
import com.jlptn5.app.data.content.VocabularyData
import com.jlptn5.app.data.model.QuizQuestion
import com.jlptn5.app.data.model.StudyCategory
import com.jlptn5.app.data.model.StudyProgress
import com.jlptn5.app.data.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application)

    val hiraganaProgress: StateFlow<StudyProgress> = repository
        .getProgress(StudyCategory.HIRAGANA, HiraganaData.characters.size)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudyProgress())

    val katakanaProgress: StateFlow<StudyProgress> = repository
        .getProgress(StudyCategory.KATAKANA, KatakanaData.characters.size)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudyProgress())

    val vocabularyProgress: StateFlow<StudyProgress> = repository
        .getProgress(StudyCategory.VOCABULARY, VocabularyData.words.size)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudyProgress())

    val kanjiProgress: StateFlow<StudyProgress> = repository
        .getProgress(StudyCategory.KANJI, KanjiData.characters.size)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudyProgress())

    val grammarProgress: StateFlow<StudyProgress> = repository
        .getProgress(StudyCategory.GRAMMAR, GrammarData.points.size)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StudyProgress())

    private val _quizQuestions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val quizQuestions: StateFlow<List<QuizQuestion>> = _quizQuestions.asStateFlow()

    private val _currentQuizIndex = MutableStateFlow(0)
    val currentQuizIndex: StateFlow<Int> = _currentQuizIndex.asStateFlow()

    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore.asStateFlow()

    private val _quizFinished = MutableStateFlow(false)
    val quizFinished: StateFlow<Boolean> = _quizFinished.asStateFlow()

    fun markLearned(category: StudyCategory, itemId: String) {
        viewModelScope.launch {
            repository.markLearned(category, itemId)
        }
    }

    fun generateQuiz(category: StudyCategory, questionCount: Int = 10) {
        _currentQuizIndex.value = 0
        _quizScore.value = 0
        _quizFinished.value = false

        val questions = when (category) {
            StudyCategory.HIRAGANA -> generateKanaQuiz(
                HiraganaData.characters.map { it.character to it.romaji },
                category, questionCount
            )
            StudyCategory.KATAKANA -> generateKanaQuiz(
                KatakanaData.characters.map { it.character to it.romaji },
                category, questionCount
            )
            StudyCategory.VOCABULARY -> generateVocabQuiz(questionCount)
            StudyCategory.KANJI -> generateKanjiQuiz(questionCount)
            StudyCategory.GRAMMAR -> generateGrammarQuiz(questionCount)
        }
        _quizQuestions.value = questions
    }

    private fun generateKanaQuiz(
        items: List<Pair<String, String>>,
        category: StudyCategory,
        count: Int
    ): List<QuizQuestion> {
        val shuffled = items.shuffled().take(count)
        return shuffled.map { (char, romaji) ->
            val wrongAnswers = items
                .filter { it.second != romaji }
                .shuffled()
                .take(3)
                .map { it.second }
            QuizQuestion(
                question = "What is the reading of $char?",
                correctAnswer = romaji,
                options = (wrongAnswers + romaji).shuffled(),
                category = category
            )
        }
    }

    private fun generateVocabQuiz(count: Int): List<QuizQuestion> {
        val words = VocabularyData.words.shuffled().take(count)
        return words.map { word ->
            val wrongAnswers = VocabularyData.words
                .filter { it.english != word.english }
                .shuffled()
                .take(3)
                .map { it.english }
            QuizQuestion(
                question = word.japanese,
                correctAnswer = word.english,
                options = (wrongAnswers + word.english).shuffled(),
                category = StudyCategory.VOCABULARY
            )
        }
    }

    private fun generateKanjiQuiz(count: Int): List<QuizQuestion> {
        val kanji = KanjiData.characters.shuffled().take(count)
        return kanji.map { k ->
            val wrongAnswers = KanjiData.characters
                .filter { it.meaning != k.meaning }
                .shuffled()
                .take(3)
                .map { it.meaning }
            QuizQuestion(
                question = k.kanji,
                correctAnswer = k.meaning,
                options = (wrongAnswers + k.meaning).shuffled(),
                category = StudyCategory.KANJI
            )
        }
    }

    private fun generateGrammarQuiz(count: Int): List<QuizQuestion> {
        val grammar = GrammarData.points.shuffled().take(count)
        return grammar.map { g ->
            val wrongAnswers = GrammarData.points
                .filter { it.meaning != g.meaning }
                .shuffled()
                .take(3)
                .map { it.meaning }
            QuizQuestion(
                question = "What does \"${g.pattern}\" mean?",
                correctAnswer = g.meaning,
                options = (wrongAnswers + g.meaning).shuffled(),
                category = StudyCategory.GRAMMAR
            )
        }
    }

    fun answerQuestion(category: StudyCategory, isCorrect: Boolean) {
        viewModelScope.launch {
            repository.recordAnswer(category, isCorrect)
            if (isCorrect) {
                _quizScore.value++
            }
            if (_currentQuizIndex.value < _quizQuestions.value.size - 1) {
                _currentQuizIndex.value++
            } else {
                _quizFinished.value = true
            }
        }
    }

    fun resetProgress(category: StudyCategory) {
        viewModelScope.launch {
            repository.resetProgress(category)
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }
}
