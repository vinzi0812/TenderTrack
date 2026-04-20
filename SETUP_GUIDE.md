# TenderTrack Setup Guide

This guide will help you set up and run the TenderTrack project locally.

## Project Overview

TenderTrack is a tender management system that allows organizations to:
- Store and manage tender information
- Maintain items for each tender
- Search and compare rates across tenders
- Track tender status and closing dates

## Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      Frontend (React + TypeScript)           │
│                    Running on http://localhost:5173          │
└────────────────────────────┬────────────────────────────────┘
                             │
                    API Calls (Axios)
                             │
┌────────────────────────────┴────────────────────────────────┐
│                   Backend (Spring Boot)                       │
│                   Running on http://localhost:8080/api        │
│                                                               │
│  ├─ REST API Controllers                                      │
│  ├─ Business Logic Services                                   │
│  ├─ Data Access Layer (JPA Repositories)                      │
│  └─ Database (H2 or PostgreSQL)                              │
└─────────────────────────────────────────────────────────────┘
```

## Prerequisites

- **Java 17+**: [Download](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+**: [Download](https://maven.apache.org/download.cgi)
- **Node.js 16+ and npm**: [Download](https://nodejs.org/)
- **Git**: [Download](https://git-scm.com/)
- **Docker & Docker Compose** (optional, for PostgreSQL): [Download](https://www.docker.com/)

## Quick Start

### 1. Start the Backend

```bash
# Navigate to backend directory
cd backend

# Install dependencies and build
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start at `http://localhost:8080/api`

**API Documentation:**
- Swagger UI (when added): `http://localhost:8080/api/swagger-ui.html`
- H2 Console: `http://localhost:8080/api/h2-console`

### 2. Start the Frontend

In a new terminal:

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install

# Run the development server
npm run dev
```

The frontend will start at `http://localhost:5173`

### 3. Access the Application

Open your browser and navigate to `http://localhost:5173`

## Using PostgreSQL (Optional)

For production-like setup:

```bash
# Start PostgreSQL with Docker Compose
docker-compose up -d

# Wait for PostgreSQL to be ready (about 10 seconds)

# Run backend with PostgreSQL
mvn spring-boot:run -Dspring-boot.run.arguments='--spring.profiles.active=prod'
```

To stop PostgreSQL:

```bash
docker-compose down
```

To clean up volumes:

```bash
docker-compose down -v
```

## Project Structure

```
TenderTrack/
├── backend/                          # Spring Boot REST API
│   ├── src/main/java/com/tendertrack/
│   │   ├── controller/              # REST endpoints
│   │   ├── service/                 # Business logic
│   │   ├── repository/              # Data access
│   │   ├── entity/                  # JPA entities
│   │   ├── dto/                     # Data transfer objects
│   │   └── TenderTrackBackendApplication.java
│   ├── src/main/resources/
│   │   ├── application.properties    # Development config (H2)
│   │   └── application-prod.properties  # Production config (PostgreSQL)
│   ├── pom.xml                       # Maven configuration
│   └── README.md
│
├── frontend/                         # React + TypeScript
│   ├── src/
│   │   ├── components/              # React components
│   │   ├── services/                # API service layer
│   │   ├── types/                   # TypeScript interfaces
│   │   ├── App.tsx                  # Main app component
│   │   ├── main.tsx                 # Entry point
│   │   ├── index.css                # Global styles
│   │   └── App.css                  # Component styles
│   ├── public/                      # Static assets
│   ├── index.html                   # HTML template
│   ├── package.json                 # npm dependencies
│   ├── tsconfig.json                # TypeScript config
│   ├── vite.config.ts               # Vite config
│   └── README.md
│
├── docker-compose.yml               # PostgreSQL setup
└── README.md
```

## API Endpoints

