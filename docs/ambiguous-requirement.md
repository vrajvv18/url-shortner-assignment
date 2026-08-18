# Ambiguous Scenario

Requirement: "Add analytics showing clicks and unique visitors."

Ambiguities:
- Definition of unique visitor
- Lifetime vs daily
- Privacy requirements
- Bot treatment
- Exact vs approximate count
- Retention
- Whether analytics failure blocks redirects

Normalized decision:
Record redirect events and provide lifetime click count and estimated unique visitors. Use privacy-preserving visitor identification. Analytics persistence must not prevent successful redirects.
