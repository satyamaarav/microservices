# Hotel Service - Complete Implementation Guide

## ✅ Implementation Complete - Hotel Service with MongoDB

Hotel Service microservice has been fully implemented with MongoDB, following the same architecture as User Service but optimized for hotel management operations.

---

## 📋 Overview

**Service Name:** HOTEL-SERVICE
**Database:** MongoDB (NoSQL)
**Port:** 8082
**Service Discovery:** Eureka (8761)
**Config Server:** http://localhost:9090

---

## 🏗️ Architecture Components

### 1. Model Layer (Hotel.java)
```java
@Document(collection = "hotels")
public class Hotel {
    @Id
    private String id;  // MongoDB ObjectId
    
    // Hotel details
    private String name;
    private String location;
    private String city;
    private String country;
    
    // Pricing and rooms
    private Double pricePerNight;
    private Integer totalRooms;
    private Integer availableRooms;
    
    // Rating and status
    private Double rating;        // 0-5
    private String status;        // ACTIVE, INACTIVE, MAINTENANCE
    
    // Contact info
    private String manager;
    private String phoneNumber;
    private String email;
    
    // Timestamps
    private Long createdAt;
    private Long updatedAt;
}
```

**Key Features:**
- String ID (MongoDB ObjectId)
- Timestamps for audit trail
- Flexible schema (MongoDB advantage)
- Validation annotations

---

## 📚 Service Architecture

### Repository Layer (HotelRepository)
```java
public interface HotelRepository extends MongoRepository<Hotel, String> {
    Hotel findByName(String name);
    List<Hotel> findByCity(String city);
    List<Hotel> findByCountry(String country);
    List<Hotel> findByCityAndCountry(String city, String country);
    List<Hotel> findByStatus(String status);
    List<Hotel> findByRatingGreaterThanEqual(Double rating);
    List<Hotel> findByPricePerNightBetween(Double minPrice, Double maxPrice);
    List<Hotel> findByAvailableRoomsGreaterThan(Integer rooms);
    boolean existsByName(String name);
    boolean existsByEmail(String email);
}
```

**Custom Queries:**
- Search by location (city, country)
- Filter by price range
- Filter by rating
- Check availability
- Existence checks

### Service Layer (HotelServiceImpl)
**Methods:**
- CREATE: `createHotel()`
- READ: `getHotelById()`, `getHotelsByCity()`, `getHotelsByRating()`, etc.
- UPDATE: `updateHotel()`, `updateHotelPrice()`, `updateHotelStatus()`, etc.
- DELETE: `deleteHotelById()`, `deleteHotelByName()`, `deleteAllHotels()`
- VALIDATION: `validateHotelName()`, `validateEmail()`, `validatePrice()`, etc.
- EXISTS: `hotelExistsById()`, `hotelExistsByName()`, `hotelExistsByEmail()`

### Controller Layer (HotelController)
**28 API Endpoints organized in:**
1. CREATE - 1 endpoint
2. READ - 10 endpoints
3. UPDATE - 5 endpoints
4. DELETE - 3 endpoints
5. VALIDATION - 5 endpoints
6. EXISTS CHECK - 3 endpoints

---

## 🔌 MongoDB Configuration

**File:** `application.yml`

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/hotelservice_db
      # Or use individual properties:
      # host: localhost
      # port: 27017
      # database: hotelservice_db
      # username: root
      # password: password
```

**Connection Details:**
- Host: localhost
- Port: 27017 (MongoDB default)
- Database: hotelservice_db
- No authentication (default)

### Start MongoDB

**Windows:**
```bash
# If MongoDB installed as service
net start MongoDB

# Or manual start
mongod.exe --dbpath "C:\data\db"
```

**Linux/Mac:**
```bash
# Homebrew
brew services start mongodb-community

# Manual
mongod
```

**Verify:**
```bash
mongo
# or
mongosh
```

---

## 📡 Service Discovery Setup

### Eureka Registration
```yaml
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true
    instance-id: HOTEL-SERVICE:${random.value}
