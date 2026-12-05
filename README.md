# Omnicart Online Shopping

Omnicart is a Java/Spring Boot microservices-based online shopping application. It separates user, product, order, payment, notification, and service-discovery concerns into independently deployable services.

## Technology Stack

- Java 21
- Spring Boot 4.1.1
- Spring Security with JWT and OAuth2 Resource Server
- Spring Data JPA
- Gradle Wrapper
- MySQL
- Netflix Eureka for service discovery
- Razorpay for payment processing
- AWS SES/SNS for notifications
- JUnit 5 and Mockito

## Microservices

| Module | Purpose | Database | Port |
|---|---|---|---|
| `omnicart-user-service` | User registration, authentication, authorization, permissions, and vendor management | `omnicart_user_db` | Configured with `/omnicart-user-service` context path |
| `omnicart-product-service` | Brand, category, product, and inventory management | `omnicart_product_db` | `8081` |
| `omnicart-order-service` | Order management and order tracking | `omnicart_order_db` | `8082` |
| `omnicart-payment-service` | Razorpay payment processing | `omnicart_payment_db` | Service default |
| `omnicart-notification-service` | Email and SMS notification management | AWS-backed | `8085` |
| `omnicart-service-discovery-server` | Eureka service registry | — | `8761` (typical Eureka default) |

## Repository Structure

```text
.
├── omnicart-user-service/
├── omnicart-product-service/
├── omnicart-order-service/
├── omnicart-payment-service/
├── omnicart-notification-service/
├── omnicart-service-discovery-server/
├── Postman-Collection/
├── omnicart_user_db.mwb
├── omnicart_product_db.mwb
└── omnicart_order_db.mwb
└── omnicart_payment_db.mwb
└── omnicart_notification_db.mwb
```

Each service is a standalone Gradle project with its own `build.gradle`, wrapper, source code, tests, and database schema assets. HTTP endpoint examples are collected in `Postman-Collection/`.

## Architecture

The services follow a layered architecture:

- Controllers expose REST APIs and remain thin.
- Services contain business logic.
- Repositories handle persistence through Spring Data JPA.
- DTOs transfer API request and response data.
- Lombok reduces boilerplate where appropriate.
- `@Transactional` is used for operations that require a transaction boundary.

Services use JWT-based security. Authentication is stateless, and resource-server services validate JWTs from the configured asymmetric key pair. Validate JWT issuer, signature, expiration, and audience.

## Database Setup

Create the MySQL databases used by the services:

```sql
CREATE DATABASE omnicart_user_db;
CREATE DATABASE omnicart_product_db;
CREATE DATABASE omnicart_order_db;
CREATE DATABASE omnicart_payment_db;
CREATE DATABASE omnicart_notification_db;
```

The default service configuration expects MySQL on `localhost:3306` with the username `root` and password `root`. Update `application.yaml` or supply environment-specific configuration before running the services.

Database design files are stored in the repository and service-specific `db_schema` directories:

- `omnicart-user-service/db_schema/`
- `omnicart-product-service/db_schema/`
- `omnicart-order-service/db_schema/`
- `omnicart-payment-service/db_schema/`
- `omnicart-notification-service/db_schema/`

## Prerequisites

- JDK 21
- MySQL 8 or compatible
- Gradle Wrapper included in each service
- Razorpay account for payment integration
- AWS credentials and configured SES/SNS resources for notifications
- Asymmetric JWT keys for authentication and resource-server validation

## Security Configuration

The user service issues tokens using the issuer `https://auth.omnicart.example`. Configure real issuer, audience, key, and credential values for deployment.

Required environment variables include:

```text
JWT_PRIVATE_KEY_LOCATION
JWT_PUBLIC_KEY_LOCATION
API_KEY
SECRET_KEY
```

Security requirements:

- Never store private keys or production credentials in source control.
- Never trust a user ID supplied by a client; obtain authenticated identity from `SecurityContextHolder`.
- Configure public-key validation consistently across resource-server services.

## Running the Application

Start MySQL and create the required databases first.

### 1. Start the service discovery server

```bash
cd omnicart-service-discovery-server
./gradlew bootRun
```

Eureka is normally available at `http://localhost:8761`.

### 2. Start the domain services

Run each service in a separate terminal:

```bash
cd omnicart-user-service
./gradlew bootRun

cd omnicart-product-service
./gradlew bootRun

cd omnicart-order-service
./gradlew bootRun

cd omnicart-payment-service
./gradlew bootRun

cd omnicart-notification-service
./gradlew bootRun
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Testing

Run the test suite for an individual service:

```bash
./gradlew test
```

Execute the command from the directory of the service you want to test. Tests use JUnit 5 and Mockito, with integration tests for repository and API workflows where applicable.

## Development Guidelines

- Follow layered architecture and SOLID principles.
- Use constructor injection and DTOs.
- Keep controllers thin and put business logic in service implementations.
- Use repositories for persistence.
- Validate and sanitize external input.
- Handle exceptions consistently.
- Add tests for new behavior without weakening or modifying existing tests.
- Review security implications for every change.
