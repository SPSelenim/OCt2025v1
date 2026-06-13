---
name: test-cases-creation
description: >-
  Creates manual test cases with standard QA fields and a compulsory Pencil
  screenshot attachment. Use when the user asks to create test cases, write test
  scenarios, document test coverage, or uses /test-cases-creation.
disable-model-invocation: true
---

# Test Cases Creation

Create test cases using the project format in `test-artifacts/`. **Pencil screenshot attached compulsory** — do not finalize any test case until the user provides a Pencil screenshot of the screen under test.

## Workflow

1. **Check for Pencil screenshot first.** If none is attached or referenced, stop and ask the user to attach it. Do not draft or output completed test cases without it.
2. Analyze the screenshot and the user's message for the feature, screen, and flows to cover.
3. If any **required** field is missing, ask one concise follow-up listing only the gaps.
4. Output the completed test case(s) using the template below.
5. Reference the attached screenshot in every test case (filename or image path).

## Pencil screenshot (compulsory)

- Required for **every** test case document and **every** test case in a suite.
- Accept: image attached in chat, or a file path the user provides (e.g. under `test-artifacts/screenshots/`).
- In output, include a **Pencil Screenshot** row/section naming the file.
- If the user requests multiple test cases for one screen, one Pencil screenshot for that screen is sufficient.
- If test cases span multiple screens, request a Pencil screenshot per screen before proceeding.

## Required fields

| Field | Guidance |
|-------|----------|
| **Test Case ID** | `TC-{MODULE}-{NNN}` — e.g. `TC-LOGIN-001` |
| **Title** | Short, action-oriented description of what is verified |
| **Category** | Group — e.g. `Happy Path - Successful Login Redirect` |
| **Priority** | P0 / P1 / P2 / P3 |
| **Preconditions** | State before test starts |
| **Test Data** | Inputs, credentials, boundary values |
| **Test Steps** | Numbered steps; reference UI labels from the Pencil screenshot |
| **Expected Result** | Specific, observable outcome |
| **Acceptance Criterion Traceability** | Which AC or requirement this case maps to |
| **Pencil Screenshot** | Attached screenshot reference (compulsory) |

### Priority guide

- **P0** — Smoke / critical path; must pass every build
- **P1** — Core feature; fix in current sprint/release
- **P2** — Secondary flows; fix when capacity allows
- **P3** — Edge or low-impact scenarios

### Test Case ID convention

- Module code: uppercase feature area — `LOGIN`, `SEARCH`, `WELCOME`
- Number: three digits, sequential — `001`, `002`
- Example Java alignment: `TC-LOGIN-001` → `Login_TC_LOGIN_001.java`

## Optional fields

Include only when the user provides the information:

- Application Under Test
- Acceptance Criterion (feature-level)
- Postconditions
- Automation Status (Manual / Automated / Candidate)
- Notes

## Output template — single test case

```markdown
# Test Case

| Field | Value |
|-------|-------|
| **Test Case ID** | TC-[MODULE]-[NNN] |
| **Title** | [Title] |
| **Category** | [Category] |
| **Priority** | [P0 / P1 / P2 / P3] |
| **Pencil Screenshot** | [filename or path — required] |

## Preconditions

[Starting state]

## Test Data

[Inputs and values]

## Test Steps

1. [Step 1]
2. [Step 2]
3. [Step 3]

## Expected Result

[Observable outcome]

## Acceptance Criterion Traceability

[Mapped AC or requirement]
```

## Output template — test suite (multiple cases)

When creating a suite, add a summary table then one section per test case:

```markdown
# Test Suite: [Feature Name]

| Field | Value |
|-------|-------|
| **Application Under Test** | [App name and flow] |
| **Acceptance Criterion** | [Feature-level AC] |
| **Total Test Cases** | [count] |
| **P0 Smoke Suite** | [comma-separated TC IDs] |
| **Pencil Screenshot** | [filename or path — required] |

## Test Cases

| Test Case ID | Title | Category | Priority |
|--------------|-------|----------|----------|
| TC-... | ... | ... | P0 |

### TC-[MODULE]-[NNN]: [Title]

**Preconditions:** ...

**Test Data:** ...

**Test Steps:**
1. ...
2. ...

**Expected Result:** ...

**Acceptance Criterion Traceability:** ...
```

## Rules

- Do not invent UI labels, validations, or flows not visible in the Pencil screenshot or stated by the user.
- Write **Test Steps** so a manual tester can execute without prior context.
- **Expected Result** must be verifiable — avoid vague wording like "works correctly."
- Use the user's exact terminology for buttons, fields, headings, and messages.
- For boundary or negative cases, call out the specific invalid input and expected error/behavior.
- Output test cases only — do not write automation code unless the user separately requests it.
- When saving files, use `test-artifacts/` and name like `[Feature]_TestCases.md` or match existing `.xlsx` naming in that folder.

## Additional resources

- For filled examples, see [examples.md](examples.md)
