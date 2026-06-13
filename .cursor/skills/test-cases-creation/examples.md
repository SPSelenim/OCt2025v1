# Test Cases Creation — Examples

## Example 1: Missing Pencil screenshot (blocked)

**User input:**
> /test-cases-creation Create test cases for blank username on login screen

**Agent response:**
> A **Pencil screenshot is compulsory** before test cases can be created. Please attach a Pencil screenshot of the Login screen (showing the username field, password field, and Login button), then resend your request.

---

## Example 2: Single test case with screenshot

**User input:**
> /test-cases-creation TC for blank username validation. Screenshot attached: `test-artifacts/screenshots/login-screen.png`

**Agent output:**

```markdown
# Test Case

| Field | Value |
|-------|-------|
| **Test Case ID** | TC-LOGIN-008 |
| **Title** | Blank username shows validation and blocks login |
| **Category** | Negative - Field Validation |
| **Priority** | P1 |
| **Pencil Screenshot** | test-artifacts/screenshots/login-screen.png |

## Preconditions

User is logged out; Login screen is displayed.

## Test Data

Username: (blank)
Password: Password123

## Test Steps

1. Leave the Username / Email field blank.
2. Enter a valid password in the Password field.
3. Click Login.

## Expected Result

Login is blocked; user remains on the Login screen; a validation message indicates the username is required.

## Acceptance Criterion Traceability

Login form validates required fields before authentication.
```

---

## Example 3: Test suite excerpt

**User input:**
> Create P0 smoke test cases for login redirect. Screenshot: `login-welcome-flow.png`. AC: User should be redirected to Welcome Screen after successful login.

**Agent output (excerpt):**

```markdown
# Test Suite: Login → Welcome Redirect

| Field | Value |
|-------|-------|
| **Application Under Test** | FullStack QA Mindset Demo App (Login → Welcome/Home Screen) |
| **Acceptance Criterion** | User should be redirected to Welcome Screen after successful login. |
| **Total Test Cases** | 3 |
| **P0 Smoke Suite** | TC-LOGIN-001, TC-LOGIN-002, TC-LOGIN-007 |
| **Pencil Screenshot** | login-welcome-flow.png |

## Test Cases

| Test Case ID | Title | Category | Priority |
|--------------|-------|----------|----------|
| TC-LOGIN-001 | Valid username and password redirect to Welcome Screen | Happy Path - Successful Login Redirect | P0 |
| TC-LOGIN-002 | Valid email and password redirect to Welcome Screen | Happy Path - Successful Login Redirect | P0 |
| TC-LOGIN-007 | Invalid password shows error and stays on Login screen | Negative - Authentication | P0 |

### TC-LOGIN-001: Valid username and password redirect to Welcome Screen

**Preconditions:** User is logged out; Login screen is displayed.

**Test Data:** Username: demotest123, Password: Password123

**Test Steps:**
1. Enter a valid username in the Username / Email field.
2. Enter a valid password in the Password field.
3. Click Login.

**Expected Result:** Login screen is hidden; Welcome Screen is displayed with heading "Welcome to FullStack QA Mindset" and category links visible.

**Acceptance Criterion Traceability:** Redirect after successful login; Welcome Screen destination.
```

---

## Example 4: Multiple screens — request more screenshots

**User input:**
> Create test cases for login and welcome navigation. Only login screenshot attached.

**Agent response:**
> Login screenshot received. Test cases for the **Welcome screen** also require a **Pencil screenshot** of that screen. Please attach it so navigation test cases can be completed.
