---
name: defect-template
description: >-
  Formats software defects using standard QA fields (Summary, Steps to Reproduce,
  Expected, Actual, Severity, Priority). Use when the user asks to log a defect,
  create a bug report, file a defect, document a bug, or uses /defect-template.
disable-model-invocation: true
---

# Defect Template

Format defect reports using the standard QA template below. Do not invent details — use information from the user's message and ask only for missing **required** fields.

## Workflow

1. Extract defect details from the user's message.
2. If any **required** field is missing, ask one concise follow-up listing only the gaps.
3. Output the completed defect report using the template exactly.
4. Do not auto-pull stack traces, test IDs, screenshots, or environment details unless the user provides them.

## Required fields

| Field | Guidance |
|-------|----------|
| **Summary** | One line: what failed, where, and under what condition |
| **Steps to Reproduce** | Numbered steps; start from a known state |
| **Expected Result** | What should happen |
| **Actual Result** | What happened instead |
| **Severity** | Critical / Major / Minor / Trivial |
| **Priority** | P0 / P1 / P2 / P3 |

### Severity guide

- **Critical** — System down, data loss, security breach, no workaround
- **Major** — Core feature broken; workaround exists
- **Minor** — Secondary feature affected; limited impact
- **Trivial** — Cosmetic, typo, minor UI inconsistency

### Priority guide

- **P0** — Fix immediately; blocks release or critical path
- **P1** — Fix in current sprint/release
- **P2** — Fix when capacity allows
- **P3** — Backlog; low business impact

## Optional fields

Include only when the user provides the information:

- Defect ID
- Module / Component
- Environment
- Build / Version
- Reporter
- Date
- Status
- Attachments / Evidence
- Root Cause
- Workaround

## Output template

Use this structure. Omit optional sections that have no data.

```markdown
# Defect Report

| Field | Value |
|-------|-------|
| **Defect ID** | [ID or TBD] |
| **Summary** | [One-line summary] |
| **Severity** | [Critical / Major / Minor / Trivial] |
| **Priority** | [P0 / P1 / P2 / P3] |
| **Status** | [New / Open / In Progress / etc.] |
| **Module** | [Component or area] |
| **Reporter** | [Name or TBD] |
| **Date** | [YYYY-MM-DD or TBD] |
| **Environment** | [Browser, OS, build — if provided] |

## Steps to Reproduce

1. [Step 1]
2. [Step 2]
3. [Step 3]

## Expected Result

[What should happen]

## Actual Result

[What happened instead]

## Evidence

[Screenshots, logs, recordings — if provided]

## Workaround

[Temporary fix — if any]

## Root Cause

[Known cause — if any]
```

## Rules

- Keep **Summary** under 120 characters when possible.
- Write **Steps to Reproduce** so someone unfamiliar with the issue can follow them.
- **Expected** and **Actual** must be specific and testable — avoid vague wording like "doesn't work."
- Use the user's exact terminology for UI labels, error messages, and field names.
- Do not change severity or priority unless the user asks for a recommendation; if asked, state the rationale in one sentence.
- Output the defect report only — do not fix code or run tests unless the user separately requests that.

## Additional resources

- For a filled example, see [examples.md](examples.md)
