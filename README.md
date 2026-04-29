# Microservices Backend System

A distributed microservices architecture built with Spring Boot, implementing an order and shipping management system for an imaginary web shop.

## Architecture

```
Client
  └── Auth Service        (port 9000)  - JWT token issuance
  └── Discovery Server    (port 8761)  - Eureka service registry
  └── Order Service       (port 8080)  - Order management
        └──→ Shipping Service (port 8090)  - Package tracking
```

## Services

| Service          | Port | Description             |
| ---------------- | ---- | ----------------------- |
| Discovery Server | 8761 | Eureka service registry |
| Auth Service     | 9000 | JWT token issuance      |
| Order Service    | 8080 | Order management        |
| Shipping Service | 8090 | Package tracking        |

## Tech Stack

- **Java / Spring Boot**
- **Spring Cloud Netflix Eureka** — service discovery
- **Spring Security + JWT** — federated authentication
- **OpenFeign** — service-to-service communication
- **OpenAPI / Swagger** — spec-based REST API generation

## Key Features

- Federated authentication with JWT token propagation across services
- Service discovery and dynamic registration via Eureka
- Aggregated order query (Order Service → Shipping Service via Feign Client)
- OpenAPI specification-driven REST API generation

## Running the Project

1. Generate RSA key pair by running the key-generator application

2. Configure keys in each service `application.yml`:

```yaml
# Auth Service
token:
  secret:
    privateKey: <your-private-key>

# Order & Shipping Service
token:
  secret:
    publicKey: <your-public-key>
```

3. Start services in this order:

```
1. Discovery Server  → http://localhost:8761
2. Auth Service      → http://localhost:9000
3. Order Service     → http://localhost:8080
4. Shipping Service  → http://localhost:8090
```

4. Verify all services are registered at: `http://localhost:8761`

## API Usage

### Authenticate

```bash
POST http://localhost:9000/api/v1/login
Content-Type: application/json

{
  "email": "david.brown@users.com",
  "password": "password"
}
```

### Get Order

```bash
GET http://localhost:8080/api/v1/orders/1
Authorization: Bearer <token>
```

### Get Aggregated Order (Order + Package)

```bash
GET http://localhost:8080/api/v1/aggregatedorders/1
Authorization: Bearer <token>
```

### Track Package

```bash
GET http://localhost:8090/api/v1/packages/1001
Authorization: Bearer <token>
```

## JWT Token

Decode your token at [jwt.io](https://jwt.io) to inspect:

- `sub` — user email
- `roles` — user roles
- `iat` — issued at
- `exp` — expiration
