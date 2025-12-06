$services = @(
    "config-server",
    "eureka-server",
    "api-gateway",
    "user-service",
    "restaurant-service",
    "cart-service",
    "order-service",
    "payment-service",
    "delivery-service"
)

foreach ($service in $services) {
    Write-Host "Building $service..."
    Push-Location $service
    mvn clean package -DskipTests
    if ($LASTEXITCODE -ne 0) {
        Write-Error "Build failed for $service"
        Pop-Location
        exit 1
    }
    Pop-Location
}

Write-Host "All services built successfully!"
