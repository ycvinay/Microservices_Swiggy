# 🍕 Food Delivery Microservices System

A scalable, production-ready food delivery system built with Spring Boot microservices architecture, featuring event-driven communication via Apache Kafka.

## 🏗️ Architecture Overview

This system implements a complete food delivery platform similar to Zomato/Swiggy with the following microservices:

### Microservices
1. **API Gateway** (Port: 8080) - Entry point for all client requests
2. **Eureka Server** (Port: 8761) - Service discovery and registration
3. **Config Server** (Port: 8888) - Centralized configuration management
4. **User Service** (Port: 8081) - User authentication & JWT token generation
5. **Restaurant Service** (Port: 8082) - Restaurant and menu management
6. **Cart Service** (Port: 8083) - Shopping cart operations
7. **Order Service** (Port: 8084) - Order processing and management
8. **Payment Service** (Port: 8085) - Payment processing with transaction history
9. **Delivery Service** (Port: 8086) - Delivery assignment and tracking

### Infrastructure
- **MySQL** - Relational database for data persistence
- **Redis** - Caching layer for improved performance
- **Apache Kafka** - Event streaming platform for async communication
- **Zookeeper** - Kafka cluster coordination

## 🚀 Technology Stack

- **Backend**: Spring Boot 3.2.0, Java 17
- **Database**: MySQL 8.0
- **Caching**: Redis
- **Message Broker**: Apache Kafka
- **Service Discovery**: Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Configuration**: Spring Cloud Config
- **Containerization**: Docker & Docker Compose

## 📊 Event-Driven Architecture

```
Order Service → order-events → Payment Service → payment-events → Delivery Service
      ✅              ✅              ✅                  ✅               ✅
```

Kafka topics ensure decoupled, asynchronous communication between services.

## 🛠️ Prerequisites

- Java 17+
- Maven 3.6+
- Docker & Docker Compose
- PowerShell (for scripts)

## 🚦 Quick Start

### 1. Clone the Repository
```bash
git clone <your-repo-url>
cd food-delivery-system
```

### 2. Build All Services
```powershell
.\build_all.ps1
```

### 3. Start Infrastructure & Services
```powershell
docker-compose up -d
```

### 4. Verify Services are Running
Check Eureka Dashboard: http://localhost:8761

All services should be registered and showing as UP.

### 5. Run Endpoint Tests
```powershell
.\test_endpoints.ps1
```

## 📝 Database Setup

The system automatically creates the following databases:
- `food_users` - User authentication data
- `food_restaurants` - Restaurant and menu data
- `food_cart` - Shopping cart data
- `food_orders` - Order information
- `food_payments` - Payment transaction history
- `food_delivery` - Delivery tracking data

Tables are auto-created via JPA with `ddl-auto: update`.

## 🔐 Security

- JWT-based authentication
- Password encryption with BCrypt
- Sensitive configurations managed via Spring Cloud Config
- API Gateway filters for authentication

## 📡 API Endpoints

### User Service
- `POST /users/register` - Register new user
- `POST /users/token` - Generate JWT token
- `POST /users/validate` - Validate token

### Restaurant Service
- `POST /restaurants` - Add restaurant
- `GET /restaurants` - List all restaurants
- `POST /restaurants/menu` - Add menu item
- `GET /restaurants/{id}/menu` - Get restaurant menu

### Cart Service
- `POST /cart/{userId}/add` - Add item to cart
- `GET /cart/{userId}` - Get user's cart
- `DELETE /cart/{userId}/clear` - Clear cart

### Order Service
- `POST /orders` - Place order
- `GET /orders/{id}` - Get order details
- `PUT /orders/{id}/status` - Update order status

### Payment Service
- `POST /payment/pay` - Manual payment trigger
- Payment events handled via Kafka automatically

### Delivery Service
- `GET /delivery/{orderId}` - Get delivery status
- `PUT /delivery/{orderId}/status` - Update delivery status

## 🧪 Testing

Run the automated endpoint test suite:
```powershell
.\test_endpoints.ps1
```

This tests all 12 critical endpoints and validates the complete workflow:
1. User registration
2. Authentication
3. Restaurant & menu management
4. Cart operations
5. Order placement
6. Payment processing (Kafka event)
7. Delivery assignment (Kafka event)

## 📦 Project Structure

```
food-delivery-system/
├── api-gateway/
├── eureka-server/
├── config-server/
├── user-service/
├── restaurant-service/
├── cart-service/
├── order-service/
├── payment-service/
├── delivery-service/
├── docker-compose.yml
├── build_all.ps1
└── test_endpoints.ps1
```

## 🔧 Configuration

### Application Ports
All services run behind the API Gateway on port 8090, but can also be accessed directly:
- Gateway: 8080 → 8090
- Eureka: 8761
- Config Server: 8888
- Individual services: 8081-8086

### Kafka Configuration
- Bootstrap Servers: `kafka:9092`
- Topics: `order-events`, `payment-events`
- Consumer Groups: `payment-group`, `delivery-group`

## 🐛 Troubleshooting

### Services not starting
1. Ensure Docker is running
2. Check if ports 8080-8090 are available
3. Verify MySQL and Kafka containers are healthy

### Kafka connection issues
Ensure services use `kafka:9092` (not `localhost:9092`) for Docker networking.

### Database connection issues
Check MySQL container logs and ensure credentials match in config files.

## 📈 Performance Optimizations

- Redis caching for frequently accessed data
- Kafka for async event processing
- Connection pooling for databases
- Service-level load balancing via Eureka

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👥 Authors

- Your Name - Initial work

## 🎯 Future Enhancements

- [ ] Add frontend UI (React/Angular)
- [ ] Implement rate limiting
- [ ] Add monitoring with Prometheus & Grafana
- [ ] Implement distributed tracing (Zipkin/Jaeger)
- [ ] Add API documentation (Swagger/OpenAPI)
- [ ] Implement circuit breakers (Resilience4j)
- [ ] Add comprehensive integration tests
- [ ] Kubernetes deployment manifests

## 📞 Support

For issues and questions, please open a GitHub issue.

---

**Built with ❤️ using Spring Boot Microservices**
