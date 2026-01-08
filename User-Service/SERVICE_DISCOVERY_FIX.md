# Service Discovery Issue - Diagnosis & Fix

## ✅ Problem Identified & Fixed

**Issue:** User Service cannot discover Service Discovery (Eureka Server)

**Root Cause:** application.yml was missing Eureka client configuration

**Solution:** Added complete Eureka configuration to application.yml

---

## What Was Missing

Your original application.yml:
```yaml
spring:
  application:
    name: USER-SERVICE
  config:
    import: optional:configserver:http://localhost:9090

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

**Missing:**
❌ Eureka client configuration
❌ Server port
❌ PostgreSQL datasource
❌ JPA/Hibernate settings

---

## Complete Configuration Added

**File:** `src/main/resources/application.yml`

### What Was Added

#### 1. PostgreSQL Datasource
```yaml
datasource:
  url: jdbc:postgresql://localhost:5432/userservice_db
  username: postgres
  password: postgres
  driver-class-name: org.postgresql.Driver
```

#### 2. Eureka Client Configuration (KEY FIX)
```yaml
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true
    instance-id: ${spring.application.name}:${spring.application.instance_id:${random.value}}
```

#### 3. Server Port
```yaml
server:
  port: 8081
```

#### 4. JPA/Hibernate Settings
```yaml
jpa:
  hibernate:
    ddl-auto: update
  properties:
    hibernate:
      dialect: org.hibernate.dialect.PostgreSQLDialect
      format_sql: true
      jdbc:
        batch_size: 20
        fetch_size: 50
  show-sql: false
  open-in-view: false
```

---

## Why Service Discovery Wasn't Working

### Without Eureka Configuration
```
User Service Start
    ↓
Look for Eureka config
    ↓
❌ NOT FOUND
    ↓
Service NOT registered
    ↓
Other services CAN'T discover User Service
```

### With Eureka Configuration
```
User Service Start
    ↓
Load application.yml
    ↓
Find Eureka config
    ↓
Connect to http://localhost:8761/eureka/
    ↓
Register as: USER-SERVICE
    ↓
✅ Service REGISTERED
    ↓
Other services CAN discover User Service
```

---

## Key Configuration Details

### Eureka Server URL
```yaml
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```
- **URL:** http://localhost:8761/eureka/
- **Port:** 8761 (Service Discovery/Eureka Server)
- **Path:** /eureka/

### Service Instance Configuration
```yaml
eureka:
  instance:
    prefer-ip-address: true
    instance-id: ${spring.application.name}:${spring.application.instance_id:${random.value}}
```
- **prefer-ip-address:** Register with IP instead of hostname
- **instance-id:** Unique identifier for this service instance

---

## Service Architecture

```
┌─────────────────────────────────────┐
│    Eureka Service Registry           │
│    (Service Discovery Server)        │
│    Port: 8761                        │
│    URL: http://localhost:8761/eureka │
└──────────┬──────────────────────────┘
           │
     ┌─────┴─────┬────────────┐
     ▼           ▼            ▼
 USER-SERVICE  CONFIG-SERVER  GATEWAY
 (Port 8081)   (Port 9090)    (Port 8080)
 
 Each service:
 1. Reads Eureka URL from application.yml
 2. Registers with Eureka on startup
 3. Can discover other services via Eureka
```

---

## Complete Current Configuration

```yaml
spring:
  application:
    name: USER-SERVICE                    # Service name in Eureka

  config:
    import: optional:configserver:http://localhost:9090

  datasource:
    url: jdbc:postgresql://localhost:5432/userservice_db
    username: postgres
    password: postgres
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        jdbc:
          batch_size: 20
          fetch_size: 50
    show-sql: false
    open-in-view: false

server:
  port: 8081                            # User Service port

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/  # Eureka Server address
  instance:
    prefer-ip-address: true
    instance-id: ${spring.application.name}:${spring.application.instance_id:${random.value}}

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

---

## Verification Steps

### Step 1: Start Eureka Server
```bash
cd Service-Discovery
mvnw.cmd spring-boot:run
```

**Expected Output:**
```
Started ServiceDiscoveryApplication in ... seconds
Tomcat started on port(s): 8761 with context path '/eureka'
```

### Step 2: Start User Service
```bash
cd User-Service
mvnw.cmd spring-boot:run
```

