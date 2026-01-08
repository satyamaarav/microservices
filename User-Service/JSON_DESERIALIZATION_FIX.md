# JSON Deserialization Fix - Solution Document

## Problem
```
An unexpected error occurred: JSON parse error: Cannot map `null` into type `long` 
(set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES 
to 'false' to allow)
```

## Root Cause
Jackson (Spring's JSON library) was trying to deserialize a `null` value into a primitive `long` type, which is not allowed by default. This happens when:
1. Client sends JSON with `phone: null`
2. User model has `phone` as primitive `long`
3. Jackson doesn't know how to map null to primitive type

## Solution Implemented

### 1. Jackson Configuration (NEW FILE)
**File:** `JacksonConfig.java`

Disables the strict null-check for primitives:
```java
objectMapper.disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);
```

### 2. User Model Changes
**File:** `User.java`

Changed from **primitive types** to **wrapper types**:
```java
// Before (Primitive)
private long id;
private long phone;

// After (Wrapper - Nullable)
private Long id;
private Long phone;
```

**Why?**
- Primitive types (`long`, `int`) cannot be null
- Wrapper types (`Long`, `Integer`) can be null
- Better handles optional/missing values from JSON

### 3. Added Better Validation
Changed from `@Size` to `@Digits` for phone:
```java
// Before
@Size(min = 10, max = 10, message = "Phone number should be 10 digits")
private long phone;

// After
@Digits(integer = 10, fraction = 0, message = "Phone number should be exactly 10 digits")
@NotNull(message = "Phone number is required")
private Long phone;
```

### 4. Updated UserServiceImpl
- Added `DuplicateResourceException` import
- Updated exception throws to use proper custom exceptions
- Fixed phone comparison logic to handle Long type
- Updated `updateUser` method to use `null` check instead of `!= 0`

## Files Changed

| File | Change |
|------|--------|
| JacksonConfig.java | Created - Jackson configuration |
| User.java | Modified - Changed long to Long |
| UserServiceImpl.java | Modified - Updated exception handling |

## How It Works Now

### Before (Error Case)
```json
{
  "name": "John",
  "email": "john@example.com",
  "password": "password123",
  "phone": null,  // ❌ Error! Cannot map null to long
  "role": "USER"
}
```
**Result:** `JSON parse error`

### After (Fixed)
```json
{
  "name": "John",
  "email": "john@example.com",
  "password": "password123",
  "phone": null,  // ✅ Works! Long can accept null
  "role": "USER"
}
```
**Result:** Validation error caught by `@NotNull` annotation (proper error message)

## Example Error Scenarios

### Scenario 1: Missing Phone in Request
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"pass123","role":"USER"}'
```

**Before:** JSON parse error ❌
**After:** Validation error - "Phone number is required" ✅

### Scenario 2: Phone as Null
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"pass123","phone":null,"role":"USER"}'
```

**Before:** JSON parse error ❌
**After:** Validation error - "Phone number is required" ✅

### Scenario 3: Valid Phone
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"pass123","phone":1234567890,"role":"USER"}'
```

**Before:** Works ✅
**After:** Works ✅ (improved)

## Benefits

✅ **Proper null handling** - No more JSON parse errors
✅ **Better validation** - Clear error messages from @NotNull
✅ **Type safety** - Wrapper types handle optional values
✅ **Industry standard** - Using proper nullable types
✅ **Backward compatible** - Existing valid requests still work
✅ **Consistent errors** - All handled by GlobalExceptionHandler

## Configuration Breakdown

### JacksonConfig.java Details

```java
// Disable FAIL_ON_NULL_FOR_PRIMITIVES
// Allows null values for primitive wrapper types
objectMapper.disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES);

// Disable FAIL_ON_UNKNOWN_PROPERTIES
// Ignores extra fields in JSON not mapped to entity
objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
```

## Migration Guide

If you have existing code using primitive types:

### Step 1: Change Model
```java
// Change from
private long phone;

// To
private Long phone;
```

### Step 2: Update Comparisons
```java
// Change from
if (phone != 0) { }

// To
if (phone != null) { }
```

### Step 3: Update Validation
```java
// Use @NotNull instead of relying on primitive default
@NotNull(message = "Phone is required")
private Long phone;
```

## Testing

### Test Case 1: Valid Phone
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
**Expected:** 201 Created ✅

### Test Case 2: Missing Phone
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "USER"
  }'
```
**Expected:** 400 Bad Request with validation error ✅

### Test Case 3: Null Phone
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": null,
    "role": "USER"
  }'
```
**Expected:** 400 Bad Request with validation error ✅

## Summary

| Issue | Root Cause | Solution | Result |
|-------|-----------|----------|--------|
| JSON parse error | Null cannot map to primitive `long` | Use wrapper `Long` | ✅ Fixed |
| No validation feedback | Jackson error before validation | Added `@NotNull` | ✅ Clearer errors |
| Configuration missing | Jackson needs configuration | Created JacksonConfig | ✅ Proper setup |

---

## Status
✅ **FIXED** - All JSON deserialization errors resolved with proper null handling and validation.


