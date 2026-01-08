# Global Exception Handling Documentation

## Overview

A comprehensive global exception handling mechanism has been implemented using Spring's `@RestControllerAdvice` annotation. This ensures consistent error responses across the entire application.

---

## Architecture

```
┌──────────────────────────────────────────┐
│       Controller Layer (Endpoints)       │
│         (No try-catch blocks)            │
└────────────────────┬─────────────────────┘
                     │
                     │ Throws Exception
                     ▼
┌──────────────────────────────────────────┐
│     Service Layer (Business Logic)       │
│   (Throws Custom/Standard Exceptions)    │
└────────────────────┬─────────────────────┘
                     │
                     │ Exception Propagates
                     ▼
┌──────────────────────────────────────────┐
│  GlobalExceptionHandler (@RestControllerAdvice)
│  ──────────────────────────────────────  │
│  • Catches all exceptions                │
│  • Formats error response                │
│  • Returns appropriate HTTP status       │
│  • Logs error details                    │
└──────────────────────────────────────────┘
                     │
                     │ ErrorResponse
                     ▼
┌──────────────────────────────────────────┐
│          Client (JSON Response)          │
└──────────────────────────────────────────┘
```

---

## Custom Exceptions

### 1. UserNotFoundException
**Location:** `com.user.service.exception.UserNotFoundException`

**When to throw:**
- User with given ID not found
- User with given email not found
- User with given phone not found

**HTTP Status:** 404 Not Found

**Example:**
```java
throw new UserNotFoundException("User not found with ID: 123");
```

