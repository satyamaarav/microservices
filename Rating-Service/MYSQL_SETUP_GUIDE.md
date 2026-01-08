# Rating Service - MySQL Setup Guide

## ✅ Configuration Updated to MySQL

Rating Service has been configured to use **MySQL** instead of PostgreSQL.

---

## 🔧 MySQL Configuration

**Connection Details:**
```yaml
Database URL:    jdbc:mysql://localhost:3306/ratingdb
Username:        root
Password:        root
Driver:          com.mysql.cj.jdbc.Driver
Dialect:         MySQLDialect
```

---

## 🚀 Step-by-Step Setup

### Step 1: Verify MySQL is Running

**Windows:**
```bash
# Check if MySQL service is running
net start MySQL80

# Or start MySQL manually
mysql -u root -p
```

**Linux/Mac:**
```bash
# Start MySQL
brew services start mysql

# Or
sudo systemctl start mysql
```

### Step 2: Create Database

**Connect to MySQL:**
```bash
mysql -u root -p
# Password: root
```

**Create Database:**
```sql
CREATE DATABASE ratingdb;
```

**Verify:**
```sql
SHOW DATABASES;
-- Should show: ratingdb
```

### Step 3: Clean Build

```bash
cd Rating-Service
mvnw.cmd clean install
```

### Step 4: Run Service

```bash
mvnw.cmd spring-boot:run
```

**Expected Output:**
```
Hibernate: drop table if exists ratings
Hibernate: create table ratings (...)
Started RatingServiceApplication in ... seconds
Tomcat started on port(s): 8083
```

### Step 5: Verify Service

```bash
curl http://localhost:8083/actuator/health
# Response: {"status":"UP"}
```

---

## 📊 MySQL Table Schema

**Auto-Created by Hibernate:**

```sql
CREATE TABLE ratings (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  created_at BIGINT,
  helpful_count INT,
  rating_value DOUBLE NOT NULL,
  service_id VARCHAR(255) NOT NULL,
  service_type VARCHAR(50) NOT NULL,
  status VARCHAR(50),
  unhelpful_count INT,
  updated_at BIGINT,
  comment VARCHAR(500),
  user_id VARCHAR(255) NOT NULL,
  user_name VARCHAR(100) NOT NULL
);

CREATE UNIQUE INDEX uk_service_user ON ratings(service_id, user_id);
CREATE INDEX idx_service_id ON ratings(service_id);
CREATE INDEX idx_user_id ON ratings(user_id);
```

---

## 🧪 Test API

### Create Rating
```bash
curl -X POST http://localhost:8083/api/ratings \
  -H "Content-Type: application/json" \
  -d '{
    "serviceId": "hotel-123",
    "serviceType": "HOTEL",
    "ratingValue": 4.5,
    "userId": "user-456",
    "userName": "John Doe",
    "comment": "Great hotel",
    "status": "ACTIVE"
  }'
```

### Get All Ratings
```bash
curl http://localhost:8083/api/ratings
```

### Get Service Ratings
```bash
curl http://localhost:8083/api/ratings/service/hotel-123
```

### Get Average Rating
```bash
curl http://localhost:8083/api/ratings/service/hotel-123/average
```

---

## 📝 Key Configuration Changes

| Setting | Old (PostgreSQL) | New (MySQL) |
|---------|------------------|------------|
| URL | jdbc:postgresql://localhost:5432/ratingservice_db | jdbc:mysql://localhost:3306/ratingdb |
| Driver | org.postgresql.Driver | com.mysql.cj.jdbc.Driver |
| Dialect | PostgreSQLDialect | MySQLDialect |
| Username | postgres | root |
| Password | postgres | root |

---

## ✅ Configuration Checklist

- [x] MySQL datasource configured
- [x] MySQL driver class set
- [x] MySQL dialect configured
- [x] DDL auto: create-drop (auto-creates tables)
- [x] Connection pool configured
- [x] Logging configured
- [x] Eureka integration configured
- [x] All 24 endpoints ready

---

## 🆘 Troubleshooting

### Error: Access denied for user 'root'@'localhost'

**Solution:**
```bash
# Change password in application.yml or MySQL
mysql -u root -p
ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';
FLUSH PRIVILEGES;
```

### Error: Unknown database 'ratingdb'

**Solution:**
```sql
CREATE DATABASE ratingdb;
```

### Error: Connection refused

**Solution:**
1. Verify MySQL is running: `mysql -u root -p`
2. Check port 3306 is open
3. Check firewall settings

### Error: Cannot load driver class

**Solution:**
- Ensure MySQL JDBC driver in pom.xml
- Run: `mvnw.cmd clean install`

---

## 📊 Verify Database

**Connect to MySQL:**
```bash
mysql -u root -p ratingdb
```

**Check Table:**
```sql
SHOW TABLES;
-- Should show: ratings

DESC ratings;
-- Shows all columns

SELECT * FROM ratings;
-- Shows all ratings
```

---

## 🔄 Application Flow

```
1. Start MySQL
2. Create ratingdb database
3. Build Rating Service
4. Run Application
5. Hibernate auto-creates ratings table
6. Service ready on port 8083
7. Test with Postman collection
```

---

## 📚 Files Updated

**configuration/application.yml:**
- ✅ MySQL datasource configured
- ✅ MySQL dialect set
- ✅ DDL auto enabled
- ✅ All logging configured
- ✅ Eureka integration ready

---

## ✨ Features Still Available

✅ 24 REST API endpoints
✅ Global exception handling
✅ Input validation
✅ Service discovery (Eureka)
✅ Comprehensive logging
✅ Config server support
✅ Health endpoints
✅ Actuator metrics

---

## 🎯 Next Steps

1. **Start MySQL** - `mysql -u root -p`
2. **Create Database** - `CREATE DATABASE ratingdb;`
3. **Build Service** - `mvnw clean install`
4. **Run Service** - `mvnw spring-boot:run`
5. **Test API** - Import Postman collection
6. **Monitor Logs** - `tail -f logs/rating-service.log`

---

## 📞 Quick Commands

```bash
# Check MySQL running
mysql -u root -p

# View database
USE ratingdb;

# Check table
SELECT * FROM ratings;

# Count ratings
SELECT COUNT(*) FROM ratings;

# Get service ratings
SELECT * FROM ratings WHERE service_id = 'hotel-123';

# Delete ratings
DELETE FROM ratings;
```

---

**Status:** ✅ **READY FOR MYSQL**

Rating Service now uses MySQL with auto table creation!


