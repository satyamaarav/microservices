# PowerShell Service Discovery Diagnostic Script

Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "SERVICE DISCOVERY (EUREKA) DIAGNOSTIC CHECK" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

# Function to test endpoint
function Test-ServiceEndpoint {
    param(
        [string]$Url,
        [string]$ServiceName
    )

    Write-Host "Testing: $ServiceName" -ForegroundColor Yellow
    Write-Host "URL: $Url" -ForegroundColor Gray

    try {
        $response = Invoke-WebRequest -Uri $Url -TimeoutSec 3 -ErrorAction Stop
        Write-Host "Status: $($response.StatusCode) - $($response.StatusDescription)" -ForegroundColor Green
    }
    catch {
        Write-Host "Status: FAILED - $($_.Exception.Message)" -ForegroundColor Red
    }
    Write-Host ""
}

# Function to check port
function Test-Port {
    param(
        [string]$Computer = "localhost",
        [int]$Port,
        [string]$Service
    )

    Write-Host "Checking: $Service on $Computer`:$Port" -ForegroundColor Yellow

    try {
        $tcp = New-Object System.Net.Sockets.TcpClient
        $tcp.Connect($Computer, $Port)

        if ($tcp.Connected) {
            Write-Host "Status: RUNNING ✓" -ForegroundColor Green
            $tcp.Close()
            return $true
        }
    }
    catch {
        Write-Host "Status: NOT RUNNING ✗" -ForegroundColor Red
        return $false
    }
    Write-Host ""
    return $false
}

Write-Host "STEP 1: CHECK REQUIRED SERVICES" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

$eurekaRunning = Test-Port -Computer "localhost" -Port 8761 -Service "Eureka Server (Service Discovery)"
$userServiceRunning = Test-Port -Computer "localhost" -Port 8081 -Service "User Service"
$postgresRunning = Test-Port -Computer "localhost" -Port 5432 -Service "PostgreSQL"

Write-Host ""
Write-Host "STEP 2: VERIFY EUREKA SERVER" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

if ($eurekaRunning) {
    Write-Host "Eureka Server is RUNNING" -ForegroundColor Green
    Write-Host ""

    # Test Eureka endpoints
    Test-ServiceEndpoint -Url "http://localhost:8761/" -ServiceName "Eureka Dashboard"
    Test-ServiceEndpoint -Url "http://localhost:8761/eureka/apps" -ServiceName "Eureka Apps Registry"
}
else {
    Write-Host "Eureka Server is NOT RUNNING" -ForegroundColor Red
    Write-Host "You must start Eureka Server first!" -ForegroundColor Yellow
    Write-Host ""
}

Write-Host ""
Write-Host "STEP 3: CHECK USER SERVICE REGISTRATION" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

if ($eurekaRunning) {
    Write-Host "Checking if User Service is registered in Eureka..." -ForegroundColor Yellow

    try {
        $response = Invoke-WebRequest -Uri "http://localhost:8761/eureka/apps/USER-SERVICE" -TimeoutSec 3 -ErrorAction Stop

        if ($response.StatusCode -eq 200) {
            Write-Host "Status: User Service IS REGISTERED ✓" -ForegroundColor Green

            # Extract instance info
            if ($response.Content -match "<status>([^<]+)</status>") {
                $status = $matches[1]
                Write-Host "Instance Status: $status" -ForegroundColor Green
            }

            if ($response.Content -match "<ipAddr>([^<]+)</ipAddr>") {
                $ip = $matches[1]
                Write-Host "IP Address: $ip" -ForegroundColor Green
            }

            if ($response.Content -match "<port enabled=[^>]*>([^<]+)</port>") {
                $port = $matches[1]
                Write-Host "Port: $port" -ForegroundColor Green
            }
        }
        else {
            Write-Host "Status: Not registered (Response: $($response.StatusCode))" -ForegroundColor Yellow
        }
    }
    catch {
        Write-Host "Status: User Service NOT REGISTERED ✗" -ForegroundColor Red
        Write-Host "Reason: $($_.Exception.Message)" -ForegroundColor Yellow
        Write-Host ""
        Write-Host "Possible causes:" -ForegroundColor Yellow
        Write-Host "  1. User Service has not started yet" -ForegroundColor Gray
        Write-Host "  2. application.yml is missing Eureka configuration" -ForegroundColor Gray
        Write-Host "  3. User Service failed to connect to Eureka" -ForegroundColor Gray
    }
}
else {
    Write-Host "Cannot check registration - Eureka Server is not running" -ForegroundColor Red
}

Write-Host ""
Write-Host "STEP 4: VERIFY USER SERVICE ENDPOINTS" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

if ($userServiceRunning) {
    Write-Host "User Service is RUNNING" -ForegroundColor Green
    Write-Host ""

    Test-ServiceEndpoint -Url "http://localhost:8081/actuator/health" -ServiceName "User Service Health"
    Test-ServiceEndpoint -Url "http://localhost:8081/api/users" -ServiceName "User Service API"
}
else {
    Write-Host "User Service is NOT RUNNING" -ForegroundColor Red
    Write-Host "Start with: mvnw.cmd spring-boot:run" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "STEP 5: SUMMARY" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host ""

Write-Host "Service Status Summary:" -ForegroundColor Yellow
Write-Host "  Eureka Server (8761):  $(if ($eurekaRunning) {'✓ RUNNING'} else {'✗ NOT RUNNING'})" -ForegroundColor $(if ($eurekaRunning) {'Green'} else {'Red'})
Write-Host "  User Service (8081):   $(if ($userServiceRunning) {'✓ RUNNING'} else {'✗ NOT RUNNING'})" -ForegroundColor $(if ($userServiceRunning) {'Green'} else {'Red'})
Write-Host "  PostgreSQL (5432):     $(if ($postgresRunning) {'✓ RUNNING'} else {'✗ NOT RUNNING'})" -ForegroundColor $(if ($postgresRunning) {'Green'} else {'Red'})

Write-Host ""
Write-Host "Configuration Files:" -ForegroundColor Yellow
Write-Host "  User Service Config: src/main/resources/application.yml" -ForegroundColor Gray
Write-Host "  Check for: eureka.client.service-url.defaultZone" -ForegroundColor Gray

Write-Host ""
Write-Host "Quick Links:" -ForegroundColor Yellow
Write-Host "  Eureka Dashboard:  http://localhost:8761/" -ForegroundColor Gray
Write-Host "  User Service:      http://localhost:8081/api/users" -ForegroundColor Gray
Write-Host "  User Health:       http://localhost:8081/actuator/health" -ForegroundColor Gray

Write-Host ""
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan
Write-Host "DIAGNOSTIC CHECK COMPLETE" -ForegroundColor Cyan
Write-Host "═══════════════════════════════════════════════════════" -ForegroundColor Cyan

