package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.firebase.GoogleAuthHelper
import com.example.data.firebase.PortalRepository
import com.example.data.model.UiState
import com.example.data.offline.OfflineLibraryManager
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.BooksLibraryScreen
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ImportantQuestionsScreen
import com.example.ui.screens.McqPracticeScreen
import com.example.ui.screens.OfflineLibraryScreen
import com.example.ui.screens.OnlineTestScreen
import com.example.ui.screens.PastPapersScreen
import com.example.ui.screens.ProfileSettingsScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.screens.TestResultsScreen
import com.example.ui.theme.GoldBright
import com.example.ui.theme.HimalayaPortalTheme
import com.example.ui.theme.NavyDeep
import com.example.ui.viewmodel.PortalViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppRoot()
        }
    }
}

private data class BottomNavTab(
    val route: String,
    val labelUrdu: String,
    val icon: ImageVector
)

@Composable
fun AppRoot() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var checkingAutoSignIn by remember { mutableStateOf(Firebase.auth.currentUser == null) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    LaunchedEffect(Unit) {
        if (Firebase.auth.currentUser == null) {
            GoogleAuthHelper.attemptAutoSignIn(
                context = context,
                credentialManager = credentialManager,
                onAuthSuccess = {
                    currentUser = Firebase.auth.currentUser
                    checkingAutoSignIn = false
                },
                onUnauthenticated = {
                    checkingAutoSignIn = false
                },
                scope = scope
            )
        } else {
            checkingAutoSignIn = false
        }
    }

    if (checkingAutoSignIn) {
        HimalayaPortalTheme {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
    } else if (currentUser == null) {
        HimalayaPortalTheme {
            AuthScreen(onAuthSuccess = { currentUser = Firebase.auth.currentUser })
        }
    } else {
        val uid = currentUser!!.uid
        key(uid) {
            AuthenticatedPortal(currentUserId = uid)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthenticatedPortal(currentUserId: String) {
    val viewModel: PortalViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) { "APPLICATION_KEY missing" }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                PortalViewModel(
                    repository = PortalRepository(db),
                    offlineManager = OfflineLibraryManager(app),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val profileState by viewModel.userProfile.collectAsStateWithLifecycle()
    val bookmarksState by viewModel.bookmarks.collectAsStateWithLifecycle()
    val resultsState by viewModel.testResults.collectAsStateWithLifecycle()
    val subjectsState by viewModel.subjects.collectAsStateWithLifecycle()
    val chaptersState by viewModel.chapters.collectAsStateWithLifecycle()
    val questionsState by viewModel.questions.collectAsStateWithLifecycle()
    val mcqsState by viewModel.mcqs.collectAsStateWithLifecycle()
    val pastPapersState by viewModel.pastPapers.collectAsStateWithLifecycle()
    val customTestsState by viewModel.customTests.collectAsStateWithLifecycle()
    val announcementsState by viewModel.announcements.collectAsStateWithLifecycle()

    val isAdmin by viewModel.isAdmin.collectAsStateWithLifecycle()
    val selectedYear by viewModel.selectedAcademicYear.collectAsStateWithLifecycle()
    val offlineItems by viewModel.offlineItems.collectAsStateWithLifecycle()
    val activeTest by viewModel.activeTest.collectAsStateWithLifecycle()
    val lastResult by viewModel.lastCompletedResult.collectAsStateWithLifecycle()
    val feedback by viewModel.feedbackMessage.collectAsStateWithLifecycle()

    val profile = (profileState as? UiState.Success)?.data
    LaunchedEffect(profile?.academicYear) {
        profile?.academicYear?.let { viewModel.selectAcademicYear(it) }
    }

    val darkTheme = profile?.darkTheme ?: false
    val useNastaliq = profile?.nastaliqFont ?: true

    val bookmarks = (bookmarksState as? UiState.Success)?.data.orEmpty()
    val testResults = (resultsState as? UiState.Success)?.data.orEmpty()
    val subjects = (subjectsState as? UiState.Success)?.data.orEmpty()
    val chapters = (chaptersState as? UiState.Success)?.data.orEmpty()
    val questions = (questionsState as? UiState.Success)?.data.orEmpty()
    val mcqs = (mcqsState as? UiState.Success)?.data.orEmpty()
    val pastPapers = (pastPapersState as? UiState.Success)?.data.orEmpty()
    val customTests = (customTestsState as? UiState.Success)?.data.orEmpty()
    val announcements = (announcementsState as? UiState.Success)?.data.orEmpty()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(feedback) {
        if (feedback != null) {
            snackbarHostState.showSnackbar(feedback!!)
            viewModel.clearFeedback()
        }
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"

    val primaryTabs = listOf(
        BottomNavTab("home", "ہوم", Icons.Default.Home),
        BottomNavTab("books", "کتابیں", Icons.AutoMirrored.Filled.MenuBook),
        BottomNavTab("mcqs", "ایم سی کیوز", Icons.Default.Quiz),
        BottomNavTab("test", "آن لائن ٹیسٹ", Icons.Default.Assignment),
        BottomNavTab("profile", "میری پروفائل", Icons.Default.Person)
    )
    val primaryRoutes = primaryTabs.map { it.route }.toSet()

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    HimalayaPortalTheme(darkTheme = darkTheme, useNastaliq = useNastaliq) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 700.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                topBar = {
                    val title = when {
                        currentRoute == "home" -> "ہمالیا ڈگری کالج پورٹل"
                        currentRoute == "books" -> "اردو کتب و مضامین"
                        currentRoute == "questions" -> "اہم سوالات"
                        currentRoute == "mcqs" -> "کثیر الانتخابی سوالات"
                        currentRoute == "test" -> "آن لائن ٹیسٹ"
                        currentRoute == "results" -> "نتائج"
                        currentRoute == "papers" -> "سابقہ پرچہ جات"
                        currentRoute == "offline" -> "آف لائن محفوظ مواد"
                        currentRoute == "profile" -> "میری پروفائل و ترتیبات"
                        currentRoute == "admin" -> "ایڈمن پینل"
                        currentRoute.startsWith("subject/") -> "مضمون کی تفصیل"
                        currentRoute.startsWith("chapter/") -> "باب کا مطالعہ"
                        else -> "ہمالیا الیکٹریکل"
                    }
                    TopAppBar(
                        title = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        navigationIcon = {
                            if (currentRoute !in primaryRoutes) {
                                IconButton(onClick = { navController.popBackStack() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "واپس")
                                }
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = NavyDeep,
                            titleContentColor = GoldBright,
                            navigationIconContentColor = Color.White
                        )
                    )
                },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar {
                            primaryTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(tab.route) },
                                    icon = { Icon(tab.icon, contentDescription = tab.labelUrdu) },
                                    label = { Text(tab.labelUrdu, style = MaterialTheme.typography.labelSmall) }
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
                    if (useRail) {
                        NavigationRail {
                            primaryTabs.forEach { tab ->
                                NavigationRailItem(
                                    selected = currentRoute == tab.route,
                                    onClick = { navigateTopLevel(tab.route) },
                                    icon = { Icon(tab.icon, contentDescription = tab.labelUrdu) },
                                    label = { Text(tab.labelUrdu) }
                                )
                            }
                        }
                        Spacer(Modifier.width(4.dp))
                    }

                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.weight(1f)
                    ) {
                        composable("home") {
                            HomeScreen(
                                studentName = profile?.fullName?.ifBlank { "طالب علم" } ?: "طالب علم",
                                selectedYear = selectedYear,
                                isAdmin = isAdmin,
                                announcements = announcements,
                                subjects = subjects,
                                recentResults = testResults,
                                offlineCount = offlineItems.size,
                                onYearSelected = { viewModel.selectAcademicYear(it) },
                                onNavigate = { route ->
                                    if (route in primaryRoutes) navigateTopLevel(route)
                                    else navController.navigate(route)
                                },
                                onOpenSubject = { subjectId ->
                                    navController.navigate("subject/$subjectId")
                                }
                            )
                        }

                        composable("books") {
                            BooksLibraryScreen(
                                selectedYear = selectedYear,
                                subjects = subjects,
                                chapters = chapters,
                                onYearSelected = { viewModel.selectAcademicYear(it) },
                                onOpenSubject = { subjectId -> navController.navigate("subject/$subjectId") }
                            )
                        }

                        composable(
                            route = "subject/{subjectId}",
                            arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                        ) { backStack ->
                            val subjectId = backStack.arguments?.getString("subjectId") ?: ""
                            val subject = subjects.firstOrNull { it.id == subjectId }
                            if (subject != null) {
                                SubjectDetailScreen(
                                    subject = subject,
                                    chapters = chapters,
                                    onBack = { navController.popBackStack() },
                                    onOpenChapter = { chapterId -> navController.navigate("chapter/$chapterId") }
                                )
                            }
                        }

                        composable(
                            route = "chapter/{chapterId}",
                            arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                        ) { backStack ->
                            val chapterId = backStack.arguments?.getString("chapterId") ?: ""
                            val chapter = chapters.firstOrNull { it.id == chapterId }
                            if (chapter != null) {
                                val subjTitle = subjects.firstOrNull { it.id == chapter.subjectId }?.titleUrdu ?: "الیکٹریکل"
                                val isBookmarked = bookmarks.any { it.itemType == "CHAPTER" && it.itemId == chapter.id }
                                val offlineId = "chapter_${chapter.id}".replace(Regex("[^a-zA-Z0-9_\\-]"), "_")
                                val savedDoc = offlineItems.firstOrNull { it.id == offlineId }
                                ChapterReaderScreen(
                                    chapter = chapter,
                                    subjectTitleUrdu = subjTitle,
                                    isBookmarked = isBookmarked,
                                    savedOfflineDoc = savedDoc,
                                    onBack = { navController.popBackStack() },
                                    onToggleBookmark = {
                                        viewModel.toggleBookmark(
                                            itemId = chapter.id,
                                            itemType = "CHAPTER",
                                            titleUrdu = chapter.titleUrdu,
                                            subjectName = subjTitle,
                                            year = chapter.year,
                                            currentlyBookmarked = isBookmarked
                                        )
                                    },
                                    onSaveOffline = { viewModel.saveChapterOffline(chapter, subjTitle) }
                                )
                            }
                        }

                        composable("questions") {
                            ImportantQuestionsScreen(
                                selectedYear = selectedYear,
                                subjects = subjects,
                                questions = questions,
                                bookmarks = bookmarks,
                                onYearSelected = { viewModel.selectAcademicYear(it) },
                                onToggleBookmark = { q, subjName, isBm ->
                                    viewModel.toggleBookmark(
                                        itemId = q.id,
                                        itemType = "QUESTION",
                                        titleUrdu = q.questionUrdu,
                                        subjectName = subjName,
                                        year = q.year,
                                        currentlyBookmarked = isBm
                                    )
                                }
                            )
                        }

                        composable("mcqs") {
                            McqPracticeScreen(
                                selectedYear = selectedYear,
                                subjects = subjects,
                                chapters = chapters,
                                mcqs = mcqs,
                                bookmarks = bookmarks,
                                onYearSelected = { viewModel.selectAcademicYear(it) },
                                onToggleBookmark = { mcq, subjName, isBm ->
                                    viewModel.toggleBookmark(
                                        itemId = mcq.id,
                                        itemType = "MCQ",
                                        titleUrdu = mcq.questionUrdu,
                                        subjectName = subjName,
                                        year = mcq.year,
                                        currentlyBookmarked = isBm
                                    )
                                }
                            )
                        }

                        composable("test") {
                            OnlineTestScreen(
                                selectedYear = selectedYear,
                                subjects = subjects,
                                chapters = chapters,
                                mcqs = mcqs,
                                customTests = customTests,
                                activeTest = activeTest,
                                lastResult = lastResult,
                                onYearSelected = { viewModel.selectAcademicYear(it) },
                                onStartTest = { title, year, subjId, subjName, chTitle, list, mins ->
                                    viewModel.startOnlineTest(title, year, subjId, subjName, chTitle, list, mins)
                                },
                                onSelectAnswer = { mcqId, opt -> viewModel.selectTestAnswer(mcqId, opt) },
                                onNavigateQuestion = { idx -> viewModel.navigateTestQuestion(idx) },
                                onSubmitTest = { viewModel.submitActiveTest() },
                                onCancelTest = { viewModel.cancelActiveTest() },
                                onClearResult = { viewModel.clearLastResult() },
                                onOpenHistory = {
                                    viewModel.clearLastResult()
                                    navController.navigate("results")
                                }
                            )
                        }

                        composable("results") {
                            TestResultsScreen(results = testResults)
                        }

                        composable("papers") {
                            PastPapersScreen(
                                selectedYear = selectedYear,
                                pastPapers = pastPapers,
                                offlineItems = offlineItems,
                                onYearSelected = { viewModel.selectAcademicYear(it) },
                                onSavePaperOffline = { paper -> viewModel.savePastPaperOffline(paper) }
                            )
                        }

                        composable("offline") {
                            OfflineLibraryScreen(
                                offlineItems = offlineItems,
                                onDeleteItem = { id -> viewModel.deleteOfflineItem(id) }
                            )
                        }

                        composable("profile") {
                            ProfileSettingsScreen(
                                profile = profile,
                                isAdmin = isAdmin,
                                bookmarkCount = bookmarks.size,
                                testCount = testResults.size,
                                onSaveProfile = { name, roll, year, dark, nastaliq ->
                                    viewModel.updateProfile(name, roll, year, dark, nastaliq)
                                },
                                onOpenAdminPanel = { navController.navigate("admin") }
                            )
                        }

                        composable("admin") {
                            AdminPanelScreen(
                                isAdmin = isAdmin,
                                subjects = subjects,
                                chapters = chapters,
                                mcqs = mcqs,
                                onSyncSeed = { viewModel.adminSyncCurriculumSeed() },
                                onAddAnnouncement = { t, b, y, imp -> viewModel.adminAddAnnouncement(t, b, y, imp) },
                                onAddSubject = { y, c, tu, te, d, s, pdf -> viewModel.adminAddSubject(y, c, tu, te, d, s, pdf) },
                                onAddChapter = { sid, y, num, tu, te, exp, f, numTxt, n, pdf ->
                                    viewModel.adminAddChapter(sid, y, num, tu, te, exp, f, numTxt, n, pdf)
                                },
                                onAddQuestion = { sid, cid, y, qt, q, a, m, freq ->
                                    viewModel.adminAddQuestion(sid, cid, y, qt, q, a, m, freq)
                                },
                                onAddMcq = { sid, cid, y, q, opts, corr, exp ->
                                    viewModel.adminAddMcq(sid, cid, y, q, opts, corr, exp)
                                },
                                onAddPastPaper = { sid, sn, y, ey, sess, t, q, sol, pdf ->
                                    viewModel.adminAddPastPaper(sid, sn, y, ey, sess, t, q, sol, pdf)
                                },
                                onAddCustomTest = { y, sid, sn, t, inst, dur, ids ->
                                    viewModel.adminAddCustomTest(y, sid, sn, t, inst, dur, ids)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
