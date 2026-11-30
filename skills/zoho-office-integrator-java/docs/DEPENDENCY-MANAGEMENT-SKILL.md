# Dependency Management Skill

**Audience:** Developers upgrading dependencies in existing projects  
**Purpose:** Guidance for safe, tested dependency version upgrades  
**Similar to:** Accounts Skill (but for dependencies instead of accounts)  
**Status:** Skill Template (use when upgrading dependencies)

---

## Overview

Just like the **Accounts Skill** helps you select the right account/datacenter, this skill helps you:

✅ **Decide:** When to upgrade vs stay on current version  
✅ **Plan:** What breaks and what needs to change  
✅ **Execute:** Step-by-step upgrade process  
✅ **Validate:** Confirm the upgrade works  
✅ **Rollback:** Revert safely if needed  

---

## Decision Framework: Should You Upgrade?

### QUICK DECISION TREE

```
QUESTION 1: Is there a SECURITY CVE?
  YES → GO TO "SECURITY CVE TRACK" (must upgrade)
  NO → GO TO QUESTION 2

QUESTION 2: Is there a BREAKING CHANGE?
  NO → GO TO "SAFE UPGRADE TRACK" (easy upgrade)
  YES → GO TO QUESTION 3

QUESTION 3: Do you understand the breaking changes?
  NO → ASK FOR HELP or RESEARCH first
  YES → GO TO "COMPLEX UPGRADE TRACK" (plan carefully)

QUESTION 4: When is your deadline?
  URGENT (< 1 week) → Consider SAFE path, skip risky upgrades
  SOON (1-4 weeks) → Can handle COMPLEX upgrades
  FLEXIBLE (> 1 month) → Can upgrade when ready
```

### TRACK 1: SECURITY CVE (MUST UPGRADE)

**When:** Dependency has known security vulnerability  
**Timeline:** Upgrade ASAP (security risk)  
**Risk Level:** ⚠️ HIGH if NOT upgraded, MEDIUM if upgraded with testing  
**Example:** commons-io 2.4 has CVE-2016-3720

**Steps:**

1. **Assess Impact** (5 minutes)
   - Open: `DEPENDENCY_VERSION_MATRIX.md`
   - Find: Dependency section
   - Read: Security Issues section
   - Answer: "How does this CVE affect us?"
   - Example: "Zip bomb vulnerability - affects file upload code"

2. **Find Latest Secure Version** (2 minutes)
   - Open: `DEPENDENCY_VERSION_MATRIX.md`
   - Find: Dependency version matrix table
   - Look for: First version with ✅ Security = Yes
   - Example: commons-io 2.11 or 2.14

3. **Plan Upgrade** (10-30 minutes)
   - See "Upgrade Planning Checklist" below
   - Identify breaking changes
   - Create test plan
   - Estimate time (usually 15-60 minutes)

4. **Execute Upgrade** (varies)
   - Follow: Upgrade path specific to your language
   - See: Language-Specific Guides (below)

5. **Validate** (20-60 minutes)
   - Run all tests
   - Check security status
   - Deploy to staging first

---

### TRACK 2: SAFE UPGRADE (NO BREAKING CHANGES)

**When:** Newer version available, no breaking changes  
**Timeline:** Flexible (pick any time)  
**Risk Level:** ✅ LOW (backward compatible)  
**Example:** commons-io 2.4 → 2.11 (security fixes only)

**Steps:**

1. **Quick Check** (2 minutes)
   - Is version backward compatible? YES ✅
   - Any known issues? NO ✅
   - Security improved? YES ✅

2. **Plan Upgrade** (5 minutes)
   - Identify target version
   - Estimate time: Usually 5-15 minutes
   - Create simple test plan

3. **Execute Upgrade** (5-15 minutes)
   - Change version in dependency file
   - Run: `mvn clean install` (Java) or equivalent
   - No code changes needed ✅

4. **Validate** (5-10 minutes)
   - Run tests
   - Spot check application
   - Done!

---

### TRACK 3: COMPLEX UPGRADE (HAS BREAKING CHANGES)

**When:** Newer version has breaking changes  
**Timeline:** Plan carefully (not urgent)  
**Risk Level:** 🟡 MEDIUM (requires code changes)  
**Example:** commons-io 2.4 → 2.14 (requires charset parameter)

**Steps:**

1. **Deep Dive** (20-30 minutes)
   - Open: `DEPENDENCY_VERSION_MATRIX.md`
   - Find: Breaking Changes section
   - Read: ALL breaking changes carefully
   - Understand: Each breaking change
   - Write down: List of your code that will break

2. **Assess Scope** (10-20 minutes)
   - Search your code for affected patterns
   - Count: How many files/methods affected
   - Estimate: Time to fix all occurrences
   - Example: "5 files use IOUtils.toString(), need 1 hour to fix"