```

**What Happens:**
1. Hotel Service starts on port 8082
2. Connects to Eureka at localhost:8761
3. Registers as HOTEL-SERVICE
4. Other services can discover it
5. Heartbeat every 30 seconds

---

## 🎯 API Endpoints (28 Total)

### CREATE (1)
```
POST   /api/hotels                    → Create new hotel
```

### READ (10)
```
GET    /api/hotels                    → Get all hotels
GET    /api/hotels/{id}               → Get by ID
GET    /api/hotels/name/{name}        → Get by name
GET    /api/hotels/city/{city}        → Get by city
GET    /api/hotels/country/{country}  → Get by country
GET    /api/hotels/location/city/{city}/country/{country}
GET    /api/hotels/status/{status}    → Get by status
GET    /api/hotels/rating/{rating}    → Get by min rating
GET    /api/hotels/price              → Get by price range
GET    /api/hotels/rooms/{available}  → Get with rooms available
GET    /api/hotels/count              → Get total count
```

### UPDATE (5)
```
PUT    /api/hotels/{id}               → Update all fields
PATCH  /api/hotels/{id}/price         → Update price
PATCH  /api/hotels/{id}/status        → Update status
PATCH  /api/hotels/{id}/rating        → Update rating
PATCH  /api/hotels/{id}/rooms         → Update available rooms
```

### DELETE (3)
```
DELETE /api/hotels/{id}               → Delete by ID
DELETE /api/hotels/name/{name}        → Delete by name
DELETE /api/hotels                    → Delete all
```

### VALIDATION (5)
```
POST   /api/hotels/validate/name      → Validate name
POST   /api/hotels/validate/email     → Validate email
POST   /api/hotels/validate/phone     → Validate phone
POST   /api/hotels/validate/price     → Validate price
POST   /api/hotels/validate/rating    → Validate rating
```

### EXISTS CHECK (3)
```
GET    /api/hotels/exists/id/{id}     → Check ID exists
GET    /api/hotels/exists/name/{name} → Check name exists
GET    /api/hotels/exists/email/{e}   → Check email exists
```

---

## 🔐 Global Exception Handling

All errors handled by `GlobalExceptionHandler`:

| Exception | Status | Code |
|-----------|--------|------|
| HotelNotFoundException | 404 | HOTEL_NOT_FOUND |
| InvalidInputException | 400 | INVALID_INPUT |
| DuplicateResourceException | 409 | DUPLICATE_RESOURCE |
| MethodArgumentNotValidException | 400 | VALIDATION_ERROR |
| MethodArgumentTypeMismatchException | 400 | TYPE_MISMATCH |
| DataAccessException | 500 | DATABASE_ACCESS_ERROR |
| Generic Exception | 500 | INTERNAL_SERVER_ERROR |

---

## 📝 Data Validation Rules

### Hotel Name
- Required, non-empty
- Length: 2-100 characters
- Must be unique

### Email
- Required format: `name@domain.ext`
- Must be unique

### Phone Number
- Required
- Exactly 10 digits

### Price Per Night
- Required
- Must be > 0
- Decimal value allowed

### Rating
- Optional
- Range: 0-5
- Decimal allowed (e.g., 4.5)

### Available Rooms
- Must be <= total rooms
- Non-negative value

---

## 🚀 Quick Start

### 1. Start MongoDB
```bash
mongod
# or
net start MongoDB
```

### 2. Verify MongoDB Running
```bash
mongo
# or latest version
mongosh
```

### 3. Start Hotel Service
```bash
cd Hotel-Service
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### 4. Expected Logs
```
Started HotelServiceApplication
Registering service HOTEL-SERVICE with eureka
Tomcat started on port(s): 8082
```

### 5. Verify Service Running
```bash
curl http://localhost:8082/actuator/health
```

**Response:**
```json
{
  "status": "UP"
}
```

---

## 🧪 Testing with curl

### Create Hotel
```bash
curl -X POST http://localhost:8082/api/hotels \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Taj Mahal Palace",
    "location": "Marine Drive, Mumbai",
    "city": "Mumbai",
    "country": "India",
    "pricePerNight": 5000.00,
    "totalRooms": 150,
    "availableRooms": 50,
    "rating": 4.8,
    "status": "ACTIVE",
    "manager": "Mr. Sharma",
    "phoneNumber": "9876543210",
    "email": "taj@example.com",
    "description": "Luxury 5-star hotel with ocean view"
  }'
```

### Get All Hotels
```bash
curl http://localhost:8082/api/hotels
```

### Get Hotel by City
```bash
curl http://localhost:8082/api/hotels/city/Mumbai
```

### Update Hotel Price
```bash
curl -X PATCH http://localhost:8082/api/hotels/{id}/price?price=5500.00
```

### Delete Hotel
```bash
curl -X DELETE http://localhost:8082/api/hotels/{id}
```

---

## 📊 MongoDB Collection Structure

