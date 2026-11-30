# Account Selection & Setup Flow - Interactive Guide

This document shows a **sample interactive flow** for guiding developers through datacenter selection and account setup.

---

## 🎯 Recommended Interactive Flow

### Phase 1: Welcome & Assessment

```
╔════════════════════════════════════════════════════════════════╗
║                 OFFICE INTEGRATOR SETUP WIZARD                 ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  Welcome! Let's set up your Office Integrator environment.    ║
║                                                                ║
║  This wizard will help you:                                   ║
║    1. Choose your datacenter                                  ║
║    2. Create your Zoho account                                ║
║    3. Generate your API key                                   ║
║    4. Store credentials securely                              ║
║    5. Verify your setup                                       ║
║                                                                ║
║  ⏱️  Estimated time: 10-15 minutes                            ║
║                                                                ║
║  [Get Started] [Skip for Now] [Help]                          ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 2: Datacenter Selection (CRITICAL FIRST STEP)

```
╔════════════════════════════════════════════════════════════════╗
║          STEP 1 OF 5: CHOOSE YOUR DATACENTER                  ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  ⚠️  IMPORTANT: This choice is PERMANENT for your account!   ║
║                                                                ║
║  Which region will host your data?                            ║
║                                                                ║
║  🌍 Region Selection:                                         ║
║                                                                ║
║  ○ United States (US)                                         ║
║    └─ Endpoint: api.office-integrator.com                    ║
║    └─ Best for: US-based applications                        ║
║    └─ Compliance: Standard US data protection               ║
║                                                                ║
║  ○ Europe (EU)                                                ║
║    └─ Endpoint: api.office-integrator.eu                     ║
║    └─ Best for: EU applications, GDPR compliance             ║
║    └─ Compliance: GDPR certified data protection             ║
║                                                                ║
║  ○ India (IN)                                                 ║
║    └─ Endpoint: api.office-integrator.in                     ║
║    └─ Best for: India region, lowest latency                 ║
║    └─ Compliance: India data localization                    ║
║                                                                ║
║  ○ China (CN)                                                 ║
║    └─ Endpoint: api.office-integrator.com.cn                 ║
║    └─ Best for: China mainland applications                  ║
║    └─ Compliance: China data localization required           ║
║                                                                ║
║  ○ Australia (AU)                                             ║
║    └─ Endpoint: api.office-integrator.com.au                 ║
║    └─ Best for: Australia & Oceania region                   ║
║                                                                ║
║  ○ Japan (JP)                                                 ║
║    └─ Endpoint: api.office-integrator.jp                     ║
║    └─ Best for: Japan region, lowest latency                 ║
║                                                                ║
║  ○ Saudi Arabia (SA)                                          ║
║    └─ Endpoint: api.office-integrator.sa                     ║
║    └─ Best for: Middle East region                           ║
║                                                                ║
║  ○ Canada (CA)                                                ║
║    └─ Endpoint: api.office-integrator.ca                     ║
║    └─ Best for: Canada region                                ║
║                                                                ║
║  Selection: [Dropdown ▼]                                      ║
║                                                                ║
║  💡 Need help choosing?                                       ║
║     → Ask your DevOps/Compliance team                        ║
║     → Check your company's data residency requirements       ║
║                                                                ║
║  [Next] [Back] [Learn More]                                  ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 3: Environment Selection (Test vs Production)

