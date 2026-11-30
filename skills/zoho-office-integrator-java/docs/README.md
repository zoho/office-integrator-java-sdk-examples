# Developer Skills & Guidance

> To build something with Office Integrator, start with the guided flow in [AGENTS.md](../../../AGENTS.md). The guides below are supporting references.

> **Scope note (2026-11-30):** `CODE-GENERATOR-PROMPT.md` was rewritten for Java and is self-contained. `ACCOUNT_SELECTION_FLOW.md` and `DEPENDENCY-MANAGEMENT-SKILL.md` are generic, were not rewritten, and `DEPENDENCY-MANAGEMENT-SKILL.md` reads `DEPENDENCY_VERSION_MATRIX*.md`, which is not in this repository; its Python, Node.js and C# examples are not verified here. `ACCOUNT_SELECTION_FLOW.md` references repository files such as `SETUP.md` and `GETTING-STARTED.md`; check endpoints against [sdk-workflows.md](../references/sdk-workflows.md) (SG and AE are unverified). For SDK operations use the [skill index](../SKILL.md).

This folder contains essential guidance documents for Office Integrator SDK developers working with **Java**.

## 📚 Skills Overview

| Skill | Purpose | When to Use | Time |
|-------|---------|------------|------|
| **[ACCOUNT_SELECTION_FLOW.md](ACCOUNT_SELECTION_FLOW.md)** | Select correct Zoho account & data center | Before SDK initialization | 5 min |
| **[DEPENDENCY-MANAGEMENT-SKILL.md](DEPENDENCY-MANAGEMENT-SKILL.md)** | Safe dependency upgrades & CVE fixes | Planning dependency updates | 10-20 min |
| **[CODE-GENERATOR-PROMPT.md](CODE-GENERATOR-PROMPT.md)** | Framework for version-aware code generation | With Claude/Copilot for implementations | 10-15 min |

## 🎯 Quick Start

### For Java Developers New to This SDK

1. **First Time Setup?**
   - Read: [ACCOUNT_SELECTION_FLOW.md](ACCOUNT_SELECTION_FLOW.md)
   - Identify your Zoho account type and data center
   - Initialize SDK with correct endpoint

2. **Need to Upgrade a Dependency?**
   - Read: [DEPENDENCY-MANAGEMENT-SKILL.md](DEPENDENCY-MANAGEMENT-SKILL.md)
   - Use the Decision Framework to pick your track
   - Follow the upgrade checklist for your Java version

3. **Generating Code with AI?**
   - Read: [CODE-GENERATOR-PROMPT.md](CODE-GENERATOR-PROMPT.md)
   - Use the prompt framework when asking Claude/Copilot
   - Ensures version-aware, correct code generation

## 🔍 Real Example

**Scenario:** Upgrade commons-io from 2.4 to 2.14.0

```
Step 1: Check DEPENDENCY-MANAGEMENT-SKILL.md
  → Determine your track (security CVE fix)
  
Step 2: Follow Java-Specific Guide
  → commons-io example included
  → Breaking changes documented (IOUtils.toString needs charset)
  
Step 3: Use CODE-GENERATOR-PROMPT.md
  → Ask Claude: "Generate Java code for commons-io 2.14 migration"
  → Claude uses the prompt framework
  → Returns version-aware code
```

## 📋 Skills Work Together

```
ACCOUNT_SELECTION_FLOW
       ↓ (initialize SDK)
CODE-GENERATOR-PROMPT (write safe code)
       ↓ (write features)
DEPENDENCY-MANAGEMENT-SKILL (maintain & upgrade)
```

## 🚀 How to Use These Skills

### External Developer (Downloaded This Repo)
- These skills are ready to use immediately
- Each language repo (Java, Python, PHP, Node.js, C#) has matching skills
- Find similar skills in sister repos: `../../../office-integrator-{python,php,nodejs,csharp}-sdk-examples/skills/`

## 🔗 Related Resources

- **Main Repository:** ../../README.md
- **SDK Examples:** ../../examples/
- **Configuration Guide:** ../../docs/
- **API Reference:** ../../docs/api-reference/

## 📞 Need Help?

If a skill doesn't answer your question:
1. Check the **[SKILL.md](../SKILL.md)** for skill details
2. See **[SKILL.md](../SKILL.md)** for framework overview
3. File an issue with: skill name + what you were trying to do

---

**Last Updated:** November 27, 2026  
**Skills Version:** 1.0 (Language-Specific Distribution)  
**For Language:** Java