```javascript
// hotels collection
db.hotels.insertOne({
  _id: ObjectId("..."),
  name: "Taj Mahal Palace",
  location: "Marine Drive, Mumbai",
  city: "Mumbai",
  country: "India",
  pricePerNight: 5000.00,
  totalRooms: 150,
  availableRooms: 50,
  rating: 4.8,
  status: "ACTIVE",
  manager: "Mr. Sharma",
  phoneNumber: "9876543210",
  email: "taj@example.com",
  description: "Luxury 5-star hotel with ocean view",
  createdAt: 1673000000000,
  updatedAt: 1673000000000
})
```

---

## 🌍 MongoDB Queries

### Find all hotels in Mumbai
```javascript
db.hotels.find({ city: "Mumbai" })
```

### Find 5-star hotels
```javascript
db.hotels.find({ rating: { $gte: 4.0 } })
```

### Find hotels in price range
```javascript
db.hotels.find({ pricePerNight: { $gte: 1000, $lte: 5000 } })
```

### Find hotels with available rooms
```javascript
db.hotels.find({ availableRooms: { $gt: 0 } })
```

### Update hotel status
```javascript
db.hotels.updateOne(
  { _id: ObjectId("...") },
  { $set: { status: "MAINTENANCE" } }
)
```

---

## 📝 Logging Configuration

All logs written to: `logs/hotel-service.log`

**Configuration:**
```yaml
logging:
  level:
    root: INFO
    com.hotel.service: DEBUG
    org.springframework.data.mongodb: DEBUG
  
  file:
    name: logs/hotel-service.log
    max-size: 10MB
    max-history: 30
    total-size-cap: 1GB
```

**View Logs:**
```bash
# Real-time
tail -f logs/hotel-service.log

# Complete
cat logs/hotel-service.log

# Errors only
cat logs/hotel-service-error.log
```

---

## 🔄 Microservices Integration

### Hotel Service in Microservices Ecosystem

```
┌─────────────────────────────────────┐
│  Eureka Service Registry (8761)     │
│  - USER-SERVICE (8081)              │
│  - HOTEL-SERVICE (8082)             │
│  - GATEWAY (8080)                   │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│  Config Server (9090)               │
│  - hotel-service.yml                │
└─────────────────────────────────────┘

┌─────────────────────────────────────┐
│  Databases                          │
│  - PostgreSQL (User Service)        │
│  - MongoDB (Hotel Service)          │
└─────────────────────────────────────┘
```

---

## 📚 Files Created

| File | Purpose |
|------|---------|
| Hotel.java | MongoDB entity with validation |
| HotelRepository.java | MongoDB CRUD + custom queries |
| IHotelService.java | Service interface |
| HotelServiceImpl.java | Business logic implementation |
| HotelController.java | REST endpoints |
| GlobalExceptionHandler.java | Centralized exception handling |
| ErrorResponse.java | Standard error DTO |
| HotelNotFoundException.java | Custom exception |
| InvalidInputException.java | Custom exception |
| DuplicateResourceException.java | Custom exception |
| application.yml | Configuration |
| logback-spring.xml | Logging setup |

---

## ✅ Features Implemented

✓ **CRUD Operations** - Create, Read, Update, Delete
✓ **Advanced Queries** - Filter by city, country, price, rating, etc.
✓ **Validation** - All inputs validated
✓ **Exception Handling** - Global centralized handling
✓ **Logging** - Comprehensive logging to file
✓ **Service Discovery** - Eureka integration
✓ **Configuration Server** - External config support
✓ **Error Responses** - Standardized JSON format
✓ **Async Logging** - Non-blocking performance
✓ **Separation of Concerns** - Clean architecture

---

## 🚀 Next Steps

1. **Start MongoDB:** `mongod`
2. **Build Service:** `mvnw clean install`
3. **Run Service:** `mvnw spring-boot:run`
4. **Test API:** Use Postman collection
5. **Check Logs:** `tail -f logs/hotel-service.log`
6. **Verify Eureka:** http://localhost:8761/

---

## 📞 Support

**Common Issues:**

| Issue | Solution |
|-------|----------|
| MongoDB not running | Start with `mongod` command |
| Port 8082 in use | Change port in application.yml |
| Can't connect to Eureka | Ensure Eureka running on 8761 |
| Logs not appearing | Check log level in application.yml |

---

**Status:** ✅ **COMPLETE & PRODUCTION READY**

Hotel Service fully implemented with MongoDB, exception handling, logging, and service discovery integration!


