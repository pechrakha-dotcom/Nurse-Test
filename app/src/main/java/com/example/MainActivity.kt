package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ai.AiQuestionGenerator
import com.example.ai.AiWrittenNursingGenerator
import com.example.ai.configureAppCheck
import com.example.auth.authStateFlow
import com.example.auth.signOutUser
import com.example.data.model.CambodiaMinistry
import com.example.data.model.ExamCategory
import com.example.data.model.HealthSpecialty
import com.example.data.model.UiState
import com.example.data.questionbank.DynamicQuestionStore
import com.example.data.questionbank.DynamicWrittenQuestionStore
import com.example.data.questionbank.KhmerExamQuestionBank
import com.example.data.repository.ExamRepository
import com.example.data.repository.LocalExamRepository
import com.example.ui.components.AutoFreshQuestionsDialog
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ExamHubScreen
import com.example.ui.screens.ExamResultScreen
import com.example.ui.screens.ExamSessionScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MinistriesScreen
import com.example.ui.screens.MinistryDetailScreen
import com.example.ui.screens.QuestionBankVaultScreen
import com.example.ui.screens.WrittenNursingScreen
import com.example.ui.theme.KhmerExamTheme
import com.example.ui.viewmodel.ExamPrepViewModel
import com.example.ui.viewmodel.WrittenNursingViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            KhmerExamTheme {
                AppContent()
            }
        }
    }
}

private enum class MainTab(
    val routeId: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTagName: String
) {
    HOME("home", R.string.nav_home, Icons.Filled.Home, Icons.Outlined.Home, "nav_tab_home"),
    MINISTRIES("ministries", R.string.nav_ministries, Icons.Filled.AccountBalance, Icons.Outlined.AccountBalance, "nav_tab_ministries"),
    EXAM_HUB("exam_hub", R.string.nav_exam, Icons.Filled.Quiz, Icons.Outlined.Quiz, "nav_tab_exam"),
    BOOKMARKS("bookmarks", R.string.nav_bookmarks, Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder, "nav_tab_bookmarks"),
    HISTORY("history", R.string.nav_history, Icons.Filled.History, Icons.Outlined.History, "nav_tab_history")
}

@Composable
private fun AppContent() {
    val auth = remember { Firebase.auth }
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    val activeUserId = user?.uid ?: LocalExamRepository.GUEST_USER_ID
    val isSignedIn = user != null

    key(activeUserId) {
        AuthenticatedExamApp(
            currentUserId = activeUserId,
            isSignedIn = isSignedIn,
            fallbackDisplayName = user?.displayName?.takeIf { it.isNotBlank() } ?: "បេក្ខជនសាកល្បង",
            userEmail = user?.email
        )
    }
}