3. **Plan Upgrade** (20-40 minutes)
   - Create detailed checklist (see below)
   - Assign time per breaking change
   - Plan testing strategy
   - Decide on rollback strategy

4. **Execute Upgrade** (varies - 30 mins to 2 hours)
   - Follow: Step-by-step guide below
   - Fix each breaking change
   - Compile and run tests after each step

5. **Validate** (30-60 minutes)
   - Run full test suite
   - Spot check all changed code
   - Deploy to staging first
   - Monitor in staging
   - Deploy to production

---

## Upgrade Planning Checklist

Use this checklist BEFORE upgrading any dependency:

### Pre-Upgrade (Before you start)

```
□ Did you read this skill completely?
□ Do you understand which TRACK you're on? (1, 2, or 3)
□ Have you read the breaking changes (if any)?
□ Have you created a time estimate?
□ Do you have a rollback plan?
□ Did you create a Git branch for this upgrade?

BRANCH NAME PATTERN:
  upgrade/{language}/{dependency-name}/{old-version}-to-{new-version}
  
Example:
  upgrade/java/commons-io/2.4-to-2.14
  upgrade/python/office-integrator-sdk/1.0-to-1.1
```

### During Upgrade

```
□ Changed dependency version in manifest (pom.xml, requirements.txt, etc.)
□ Ran: Dependency install command (mvn install, pip install, etc.)
□ Checked: Compilation/syntax errors
□ Fixed: Each breaking change one by one
□ Compiled: After each fix
□ Ran: Unit tests after each fix
□ Committed: Git commit after each major change

COMMIT MESSAGE PATTERN:
  [UPGRADE] {dependency}: {old-version} → {new-version}
  
  Details:
  - Breaking changes fixed: ...
  - Security improvements: ...
  - Tests passing: ...
  
Example:
  [UPGRADE] commons-io: 2.4 → 2.14
  
  Details:
  - Fixed IOUtils.toString() charset parameters (5 files)
  - Fixed FilenameUtils removed methods (2 files)
  - Security: CVE-2016-3720 fixed
  - All tests passing
```

### Post-Upgrade (After it's done)

```
□ All tests passing? (mvn test, pytest, npm test, etc.)
□ Code compiles/syntax correct?
□ No new warnings introduced?
□ Spot checked changed code?
□ Created Pull Request for review?
□ Code review approved?
□ Deployed to staging?
□ Monitoring in staging (at least 2 hours)?
□ No regressions in staging?
□ Ready to merge to main?
□ Ready to deploy to production?
```

---

## Language-Specific Upgrade Guides

### JAVA (Maven)

#### SAFE UPGRADE EXAMPLE (Track 2)

**Scenario:** commons-io 2.4 → 2.11 (backward compatible)

```
1. IDENTIFY TARGET VERSION
   Current: 2.4
   Target: 2.11 (secure, backward compatible)
   Change: pom.xml

2. EDIT pom.xml
   BEFORE:
     <version>2.4</version>
   
   AFTER:
     <version>2.11</version>

3. INSTALL
   Command: mvn clean install
   Expected: BUILD SUCCESS

4. TEST
   Command: mvn test
   Expected: All tests pass

5. VERIFY
   Command: grep "commons-io" ~/.m2/repository/commons-io/*/pom.xml
   Expected: Shows 2.11 installed
```

#### COMPLEX UPGRADE EXAMPLE (Track 3)

**Scenario:** commons-io 2.4 → 2.14 (requires code changes)

```
1. IDENTIFY CHANGES NEEDED
   Breaking change: IOUtils.toString() needs charset parameter
   
   BEFORE: IOUtils.toString(inputStream)
   AFTER:  IOUtils.toString(inputStream, StandardCharsets.UTF_8)
   
   Affected files: FileReader.java, DocumentHandler.java, etc.

2. CREATE BRANCH
   Command: git checkout -b upgrade/java/commons-io/2.4-to-2.14
   
3. UPDATE pom.xml
   <version>2.4</version> → <version>2.14.0</version>

4. INSTALL NEW VERSION
   Command: mvn clean install
   Expected: Shows download of 2.14.0

5. CHECK COMPILATION
   Command: mvn compile
   Expected: COMPILATION ERRORS (expected)
   
   Errors show which files have breaking changes

6. FIX BREAKING CHANGES
   For each file with IOUtils.toString():
     a) Open file in editor
     b) Find: IOUtils.toString(stream)
     c) Replace: IOUtils.toString(stream, StandardCharsets.UTF_8)
     d) Add: import java.nio.charset.StandardCharsets;
     e) Save file

7. COMPILE AGAIN
   Command: mvn compile
   Expected: BUILD SUCCESS (all fixes done)

8. RUN TESTS
   Command: mvn test
   Expected: All tests pass

9. COMMIT
   Command: git commit -m "[UPGRADE] commons-io: 2.4 → 2.14.0"
   Add details about fixes made

10. CREATE PULL REQUEST
    Push: git push origin upgrade/java/commons-io/2.4-to-2.14
    Open PR on GitHub
    Link: Issue or ticket (if applicable)
```

