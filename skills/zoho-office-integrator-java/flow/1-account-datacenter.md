# Step 1: Account and data center

Do this before any code. Ask one question at a time and wait for the answer.

## Ask

1. **Goal in one sentence.** What does the user want to build?
2. **Account.** Does the user already have a Zoho Office Integrator account and an API key?
   - No: point to [sdk-workflows.md](../references/sdk-workflows.md#create-an-account-and-api-key). Sign up, verify email, generate the key. Each application should have its own account and key.
   - Yes: continue.
3. **Data center.** Which data center is the account in? Do not assume US.

## Data center to base URL

Only hosts the official getting-started guide lists are confirmed.

| Data center | Base URL | Status |
|-------------|----------|--------|
| US | `https://api.office-integrator.com` | Official docs |
| EU | `https://api.office-integrator.eu` | Official docs |
| IN | `https://api.office-integrator.in` | Official docs |
| CN | `https://api.office-integrator.com.cn` | Official docs |
| AU | `https://api.office-integrator.com.au` | Official docs |
| JP | `https://api.office-integrator.jp` | Official docs |
| SA | `https://api.office-integrator.sa` | Official docs |
| CA | `https://api.office-integrator.ca` | Official docs |
| SG, AE | not confirmed | Do not generate a host. Use the base URL from the account dashboard or support. |

Source: [getting-started](https://www.zoho.com/officeintegrator/api/v1/getting-started.html). The base URL goes into `OFFICE_INTEGRATOR_BASE_URL`; see step 2.

## Done when

The goal is stated, the account and key exist, and the data center maps to a confirmed base URL (or the user supplied one for SG or AE).

Next: [2-credentials-setup.md](2-credentials-setup.md).
