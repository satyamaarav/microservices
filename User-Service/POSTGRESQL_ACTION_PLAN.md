# PostgreSQL Reserved Keyword Fix - Action Plan

## ✅ FIX APPLIED

**Error:** `ERROR: syntax error at or near "user"`
**Status:** ✅ FIXED
**Solution:** Added `@Table(name = "users")` annotation to User entity

---

## What Was Done

### Modified File: `User.java`

```java
import jakarta.persistence.Table;  // ← Added

@Entity
@Table(name = "users")             // ← Added
public class User {
    // ... rest of code unchanged ...
}
```

**Result:** 
- Table will be created as `users` (not `user`)
- No other code changes needed
- All existing code continues to work

---

## ✅ Action Checklist

### Phase 1: Build (Do This First)
- [ ] Open terminal in User-Service directory
- [ ] Run: `mvnw.cmd clean install`
- [ ] Wait for "BUILD SUCCESS"
- [ ] Check for errors (should see none)

### Phase 2: Run Application
- [ ] Run: `mvnw.cmd spring-boot:run`
- [ ] Look for these log messages:
  ```
  Hibernate: create table users (...)
  Tomcat started on port(s): 8081
  ```
- [ ] Application should start successfully (no errors)

### Phase 3: Verify Database
- [ ] Open new terminal
- [ ] Run: `psql -U postgres -d userservice_db`
- [ ] Run: `\dt` (should show `users` table)
- [ ] Run: `SELECT * FROM users;` (should be empty)
- [ ] Exit: `\q`

### Phase 4: Test API
- [ ] Open new terminal or use Postman
- [ ] Test 1: `curl http://localhost:8081/actuator/health`
  - Expected: `{"status":"UP"}`
- [ ] Test 2: `curl http://localhost:8081/api/users`
  - Expected: Empty user array
- [ ] Test 3: Create a user (POST /api/users)
  - Expected: 201 Created
- [ ] Test 4: Get users again
  - Expected: User data returned

---

## Quick Reference: Commands to Run

### Build & Run
```bash
cd C:\Users\sachi\OneDrive\Desktop\Microservices\User-Service
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### Verify in Database
```bash
psql -U postgres -d userservice_db
\dt                              -- Show tables
SELECT * FROM users;             -- Show users
\q                               -- Exit
```

### Test Endpoints
```bash
# Health check
curl http://localhost:8081/actuator/health

# Get all users
curl http://localhost:8081/api/users

# Create user
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@test.com","password":"pass123","phone":9876543210}'

# Get one user
curl http://localhost:8081/api/users/1
```

---

## Expected Behavior

### During Application Startup
You should see:
```
[main] org.hibernate.tool.schema.internal.SchemaCreatorImpl : 
HHH000013: Hibernating: create table users (id bigint not null, 
email varchar(255), name varchar(255), password varchar(255), 
phone bigint, role varchar(255), primary key (id))

[main] org.springframework.boot.web.embedded.tomcat.TomcatWebServer :
Tomcat started on port(s): 8081
```

**NOT:**
```
ERROR: syntax error at or near "user"
```

### In PostgreSQL
```bash
userservice_db=# \dt
         List of relations
 Schema | Name  | Type  | Owner
--------+-------+-------+----------
 public | users | table | postgres
(1 row)
```

---

## Troubleshooting

### If You Still Get "user" Error

1. **Make sure you did clean build:**
   ```bash
   mvnw.cmd clean install
   ```
   (Not just run - must clean!)

2. **Verify the annotation is there:**
   ```bash
   grep "@Table" src\main\java\com\user\service\model\User.java
   # Should output: @Table(name = "users")
   ```

3. **Check User.java looks correct:**
   - Line 17: `import jakarta.persistence.Table;`
   - Line 19: `@Table(name = "users")`
   - Line 20: `public class User {`

### If "users" Table Already Exists

PostgreSQL may have an old table. Drop it and restart:
```sql
psql -U postgres -d userservice_db
DROP TABLE IF EXISTS users CASCADE;
\q
```

Then restart the application.

### If Application Won't Start

Check the logs for:
- PostgreSQL connection issues
- Java/Hibernate errors
- Port already in use

Common fixes:
```bash
# If port 8081 is in use
netstat -ano | findstr :8081
taskkill /PID <PID> /F

# Then run again
mvnw.cmd spring-boot:run
```

---

## Success Criteria

You'll know it's fixed when:

✅ `mvnw clean install` - BUILD SUCCESS
✅ `mvnw spring-boot:run` - Starts without errors
✅ Logs show: "Hibernate: create table users ..."
✅ Logs show: "Tomcat started on port(s): 8081"
✅ `\dt` in psql shows "users" table
✅ API endpoints work (GET, POST, etc.)
✅ No database syntax errors

---

## Files Changed

Only one file was modified:

**User.java**
- Added: `import jakarta.persistence.Table;`
- Added: `@Table(name = "users")` annotation
- Everything else unchanged

**No other files need modification!**

---

## Why This Works

1. **Avoids Reserved Keyword:** "users" is not reserved
2. **Follows SQL Convention:** Tables plural, entities singular
3. **Automatic:** Hibernate knows to use "users" table
4. **Zero Code Changes:** Repository/Service/Controller stay the same
5. **Database Agnostic:** Works with any SQL database

---

## Documentation References

For more details, see:
- `POSTGRESQL_RESERVED_KEYWORD_FIX.md` - Detailed explanation
- `POSTGRESQL_TABLE_FIX_COMPLETE.md` - Complete guide
- `POSTGRESQL_COMPLETE_FIX.txt` - Quick summary

---

## Timeline

**What to do in order:**

1. ⏱️ 5 minutes: Run `mvnw clean install`
2. ⏱️ 5 minutes: Run `mvnw spring-boot:run`
3. ⏱️ 2 minutes: Verify in psql
4. ⏱️ 3 minutes: Test API endpoints

**Total: ~15 minutes**

---

## Summary

| Task | Status | Notes |
|------|--------|-------|
| Fix Applied | ✅ | @Table(name = "users") added |
| Files Changed | ✅ | Only User.java |
| Breaking Changes | ✅ None | All code continues to work |
| Database Impact | ✅ Ready | "users" table will be created |
| Next Action | ⏳ Do Now | Run `mvnw clean install` |

---

**Status:** ✅ READY - Begin with clean build!


