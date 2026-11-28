const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const STUDENT_UID = "student_ali_101";
const OTHER_UID = "student_bilal_202";
const ADMIN_UID = "admin_himalaya_001";
const ADMIN_EMAIL = "ufifugjxch@gmail.com";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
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

function adminContext(emailVerified = true) {
  return testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: emailVerified,
  });
}

test("Unauthenticated users are denied across all collections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("subjects").where("published", "==", true).get());
  await assertFails(unauthDb.collection("chapters").where("published", "==", true).get());
  await assertFails(unauthDb.collection("mcqs").where("published", "==", true).get());
  await assertFails(unauthDb.collection("users").doc(STUDENT_UID).get());
});

test("Student user profile, bookmarks, and test results: strict owner isolation", async () => {
  const aliDb = testEnv.authenticatedContext(STUDENT_UID).firestore();
  const bilalDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const pastTime = new Date(Date.now() - 5000);

  // Create profile (Kotlin payload: no id key, no null photoUrl)
  await assertSucceeds(
    aliDb.collection("users").doc(STUDENT_UID).set({
      userId: STUDENT_UID,
      fullName: "علی احمد",
      rollNumber: "DAE-EL-104",
      academicYear: 1,
      darkTheme: false,
      nastaliqFont: true,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );

  // Partial update preserves immutable userId and createdAt
  await assertSucceeds(
    aliDb.collection("users").doc(STUDENT_UID).update({
      academicYear: 2,
      darkTheme: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Cross-user read/write must fail
  await assertFails(bilalDb.collection("users").doc(STUDENT_UID).get());
  await assertFails(
    bilalDb.collection("users").doc(STUDENT_UID).update({
      fullName: "Hijacked",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Future timestamp rejected
  await assertFails(
    aliDb.collection("users").doc(STUDENT_UID).update({
      fullName: "Future",
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Bookmarks create, list, delete
  await assertSucceeds(
    aliDb.collection("users").doc(STUDENT_UID).collection("bookmarks").doc("bm_1").set({
      userId: STUDENT_UID,
      itemId: "mcq_101",
      itemType: "MCQ",
      titleUrdu: "اوہم کا قانون کیا بیان کرتا ہے؟",
      subjectName: "اصولِ برقیات",
      year: 1,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );
  await assertSucceeds(aliDb.collection("users").doc(STUDENT_UID).collection("bookmarks").get());
  await assertFails(bilalDb.collection("users").doc(STUDENT_UID).collection("bookmarks").get());

  // Test results create and list
  await assertSucceeds(
    aliDb.collection("users").doc(STUDENT_UID).collection("test_results").doc("res_1").set({
      userId: STUDENT_UID,
      testTitle: "اصولِ برقیات کوئز",
      year: 1,
      subjectId: "et_115",
      subjectName: "اصولِ برقیات",
      chapterTitle: "بنیادی تصورات",
      totalQuestions: 5,
      correctCount: 4,
      incorrectCount: 1,
      obtainedMarks: 4,
      percentage: 80,
      durationSeconds: 120,
      wrongExplanations: ["اوہم کے قانون کے مطابق V = I × R ہوتا ہے"],
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );
  await assertSucceeds(aliDb.collection("users").doc(STUDENT_UID).collection("test_results").get());
  await assertFails(bilalDb.collection("users").doc(STUDENT_UID).collection("test_results").get());
});

test("Email spoofing test: unverified admin email cannot write catalog or admin registry", async () => {
  const spoofedDb = adminContext(false).firestore();
  const pastTime = new Date(Date.now() - 3000);

  await assertFails(
    spoofedDb.collection("subjects").doc("et_115").set({
      year: 1,
      code: "ET-115",
      titleUrdu: "اصولِ برقیات",
      titleEnglish: "Principles of Electrical Engineering",
      descriptionUrdu: "بنیادی برقی اصول",
      bookSummaryUrdu: "مکمل کتاب کا خلاصہ",
      orderIndex: 1,
      published: true,
      authorId: ADMIN_UID,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );
});

test("Verified Admin writes educational content; students read published queries only", async () => {
  const adminDb = adminContext(true).firestore();
  const studentDb = testEnv.authenticatedContext(STUDENT_UID).firestore();
  const pastTime = new Date(Date.now() - 5000);

  // Admin creates subject, chapter, question, mcq, past paper, custom test, announcement
  await assertSucceeds(
    adminDb.collection("subjects").doc("et_115").set({
      year: 1,
      code: "ET-115",
      titleUrdu: "اصولِ برقیات",
      titleEnglish: "Principles of Electrical Engineering",
      descriptionUrdu: "بنیادی برقی سرکٹس اور قوانین",
      bookSummaryUrdu: "ڈی اے ای الیکٹریکل سال اول کی اہم کتاب",
      orderIndex: 1,
      published: true,
      authorId: ADMIN_UID,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );

  await assertSucceeds(
    adminDb.collection("chapters").doc("ch_101").set({
      subjectId: "et_115",
      year: 1,
      chapterNumber: 1,
      titleUrdu: "اوہم کا قانون اور ڈی سی سرکٹس",
      titleEnglish: "Ohm's Law & DC Circuits",
      explanationUrdu: "وولٹیج اور کرنٹ کے درمیان تناسب...",
      definitionsUrdu: "وولٹیج: برقی دباؤ...",
      formulasText: "V = I * R",
      numericalsText: "مثال: اگر I = 2A اور R = 5Ω ہو تو V = 10V",
      practicalDiagramType: "OHM_CIRCUIT",
      practicalExplanationUrdu: "ایمیٹر سیریز میں اور وولٹ میٹر متوازی لگائیں",
      summaryUrdu: "اس باب میں ہم نے اوہم کا قانون پڑھا",
      notesUrdu: "امتحانی نکات...",
      published: true,
      authorId: ADMIN_UID,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );

  await assertSucceeds(
    adminDb.collection("mcqs").doc("mcq_1").set({
      subjectId: "et_115",
      chapterId: "ch_101",
      year: 1,
      questionUrdu: "مزاحمت (Resistance) کی اکائی کیا ہے؟",
      options: ["وولٹ (Volt)", "ایمپیئر (Ampere)", "اوہم (Ohm)", "واٹ (Watt)"],
      correctIndex: 2,
      explanationUrdu: "مزاحمت کی ایس آئی اکائی اوہم (Ω) ہے۔",
      published: true,
      authorId: ADMIN_UID,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );

  await assertSucceeds(
    adminDb.collection("announcements").doc("ann_1").set({
      titleUrdu: "سالانہ امتحانات کا شیڈول",
      bodyUrdu: "تمام طلبہ اپنی تیاری مکمل رکھیں۔",
      yearFilter: 0,
      priority: "IMPORTANT",
      published: true,
      authorId: ADMIN_UID,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );

  // Student filtered query (matches Kotlin repository) succeeds
  await assertSucceeds(studentDb.collection("subjects").where("published", "==", true).get());
  await assertSucceeds(studentDb.collection("chapters").where("published", "==", true).get());
  await assertSucceeds(studentDb.collection("mcqs").where("published", "==", true).get());
  await assertSucceeds(studentDb.collection("announcements").where("published", "==", true).get());

  // Unfiltered catalog query as non-admin fails
  await assertFails(studentDb.collection("subjects").get());

  // Student cannot create/modify/delete catalog items
  await assertFails(
    studentDb.collection("mcqs").doc("mcq_hack").set({
      subjectId: "et_115",
      chapterId: "ch_101",
      year: 1,
      questionUrdu: "Hack",
      options: ["1", "2", "3", "4"],
      correctIndex: 0,
      explanationUrdu: "None",
      published: true,
      authorId: STUDENT_UID,
      createdAt: pastTime,
      updatedAt: pastTime,
    })
  );

  // Shadow update with ghost field rejected even for admin
  await assertFails(
    adminDb.collection("subjects").doc("et_115").update({
      titleUrdu: "اپڈیٹ",
      ghostField: "bad",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});
