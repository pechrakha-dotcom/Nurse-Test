const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_candidate_01";
const BOB_UID = "bob_candidate_02";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

// --- UNAUTHENTICATED ACCESS DENIAL ---

test("Unauthenticated user cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .set({
        userId: ALICE_UID,
        displayName: "Unauthorized",
        createdAt: now,
        updatedAt: now,
      })
  );
});

// --- USER PROFILE TESTS ---

test("Owner can create, read, and partially update UserProfile; shadow & immutable mutations fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);
  const updated = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "សុខ ដារ៉ា",
      targetPosition: "មន្ត្រីកិច្ចព្រមព្រៀងការងារ",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Partial update allowed fields only
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "សុខ ដារ៉ា (បេក្ខជន)",
      targetPosition: "មន្ត្រីរដ្ឋបាលសាធារណៈ",
      updatedAt: updated,
    })
  );

  // Reject immutable createdAt mutation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: updated,
      updatedAt: updated,
    })
  );

  // Reject shadow field injection
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: updated,
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Future",
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject listing root /users collection
  await assertFails(aliceDb.collection("users").get());
});

// --- EXAM ATTEMPTS TESTS (KOTLIN-MIRRORED) ---

test("Owner can create, list, read, and delete ExamAttempt; updates and invalid payloads fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 2000);

  // Exact Kotlin ExamRepository.saveExamAttempt payload (NO `id` field)
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_001")
      .set({
        userId: ALICE_UID,
        mode: "TIMED_EXAM",
        categoryId: "ALL",
        totalQuestions: 20,
        correctCount: 16,
        unansweredCount: 1,
        scorePercent: 80,
        durationSeconds: 745,
        passed: true,
        wrongQuestionIds: ["q_law_02", "q_logic_05", "q_en_03"],
        createdAt: now,
      })
  );

  // Matches Kotlin observeExamAttempts query
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .get()
  );

  // Exam attempts are immutable: update must fail
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_001")
      .update({
        scorePercent: 100,
      })
  );

  // Reject `@DocumentId` `id` field inside payload
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_bad_id")
      .set({
        id: "attempt_bad_id",
        userId: ALICE_UID,
        mode: "PRACTICE",
        categoryId: "GENERAL_KNOWLEDGE",
        totalQuestions: 10,
        correctCount: 8,
        unansweredCount: 0,
        scorePercent: 80,
        durationSeconds: 300,
        passed: true,
        wrongQuestionIds: [],
        createdAt: now,
      })
  );

  // Reject impossible score / count bounds
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_bad_bounds")
      .set({
        userId: ALICE_UID,
        mode: "TIMED_EXAM",
        categoryId: "ALL",
        totalQuestions: 10,
        correctCount: 12,
        unansweredCount: 0,
        scorePercent: 120,
        durationSeconds: 100,
        passed: true,
        wrongQuestionIds: [],
        createdAt: now,
      })
  );

  // Owner can delete own attempt
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_001")
      .delete()
  );
});

// --- BOOKMARKS TESTS (KOTLIN-MIRRORED) ---

test("Owner can create, list, update note, and delete BookmarkedQuestion", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);
  const updated = new Date(Date.now() - 1000);

  // Exact Kotlin Bookmark create payload (optional note omitted when null)
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_law_01")
      .set({
        userId: ALICE_UID,
        questionId: "q_law_01",
        categoryId: "CIVIL_SERVICE_LAW",
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .get()
  );

  // Update note allowed
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_law_01")
      .update({
        note: "ត្រូវទន្ទេញមាត្រា ១២ ឡើងវិញ",
        updatedAt: updated,
      })
  );

  // Mismatched questionId vs docId rejected
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_law_02")
      .set({
        userId: ALICE_UID,
        questionId: "q_law_99",
        categoryId: "CIVIL_SERVICE_LAW",
        createdAt: created,
        updatedAt: created,
      })
  );

  // Delete allowed
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_law_01")
      .delete()
  );
});

// --- MINISTRY-SPECIFIC EXAMS & PROFILE TESTS ---

