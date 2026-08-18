# Trade-offs and Limitations

- Modular monolith instead of microservices: simpler and appropriate for prototype scale.
- PostgreSQL instead of distributed storage: strong consistency and easy operation.
- Synchronous analytics persistence is simple, but production high-volume traffic may require asynchronous processing.
- Visitor uniqueness is approximate and privacy-oriented.
- No authentication/rate limiting in the prototype.
- No server-side URL fetching to avoid SSRF and latency risks.
