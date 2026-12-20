# Enrollment API

Base URL: `http://localhost:8080` (API Gateway). Direct service port: 8083.

## Endpoints

| Method | Path | Success |
|---|---|---|
| POST | `/enrollment` | 201 |
| GET | `/enrollment` | 200 |
| GET | `/enrollment/{id}` | 200 |
| PUT | `/enrollment/{id}` | 200 |
| DELETE | `/enrollment/{id}` | 200 |
| GET | `/enrollment/student/{studentId}` | 200 |
| GET | `/enrollment/course/{courseId}` | 200 |

## POST and PUT request

Content-Type: `application/json`. PUT uses the same validated DTO as POST.

```json
{
  "studentId": 1,
  "courseId": 1,
  "status": "ACTIVE"
}
```

| Field | DTO validation |
|---|---|
| studentId | Required, Long |
| courseId | Required, Long |
| status | String; no DTO validation or default specified |

## Example response

POST, PUT and GET by ID return an object. List endpoints return arrays of these objects. Example values are illustrative.

```json
{
  "id": 1,
  "student": {
    "id": 1,
    "name": "Demo Student",
    "email": "demo.student@example.com",
    "phoneno": "9000000001",
    "department": "Computer Science",
    "createdAt": "2026-12-20T10:00:00"
  },
  "course": {
    "id": 1,
    "courseName": "Demo Java Course",
    "courseCode": "DEMO101",
    "description": "Java and Spring Boot",
    "duration": 7,
    "fees": 35000,
    "createAt": "2026-12-20T10:00:00"
  },
  "enrolledAt": "2026-12-20T10:00:00",
  "status": "ACTIVE"
}
```

DELETE returns HTTP 200 with text `Enrollment deleted successfully`.

## Configuration test

`GET http://localhost:8083/config/message` returns the configured message as text.

See [error responses](error-responses.md).

Use existing student and course IDs. Delete test enrollments before deleting their related test records. Nested course fields are based on observed API output. Allowed status values and service-layer defaults were not verified.