---

### PYTHON (pip)

#### SAFE UPGRADE EXAMPLE (Track 2)

**Scenario:** office-integrator-sdk 1.0 → 1.1 (backward compatible)

```
1. IDENTIFY TARGET VERSION
   Current: 1.0
   Target: 1.1 (backward compatible)
   File: requirements.txt

2. EDIT requirements.txt
   BEFORE:
     office-integrator-sdk==1.0
   
   AFTER:
     office-integrator-sdk==1.1

3. INSTALL
   Command: pip install --upgrade -r requirements.txt
   Expected: Successfully installed office-integrator-sdk-1.1

4. TEST
   Command: pytest
   Expected: All tests pass

5. VERIFY
   Command: pip show office-integrator-sdk
   Expected: Shows Version: 1.1
```

#### COMPLEX UPGRADE EXAMPLE (Track 3)

**Scenario:** office-integrator-sdk 1.0 → 2.0 (breaking changes)

```
1. IDENTIFY CHANGES NEEDED
   Read: DEPENDENCY_VERSION_MATRIX_PYTHON.md
   Breaking change: API class renamed, methods moved
   
   BEFORE: from office_integrator.Writer import WriterAPI
   AFTER:  from office_integrator.editor import WriterEditor
   
   Affected files: document_handler.py, writer_manager.py, etc.

2. CREATE BRANCH
   Command: git checkout -b upgrade/python/office-integrator-sdk/1.0-to-2.0

3. UPDATE requirements.txt
   office-integrator-sdk==1.0 → office-integrator-sdk==2.0

4. INSTALL NEW VERSION
   Command: pip install --upgrade -r requirements.txt
   Expected: Successfully installed office-integrator-sdk-2.0

5. CHECK IMPORT ERRORS
   Command: python -m py_compile *.py
   Expected: IMPORT ERRORS (expected)

6. FIX BREAKING CHANGES
   For each file with old imports:
     a) Open file in editor
     b) Find: from office_integrator.Writer import WriterAPI
     c) Replace: from office_integrator.editor import WriterEditor
     d) Find: WriterAPI(...)
     e) Replace: WriterEditor(...)
     f) Save file

7. CHECK SYNTAX
   Command: python -m py_compile *.py
   Expected: No errors

8. RUN TESTS
   Command: pytest
   Expected: All tests pass

9. COMMIT
   Command: git commit -m "[UPGRADE] office-integrator-sdk: 1.0 → 2.0"
   Add details about API changes fixed

10. CREATE PULL REQUEST
    Push: git push origin upgrade/python/office-integrator-sdk/1.0-to-2.0
    Open PR on GitHub
```

---

### NODE.JS (npm)

#### SAFE UPGRADE EXAMPLE (Track 2)

**Scenario:** office-integrator-nodejs-sdk 1.0 → 1.1 (backward compatible)

```
1. IDENTIFY TARGET VERSION
   Current: 1.0
   Target: 1.1 (backward compatible)
   File: package.json

2. EDIT package.json
   BEFORE:
     "office-integrator-nodejs-sdk": "^1.0"
   
   AFTER:
     "office-integrator-nodejs-sdk": "^1.1"

3. INSTALL
   Command: npm install
   Expected: Successfully installed office-integrator-nodejs-sdk@1.1

4. TEST
   Command: npm test
   Expected: All tests pass

5. VERIFY
   Command: npm list office-integrator-nodejs-sdk
   Expected: Shows 1.1 installed
```

---

### C# (.NET)

#### SAFE UPGRADE EXAMPLE (Track 2)

**Scenario:** OfficeIntegrator NuGet 1.0 → 1.1 (backward compatible)

```
1. IDENTIFY TARGET VERSION
   Current: 1.0
   Target: 1.1 (backward compatible)
   File: .csproj

2. EDIT .csproj
   BEFORE:
     <PackageReference Include="OfficeIntegrator" Version="1.0" />
   
   AFTER:
     <PackageReference Include="OfficeIntegrator" Version="1.1" />

3. RESTORE
   Command: dotnet restore
   Expected: Shows downloading OfficeIntegrator 1.1

4. BUILD
   Command: dotnet build
   Expected: BUILD SUCCESSFUL

5. TEST
   Command: dotnet test
   Expected: All tests pass

6. VERIFY
   Command: dotnet package search OfficeIntegrator
   Expected: Shows installed version 1.1
```

