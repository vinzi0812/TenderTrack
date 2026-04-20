# TenderTrack Backend

Spring Boot REST API for TenderTrack - Tender Management System

## Prerequisites

- Java 17+
- Maven 3.6+
- PostgreSQL 12+ (optional, H2 is configured for development)

## Project Structure

```
backend/
├── src/main/java/com/tendertrack/
│   ├── entity/           # JPA entities
│   ├── repository/       # Spring Data JPA repositories
│   ├── service/          # Business logic services
│   ├── controller/       # REST API controllers
│   └── dto/              # Data Transfer Objects
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## Getting Started

### 1. Clone and Setup

```bash
cd backend
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080/api`

### 4. H2 Database Console (Development)

Access the H2 console at `http://localhost:8080/api/h2-console`

- JDBC URL: `jdbc:h2:mem:tendertrackdb`
- User: `sa`
- Password: (leave empty)

## API Endpoints

### Tender Endpoints

- `GET /v1/tenders` - Get all tenders
- `GET /v1/tenders/{id}` - Get tender by ID
- `POST /v1/tenders` - Create new tender
- `PUT /v1/tenders/{id}` - Update tender
- `DELETE /v1/tenders/{id}` - Delete tender
- `GET /v1/tenders/search/keyword?keyword=xyz` - Search tenders
- `GET /v1/tenders/category/{category}` - Find tenders by category
- `GET /v1/tenders/status/{status}` - Find tenders by status

### Tender Item Endpoints

- `GET /v1/tender-items/tender/{tenderId}` - Get items for a tender
- `GET /v1/tender-items/{id}` - Get item by ID
- `POST /v1/tender-items` - Create new item
- `PUT /v1/tender-items/{id}` - Update item
- `DELETE /v1/tender-items/{id}` - Delete item
- `GET /v1/tender-items/search/keyword?keyword=xyz` - Search items
- `GET /v1/tender-items/category/{category}` - Find items by category
- `GET /v1/tender-items/category/{category}/sorted-by-rate` - Find items by category sorted by rate
- `GET /v1/tender-items/rate-range?minRate=100&maxRate=1000` - Find items by rate range

## Database Configuration

### Development (H2)

Database is automatically configured in `application.properties`

### Production (PostgreSQL)

Update `application.properties` or use `application-prod.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tendertrack
spring.datasource.username=tendertrack
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## Docker Setup

Use Docker Compose to run PostgreSQL:

```bash
cd ..
docker-compose up -d
```

Then update `application.properties` to use PostgreSQL.

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- PostgreSQL / H2
- JWT Authentication (JJWT)
- Lombok
- Maven

## License

Proprietary

