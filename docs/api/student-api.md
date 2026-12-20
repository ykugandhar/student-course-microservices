# Student API

Base URL: `http://localhost:8080` (API Gateway). Direct service port: 8081.

## Endpoints

| Method | Path | Success |
|---|---|---|
| POST | `/student` | 201 |
| GET | `/student` | 200 |
| GET | `/student/{id}` | 200 |
| PUT | `/student/{id}` | 200 |
| DELETE | `/student/{id}` | 204 |

## POST and PUT request

Content-Type: `application/json`. PUT uses the same validated DTO as POST.

```json
{
  "name": "Demo Student",
  "email": "demo.student@example.com",
  "phoneNo": "9000000001",
  "department": "Computer Science"
}
```

| Field | DTO validation |
|---|---|
| name | Required, 2–50 characters |
| email | Required, valid email |
| phoneNo | Optional at DTO level; exactly 10 digits if supplied |
| department | Required, nonblank |

## Example response

POST, PUT and GET by ID return an object. List endpoints return arrays of these objects. Example values are illustrative.

```json
{
  "id": 1,
  "name": "Demo Student",
  "email": "demo.student@example.com",
  "phoneno": "9000000001",
  "department": "Computer Science",
  "createdAt": "2026-12-20T10:00:00"
}
```

DELETE returns HTTP 204 with no body.

## Configuration test

`GET http://localhost:8081/config/message` returns the configured message as text.

See [error responses](error-responses.md).