```
╔════════════════════════════════════════════════════════════════╗
║          STEP 2 OF 5: CHOOSE YOUR ENVIRONMENT                 ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  Selected Datacenter: 🇺🇸 United States (api.office-integrator.com) ║
║                                                                ║
║  What type of environment are you setting up?                 ║
║                                                                ║
║  ○ Testing/Development                                        ║
║    └─ For: Learning, testing, development                    ║
║    └─ Account Strategy: 1 account per developer               ║
║    └─ Email Example: dev-01@company.com                      ║
║    └─ Limitation: Limited usage quota                         ║
║                                                                ║
║  ○ Production                                                 ║
║    └─ For: Live application, real users                       ║
║    └─ Account Strategy: 1 account for production             ║
║    └─ Email Example: prod@company.com                         ║
║    └─ Benefit: Full usage quota, support access              ║
║                                                                ║
║  ○ Both (I want both test + production accounts)             ║
║    └─ For: Professional setup                                ║
║    └─ Account Strategy: 2 separate accounts needed            ║
║    └─ Email Examples:                                         ║
║       • test-us@company.com (testing)                        ║
║       • prod-us@company.com (production)                     ║
║    └─ Note: Separate API keys for each account               ║
║                                                                ║
║  Selection: [Dropdown ▼]                                      ║
║                                                                ║
║  [Next] [Back]                                                ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 4: Email & Account Planning

```
╔════════════════════════════════════════════════════════════════╗
║          STEP 3 OF 5: PLAN YOUR ACCOUNT EMAIL(S)              ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  Selected:                                                     ║
║    • Datacenter: 🇺🇸 United States                             ║
║    • Environment: Both (Test + Production)                    ║
║                                                                ║
║  ⚠️  IMPORTANT: Email addresses are UNIQUE per datacenter!   ║
║      You CANNOT use the same email for different datacenters ║
║      You CAN use different emails in the same datacenter     ║
║                                                                ║
║  Email Planning for US Datacenter:                            ║
║                                                                ║
║  🧪 Testing Account Email:                                   ║
║     [test-us@company.com_____________]                        ║
║     ✓ Recommended format: test-<dc>@company.com              ║
║     ✓ Examples: test-us@, dev-us@, staging-us@               ║
║                                                                ║
║  🏢 Production Account Email:                                 ║
║     [prod-us@company.com_____________]                        ║
║     ✓ Recommended format: prod-<dc>@company.com              ║
║     ✓ Examples: prod-us@, live-us@, apps-us@                 ║
║                                                                ║
║  💡 Email Naming Tips:                                        ║
║     • Include datacenter: test-us@, test-eu@, test-in@       ║
║     • Include purpose: dev-@, staging-@, prod-@              ║
║     • Use company domain for professionalism                 ║
║     • Avoid personal emails (harder to transfer later)       ║
║                                                                ║
║  🔒 Important Notes:                                          ║
║     • Write these email addresses down (you'll need them)   ║
║     • Use company email (not personal Gmail)                 ║
║     • Each email gets ONE API key per account                ║
║     • API keys are created PER account, not PER environment  ║
║                                                                ║
║  [Next] [Back] [Clear & Restart]                             ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 5: Account Creation Verification

```
╔════════════════════════════════════════════════════════════════╗
║          STEP 4 OF 5: CREATE YOUR ZOHO ACCOUNT(S)             ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  Here's what we'll help you create:                           ║
║                                                                ║
║  📋 Account Summary:                                          ║
║  ┌─────────────────────────────────────────────────────────┐ ║
║  │ TESTING ACCOUNT                                         │ ║
║  │ ├─ Email: test-us@company.com                           │ ║
║  │ ├─ Datacenter: 🇺🇸 United States                         │ ║
║  │ ├─ Endpoint: https://api.office-integrator.com         │ ║
║  │ └─ Purpose: Learning, development, testing             │ ║
║  │                                                         │ ║
║  │ PRODUCTION ACCOUNT                                      │ ║
║  │ ├─ Email: prod-us@company.com                           │ ║
║  │ ├─ Datacenter: 🇺🇸 United States                         │ ║
║  │ ├─ Endpoint: https://api.office-integrator.com         │ ║
║  │ └─ Purpose: Live application                           │ ║
║  └─────────────────────────────────────────────────────────┘ ║
║                                                                ║
║  ⚠️  Looks correct?                                          ║
║                                                                ║
║  Next Steps:                                                  ║
║  1. Click "Create Accounts" below                            ║
║  2. Browser will open Zoho registration page                 ║
║  3. Sign up with TESTING email (test-us@company.com)       ║
║  4. Complete verification                                   ║
║  5. Return to this wizard                                   ║
║  6. Repeat for PRODUCTION email (prod-us@company.com)      ║
║                                                                ║
║  [Create Accounts] [Back] [Edit Emails]                      ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 6: API Key Generation

```
╔════════════════════════════════════════════════════════════════╗
║          STEP 5A OF 5: GENERATE API KEY (TESTING)             ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  ✓ Account created: test-us@company.com                      ║
║                                                                ║
║  🔑 Generating API Key for Testing Account:                  ║
║                                                                ║
║  Next Steps:                                                  ║
║  1. Click "Open Zoho Dashboard" below                        ║
║  2. Log in with test-us@company.com                          ║
║  3. Navigate to "Settings" → "API Keys"                      ║
║  4. Click "Create New API Key"                               ║
║  5. Copy the generated API key                               ║
║  6. Paste it in the field below                              ║
║                                                                ║
║  🔑 Testing API Key:                                         ║
║     [Paste your API key here__________________]              ║
║                                                                ║
║  ⚠️  Security Reminder:                                      ║
║      • This key will NOT be stored in this wizard            ║
║      • You'll see it ONE MORE TIME in the credential setup  ║
║      • After that, we'll store it securely on your machine  ║
║      • NEVER commit to source control!                      ║
║                                                                ║
║  [Open Zoho Dashboard] [Next] [Back]                         ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

```
╔════════════════════════════════════════════════════════════════╗
║          STEP 5B OF 5: GENERATE API KEY (PRODUCTION)          ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  ✓ Account created: prod-us@company.com                      ║
║                                                                ║
║  🔑 Generating API Key for Production Account:               ║
║                                                                ║
║  Next Steps:                                                  ║
║  1. Click "Open Zoho Dashboard" below                        ║
║  2. Log in with prod-us@company.com                          ║
║  3. Navigate to "Settings" → "API Keys"                      ║
║  4. Click "Create New API Key"                               ║
║  5. Copy the generated API key                               ║
║  6. Paste it in the field below                              ║
║                                                                ║
║  🔑 Production API Key:                                      ║
║     [Paste your API key here__________________]              ║
║                                                                ║
║  ⚠️  Security Reminder:                                      ║
║      • This key will NOT be stored in this wizard            ║
║      • You'll see it ONE MORE TIME in the credential setup  ║
║      • After that, we'll store it securely on your machine  ║
║      • NEVER commit to source control!                      ║
║                                                                ║
║  [Open Zoho Dashboard] [Next] [Back]                         ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 7: Secure Credential Storage

```
╔════════════════════════════════════════════════════════════════╗
║          FINAL STEP: SECURE CREDENTIAL STORAGE                ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  🎉 Great! You have your API keys. Now secure them.          ║
║                                                                ║
║  💾 Summary of Credentials:                                  ║
║  ┌─────────────────────────────────────────────────────────┐ ║
║  │ TESTING ENVIRONMENT                                    │ ║
║  │ ├─ Email: test-us@company.com                          │ ║
║  │ ├─ Endpoint: https://api.office-integrator.com        │ ║
║  │ ├─ API Key: abc123...xyz (stored securely)            │ ║
║  │ └─ Status: ✓ Ready                                     │ ║
║  │                                                         │ ║
║  │ PRODUCTION ENVIRONMENT                                 │ ║
║  │ ├─ Email: prod-us@company.com                          │ ║
║  │ ├─ Endpoint: https://api.office-integrator.com        │ ║
║  │ ├─ API Key: def456...uvw (stored securely)            │ ║
║  │ └─ Status: ✓ Ready                                     │ ║
║  └─────────────────────────────────────────────────────────┘ ║
║                                                                ║
║  🔐 Storage Method (Choose One):                             ║
║                                                                ║
║  ○ Automatic (Recommended for your OS)                       ║
║    macOS:   🍎 Keychain (via security command)              ║
║    Windows: 🪟 Environment Variables                        ║
║    Linux:   🐧 ~/.bashrc or ~/.zshrc                        ║
║                                                                ║
║  ○ Manual (I'll handle storage myself)                       ║
║    👤 You'll store in your own secret manager               ║
║                                                                ║
║  Selection: [Automatic ▼]                                    ║
║                                                                ║
║  [Store Credentials] [I'll Do This Manually] [Back]          ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

### Phase 8: Verification

```
╔════════════════════════════════════════════════════════════════╗
║                 SETUP COMPLETE & VERIFIED!                    ║
╠════════════════════════════════════════════════════════════════╣
║                                                                ║
║  ✅ All Set! Your environment is ready.                       ║
║                                                                ║
║  📋 What was configured:                                     ║
║                                                                ║
║  ✓ Datacenter Selected:  🇺🇸 United States                     ║
║  ✓ Accounts Created:     2 (Testing + Production)            ║
║  ✓ API Keys Generated:   2 (one per account)                 ║
║  ✓ Credentials Stored:   Securely on your machine            ║
║  ✓ Verification:        ✓ Passed                             ║
║                                                                ║
║  🚀 Next Steps:                                               ║
║                                                                ║
║  1. Read GETTING-STARTED.md                                  ║
║     → Choose which editor (Writer, Sheet, Show, PDF)         ║
║                                                                ║
║  2. Read README.md                                           ║
║     → Run your first example                                 ║
║                                                                ║
║  3. Try a Sample                                             ║
║     mvn exec:java -Dexec.mainClass=...WriterCreateDocument   ║
║                                                                ║
║  4. Build Your App!                                          ║
║     Use the examples as templates                            ║
║                                                                ║
║  📚 Documentation:                                            ║
║     • SETUP.md → This setup process                          ║
║     • GETTING-STARTED.md → Framework guide                  ║
║     • README.md → How to run examples                        ║
║     • AGENTS.md → Repository guidance                       ║
║     • skills/ → Detailed skill documentation                ║
║                                                                ║
║  🔐 Important Reminders:                                     ║
║     • API keys are stored locally (not in repo)             ║
║     • Keep separate test/prod accounts                      ║
║     • Use correct endpoint per datacenter                   ║
║     • Rotate keys periodically                              ║
║                                                                ║
║  ❓ Need Help?                                                ║
║     • Check troubleshooting in SETUP.md                     ║
║     • Review AGENTS.md for implementation guidance          ║
║     • Visit Zoho Office Integrator docs                     ║
║                                                                ║
║  [Finish] [View Summary] [Export Config]                     ║
║                                                                ║
╚════════════════════════════════════════════════════════════════╝
```

---

## 🔄 Alternate: CLI-Based Interactive Flow

For command-line users, here's an equivalent script flow:

```bash
$ ./setup-wizard.sh

╔════════════════════════════════════════════════════════════════╗
║          OFFICE INTEGRATOR JAVA SDK - SETUP WIZARD            ║
╚════════════════════════════════════════════════════════════════╝

[?] Welcome! This wizard will help set up your environment.
    Continue? [Y/n] y

[?] STEP 1: Choose your datacenter
    > United States
      Europe (EU)
      India
      China
      Australia
      Japan
      Saudi Arabia
      Canada

[?] STEP 2: Setup type?
    > Testing only
      Production only
      Both (test + production)

[?] STEP 3: Testing account email
    test-us@company.com: _________________

[?] STEP 4: Production account email  
    prod-us@company.com: _________________

[✓] Summary:
    Datacenter: US (api.office-integrator.com)
    Testing: test-us@company.com
    Production: prod-us@company.com
    
    Proceed? [Y/n] y

[→] Please create your Zoho accounts:
    1. Open: https://www.zoho.com/officeintegrator/api/v1/create-zoho-account.html
    2. Sign up with: test-us@company.com
    3. Complete verification
    4. Return and press ENTER when ready...
    
[✓] Testing account created!

[→] Generate API key for testing account:
    1. Open: https://www.zoho.com/officeintegrator/api/v1/generate-api-key.html
    2. Copy your API key
    3. Paste here (will be hidden): __________
    
[✓] Testing API key stored securely!

[→] Now create production account...
[→] Generate production API key...

[✓] Setup Complete!
    
    Environment variables configured:
    • OFFICE_INTEGRATOR_API_KEY (testing)
    • OFFICE_INTEGRATOR_API_KEY_PROD (production)
    • OFFICE_INTEGRATOR_BASE_URL
    
    Next: Read GETTING-STARTED.md
```

---

## 📌 Key Decision Points in Flow

| Step | Decision | Impact |
|------|----------|--------|
| **Datacenter** | US, EU, IN, etc. | Determines endpoint + data location |
| **Environment** | Test, Prod, or Both | Determines account count |
| **Email(s)** | Unique per account | Account creation requirement |
| **API Key** | Generated per account | Tied to that datacenter |
| **Storage Method** | Keychain, Env Var, etc. | OS-dependent credential security |

---

## 💡 This Flow Ensures:

✅ Users choose datacenter FIRST (before account creation)  
✅ Users understand email uniqueness per datacenter  
✅ Users separate test/prod accounts properly  
✅ Users understand API key binding to datacenter  
✅ Users secure credentials using their OS method  
✅ Users verify setup works before coding  

---

**Should we add this flow reference to SETUP.md?** 🤔
