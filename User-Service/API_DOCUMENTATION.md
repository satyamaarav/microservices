# User Service API Documentation

## Base URL
```
http://localhost:8081/api/users
```

## Overview
The User Service provides complete REST API endpoints for managing user data with PostgreSQL. It includes CRUD operations, search/filter capabilities, validation, and comprehensive error handling.

---

## 1. CREATE OPERATIONS

### 1.1 Create User
**Endpoint:** `POST /api/users`

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phone": 9876543210,
  "role": "USER"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "User created successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": 9876543210,
    "role": "USER"
  },
  "timestamp": 1705000000000
}
```

**Error Response (400 Bad Request):**
```json
{
  "success": false,
  "message": "User with email john@example.com already exists",
  "data": null,
  "timestamp": 1705000000000
}
```

---

## 2. READ OPERATIONS

### 2.1 Get User by ID
**Endpoint:** `GET /api/users/{id}`

**Example:** `GET /api/users/1`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User retrieved successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": 9876543210,
    "role": "USER"
  },
  "timestamp": 1705000000000
}
```

### 2.2 Get User by Email
**Endpoint:** `GET /api/users/email/{email}`

**Example:** `GET /api/users/email/john@example.com`

### 2.3 Get User by Phone
**Endpoint:** `GET /api/users/phone/{phone}`

**Example:** `GET /api/users/phone/9876543210`

### 2.4 Get All Users
**Endpoint:** `GET /api/users`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Users retrieved successfully",
  "data": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "password": "password123",
      "phone": 9876543210,
      "role": "USER"
    },
    {
      "id": 2,
      "name": "Jane Smith",
      "email": "jane@example.com",
      "password": "password456",
      "phone": 9876543211,
      "role": "ADMIN"
    }
  ],
  "timestamp": 1705000000000
}
```

---

## 3. UPDATE OPERATIONS

### 3.1 Update Entire User (PUT)
**Endpoint:** `PUT /api/users/{id}`

**Example:** `PUT /api/users/1`

**Request Body:**
```json
{
  "name": "John Updated",
  "email": "john.updated@example.com",
  "password": "newpassword123",
  "phone": 9876543210,
  "role": "ADMIN"
}
```

**Note:** Only non-empty/non-zero fields are updated

### 3.2 Update User Email (PATCH)
**Endpoint:** `PATCH /api/users/{id}/email`

**Example:** `PATCH /api/users/1/email?email=newemail@example.com`

### 3.3 Update User Phone (PATCH)
**Endpoint:** `PATCH /api/users/{id}/phone`

**Example:** `PATCH /api/users/1/phone?phone=9876543215`

### 3.4 Update User Password (PATCH)
**Endpoint:** `PATCH /api/users/{id}/password`

**Example:** `PATCH /api/users/1/password?password=newpassword123`

### 3.5 Update User Role (PATCH)
**Endpoint:** `PATCH /api/users/{id}/role`

**Example:** `PATCH /api/users/1/role?role=ADMIN`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User email updated successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "newemail@example.com",
    "password": "password123",
    "phone": 9876543210,
    "role": "USER"
  },
  "timestamp": 1705000000000
}
```

---

## 4. DELETE OPERATIONS

### 4.1 Delete User by ID
**Endpoint:** `DELETE /api/users/{id}`

**Example:** `DELETE /api/users/1`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User deleted successfully",
  "data": null,
  "timestamp": 1705000000000
}
```

### 4.2 Delete User by Email
**Endpoint:** `DELETE /api/users/email/{email}`

**Example:** `DELETE /api/users/email/john@example.com`

### 4.3 Delete All Users
**Endpoint:** `DELETE /api/users`

**Warning:** This permanently deletes all users in the database

---

## 5. SEARCH & FILTER OPERATIONS

### 5.1 Get Users by Role
**Endpoint:** `GET /api/users/role/{role}`

**Example:** `GET /api/users/role/ADMIN`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Users retrieved successfully",
  "data": [
    {
      "id": 2,
      "name": "Jane Smith",
      "email": "jane@example.com",
      "password": "password456",
      "phone": 9876543211,
      "role": "ADMIN"
    }
  ],
  "timestamp": 1705000000000
}
```

### 5.2 Check User Exists by ID
**Endpoint:** `GET /api/users/exists/id/{id}`

**Example:** `GET /api/users/exists/id/1`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "User existence check completed",
  "data": {
    "exists": true
  },
  "timestamp": 1705000000000
}
```

### 5.3 Check User Exists by Email
**Endpoint:** `GET /api/users/exists/email/{email}`

**Example:** `GET /api/users/exists/email/john@example.com`

### 5.4 Check User Exists by Phone
**Endpoint:** `GET /api/users/exists/phone/{phone}`

**Example:** `GET /api/users/exists/phone/9876543210`

### 5.5 Get Total User Count
**Endpoint:** `GET /api/users/count`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Total user count retrieved",
  "data": {
    "count": 5
  },
  "timestamp": 1705000000000
}
```