**Expected Logs:**
```
[main] c.n.eureka.client.EurekaDiscoveryClient : Initializing Eureka in region us-east-1
[main] c.n.e.client.r.aws.AmazonEC2InstanceRegionProvider : Using EC2 instance data
[main] c.netflix.discovery.DiscoveryClient : Getting all instance registry data from the eureka server
[main] c.netflix.discovery.DiscoveryClient : The response status is 200
[main] c.netflix.discovery.DiscoveryClient : DiscoveryClient_USER-SERVICE/... registering service...
[main] c.netflix.discovery.DiscoveryClient : Completed get all instances from eureka server
[main] org.springframework.boot.web.embedded.tomcat.TomcatWebServer : Tomcat started on port(s): 8081
```

### Step 3: Verify Service is Registered
```bash
curl http://localhost:8761/eureka/apps/USER-SERVICE
```

**Expected Response:**
```xml
<application>
  <name>USER-SERVICE</name>
  <instance>
    <instanceId>USER-SERVICE:...</instanceId>
    <hostName>hostname</hostName>
    <app>USER-SERVICE</app>
    <ipAddr>192.168.x.x</ipAddr>
    <status>UP</status>
    ...
  </instance>
</application>
```

### Step 4: Check Eureka Dashboard
Open browser: http://localhost:8761/

You should see:
- **Instances currently registered with Eureka:**
  - USER-SERVICE (1 instance)
  - CONFIG-SERVER (if running)

---

## Troubleshooting

### Problem: User Service won't start

**Error:** `Cannot connect to Eureka`

**Check:**
1. Is Eureka Server running?
   ```bash
   curl http://localhost:8761/
   ```

2. Is port 8761 correct in application.yml?
   ```bash
   grep "defaultZone" application.yml
   # Should show: http://localhost:8761/eureka/
   ```

3. Is there a firewall blocking localhost:8761?

**Solution:**
- Start Eureka Server first
- Verify application.yml has correct URL
- Check firewall settings

### Problem: Service registered but with wrong status

**Check logs for:**
```
InstanceInfo status changed to OUT_OF_SERVICE
InstanceInfo status changed to DOWN
```

**Causes:**
- Health check failing
- Service crash
- Database not accessible

**Solutions:**
- Check database connection
- Verify health endpoint: http://localhost:8081/actuator/health
- Check application logs for errors

### Problem: Other services can't discover User Service

**Check:**
1. Is User Service registered?
   ```bash
   curl http://localhost:8761/eureka/apps/USER-SERVICE
   ```

2. Is status "UP"?
   ```bash
   curl http://localhost:8761/eureka/apps/USER-SERVICE/instance-id
   # Look for: <status>UP</status>
   ```

3. Does other service have correct Eureka config?

---

## Service Registry Ports

| Service | Port | Registry | Registry Port |
|---------|------|----------|---------------|
| User Service | 8081 | Eureka | 8761 |
| Config Server | 9090 | Eureka | 8761 |
| API Gateway | 8080 | Eureka | 8761 |
| Eureka Server | 8761 | Self | 8761 |

---

## Application Startup Sequence

```
1. Load application.yml
   ↓
2. Check Config Server (http://localhost:9090)
   ↓
3. Fetch remote config (if available)
   ↓
4. Initialize database connection
   ↓
5. Create tables (if needed)
   ↓
6. Start Eureka client
   ↓
7. Connect to Eureka (http://localhost:8761/eureka/)
   ↓
8. Register service as USER-SERVICE
   ↓
9. Start Tomcat on port 8081
   ↓
10. Service is ready to receive requests
```

---

## Summary

✅ **Problem:** Missing Eureka configuration
✅ **Solution:** Added complete application.yml
✅ **File:** src/main/resources/application.yml
✅ **Key Addition:** eureka.client.service-url.defaultZone

**Status:** Ready to verify service discovery

---

## Next Steps

1. **Rebuild:**
   ```bash
   mvnw.cmd clean install
   ```

2. **Start Eureka Server:**
   ```bash
   cd Service-Discovery
   mvnw.cmd spring-boot:run
   ```

3. **Start User Service:**
   ```bash
   cd User-Service
   mvnw.cmd spring-boot:run
   ```

4. **Verify Registration:**
   ```bash
   curl http://localhost:8761/eureka/apps/USER-SERVICE
   ```

5. **Check Dashboard:**
   Open http://localhost:8761/ in browser


