# Error responses

Course and Enrollment exception handlers return an error object with timestamp, status, error, message and path. Example:

```json
{"timestamp":"2026-12-20T10:00:00","status":400,"error":"Bad Request","message":"courseName: Course name is required","path":"/courses"}
```

| Status | Course | Enrollment |
|---|---|---|
| 400 | DTO validation | DTO validation |
| 404 | Course not found | Enrollment, student or course not found |
| 409 | Duplicate course code or database constraint | Duplicate enrollment or database constraint |
| 500 | Unexpected exception | Unexpected exception |
| 503 | Not explicitly mapped | Downstream service unavailable |

Validation messages are joined with commas. Generic exception handlers may also catch malformed requests; do not assume every malformed JSON request returns 400. Student exception handler was not included in the supplied source listing; its error contract remains unverified. Gateway-generated errors may differ.