test("Owner can set targetMinistryId, save ministry ExamAttempt, and bookmark ministry questions", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 8000);
  const updated = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "សុខ ដារ៉ា",
      targetPosition: "មន្ត្រីកិច្ចព្រមព្រៀងការងារ",
      targetMinistryId: "MINISTRY_MEF",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Switch target ministry
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      targetMinistryId: "MINISTRY_MOI",
      updatedAt: updated,
    })
  );

  // Reject unknown ministry ID
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      targetMinistryId: "MINISTRY_UNKNOWN",
      updatedAt: updated,
    })
  );

  // Save ministry exam attempt
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_mef_01")
      .set({
        userId: ALICE_UID,
        mode: "TIMED_EXAM",
        categoryId: "MINISTRY_MEF",
        totalQuestions: 15,
        correctCount: 13,
        unansweredCount: 0,
        scorePercent: 87,
        durationSeconds: 420,
        passed: true,
        wrongQuestionIds: ["q_mef_02", "q_law_04"],
        createdAt: updated,
      })
  );

  // Switch target ministry to Ministry of Civil Service (MCS)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      targetMinistryId: "MINISTRY_MCS",
      updatedAt: updated,
    })
  );

  // Save MCS ministry exam attempt
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_mcs_01")
      .set({
        userId: ALICE_UID,
        mode: "TIMED_EXAM",
        categoryId: "MINISTRY_MCS",
        totalQuestions: 20,
        correctCount: 18,
        unansweredCount: 0,
        scorePercent: 90,
        durationSeconds: 510,
        passed: true,
        wrongQuestionIds: ["q_mcs_01", "q_mcs_02"],
        createdAt: updated,
      })
  );

  // Bookmark ministry-specific question (MEF & MCS)
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_mef_01")
      .set({
        userId: ALICE_UID,
        questionId: "q_mef_01",
        categoryId: "MINISTRY_MEF",
        createdAt: updated,
        updatedAt: updated,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_mcs_01")
      .set({
        userId: ALICE_UID,
        questionId: "q_mcs_01",
        categoryId: "MINISTRY_MCS",
        createdAt: updated,
        updatedAt: updated,
      })
  );

  // Ministry of Health specialty exam attempt & bookmark
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_moh_nursing_01")
      .set({
        userId: ALICE_UID,
        mode: "PRACTICE",
        categoryId: "MOH_NURSING",
        totalQuestions: 10,
        correctCount: 9,
        unansweredCount: 0,
        scorePercent: 90,
        durationSeconds: 320,
        passed: true,
        wrongQuestionIds: ["q_moh_nur_02"],
        createdAt: updated,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_moh_nur_01")
      .set({
        userId: ALICE_UID,
        questionId: "q_moh_nur_01",
        categoryId: "MOH_NURSING",
        createdAt: updated,
        updatedAt: updated,
      })
  );

  // Ministry of Health Professional Ethics (MOH_ETHICS) attempt & bookmark
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("exam_attempts")
      .doc("attempt_moh_ethics_01")
      .set({
        userId: ALICE_UID,
        mode: "TIMED_EXAM",
        categoryId: "MOH_ETHICS",
        totalQuestions: 10,
        correctCount: 10,
        unansweredCount: 0,
        scorePercent: 100,
        durationSeconds: 280,
        passed: true,
        wrongQuestionIds: [],
        createdAt: updated,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_moh_eth_01")
      .set({
        userId: ALICE_UID,
        questionId: "q_moh_eth_01",
        categoryId: "MOH_ETHICS",
        createdAt: updated,
        updatedAt: updated,
      })
  );

  // Reject unknown MoH specialty ID
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("bookmarks")
      .doc("q_moh_bad")
      .set({
        userId: ALICE_UID,
        questionId: "q_moh_bad",
        categoryId: "MOH_UNKNOWN",
        createdAt: updated,
        updatedAt: updated,
      })
  );
});

// --- CROSS-USER ISOLATION ---

test("Authenticated user cannot read, list, create, or delete another user's data", async () => {
  const now = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (context) => {
    const adminDb = context.firestore();
    await adminDb.collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      createdAt: now,
      updatedAt: now,
    });
    await adminDb
      .collection("users")
      .doc(BOB_UID)
      .collection("exam_attempts")
      .doc("bob_attempt")
      .set({
        userId: BOB_UID,
        mode: "TIMED_EXAM",
        categoryId: "ALL",
        totalQuestions: 10,
        correctCount: 7,
        unansweredCount: 0,
        scorePercent: 70,
        durationSeconds: 320,
        passed: true,
        wrongQuestionIds: ["q_gk_01"],
        createdAt: now,
      });
    await adminDb
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .doc("q_gk_01")
      .set({
        userId: BOB_UID,
        questionId: "q_gk_01",
        categoryId: "GENERAL_KNOWLEDGE",
        createdAt: now,
        updatedAt: now,
      });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();

  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("exam_attempts")
      .get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("exam_attempts")
      .doc("bob_attempt")
      .delete()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("bookmarks")
      .doc("q_gk_01")
      .delete()
  );
});
