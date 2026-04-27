package com.jlptn5.app.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.jlptn5.app.data.model.StudyCategory
import com.jlptn5.app.data.model.StudyProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "jlpt_n5_progress")

class ProgressRepository(private val context: Context) {

    private fun learnedKey(category: StudyCategory) =
        stringSetPreferencesKey("learned_${category.name}")

    private fun correctKey(category: StudyCategory) =
        intPreferencesKey("correct_${category.name}")

    private fun totalAnswersKey(category: StudyCategory) =
        intPreferencesKey("total_answers_${category.name}")

    fun getLearnedIds(category: StudyCategory): Flow<Set<String>> {
        return context.dataStore.data.map { prefs ->
            prefs[learnedKey(category)] ?: emptySet()
        }
    }

    suspend fun markLearned(category: StudyCategory, itemId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[learnedKey(category)] ?: emptySet()
            prefs[learnedKey(category)] = current + itemId
        }
    }

    suspend fun recordAnswer(category: StudyCategory, correct: Boolean) {
        context.dataStore.edit { prefs ->
            val totalKey = totalAnswersKey(category)
            prefs[totalKey] = (prefs[totalKey] ?: 0) + 1
            if (correct) {
                val cKey = correctKey(category)
                prefs[cKey] = (prefs[cKey] ?: 0) + 1
            }
        }
    }

    fun getProgress(category: StudyCategory, totalItems: Int): Flow<StudyProgress> {
        return context.dataStore.data.map { prefs ->
            StudyProgress(
                totalItems = totalItems,
                learnedItems = (prefs[learnedKey(category)] ?: emptySet()).size,
                correctAnswers = prefs[correctKey(category)] ?: 0,
                totalAnswers = prefs[totalAnswersKey(category)] ?: 0
            )
        }
    }

    suspend fun resetProgress(category: StudyCategory) {
        context.dataStore.edit { prefs ->
            prefs.remove(learnedKey(category))
            prefs.remove(correctKey(category))
            prefs.remove(totalAnswersKey(category))
        }
    }

    suspend fun resetAllProgress() {
        context.dataStore.edit { it.clear() }
    }
}
