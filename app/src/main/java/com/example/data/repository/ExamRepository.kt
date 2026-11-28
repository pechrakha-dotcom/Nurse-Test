package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.data.model.BookmarkedQuestion
import com.example.data.model.ExamAttempt
import com.example.data.model.ExamQuestion
import com.example.data.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class ExamRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) : ExamDataSource {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        val uid = auth.currentUser?.uid
        if (uid.isNullOrBlank()) {
            throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        }
        return uid
    }

    override fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user changed; refusing cross-user profile read." }
        val docPath = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else {
                        null
                    }
                }
                .catch { error ->
                    logFlowErrorIfActive(error, OperationType.GET, docPath, uid)
                    throw error
                }
        )
    }

    override suspend fun ensureUserProfile(displayName: String, targetPosition: String?): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val safeName = displayName.trim().ifBlank { "បេក្ខជនប្រឡងប្រជែង" }.take(80)
                val safeTarget = targetPosition?.trim()?.take(100)
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "targetPosition" to safeTarget,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun updateTargetPosition(displayName: String, targetPosition: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val safeName = displayName.trim().ifBlank { "បេក្ខជនប្រឡងប្រជែង" }.take(80)
            val safeTarget = targetPosition.trim().take(100)
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (snapshot.exists()) {
                docRef.update(
                    mapOf(
                        "displayName" to safeName,
                        "targetPosition" to safeTarget,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "targetPosition" to safeTarget,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun updateTargetMinistry(
        ministryId: String,
        fallbackDisplayName: String
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val safeMinistryId = ministryId.trim()
            require(
                safeMinistryId.isEmpty() ||
                    com.example.data.model.CambodiaMinistry.fromIdOrNull(safeMinistryId) != null
            ) { "Invalid ministry ID: $safeMinistryId" }
            val safeName = fallbackDisplayName.trim().ifBlank { "បេក្ខជនប្រឡងប្រជែង" }.take(80)
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path
            val snapshot = docRef.get().await()
            if (snapshot.exists()) {
                docRef.update(
                    mapOf(
                        "targetMinistryId" to safeMinistryId,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "targetPosition" to "មន្ត្រីកិច្ចព្រមព្រៀងការងារ",
                    "targetMinistryId" to safeMinistryId,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    override fun observeExamAttempts(userId: String): Flow<List<ExamAttempt>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user changed; refusing cross-user attempts list." }
        val collectionPath = "users/$uid/exam_attempts"
        emitAll(
            db.collection("users").document(uid).collection("exam_attempts")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ExamAttempt::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
                }
                .catch { error ->
                    logFlowErrorIfActive(error, OperationType.LIST, collectionPath, uid)
                    throw error
                }
        )
    }

    override suspend fun saveExamAttempt(attempt: ExamAttempt): Result<String> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/exam_attempts"
        return try {
            val uid = requireUserId()
            val safeTotal = attempt.totalQuestions.coerceIn(1, 100)
            val safeCorrect = attempt.correctCount.coerceIn(0, safeTotal)
            val safeUnanswered = attempt.unansweredCount.coerceIn(0, safeTotal - safeCorrect)
            val safeScore = attempt.scorePercent.coerceIn(0, 100)
            val safeDuration = attempt.durationSeconds.coerceIn(0, 14400)
            val safeWrongIds = attempt.wrongQuestionIds
                .filter { it.isNotBlank() && it.length <= 64 }
                .take(60)

            val docRef = db.collection("users").document(uid)
                .collection("exam_attempts").document()
            docPath = docRef.path

            val payload = mapOf(
                "userId" to uid,
                "mode" to attempt.mode,
                "categoryId" to attempt.categoryId,
                "totalQuestions" to safeTotal,
                "correctCount" to safeCorrect,
                "unansweredCount" to safeUnanswered,
                "scorePercent" to safeScore,
                "durationSeconds" to safeDuration,
                "passed" to attempt.passed,
                "wrongQuestionIds" to safeWrongIds,
                "createdAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    override suspend fun deleteExamAttempt(attemptId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/exam_attempts/$attemptId"
        return try {
            val uid = requireUserId()
            require(attemptId.isNotBlank()) { "Attempt ID must not be blank" }
            val docRef = db.collection("users").document(uid)
                .collection("exam_attempts").document(attemptId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    override fun observeBookmarks(userId: String): Flow<List<BookmarkedQuestion>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user changed; refusing cross-user bookmarks list." }
        val collectionPath = "users/$uid/bookmarks"
        emitAll(
            db.collection("users").document(uid).collection("bookmarks")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        BookmarkedQuestion::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.updatedAt ?: it.createdAt ?: Timestamp(0, 0) }
                }
                .catch { error ->
                    logFlowErrorIfActive(error, OperationType.LIST, collectionPath, uid)
                    throw error
                }
        )
    }

    override suspend fun toggleBookmark(
        question: ExamQuestion,
        currentlyBookmarked: Boolean
    ): Result<Boolean> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/bookmarks/${question.id}"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
                .collection("bookmarks").document(question.id)
            docPath = docRef.path
            if (currentlyBookmarked) {
                docRef.delete().await()
                Result.success(false)
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "questionId" to question.id,
                    "categoryId" to question.effectiveCategoryId,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
                Result.success(true)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(
                e,
                if (currentlyBookmarked) OperationType.DELETE else OperationType.CREATE,
                docPath
            )
            Result.failure(e)
        }
    }

    override suspend fun updateBookmarkNote(questionId: String, note: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/bookmarks/$questionId"
        return try {
            val uid = requireUserId()
            require(questionId.isNotBlank()) { "Question ID must not be blank" }
            val safeNote = note.trim().take(300)
            val docRef = db.collection("users").document(uid)
                .collection("bookmarks").document(questionId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "note" to safeNote,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    private fun logFlowErrorIfActive(
        error: Throwable,
        operationType: OperationType,
        path: String,
        uid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
    }
}
