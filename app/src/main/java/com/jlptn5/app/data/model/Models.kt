package com.jlptn5.app.data.model

data class VocabularyWord(
    val id: Int,
    val japanese: String,
    val reading: String,
    val english: String,
    val category: String,
    val example: String = "",
    val exampleTranslation: String = ""
)

data class KanjiCharacter(
    val id: Int,
    val kanji: String,
    val onyomi: String,
    val kunyomi: String,
    val meaning: String,
    val strokeCount: Int,
    val examples: List<String> = emptyList()
)

data class GrammarPoint(
    val id: Int,
    val pattern: String,
    val meaning: String,
    val explanation: String,
    val examples: List<GrammarExample> = emptyList()
)

data class GrammarExample(
    val japanese: String,
    val reading: String,
    val english: String
)

data class KanaCharacter(
    val character: String,
    val romaji: String,
    val row: String
)

data class StudyProgress(
    val totalItems: Int = 0,
    val learnedItems: Int = 0,
    val correctAnswers: Int = 0,
    val totalAnswers: Int = 0
) {
    val progressPercent: Float
        get() = if (totalItems > 0) learnedItems.toFloat() / totalItems else 0f

    val accuracyPercent: Float
        get() = if (totalAnswers > 0) correctAnswers.toFloat() / totalAnswers else 0f
}

enum class StudyCategory(val displayName: String, val icon: String) {
    HIRAGANA("Hiragana", "あ"),
    KATAKANA("Katakana", "ア"),
    VOCABULARY("Vocabulary", "言"),
    KANJI("Kanji", "漢"),
    GRAMMAR("Grammar", "文")
}

data class QuizQuestion(
    val question: String,
    val correctAnswer: String,
    val options: List<String>,
    val category: StudyCategory
)
