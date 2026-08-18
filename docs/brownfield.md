# Brownfield Scenario

Introduce a deliberately flawed implementation for review during the interview.

Example flaw:
`repository.findByShortCode(code).get()`

AI review should identify missing-not-found handling, expiration checks, structured errors, observability, and test coverage.

Engineer decides which recommendations to accept, modifies the implementation, and validates with regression tests.