### Tenders

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/v1/tenders` | List all tenders |
| GET | `/v1/tenders/{id}` | Get tender by ID |
| POST | `/v1/tenders` | Create new tender |
| PUT | `/v1/tenders/{id}` | Update tender |
| DELETE | `/v1/tenders/{id}` | Delete tender |
| GET | `/v1/tenders/search/keyword?keyword=text` | Search tenders |
| GET | `/v1/tenders/category/{category}` | Tenders by category |
| GET | `/v1/tenders/status/{status}` | Tenders by status |

### Tender Items

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/v1/tender-items/tender/{tenderId}` | Items of a tender |
| GET | `/v1/tender-items/{id}` | Get item by ID |
| POST | `/v1/tender-items` | Create new item |
| PUT | `/v1/tender-items/{id}` | Update item |
| DELETE | `/v1/tender-items/{id}` | Delete item |
| GET | `/v1/tender-items/search/keyword?keyword=text` | Search items |
| GET | `/v1/tender-items/category/{category}` | Items by category |
| GET | `/v1/tender-items/category/{category}/sorted-by-rate` | Items sorted by rate |
| GET | `/v1/tender-items/rate-range?minRate=X&maxRate=Y` | Items in rate range |

## Sample API Requests

### Create a Tender

```bash
curl -X POST http://localhost:8080/api/v1/tenders \
  -H "Content-Type: application/json" \
  -d '{
    "tenderNumber": "TENDER-2024-001",
    "title": "Office Supplies",
    "description": "Procurement of office supplies",
    "category": "Supplies",
    "createdDate": "2024-01-01T10:00:00",
    "closingDate": "2024-02-01T17:00:00",
    "status": "Open"
  }'
```

### Create a Tender Item

```bash
curl -X POST http://localhost:8080/api/v1/tender-items \
  -H "Content-Type: application/json" \
  -d '{
    "tenderId": 1,
    "itemCode": "ITEM-001",
    "itemName": "A4 Paper",
    "unit": "Ream",
    "quantity": 100,
    "rate": 250.00,
    "specification": "80 GSM, White",
    "category": "Supplies"
  }'
```

## Development Workflow

1. **Backend Development**
   - Edit files in `backend/src/main/java/com/tendertrack/`
   - Changes are auto-reloaded during `mvn spring-boot:run`
   - Use H2 console for database inspection

2. **Frontend Development**
   - Edit files in `frontend/src/`
   - Hot reload is enabled with Vite
   - API calls are proxied to backend via vite.config.ts

3. **Testing**
   - Backend: Run tests with `mvn test`
   - Frontend: Run tests with `npm test` (when added)

## Troubleshooting

### Backend won't start
```bash
# Check if port 8080 is in use
lsof -i :8080

# If occupied, kill the process or change server.port in application.properties
```

### Frontend shows "Cannot GET /api/..."
- Ensure backend is running on `http://localhost:8080`
- Check vite.config.ts proxy settings
- Check browser console for CORS errors

### Database errors
- For H2: Check `http://localhost:8080/api/h2-console`
- For PostgreSQL: Ensure Docker containers are running
  ```bash
  docker-compose ps
  ```

### Port conflicts
- Backend default: 8080 (change in `application.properties`)
- Frontend default: 5173 (change in `vite.config.ts`)
- PostgreSQL default: 5432
- pgAdmin default: 5050

## Next Steps

1. **Authentication**: Implement JWT-based authentication
2. **Testing**: Add unit and integration tests
3. **Documentation**: Add Swagger/OpenAPI documentation
4. **Validation**: Add input validation and error handling
5. **Deployment**: Containerize and deploy to cloud
6. **CI/CD**: Set up GitHub Actions or similar
7. **Monitoring**: Add logging and monitoring

## Useful Commands

```bash
# Backend
cd backend
mvn clean install          # Build
mvn spring-boot:run        # Run
mvn test                   # Test
mvn clean                  # Clean

# Frontend
cd frontend
npm install               # Install dependencies
npm run dev              # Development server
npm run build            # Production build
npm run preview          # Preview build
npm run lint             # Linting

# Docker
docker-compose up -d     # Start services
docker-compose down      # Stop services
docker-compose logs -f   # View logs
```

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [React Documentation](https://react.dev)
- [TypeScript Documentation](https://www.typescriptlang.org)
- [PostgreSQL Documentation](https://www.postgresql.org/docs)
- [Maven Documentation](https://maven.apache.org/guides)

## Support

For issues or questions, please refer to:
- Backend README: `backend/README.md`
- Frontend README: `frontend/README.md`
- Project issues tracker

---

**Version**: 1.0.0
**Last Updated**: April 2024

