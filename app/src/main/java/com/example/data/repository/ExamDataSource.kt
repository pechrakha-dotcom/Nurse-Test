package com.example.data.repository

import com.example.data.model.BookmarkedQuestion
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamQuestion
import com.example.data.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface ExamDataSource {
    fun observeUserProfile(userId: String): Flow<UserProfile?>
    suspend fun ensureUserProfile(displayName: String, targetPosition: String? = null): Result<Unit>
    suspend fun updateTargetPosition(displayName: String, targetPosition: String): Result<Unit>
    suspend fun updateTargetMinistry(ministryId: String, fallbackDisplayName: String): Result<Unit>
    fun observeExamAttempts(userId: String): Flow<List<ExamAttempt>>
    suspend fun saveExamAttempt(attempt: ExamAttempt): Result<String>
    suspend fun deleteExamAttempt(attemptId: String): Result<Unit>
    fun observeBookmarks(userId: String): Flow<List<BookmarkedQuestion>>
    suspend fun toggleBookmark(question: ExamQuestion, currentlyBookmarked: Boolean): Result<Boolean>
    suspend fun updateBookmarkNote(questionId: String, note: String): Result<Unit>
}
