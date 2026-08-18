# Architecture

The system is a modular monolith.

Client -> REST Controllers -> Services -> PostgreSQL

Redirect requests perform URL lookup and attempt analytics recording. Analytics persistence errors are isolated from redirect success.

## Main modules
- UrlController: API contract
- RedirectController: redirect endpoint
- UrlService: URL lifecycle
- RedirectService: redirect and analytics event capture
- Repositories: persistence
- DTOs: API boundary
- GlobalExceptionHandler: consistent errors

## Quality gates
Compile -> Unit tests -> Integration tests -> Static analysis -> Security checks -> Performance validation -> Human sign-off
