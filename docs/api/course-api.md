# Course API

Base URL: `http://localhost:8080` (API Gateway). Direct service port: 8082.

## Endpoints

| Method | Path | Success |
|---|---|---|
| POST | `/courses` | 201 |
| GET | `/courses` | 200 |
| GET | `/courses/{id}` | 200 |
| PUT | `/courses/{id}` | 200 |
| DELETE | `/courses/{id}` | 204 |

## POST and PUT request

Content-Type: `application/json`. PUT uses the same validated DTO as POST.

```json
{
  "courseName": "Demo Java Course",
  "courseCode": "DEMO101",
  "description": "Java and Spring Boot",
  "duration": 7,
  "fees": 35000
}
```

| Field | DTO validation |
|---|---|
| courseName | Required, 2–100 characters |
| courseCode | Required, 2–20 characters |
| description | Optional, maximum 1000 characters |
| duration | Required, positive integer; unit not specified in DTO |
| fees | Required, decimal >= 0 |

## Example response

POST, PUT and GET by ID return an object. List endpoints return arrays of these objects. Example values are illustrative.

```json
{
  "id": 1,
  "courseName": "Demo Java Course",
  "courseCode": "DEMO101",
  "description": "Java and Spring Boot",
  "duration": 7,
  "fees": 35000,
  "createAt": "2026-12-20T10:00:00"
}
```

DELETE returns HTTP 204 with no body.

## Configuration test

`GET http://localhost:8082/config/message` returns the configured message as text.

See [error responses](error-responses.md).
