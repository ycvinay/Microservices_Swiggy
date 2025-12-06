$baseUrl = "http://localhost:8090"

function Test-Endpoint {
    param (
        [string]$Method,
        [string]$Uri,
        [string]$Body = $null,
        [string]$Description
    )

    Write-Host "Testing: $Description" -ForegroundColor Cyan
    try {
        $params = @{
            Method = $Method
            Uri = "$baseUrl$Uri"
            ContentType = "application/json"
            ErrorAction = "Stop"
        }
        if ($Body) {
            $params.Body = $Body
        }

        $response = Invoke-RestMethod @params
        Write-Host "Success!" -ForegroundColor Green
        return $response
    } catch {
        Write-Host "Failed: $_" -ForegroundColor Red
        if ($_.Exception.Response) {
            $reader = New-Object System.IO.StreamReader $_.Exception.Response.GetResponseStream()
            $responseBody = $reader.ReadToEnd()
            Write-Host "Response Body: $responseBody" -ForegroundColor Yellow
        }
        return $null
    }
}

# Generate random user
$randomInt = Get-Random -Minimum 1000 -Maximum 9999
$email = "test$randomInt@example.com"
Write-Host "Using email: $email" -ForegroundColor Gray

# 1. User Service
$userBody = @{
    name = "Test User"
    email = $email
    password = "password123"
    role = "USER"
    address = "123 Test St"
} | ConvertTo-Json
$user = Test-Endpoint -Method Post -Uri "/users/register" -Body $userBody -Description "Register User"

$tokenBody = @{
    username = $email
    password = "password123"
} | ConvertTo-Json
$token = Test-Endpoint -Method Post -Uri "/users/token" -Body $tokenBody -Description "Get Token"
Write-Host "Token: $token" -ForegroundColor Gray

# 2. Restaurant Service
$restaurant = Test-Endpoint -Method Post -Uri "/restaurants" -Body '{"name": "Pizza Hut", "address": "123 Food St", "cuisine": "Italian"}' -Description "Add Restaurant"
$menuItem = Test-Endpoint -Method Post -Uri "/restaurants/menu" -Body '{"restaurantId": 1, "name": "Pepperoni Pizza", "price": 15.99}' -Description "Add Menu Item"
Test-Endpoint -Method Get -Uri "/restaurants" -Description "Get All Restaurants"
Test-Endpoint -Method Get -Uri "/restaurants/1/menu" -Description "Get Menu"

# 3. Cart Service
$cartBody = @{
    productId = 1
    productName = "Pepperoni Pizza"
    quantity = 2
    price = 15.99
} | ConvertTo-Json
Test-Endpoint -Method Post -Uri "/cart/$email/add" -Body $cartBody -Description "Add to Cart"
Test-Endpoint -Method Get -Uri "/cart/$email" -Description "Get Cart"

# 4. Order Service
$orderBody = @{
    userId = $email
    restaurantId = 1
    items = @(
        @{
            productId = 1
            productName = "Pepperoni Pizza"
            quantity = 2
            price = 15.99
        }
    )
    totalAmount = 31.98
} | ConvertTo-Json
$order = Test-Endpoint -Method Post -Uri "/orders" -Body $orderBody -Description "Place Order"
if ($order) {
    Test-Endpoint -Method Get -Uri "/orders/$($order.id)" -Description "Get Order Details"
}

# 5. Payment Service (Triggered by Order, but checking manual endpoint)
Test-Endpoint -Method Post -Uri "/payment/pay" -Description "Manual Payment Trigger"

# 6. Delivery Service (Triggered by Order/Payment)
if ($order) {
    Write-Host "Waiting for delivery assignment (Kafka event processing)..." -ForegroundColor Yellow
    Start-Sleep -Seconds 3
    Test-Endpoint -Method Get -Uri "/delivery/$($order.id)" -Description "Get Delivery Status"
}

Write-Host "All tests completed." -ForegroundColor Magenta