**Response:**
```json
{
  "success": false,
  "message": "User not found with ID: 123",
  "errorCode": "USER_NOT_FOUND",
  "status": 404,
  "path": "/api/users/123",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 2. InvalidInputException
**Location:** `com.user.service.exception.InvalidInputException`

**When to throw:**
- Email format is invalid
- Password is too short
- Phone number has wrong format
- Required fields are null/empty
- Validation fails

**HTTP Status:** 400 Bad Request

**Example:**
```java
throw new InvalidInputException("Invalid email format: abc@");
```

**Response:**
```json
{
  "success": false,
  "message": "Invalid email format: abc@",
  "errorCode": "INVALID_INPUT",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 3. DuplicateResourceException
**Location:** `com.user.service.exception.DuplicateResourceException`

**When to throw:**
- Email already exists (unique constraint)
- Phone already exists (unique constraint)
- Duplicate resource conflict

**HTTP Status:** 409 Conflict

**Example:**
```java
throw new DuplicateResourceException("User with email john@example.com already exists");
```

**Response:**
```json
{
  "success": false,
  "message": "User with email john@example.com already exists",
  "errorCode": "DUPLICATE_RESOURCE",
  "status": 409,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 4. DatabaseException
**Location:** `com.user.service.exception.DatabaseException`

**When to throw:**
- Custom database operation errors
- Database connectivity issues
- Transaction failures

**HTTP Status:** 500 Internal Server Error

**Example:**
```java
throw new DatabaseException("Database operation failed: " + ex.getMessage());
```

**Response:**
```json
{
  "success": false,
  "message": "Database operation failed: Connection timeout",
  "errorCode": "DATABASE_ERROR",
  "status": 500,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

## Handled Standard Exceptions

### 1. DataIntegrityViolationException
**Source:** Spring Data/Hibernate

**When thrown:** Database constraint violations (unique, foreign key, etc.)

**HTTP Status:** 409 Conflict

**Example Triggers:**
- Inserting duplicate email
- Inserting duplicate phone
- Violating foreign key constraints

**Response:**
```json
{
  "success": false,
  "message": "Database constraint violation. Duplicate entry found.",
  "errorCode": "CONSTRAINT_VIOLATION",
  "status": 409,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 2. DataAccessException
**Source:** Spring Data

**When thrown:** Generic database access errors

**HTTP Status:** 500 Internal Server Error

**Response:**
```json
{
  "success": false,
  "message": "Database operation failed. Please try again later.",
  "errorCode": "DATABASE_ACCESS_ERROR",
  "status": 500,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 3. MethodArgumentNotValidException
**Source:** Spring Web

**When thrown:** Validation errors on `@Valid` annotated request body

**HTTP Status:** 400 Bad Request

**Example Trigger:**
```json
{
  "name": "",
  "email": "invalid-email",
  "password": "123",
  "phone": 123
}
```

**Response:**
```json
{
  "success": false,
  "message": "Validation failed",
  "errorCode": "VALIDATION_ERROR",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00",
  "errors": [
    "name: must not be empty",
    "email: must be a well-formed email address",
    "password: size must be between 6 and 2147483647",
    "phone: must not be null"
  ]
}
```

---

### 4. MethodArgumentTypeMismatchException
**Source:** Spring Web

**When thrown:** Invalid type for request parameters/path variables

**HTTP Status:** 400 Bad Request

**Example Trigger:** `/api/users/abc` (ID should be numeric)

**Response:**
```json
{
  "success": false,
  "message": "Invalid value 'abc' for parameter 'id'. Expected type: long",
  "errorCode": "TYPE_MISMATCH",
  "status": 400,
  "path": "/api/users/abc",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 5. NoHandlerFoundException
**Source:** Spring Web

**When thrown:** Endpoint not found (404 errors)

**HTTP Status:** 404 Not Found

**Example Trigger:** `GET /api/invalid-endpoint`

**Response:**
```json
{
  "success": false,
  "message": "Requested endpoint not found",
  "errorCode": "ENDPOINT_NOT_FOUND",
  "status": 404,
  "path": "/api/invalid-endpoint",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 6. NullPointerException
**Source:** Java

**When thrown:** Null pointer access

**HTTP Status:** 500 Internal Server Error

**Response:**
```json
{
  "success": false,
  "message": "An unexpected error occurred",
  "errorCode": "NULL_POINTER_ERROR",
  "status": 500,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 7. IllegalArgumentException
**Source:** Java

**When thrown:** Invalid arguments passed to methods

**HTTP Status:** 400 Bad Request

**Response:**
```json
{
  "success": false,
  "message": "Invalid argument provided",
  "errorCode": "ILLEGAL_ARGUMENT",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 8. IllegalStateException
**Source:** Java

**When thrown:** Invalid state for operation

**HTTP Status:** 400 Bad Request

**Response:**
```json
{
  "success": false,
  "message": "Invalid state for this operation",
  "errorCode": "ILLEGAL_STATE",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 9. RuntimeException (Generic)
**Source:** Java

**When thrown:** Any uncaught runtime exception

**HTTP Status:** 500 Internal Server Error

**Response:**
```json
{
  "success": false,
  "message": "An unexpected error occurred: <error message>",
  "errorCode": "RUNTIME_ERROR",
  "status": 500,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### 10. Exception (Catch-all)
**Source:** Java

**When thrown:** Any uncaught checked or unchecked exception

**HTTP Status:** 500 Internal Server Error

**Response:**
```json
{
  "success": false,
  "message": "An unexpected error occurred",
  "errorCode": "INTERNAL_SERVER_ERROR",
  "status": 500,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

## Error Response Structure

All error responses follow this standardized format:

```json
{
  "success": false,              // Always false for errors
  "message": "string",           // User-friendly error message
  "errorCode": "string",         // Machine-readable error code
  "status": 400,                 // HTTP status code
  "path": "/api/users",          // Request path that caused error
  "timestamp": "timestamp",      // ISO 8601 timestamp
  "errors": ["array"],           // Optional: Array of detailed errors
  "details": {}                  // Optional: Additional error details
}
```

---

## HTTP Status Code Mapping

| HTTP Code | Exception | Meaning |
|-----------|-----------|---------|
| 400 | InvalidInputException | Validation failed or bad request |
| 404 | UserNotFoundException | Resource not found |
| 409 | DuplicateResourceException | Conflict/duplicate resource |
| 500 | DatabaseException | Server error |

---

## Usage in Services

### Before (With Try-Catch)
```java
@Override
public User createUser(User user) {
    try {
        // validation
        if (userExists) {
            throw new IllegalArgumentException("Duplicate");
        }
        return userRepo.save(user);
    } catch (IllegalArgumentException e) {
        throw new DuplicateResourceException(e.getMessage());
    } catch (Exception e) {
        throw new DatabaseException("Error: " + e.getMessage());
    }
}
```

### After (Global Exception Handling)
```java
@Override
public User createUser(User user) {
    // validation
    if (userExistsByEmail(user.getEmail())) {
        throw new DuplicateResourceException("Email already exists");
    }
    
    validateUserEmail(user.getEmail());
    return userRepo.save(user);
}
```

---

## Usage in Controllers

### Before (With Try-Catch)
```java
@PostMapping
public ResponseEntity<Map<String, Object>> createUser(@RequestBody User user) {
    try {
        User createdUser = userService.createUser(user);
        return buildSuccessResponse("Success", createdUser, HttpStatus.CREATED);
    } catch (DuplicateResourceException e) {
        return buildErrorResponse(e.getMessage(), HttpStatus.CONFLICT);
    } catch (InvalidInputException e) {
        return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
    } catch (Exception e) {
        return buildErrorResponse("Error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
```

### After (Global Exception Handling)
```java
@PostMapping
public ResponseEntity<Map<String, Object>> createUser(@RequestBody User user) {
    User createdUser = userService.createUser(user);
    return buildSuccessResponse("User created successfully", createdUser, HttpStatus.CREATED);
}
```

---

## Benefits

✅ **Consistency** - All errors follow the same format
✅ **Cleaner Code** - Controllers free from try-catch blocks
✅ **Centralized Logic** - Single place to manage error handling
✅ **Logging** - All errors logged appropriately (WARN for 4xx, ERROR for 5xx)
✅ **Maintainability** - Easy to add new exception types
✅ **User-Friendly** - Meaningful error messages
✅ **Debugging** - Error codes and timestamps for tracking
✅ **Security** - Sensitive information hidden from clients

---

## Exception Hierarchy

```
Exception
├── RuntimeException
│   ├── UserNotFoundException (Custom)
│   ├── InvalidInputException (Custom)
│   ├── DuplicateResourceException (Custom)
│   ├── DatabaseException (Custom)
│   ├── NullPointerException
│   ├── IllegalArgumentException
│   ├── IllegalStateException
│   ├── DataAccessException (Spring)
│   │   └── DataIntegrityViolationException
│   └── ... (other Spring/Java exceptions)
└── ... (other exceptions)
```

---

## Common Scenarios

### Scenario 1: Creating Duplicate User
**Request:**
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"pass123","phone":1234567890,"role":"USER"}'
```

**If user already exists:**
```json
{
  "success": false,
  "message": "User with email john@example.com already exists",
  "errorCode": "DUPLICATE_RESOURCE",
  "status": 409,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### Scenario 2: Invalid Email Format
**Request:**
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"invalid-email","password":"pass123","phone":1234567890}'
```

**Response:**
```json
{
  "success": false,
  "message": "Invalid email format: invalid-email",
  "errorCode": "INVALID_INPUT",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### Scenario 3: User Not Found
**Request:**
```bash
curl -X GET http://localhost:8081/api/users/999
```

**Response:**
```json
{
  "success": false,
  "message": "User not found with ID: 999",
  "errorCode": "USER_NOT_FOUND",
  "status": 404,
  "path": "/api/users/999",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### Scenario 4: Wrong Parameter Type
**Request:**
```bash
curl -X GET http://localhost:8081/api/users/abc
```

**Response:**
```json
{
  "success": false,
  "message": "Invalid value 'abc' for parameter 'id'. Expected type: long",
  "errorCode": "TYPE_MISMATCH",
  "status": 400,
  "path": "/api/users/abc",
  "timestamp": "2026-01-09T10:30:00"
}
```

---

### Scenario 5: Validation Errors in Request Body
**Request:**
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"","email":"","password":"123","phone":123}'
```

**Response:**
```json
{
  "success": false,
  "message": "Validation failed",
  "errorCode": "VALIDATION_ERROR",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00",
  "errors": [
    "name: must not be empty",
    "email: must be a well-formed email address",
    "password: size must be between 6 and 2147483647",
    "phone: must have exactly 10 digits"
  ]
}
```

---

## Testing Exception Handlers

### Test Case 1: Duplicate Email
```bash
# First create a user
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"password123","phone":1234567890}'

# Try creating another with same email (should fail with 409)
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Jane","email":"john@example.com","password":"password456","phone":9876543210}'
```

### Test Case 2: Invalid Email
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"not-an-email","password":"password123","phone":1234567890}'
```

### Test Case 3: User Not Found
```bash
curl -X GET http://localhost:8081/api/users/9999
```

### Test Case 4: Invalid Phone Format
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"password123","phone":12345}'
```

---

## Logging

Exceptions are logged appropriately:

- **INFO:** User creation, retrieval, updates
- **WARN:** Validation failures, duplicate attempts, not found
- **ERROR:** Database errors, unexpected exceptions

Example logs:
```
2026-01-09 10:30:00 WARN  GlobalExceptionHandler - Duplicate resource: User with email john@example.com already exists
2026-01-09 10:31:00 WARN  GlobalExceptionHandler - User not found: User not found with ID: 999
2026-01-09 10:32:00 ERROR GlobalExceptionHandler - Database error: Connection timeout
```

---

## Configuration

To enable NoHandlerFoundException handling, add to `application.yml`:

```yaml
spring:
  web:
    resources:
      add-mappings: false
  mvc:
    throw-exception-if-no-handler-found: true
```

---

## Summary

The global exception handling system provides:
- ✅ Centralized error management
- ✅ Consistent error responses
- ✅ Proper HTTP status codes
- ✅ Detailed error information
- ✅ Comprehensive logging
- ✅ Clean code (no try-catch in controllers)
- ✅ Easy to maintain and extend

All exceptions are handled gracefully, and clients receive meaningful error messages with appropriate HTTP status codes.