---

## Rollback Strategy

If something goes wrong during upgrade:

### IMMEDIATE ROLLBACK (< 5 minutes)

```
1. STOP deployment/serving
   - If in production, stop serving traffic
   - If in staging, stop the process

2. GIT ROLLBACK
   Command: git revert HEAD
   (This creates a new commit that undoes the upgrade)
   
   OR
   
   Command: git reset --hard HEAD~1
   (This removes the upgrade commit)

3. RESTORE DEPENDENCIES
   Command: mvn clean install (Java)
   Command: pip install -r requirements.txt (Python)
   Command: npm install (Node.js)
   Command: dotnet restore (C#)

4. VERIFY ROLLBACK
   - Run tests
   - Check version
   - Confirm everything works

5. RESTART SERVICE
   - Start server/application
   - Monitor for errors
```

### POST-ROLLBACK ANALYSIS (Do this later)

```
1. IDENTIFY WHAT WENT WRONG
   - Which test failed?
   - Which code broke?
   - What was the issue?

2. DOCUMENT
   - Write down the problem
   - File an issue on GitHub

3. REPLAN UPGRADE
   - Try a different approach
   - Get help if needed
   - Set new timeline
```

---

## Security CVE Upgrade Urgency

```
URGENCY LEVELS:

🔴 CRITICAL (Upgrade this week)
   - CVE score 9.0+
   - Known active exploitation
   - Affects your use case
   Example: commons-io zip bomb in file-upload code

🟠 HIGH (Upgrade this month)
   - CVE score 7.0-8.9
   - Requires specific conditions
   - Might not affect your code
   Example: commons-io zip bomb if you don't upload files

🟡 MEDIUM (Upgrade in next quarter)
   - CVE score 5.0-6.9
   - Unlikely to affect your code
   - Breaking changes on upgrade
   Example: Old SSL-only CVE

🟢 LOW (Upgrade when convenient)
   - CVE score < 5.0
   - Very unlikely to affect you
   - No breaking changes
   Example: Theoretical vulnerability, no real impact
```

---

## Common Mistakes to Avoid

❌ **Mistake 1:** Upgrading multiple dependencies at once  
✅ **Fix:** Upgrade one at a time, test after each

❌ **Mistake 2:** Skipping security CVE upgrades  
✅ **Fix:** Always upgrade if security issue, even if risky

❌ **Mistake 3:** Not reading breaking changes first  
✅ **Fix:** Always read breaking changes section in DEPENDENCY_VERSION_MATRIX

❌ **Mistake 4:** Upgrading without creating a Git branch  
✅ **Fix:** Always create a branch for rollback capability

❌ **Mistake 5:** Upgrading directly to production  
✅ **Fix:** Upgrade in development, test in staging, deploy to production

❌ **Mistake 6:** Not running tests after upgrade  
✅ **Fix:** Always run full test suite after any dependency change

❌ **Mistake 7:** Forgetting to update documentation  
✅ **Fix:** Update DEPENDENCY_VERSION_MATRIX after successful upgrade

---

## When to Ask for Help

🆘 **Ask for help if:**
- You don't understand a breaking change
- Tests fail after upgrade and you can't fix it
- Multiple dependencies have breaking changes
- Security CVE is very complex
- You need to stay on old version for other reasons

📋 **Information to provide when asking for help:**
1. Current version
2. Target version
3. Which breaking change(s) are you stuck on?
4. Code examples showing the problem
5. Test output showing failures
6. What you've already tried

---

## Related Files & Skills

- 📄 `DEPENDENCY_VERSION_MATRIX.md` - Version data (read first!)
- 📄 `CODE-GENERATOR-PROMPT.md` - For Claude/Copilot code generation
- 📄 `ACCOUNT_SELECTION_FLOW.md` - Similar skill, but for accounts
- 📋 `dev_logs.md` - Track all upgrades done
- 🔗 GitHub Issues - For tracking upgrade tasks

---

## Checklist: Ready to Upgrade?

Before you start, answer YES to all:

```
□ I have read DEPENDENCY_VERSION_MATRIX.md
□ I understand which TRACK I'm on (1, 2, or 3)
□ I have read all breaking changes (if any)
□ I have created a Git branch for this upgrade
□ I have estimated time needed
□ I have a rollback plan
□ I am not upgrading multiple dependencies at once
□ I am not upgrading directly to production
□ I have all tests passing in current version
□ I have allocated time for testing after upgrade

READY? → Start with the upgrade track above!
```

---

**Last Updated:** 2026-11-27  
**Status:** Skill Template (use when upgrading dependencies)  
**Audience:** Developers upgrading dependencies  
**Similar to:** Accounts Skill (but for dependencies)
