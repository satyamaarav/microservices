# Postman Collection Guide - User Service API

## ✅ Collection Created

**File:** `User-Service-API-Collection.postman_collection.json`

This comprehensive Postman collection includes all 23 User Service API endpoints with examples, test scripts, and error scenarios.

---

## 📥 How to Import the Collection

### Method 1: Import in Postman (Recommended)

1. **Open Postman**
2. **Click "Import"** button (top-left)
3. **Select "Upload Files"** tab
4. **Choose:** `User-Service-API-Collection.postman_collection.json`
5. **Click "Open"**
6. **Click "Import"**

### Method 2: Direct File Method

1. **In Postman**, go to **File > Import**
2. **Drag and drop** the JSON file into Postman
3. **Click "Import"**

### Method 3: Using Postman URL

If you have this collection on a server:
```
Postman > Import > Link > Paste URL
```

---

## 🔧 Setup Variables

The collection uses these environment variables:

| Variable | Default Value | Description |
|----------|---------------|-------------|
| `baseUrl` | `http://localhost:8081` | Base URL of User Service |
| `apiPath` | `/api/users` | API endpoint path |
| `userId` | `1` | User ID (auto-set after create) |
| `userEmail` | `john@example.com` | Test user email |
| `userPhone` | `9876543210` | Test user phone |

### Set Variables Manually (Optional)

1. **Click "User Service API"** collection
2. **Click "Variables"** tab
3. **Edit values** as needed
4. **Save**

---

## 📋 Collection Structure

The collection is organized into 8 folders:

### 1️⃣ CREATE OPERATIONS
- **Create User** - POST /api/users
  - Creates a new user
  - Auto-captures user ID for later use

### 2️⃣ READ OPERATIONS
- **Get All Users** - GET /api/users
- **Get User by ID** - GET /api/users/{id}
- **Get User by Email** - GET /api/users/email/{email}
- **Get User by Phone** - GET /api/users/phone/{phone}
- **Get Users by Role** - GET /api/users/role/{role}
- **Get Total User Count** - GET /api/users/count

### 3️⃣ UPDATE OPERATIONS
- **Update Complete User** - PUT /api/users/{id}
- **Update User Email** - PATCH /api/users/{id}/email
- **Update User Phone** - PATCH /api/users/{id}/phone
- **Update User Password** - PATCH /api/users/{id}/password
- **Update User Role** - PATCH /api/users/{id}/role

### 4️⃣ DELETE OPERATIONS
- **Delete User by ID** - DELETE /api/users/{id}
- **Delete User by Email** - DELETE /api/users/email/{email}
- **Delete All Users** - DELETE /api/users

### 5️⃣ VALIDATION ENDPOINTS
- **Validate Email** - POST /api/users/validate/email
- **Validate Password** - POST /api/users/validate/password
- **Validate Phone** - POST /api/users/validate/phone

### 6️⃣ EXISTENCE CHECK ENDPOINTS
- **Check if User Exists by ID** - GET /api/users/exists/id/{id}
- **Check if User Exists by Email** - GET /api/users/exists/email/{email}
- **Check if User Exists by Phone** - GET /api/users/exists/phone/{phone}

### 7️⃣ HEALTH & STATUS
- **Application Health Check** - GET /actuator/health
- **Application Info** - GET /actuator/info
- **Application Metrics** - GET /actuator/metrics

### 8️⃣ ERROR SCENARIOS (Testing)
- **Create Duplicate User** - Expects 409 Conflict
- **Invalid Email Format** - Expects 400 Bad Request
- **User Not Found** - Expects 404 Not Found
- **Invalid Phone Format** - Expects 400 Bad Request
- **Short Password** - Expects 400 Bad Request

---

## 🚀 Quick Start Tutorial

### Step 1: Create a User
1. **Go to:** 1. CREATE OPERATIONS → Create User
2. **Review the request body** (contains sample user data)
3. **Click "Send"**
4. **Expected:** 201 Created response with user ID
5. **Note:** User ID auto-captured for future requests

### Step 2: Get All Users
1. **Go to:** 2. READ OPERATIONS → Get All Users
2. **Click "Send"**
3. **Expected:** 200 OK with array of users

### Step 3: Get Specific User
1. **Go to:** 2. READ OPERATIONS → Get User by ID
2. **Click "Send"**
3. **Expected:** 200 OK with user details

### Step 4: Update User
1. **Go to:** 3. UPDATE OPERATIONS → Update User Email
2. **Change email** in query parameter if desired
3. **Click "Send"**
4. **Expected:** 200 OK with updated user

### Step 5: Delete User
1. **Go to:** 4. DELETE OPERATIONS → Delete User by ID
2. **Click "Send"**
3. **Expected:** 200 OK with success message

---

## 📝 Example Workflows

### Workflow 1: Full CRUD Cycle
```
1. Create User (POST)
2. Get User by ID (GET)
3. Update User Email (PATCH)
4. Get User again (GET) - verify update
5. Delete User (DELETE)
6. Get User again (GET) - verify deletion
```

### Workflow 2: Validation Testing
```
1. Validate Email - test@example.com (valid)
2. Validate Email - invalid-email (invalid)
3. Validate Password - password123 (valid)
4. Validate Password - 123 (invalid)
5. Validate Phone - 9876543210 (valid)
6. Validate Phone - 12345 (invalid)
```

### Workflow 3: Error Handling Testing
```
1. Create Duplicate User (expect 409)
2. Invalid Email Format (expect 400)
3. User Not Found (expect 404)
4. Invalid Phone (expect 400)
5. Short Password (expect 400)
```