@Composable
private fun AuthenticatedExamApp(
    currentUserId: String,
    isSignedIn: Boolean,
    fallbackDisplayName: String,
    userEmail: String?
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: ExamPrepViewModel = viewModel(
        key = "${currentUserId}_$isSignedIn",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val dataSource = if (isSignedIn) {
                    val databaseId = app.getString(R.string.firestore_database_id)
                    ExamRepository(FirebaseFirestore.getInstance(databaseId))
                } else {
                    LocalExamRepository(app)
                }
                ExamPrepViewModel(
                    repository = dataSource,
                    currentUserId = currentUserId,
                    initialDisplayName = fallbackDisplayName,
                    dynamicQuestionStore = DynamicQuestionStore(app),
                    aiQuestionGenerator = AiQuestionGenerator()
                )
            }
        }
    )

    val writtenNursingViewModel: WrittenNursingViewModel = viewModel(
        key = "written_nursing_500",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                WrittenNursingViewModel(
                    store = DynamicWrittenQuestionStore(app),
                    aiGenerator = AiWrittenNursingGenerator()
                )
            }
        }
    )

    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val attemptsState by viewModel.attemptsState.collectAsStateWithLifecycle()
    val bookmarksState by viewModel.bookmarksState.collectAsStateWithLifecycle()
    val activeSession by viewModel.activeSession.collectAsStateWithLifecycle()
    val lastResult by viewModel.lastResult.collectAsStateWithLifecycle()
    val isSubmitting by viewModel.isSubmitting.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val autoAdvanceEnabled by viewModel.autoAdvanceEnabled.collectAsStateWithLifecycle()
    val aiGenerationState by viewModel.aiGenerationState.collectAsStateWithLifecycle()
    val isAutoRefreshingForExam by viewModel.isAutoRefreshingForExam.collectAsStateWithLifecycle()
    val totalQuestionsCount by viewModel.totalQuestionsCount.collectAsStateWithLifecycle()
    val allQuestionsSnapshot by viewModel.allQuestionsSnapshot.collectAsStateWithLifecycle()
    val vaultBuilderState by viewModel.vaultBuilderState.collectAsStateWithLifecycle()

    val writtenQuestions by writtenNursingViewModel.questions.collectAsStateWithLifecycle()
    val writtenMasteredIds by writtenNursingViewModel.masteredIds.collectAsStateWithLifecycle()
    val writtenBuilderState by writtenNursingViewModel.builderState.collectAsStateWithLifecycle()
    val writtenEvaluatingId by writtenNursingViewModel.evaluatingQuestionId.collectAsStateWithLifecycle()
    val writtenEvaluations by writtenNursingViewModel.evaluations.collectAsStateWithLifecycle()
    val writtenSnackbar by writtenNursingViewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    val attempts = (attemptsState as? UiState.Success)?.data.orEmpty()
    val bookmarks = (bookmarksState as? UiState.Success)?.data.orEmpty()
    val bookmarkedIds = remember(bookmarks) { bookmarks.map { it.questionId }.toSet() }
    val subjectStats = remember(attempts, totalQuestionsCount) { viewModel.buildSubjectStats(attempts) }
    val ministryStats = remember(attempts, totalQuestionsCount) { viewModel.buildMinistryStats(attempts) }
    val healthSpecialtyStats = remember(attempts, totalQuestionsCount) { viewModel.buildHealthSpecialtyStats(attempts) }
    val wrongIdsCount = remember(attempts) { viewModel.collectWrongQuestionIds(attempts).size }

    var selectedTabName by rememberSaveable { mutableStateOf(MainTab.HOME.name) }
    var selectedMinistryId by rememberSaveable { mutableStateOf<String?>(null) }
    var showQuestionVault by rememberSaveable { mutableStateOf(false) }
    var vaultInitialScopeId by rememberSaveable { mutableStateOf<String?>(null) }
    var showWrittenNursing by rememberSaveable { mutableStateOf(false) }

    // Full-screen Active Exam, Result, or Ministry Detail screens take priority over the 5-tab shell
    val session = activeSession
    val result = lastResult
    val activeMinistry = selectedMinistryId?.let { CambodiaMinistry.fromIdOrNull(it) }

    when {
        session != null -> {
            ExamSessionScreen(
                session = session,
                bookmarkedIds = bookmarkedIds,
                isSubmitting = isSubmitting,
                autoAdvanceEnabled = autoAdvanceEnabled,
                onToggleAutoAdvance = viewModel::toggleAutoAdvance,
                onSelectAnswer = viewModel::selectAnswer,
                onGoToQuestion = viewModel::goToQuestion,
                onPreviousQuestion = { fromIndex -> viewModel.previousQuestion(fromIndex) },
                onNextQuestion = { fromIndex -> viewModel.nextQuestion(fromIndex) },
                onToggleBookmark = viewModel::toggleBookmark,
                onSubmitExam = viewModel::submitExam,
                onExitExam = viewModel::cancelActiveExam
            )
        }

        result != null -> {
            ExamResultScreen(
                result = result,
                bookmarkedIds = bookmarkedIds,
                onToggleBookmark = viewModel::toggleBookmark,
                onRetakeExam = viewModel::retakeLastExam,
                onDone = viewModel::dismissResult
            )
        }

        showQuestionVault -> {
            QuestionBankVaultScreen(
                allQuestions = allQuestionsSnapshot,
                bookmarkedIds = bookmarkedIds,
                vaultBuilderState = vaultBuilderState,
                initialScopeId = vaultInitialScopeId,
                onStartStockpile = viewModel::startStockpileQuestions,
                onStopStockpile = viewModel::stopStockpileQuestions,
                onToggleBookmark = viewModel::toggleBookmark,
                onBack = {
                    showQuestionVault = false
                    vaultInitialScopeId = null
                }
            )
        }

        showWrittenNursing -> {
            WrittenNursingScreen(
                questions = writtenQuestions,
                masteredIds = writtenMasteredIds,
                builderState = writtenBuilderState,
                evaluatingQuestionId = writtenEvaluatingId,
                evaluations = writtenEvaluations,
                snackbarMessage = writtenSnackbar,
                onStartBuildBank = writtenNursingViewModel::startBuildWrittenBank,
                onStopBuildBank = writtenNursingViewModel::stopBuildWrittenBank,
                onToggleMastered = writtenNursingViewModel::toggleMastered,
                onEvaluateAnswer = writtenNursingViewModel::evaluateUserAnswer,
                onClearSnackbar = writtenNursingViewModel::clearSnackbar,
                onBack = { showWrittenNursing = false }
            )
        }

        activeMinistry != null -> {
            val ministryAttempts = remember(attempts, activeMinistry) {
                attempts.filter { attempt ->
                    attempt.categoryId == activeMinistry.id ||
                        (activeMinistry == CambodiaMinistry.MOH && HealthSpecialty.fromIdOrNull(attempt.categoryId) != null)
                }
            }
            val specializedCount = remember(activeMinistry, totalQuestionsCount) {
                KhmerExamQuestionBank.countByMinistry(activeMinistry)
            }
            MinistryDetailScreen(
                ministry = activeMinistry,
                isTargetMinistry = userProfile?.targetMinistryId == activeMinistry.id,
                specializedQuestionsCount = specializedCount,
                ministryAttempts = ministryAttempts,
                healthSpecialtyStats = if (activeMinistry == CambodiaMinistry.MOH) healthSpecialtyStats else emptyList(),
                writtenNursingCount = writtenQuestions.size,
                onOpenWrittenNursing = { showWrittenNursing = true },
                onSetAsTargetMinistry = { viewModel.updateTargetMinistry(activeMinistry) },
                onStartExam = { config -> viewModel.startExam(config) },
                onBack = { selectedMinistryId = null }
            )
        }

        else -> {
            val selectedTab = MainTab.entries.firstOrNull { it.name == selectedTabName } ?: MainTab.HOME

            // Back press on secondary tabs returns cleanly to Home tab
            BackHandler(enabled = selectedTab != MainTab.HOME) {
                selectedTabName = MainTab.HOME.name
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        MainTab.entries.forEach { tab ->
                            val isSelected = selectedTab == tab
                            val label = stringResource(id = tab.labelRes)
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { selectedTabName = tab.name },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag(tab.testTagName)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        MainTab.entries.forEach { tab ->
                            val isSelected = selectedTab == tab
                            val label = stringResource(id = tab.labelRes)
                            NavigationRailItem(
                                selected = isSelected,
                                onClick = { selectedTabName = tab.name },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label, maxLines = 1) },
                                modifier = Modifier.testTag(tab.testTagName)
                            )
                        }
                    }
                }

                when (selectedTab) {
                    MainTab.HOME -> HomeScreen(
                        userProfile = userProfile,
                        fallbackDisplayName = fallbackDisplayName,
                        attempts = attempts,
                        bookmarksCount = bookmarks.size,
                        wrongQuestionsCount = wrongIdsCount,
                        totalQuestionsCount = totalQuestionsCount,
                        subjectStats = subjectStats,
                        ministryStats = ministryStats,
                        onStartExam = { config -> viewModel.startExam(config) },
                        onSelectMinistry = { ministry -> selectedMinistryId = ministry.id },
                        onOpenMinistries = { selectedTabName = MainTab.MINISTRIES.name },
                        onOpenExamHub = { selectedTabName = MainTab.EXAM_HUB.name },
                        onOpenHistory = { selectedTabName = MainTab.HISTORY.name },
                        onOpenQuestionVault = {
                            vaultInitialScopeId = null
                            showQuestionVault = true
                        },
                        onOpenGeneralCultureVault = {
                            vaultInitialScopeId = ExamCategory.GENERAL_KNOWLEDGE.id
                            showQuestionVault = true
                        },
                        writtenNursingCount = writtenQuestions.size,
                        onOpenWrittenNursing = { showWrittenNursing = true },
                        modifier = Modifier.weight(1f)
                    )

                    MainTab.MINISTRIES -> MinistriesScreen(
                        targetMinistryId = userProfile?.targetMinistryId.orEmpty(),
                        ministryStats = ministryStats,
                        onSelectMinistry = { ministry -> selectedMinistryId = ministry.id },
                        onStartMinistryExam = { config -> viewModel.startExam(config) },
                        modifier = Modifier.weight(1f)
                    )

                    MainTab.EXAM_HUB -> ExamHubScreen(
                        targetMinistryId = userProfile?.targetMinistryId.orEmpty(),
                        totalQuestionsCount = totalQuestionsCount,
                        onStartExam = { config -> viewModel.startExam(config) },
                        onOpenQuestionVault = {
                            vaultInitialScopeId = null
                            showQuestionVault = true
                        },
                        modifier = Modifier.weight(1f)
                    )

                    MainTab.BOOKMARKS -> BookmarksScreen(
                        bookmarksState = bookmarksState,
                        onRemoveBookmark = viewModel::toggleBookmark,
                        onSaveNote = viewModel::updateBookmarkNote,
                        onStartBookmarksQuiz = { config -> viewModel.startExam(config) },
                        onExploreExamHub = { selectedTabName = MainTab.EXAM_HUB.name },
                        modifier = Modifier.weight(1f)
                    )

                    MainTab.HISTORY -> HistoryScreen(
                        userProfile = userProfile,
                        fallbackDisplayName = fallbackDisplayName,
                        userEmail = userEmail,
                        isSignedIn = isSignedIn,
                        attemptsState = attemptsState,
                        subjectStats = subjectStats,
                        onDeleteAttempt = viewModel::deleteAttempt,
                        onUpdateProfile = viewModel::updateTargetPosition,
                        onStartFirstExam = { selectedTabName = MainTab.EXAM_HUB.name },
                        onSignOut = {
                            signOutUser(
                                credentialManager = credentialManager,
                                scope = scope
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
            }
        }
    }

    if (isAutoRefreshingForExam) {
        AutoFreshQuestionsDialog(
            generationState = aiGenerationState,
            onRetry = viewModel::retryAutoFreshExam,
            onUseExistingQuestions = viewModel::startPendingExamWithExistingQuestions,
            onCancel = viewModel::cancelAiGeneration
        )
    }
}
