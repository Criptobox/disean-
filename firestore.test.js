const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_uid_123";
const BOB_UID = "bob_uid_456";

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

// --- PROJECTS TESTS ---

test("Unauthenticated user cannot read or write projects, library, or agent settings", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("projects").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_1").set({
      userId: ALICE_UID,
      title: "Landing Demo",
      prompt: "Create landing",
      category: "LANDING",
      architectureSummary: "Arch",
      designTokensSummary: "Tokens",
      htmlCode: "<h1>Hi</h1>",
      cssCode: "h1{color:cyan}",
      jsCode: "console.log(1)",
      qaReport: "OK",
      qaPassed: true,
      createdAt: past,
      updatedAt: past,
    })
  );
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("libraryItems").get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("agentSettings").get());
});

test("Authenticated owner: valid project create, list, partial update, and delete succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  // Empty list query must succeed (no existing() crash)
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("projects").get());

  // Create mirrors ProjectRepository payload (no `id` field)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_1").set({
      userId: ALICE_UID,
      title: "SaaS Analytics",
      prompt: "Dashboard web app for SaaS metrics",
      category: "WEB_APP",
      architectureSummary: "Single-page dashboard with KPI cards and chart canvas",
      designTokensSummary: "Obsidian #0B0F17, Cyan #38BDF8",
      htmlCode: "<!DOCTYPE html><html><body><main>App</main></body></html>",
      cssCode: "body { background: #0B0F17; color: #F1F5F9; }",
      jsCode: "console.log('ready');",
      qaReport: "All checks passed.",
      qaPassed: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update preserving createdAt and userId
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_1").update({
      title: "SaaS Analytics v2",
      htmlCode: "<!DOCTYPE html><html><body><main>Updated</main></body></html>",
      qaPassed: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject updating immutable createdAt
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_1").update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost field or @DocumentId `id` field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_2").set({
      id: "proj_2",
      userId: ALICE_UID,
      title: "Ghost ID",
      prompt: "Test",
      category: "LANDING",
      architectureSummary: "",
      designTokensSummary: "",
      htmlCode: "",
      cssCode: "",
      jsCode: "",
      qaReport: "",
      qaPassed: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Reject invalid future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_future").set({
      userId: ALICE_UID,
      title: "Future",
      prompt: "Test",
      category: "LANDING",
      architectureSummary: "",
      designTokensSummary: "",
      htmlCode: "",
      cssCode: "",
      jsCode: "",
      qaReport: "",
      qaPassed: false,
      createdAt: new Date(Date.now() + 60000),
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Delete succeeds for owner
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("projects").doc("proj_1").delete());
});

test("Cross-user access to projects, libraryItems, and agentSettings is denied", async () => {
  const past = new Date(Date.now() - 10000);
  await testEnv.withSecurityRulesDisabled(async (context) => {
    const db = context.firestore();
    await db.collection("users").doc(BOB_UID).collection("projects").doc("bob_proj").set({
      userId: BOB_UID,
      title: "Bob Private App",
      prompt: "Secret",
      category: "TOOL",
      architectureSummary: "",
      designTokensSummary: "",
      htmlCode: "<p>Bob</p>",
      cssCode: "",
      jsCode: "",
      qaReport: "",
      qaPassed: true,
      createdAt: past,
      updatedAt: past,
    });
    await db.collection("users").doc(BOB_UID).collection("libraryItems").doc("bob_lib").set({
      userId: BOB_UID,
      name: "Bob Navbar",
      category: "NAVIGATION",
      description: "Private nav",
      htmlSnippet: "<nav></nav>",
      cssSnippet: "",
      jsSnippet: "",
      createdAt: past,
      updatedAt: past,
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("projects").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("projects").doc("bob_proj").get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("projects").doc("bob_proj").update({
      title: "Hijacked",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("libraryItems").doc("bob_lib").delete());
});

// --- LIBRARY & AGENT SETTINGS TESTS ---

test("Authenticated owner: libraryItems and agentSettings CRUD succeed with schema validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("libraryItems").doc("lib_1").set({
      userId: ALICE_UID,
      name: "Hero Neon Grid",
      category: "HERO",
      description: "Hero responsivo con gradiente cian",
      htmlSnippet: "<section class='hero'><h1>Forge</h1></section>",
      cssSnippet: ".hero { padding: 4rem; }",
      jsSnippet: "",
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("libraryItems").doc("lib_1").update({
      name: "Hero Neon Grid Pro",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Invalid category rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("libraryItems").doc("lib_bad").set({
      userId: ALICE_UID,
      name: "Bad Category",
      category: "INVALID_CAT",
      description: "Desc",
      htmlSnippet: "",
      cssSnippet: "",
      jsSnippet: "",
      createdAt: past,
      updatedAt: past,
    })
  );

  // Agent settings create & update
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("agentSettings").doc("default").set({
      userId: ALICE_UID,
      cssStrategy: "TAILWIND_CDN",
      defaultThemeMode: "DARK",
      contentLanguage: "Español",
      accessibilityStrictness: "STRICT",
      customArchitectRules: "Priorizar arquitectura modular",
      customDesignerRules: "Alto contraste",
      customDevRules: "Sin dependencias rotas",
      customQaRules: "Verificar responsive 375px",
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("agentSettings").doc("default").update({
      cssStrategy: "PURE_CSS",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});