---

## 🧪 Testing with Tests Tab

Some requests have pre-built test scripts. To view/execute:

1. **Open any request**
2. **Click "Tests"** tab
3. **Review test code**
4. **Send request** - tests run automatically
5. **View results** in "Test Results" panel

### Example Test Script
```javascript
if (pm.response.code === 201) {
    var jsonData = pm.response.json();
    pm.test('✓ User created successfully', function() {
        pm.expect(jsonData.success).to.equal(true);
        pm.expect(jsonData.data.id).to.be.a('number');
    });
}
```

---

## 🔐 Authentication (If Required)

If your service requires authentication:

1. **Click collection**
2. **Go to "Authorization"** tab
3. **Select type** (Bearer Token, API Key, etc.)
4. **Enter credentials**
5. **Save**

Currently, the collection has **NO authentication** (public API).

---

## 📊 Request/Response Examples

### Create User Request
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "phone": 9876543210,
  "role": "USER"
}
```

### Success Response (201)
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
  "timestamp": 1673000000000
}
```

### Error Response (400)
```json
{
  "success": false,
  "message": "Validation failed",
  "errorCode": "VALIDATION_ERROR",
  "status": 400,
  "path": "/api/users",
  "timestamp": "2026-01-09T10:30:00",
  "errors": [
    "email: must be a well-formed email address",
    "password: size must be between 6 and 2147483647"
  ]
}
```

---

## 🎯 Common Operations

### Create Multiple Users
1. Modify request body with different data
2. **Send** multiple times (changes userId variable each time)
3. Creates different users

### Batch Testing
1. **Select multiple requests**
2. **Right-click → Run**
3. **All requests execute** in sequence

### Export Results
1. **Run collection**
2. **Collection Runner** shows results
3. **Click "Export Results"**
4. Save as HTML/JSON report

---

## ⚡ Tips & Tricks

### Use Environment Variables
Instead of hardcoding values, use `{{variableName}}`
```
GET /api/users/{{userId}}
```

### Auto-set Variables from Response
In "Tests" tab:
```javascript
var jsonData = pm.response.json();
pm.environment.set('userId', jsonData.data.id);
```

### View Request/Response
- **Right panel** shows pretty/raw/preview
- **Select "Preview"** for formatted JSON

### Copy Request URL
- Click request
- Click "Code" (right panel)
- Select language (cURL, JavaScript, etc.)
- Copy code

### Generate Code
1. Open request
2. Click **"Code"** icon (right panel)
3. Select language (Python, JavaScript, cURL, etc.)
4. Copy generated code

---

## 🔍 Troubleshooting

### Request Fails: Connection Refused
**Problem:** Cannot connect to localhost:8081

**Solution:**
1. Ensure User Service is running
2. Check port is correct (should be 8081)
3. Try: `curl http://localhost:8081/actuator/health`

### Request Returns 404
**Problem:** Endpoint not found

**Solution:**
1. Verify URL path is correct
2. Check base URL variable
3. Ensure service is running

### 400 Bad Request
**Problem:** Invalid data sent

**Solution:**
1. Check request body format (JSON)
2. Verify all required fields
3. Check data types (phone should be number, not string)

### 409 Conflict
**Problem:** Duplicate user (email or phone)

**Solution:**
1. Use different email/phone
2. Or delete existing user first
3. Or use Update instead of Create

---

## 📚 API Response Codes

| Code | Meaning | Scenario |
|------|---------|----------|
| 200 | OK | Successful GET/PUT/PATCH/DELETE |
| 201 | Created | Successful POST (create) |
| 400 | Bad Request | Validation error, invalid input |
| 404 | Not Found | User/endpoint doesn't exist |
| 409 | Conflict | Duplicate email/phone |
| 500 | Server Error | Internal server error |

---

## 🔄 Integration with CI/CD

### Run Collection via Newman
```bash
# Install newman
npm install -g newman

# Run collection
newman run User-Service-API-Collection.postman_collection.json

# With environment
newman run User-Service-API-Collection.postman_collection.json \
  -e environment.json

# Export results
newman run User-Service-API-Collection.postman_collection.json \
  -r html --reporter-html-export results.html
```

---

## 📤 Export Collection

### Share Collection
1. **Click collection**
2. **Right-click → Export**
3. **Choose version** (v2.1 recommended)
4. **Save** JSON file
5. **Share** with team

---

## ✅ Verification Checklist

- [x] Collection imported in Postman
- [ ] Base URL set to `http://localhost:8081`
- [ ] User Service running
- [ ] Create User endpoint tested
- [ ] Get All Users endpoint tested
- [ ] Error scenarios tested
- [ ] All 23 endpoints verified

---

## 🎓 Learning Resources

- **Postman Docs:** https://learning.postman.com
- **Collection Format:** https://schema.getpostman.com/json/collection/v2.1.0
- **REST API Guide:** https://restfulapi.net
- **Testing Scripts:** https://learning.postman.com/docs/writing-scripts/test-scripts

---

## Summary

✅ **Collection Created:** User-Service-API-Collection.postman_collection.json
✅ **Total Endpoints:** 23 API operations
✅ **Organized into:** 8 logical folders
✅ **Includes:** Request examples, test scripts, error scenarios
✅ **Ready to:** Import and test immediately

**Next Steps:**
1. Import the collection in Postman
2. Ensure User Service is running on port 8081
3. Execute "Create User" endpoint
4. Explore other endpoints

**Status:** 🟢 Ready for API Testing


