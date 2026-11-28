package com.example.data.repository

import android.content.Context
import android.util.Log
import com.example.data.model.BookmarkedQuestion
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamQuestion
import com.example.data.model.UserProfile
import com.google.firebase.Timestamp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/**
 * On-device repository used when login is bypassed for quick testing.
 * Keeps profile, target ministry, exam history, and bookmarks persisted locally
 * without making any unauthenticated Firestore calls.
 */
class LocalExamRepository(context: Context) : ExamDataSource {

    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    private val profileFlow = MutableStateFlow(loadProfile())
    private val attemptsFlow = MutableStateFlow(loadAttempts())
    private val bookmarksFlow = MutableStateFlow(loadBookmarks())

    override fun observeUserProfile(userId: String): Flow<UserProfile?> = profileFlow.asStateFlow()

    override suspend fun ensureUserProfile(displayName: String, targetPosition: String?): Result<Unit> {
        val existing = profileFlow.value
        if (existing == null) {
            val now = Timestamp.now()
            val created = UserProfile(
                userId = GUEST_USER_ID,
                displayName = displayName.trim().ifBlank { "បេក្ខជនសាកល្បង" }.take(80),
                targetPosition = targetPosition?.trim()?.ifBlank { "មន្ត្រីកិច្ចព្រមព្រៀងការងារ" }
                    ?: "មន្ត្រីកិច្ចព្រមព្រៀងការងារ",
                targetMinistryId = "",
                createdAt = now,
                updatedAt = now
            )
            saveProfile(created)
            profileFlow.value = created
        }
        return Result.success(Unit)
    }

    override suspend fun updateTargetPosition(displayName: String, targetPosition: String): Result<Unit> {
        val current = profileFlow.value ?: UserProfile(userId = GUEST_USER_ID)
        val updated = current.copy(
            userId = GUEST_USER_ID,
            displayName = displayName.trim().ifBlank { "បេក្ខជនសាកល្បង" }.take(80),
            targetPosition = targetPosition.trim().take(100),
            updatedAt = Timestamp.now()
        )
        saveProfile(updated)
        profileFlow.value = updated
        return Result.success(Unit)
    }

    override suspend fun updateTargetMinistry(
        ministryId: String,
        fallbackDisplayName: String
    ): Result<Unit> {
        val safeMinistryId = ministryId.trim()
        require(
            safeMinistryId.isEmpty() || CambodiaMinistry.fromIdOrNull(safeMinistryId) != null
        ) { "Invalid ministry ID: $safeMinistryId" }
        val current = profileFlow.value ?: UserProfile(
            userId = GUEST_USER_ID,
            displayName = fallbackDisplayName.trim().ifBlank { "បេក្ខជនសាកល្បង" }.take(80),
            targetPosition = "មន្ត្រីកិច្ចព្រមព្រៀងការងារ"
        )
        val updated = current.copy(
            targetMinistryId = safeMinistryId,
            updatedAt = Timestamp.now()
        )
        saveProfile(updated)
        profileFlow.value = updated
        return Result.success(Unit)
    }

    override fun observeExamAttempts(userId: String): Flow<List<ExamAttempt>> =
        attemptsFlow.asStateFlow()

    override suspend fun saveExamAttempt(attempt: ExamAttempt): Result<String> {
        val id = "local_${UUID.randomUUID()}"
        val saved = attempt.copy(
            id = id,
            userId = GUEST_USER_ID,
            createdAt = Timestamp.now()
        )
        val next = (listOf(saved) + attemptsFlow.value).take(MAX_LOCAL_ATTEMPTS)
        saveAttempts(next)
        attemptsFlow.value = next
        return Result.success(id)
    }

    override suspend fun deleteExamAttempt(attemptId: String): Result<Unit> {
        val next = attemptsFlow.value.filterNot { it.id == attemptId }
        saveAttempts(next)
        attemptsFlow.value = next
        return Result.success(Unit)
    }

    override fun observeBookmarks(userId: String): Flow<List<BookmarkedQuestion>> =
        bookmarksFlow.asStateFlow()

    override suspend fun toggleBookmark(
        question: ExamQuestion,
        currentlyBookmarked: Boolean
    ): Result<Boolean> {
        val current = bookmarksFlow.value
        val next = if (currentlyBookmarked) {
            current.filterNot { it.questionId == question.id }
        } else {
            val now = Timestamp.now()
            val item = BookmarkedQuestion(
                id = question.id,
                userId = GUEST_USER_ID,
                questionId = question.id,
                categoryId = question.effectiveCategoryId,
                note = "",
                createdAt = now,
                updatedAt = now
            )
            listOf(item) + current.filterNot { it.questionId == question.id }
        }
        saveBookmarks(next)
        bookmarksFlow.value = next
        return Result.success(!currentlyBookmarked)
    }

    override suspend fun updateBookmarkNote(questionId: String, note: String): Result<Unit> {
        val safeNote = note.trim().take(300)
        val now = Timestamp.now()
        val next = bookmarksFlow.value.map { item ->
            if (item.questionId == questionId) {
                item.copy(note = safeNote, updatedAt = now)
            } else {
                item
            }
        }
        saveBookmarks(next)
        bookmarksFlow.value = next
        return Result.success(Unit)
    }

