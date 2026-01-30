# Cloud-Native API Gateway

Production-ready microservices API Gateway built with Spring Cloud Gateway, featuring JWT authentication, request tracing, and distributed service routing.

## Architecture
- **Gateway Service (8080):** Routes requests, handles auth, adds request IDs
- **User Service (8081):** User management with JWT validation
- **Order Service (8082):** Order processing service

## Features
- ✅ OAuth2/JWT authentication via Keycloak
- ✅ Request ID tracking with latency logging
- ✅ Path-based routing with rewrite rules
- ✅ Actuator endpoints for monitoring
- ✅ Reactive WebFlux for high concurrency

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- Docker & Docker Compose (for Keycloak)

### Run with Docker Compose
```bash
docker-compose up -d
```

### Or run locally
```bash
# Terminal 1 - Start Keycloak
docker run -p 8089:8080 -e KEYCLOAK_ADMIN=admin -e KEYCLOAK_ADMIN_PASSWORD=admin quay.io/keycloak/keycloak:latest start-dev

# Terminal 2 - Gateway
cd gateway/gateway-service && mvn spring-boot:run

# Terminal 3 - User Service  
cd User/user-service && mvn spring-boot:run

# Terminal 4 - Order Service
cd Order/order-service && mvn spring-boot:run
```
### Test the Gateway
```bash
# Get Keycloak token
TOKEN=$(curl -X POST http://localhost:8089/realms/veriprotocol/protocol/openid-connect/token \
  -d "client_id=my-client" \
  -d "client_secret=<secret>" \
  -d "grant_type=client_credentials" | jq -r '.access_token')

# Call protected endpoint
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/users/me
```
## Configuration
See `application.yml` in each service for configuration options.
```