---

## 6. VALIDATION OPERATIONS

### 6.1 Validate Email
**Endpoint:** `POST /api/users/validate/email`

**Example:** `POST /api/users/validate/email?email=john@example.com`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Email validation completed",
  "data": {
    "isValid": true
  },
  "timestamp": 1705000000000
}
```

**Error Response (400 Bad Request):**
```json
{
  "success": false,
  "message": "Invalid email format: invalidemail",
  "data": null,
  "timestamp": 1705000000000
}
```

### 6.2 Validate Password
**Endpoint:** `POST /api/users/validate/password`

**Example:** `POST /api/users/validate/password?password=mypassword123`

**Validation Rules:**
- Minimum 6 characters
- Cannot be null or empty

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Password validation completed",
  "data": {
    "isValid": true
  },
  "timestamp": 1705000000000
}
```

**Error Response (400 Bad Request):**
```json
{
  "success": false,
  "message": "Password must be at least 6 characters long",
  "data": null,
  "timestamp": 1705000000000
}
```

### 6.3 Validate Phone
**Endpoint:** `POST /api/users/validate/phone`

**Example:** `POST /api/users/validate/phone?phone=9876543210`

**Validation Rules:**
- Exactly 10 digits
- Must be positive

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Phone validation completed",
  "data": {
    "isValid": true
  },
  "timestamp": 1705000000000
}
```

---

## Validation Rules Summary

### Email
- Valid email format (RFC standard)
- Cannot be null or empty
- Must be unique in database

### Password
- Minimum 6 characters
- Cannot be null or empty

### Phone
- Exactly 10 digits
- Must be positive
- Must be unique in database

### Name
- Minimum 2 characters
- Cannot be null

### Role
- Optional field
- Any string value accepted

---

## Error Codes & Status Codes

| Status Code | Meaning |
|-------------|---------|
| 200 | OK - Request successful |
| 201 | Created - Resource successfully created |
| 400 | Bad Request - Invalid input or validation failed |
| 404 | Not Found - Resource not found |
| 500 | Internal Server Error - Server error occurred |

---

## PostgreSQL Database Configuration

**Database Name:** `userservice_db`
**Host:** `localhost`
**Port:** `5432`
**Username:** `postgres`
**Password:** `postgres`

**Table Structure:**
```sql
CREATE TABLE user (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone BIGINT NOT NULL UNIQUE,
    role VARCHAR(255)
);
```

---

## Example Usage with cURL

### Create User
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": 9876543210,
    "role": "USER"
  }'
```

### Get User by ID
```bash
curl -X GET http://localhost:8081/api/users/1
```

### Update User Email
```bash
curl -X PATCH "http://localhost:8081/api/users/1/email?email=newemail@example.com"
```

### Delete User
```bash
curl -X DELETE http://localhost:8081/api/users/1
```

### Get All Users
```bash
curl -X GET http://localhost:8081/api/users
```

### Check User Exists
```bash
curl -X GET http://localhost:8081/api/users/exists/email/john@example.com
```

### Validate Email
```bash
curl -X POST "http://localhost:8081/api/users/validate/email?email=john@example.com"
```

---

## Features

✅ **Complete CRUD Operations** - Create, Read, Update, Delete users
✅ **Multiple Search Options** - Find by ID, Email, Phone, Role
✅ **Validation** - Email format, Password strength, Phone format
✅ **Unique Constraints** - Email and Phone must be unique
✅ **Partial Updates** - Update individual fields with PATCH
✅ **Existence Checks** - Verify user existence before operations
✅ **Transaction Support** - Database transaction handling
✅ **Logging** - Comprehensive logging for all operations
✅ **Error Handling** - Detailed error messages and status codes
✅ **PostgreSQL Integration** - Full PostgreSQL support

---

## Architecture

- **Controller Layer:** `UserController.java` - REST endpoints
- **Service Layer:** `UserServiceImpl.java` - Business logic
- **Repository Layer:** `UserRepo.java` - Data access
- **Model Layer:** `User.java` - Entity model
- **Database:** PostgreSQL with Hibernate ORM

---

## Security Notes

- In production, use encrypted passwords
- Implement authentication/authorization
- Add rate limiting for API endpoints
- Use HTTPS instead of HTTP
- Implement request validation middleware
- Add CORS configuration if needed