    private fun loadProfile(): UserProfile? {
        val raw = prefs.getString(KEY_PROFILE, null) ?: return null
        return try {
            val obj = JSONObject(raw)
            UserProfile(
                userId = obj.optString("userId", GUEST_USER_ID),
                displayName = obj.optString("displayName", "បេក្ខជនសាកល្បង"),
                targetPosition = obj.optString("targetPosition", "មន្ត្រីកិច្ចព្រមព្រៀងការងារ"),
                targetMinistryId = obj.optString("targetMinistryId", ""),
                createdAt = Timestamp(obj.optLong("createdAtSec", Timestamp.now().seconds), 0),
                updatedAt = Timestamp(obj.optLong("updatedAtSec", Timestamp.now().seconds), 0)
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse local profile", e)
            null
        }
    }

    private fun saveProfile(profile: UserProfile) {
        try {
            val obj = JSONObject()
                .put("userId", profile.userId)
                .put("displayName", profile.displayName)
                .put("targetPosition", profile.targetPosition)
                .put("targetMinistryId", profile.targetMinistryId)
                .put("createdAtSec", (profile.createdAt ?: Timestamp.now()).seconds)
                .put("updatedAtSec", (profile.updatedAt ?: Timestamp.now()).seconds)
            prefs.edit().putString(KEY_PROFILE, obj.toString()).apply()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save local profile", e)
        }
    }

    private fun loadAttempts(): List<ExamAttempt> {
        val raw = prefs.getString(KEY_ATTEMPTS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val wrongJson = obj.optJSONArray("wrongQuestionIds")
                    val wrongIds = if (wrongJson != null) {
                        (0 until wrongJson.length()).map { wrongJson.optString(it) }
                    } else {
                        emptyList()
                    }
                    add(
                        ExamAttempt(
                            id = obj.optString("id"),
                            userId = obj.optString("userId", GUEST_USER_ID),
                            mode = obj.optString("mode"),
                            categoryId = obj.optString("categoryId"),
                            totalQuestions = obj.optInt("totalQuestions", 1),
                            correctCount = obj.optInt("correctCount", 0),
                            unansweredCount = obj.optInt("unansweredCount", 0),
                            scorePercent = obj.optInt("scorePercent", 0),
                            durationSeconds = obj.optInt("durationSeconds", 0),
                            passed = obj.optBoolean("passed", false),
                            wrongQuestionIds = wrongIds,
                            createdAt = Timestamp(obj.optLong("createdAtSec", 0L), 0)
                        )
                    )
                }
            }.sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse local attempts", e)
            emptyList()
        }
    }

    private fun saveAttempts(attempts: List<ExamAttempt>) {
        try {
            val arr = JSONArray()
            attempts.forEach { a ->
                arr.put(
                    JSONObject()
                        .put("id", a.id)
                        .put("userId", a.userId)
                        .put("mode", a.mode)
                        .put("categoryId", a.categoryId)
                        .put("totalQuestions", a.totalQuestions)
                        .put("correctCount", a.correctCount)
                        .put("unansweredCount", a.unansweredCount)
                        .put("scorePercent", a.scorePercent)
                        .put("durationSeconds", a.durationSeconds)
                        .put("passed", a.passed)
                        .put("wrongQuestionIds", JSONArray(a.wrongQuestionIds))
                        .put("createdAtSec", (a.createdAt ?: Timestamp.now()).seconds)
                )
            }
            prefs.edit().putString(KEY_ATTEMPTS, arr.toString()).apply()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save local attempts", e)
        }
    }

    private fun loadBookmarks(): List<BookmarkedQuestion> {
        val raw = prefs.getString(KEY_BOOKMARKS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val qId = obj.optString("questionId")
                    if (qId.isBlank()) continue
                    add(
                        BookmarkedQuestion(
                            id = obj.optString("id", qId),
                            userId = obj.optString("userId", GUEST_USER_ID),
                            questionId = qId,
                            categoryId = obj.optString("categoryId"),
                            note = obj.optString("note"),
                            createdAt = Timestamp(obj.optLong("createdAtSec", 0L), 0),
                            updatedAt = Timestamp(obj.optLong("updatedAtSec", 0L), 0)
                        )
                    )
                }
            }.sortedByDescending { it.updatedAt ?: it.createdAt ?: Timestamp(0, 0) }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse local bookmarks", e)
            emptyList()
        }
    }

    private fun saveBookmarks(bookmarks: List<BookmarkedQuestion>) {
        try {
            val arr = JSONArray()
            bookmarks.forEach { b ->
                arr.put(
                    JSONObject()
                        .put("id", b.id)
                        .put("userId", b.userId)
                        .put("questionId", b.questionId)
                        .put("categoryId", b.categoryId)
                        .put("note", b.note)
                        .put("createdAtSec", (b.createdAt ?: Timestamp.now()).seconds)
                        .put("updatedAtSec", (b.updatedAt ?: Timestamp.now()).seconds)
                )
            }
            prefs.edit().putString(KEY_BOOKMARKS, arr.toString()).apply()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save local bookmarks", e)
        }
    }

    companion object {
        private const val TAG = "LocalExamRepo"
        private const val PREFS_NAME = "khmer_exam_local_guest_v1"
        private const val KEY_PROFILE = "guest_profile"
        private const val KEY_ATTEMPTS = "guest_attempts"
        private const val KEY_BOOKMARKS = "guest_bookmarks"
        private const val MAX_LOCAL_ATTEMPTS = 100
        const val GUEST_USER_ID = "local_guest"
    }
}
