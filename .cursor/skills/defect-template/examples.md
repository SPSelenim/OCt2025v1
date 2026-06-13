# Defect Template — Examples

## Example 1: Login redirect failure

**User input:**
> The login button doesn't redirect to the welcome page when I use valid credentials.

**Agent output:**

```markdown
# Defect Report

| Field | Value |
|-------|-------|
| **Defect ID** | TBD |
| **Summary** | Valid login does not redirect to Welcome page |
| **Severity** | Major |
| **Priority** | P0 |
| **Status** | New |
| **Module** | Login |
| **Reporter** | TBD |
| **Date** | TBD |

## Steps to Reproduce

1. Open the application login page.
2. Enter a valid username and password.
3. Click the Login button.

## Expected Result

User is redirected to the Welcome page.

## Actual Result

User remains on the login page; no redirect occurs.
```

---

## Example 2: User provides full details

**User input:**
> Log defect: Search returns no results for "selenium" even though products exist. Severity Major, Priority P1. Module Search. Steps: open app, go to search, type "selenium", press Enter. Expected: matching products listed. Actual: empty results page.

**Agent output:**

```markdown
# Defect Report

| Field | Value |
|-------|-------|
| **Defect ID** | TBD |
| **Summary** | Search returns no results for valid keyword "selenium" |
| **Severity** | Major |
| **Priority** | P1 |
| **Status** | New |
| **Module** | Search |
| **Reporter** | TBD |
| **Date** | TBD |

## Steps to Reproduce

1. Open the application.
2. Navigate to the search page.
3. Enter "selenium" in the search field.
4. Press Enter.

## Expected Result

Matching products are listed in the search results.

## Actual Result

An empty results page is displayed despite matching products existing.
```

---

## Example 3: Missing required fields

**User input:**
> Create a defect for the broken logout button.

**Agent follow-up:**
> To complete the defect report, please provide:
> - Steps to reproduce
> - Expected result
> - Actual result
> - Severity (Critical / Major / Minor / Trivial)
> - Priority (P0 / P1 / P2 / P3)
