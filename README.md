# TenderTrack

A tender management system for storing and searching tender items for rate comparison.

## Project Structure

```
TenderTrack/
├── backend/          # Spring Boot REST API
├── frontend/         # React + TypeScript UI
├── docker-compose.yml
└── README.md
```

## Technology Stack

### Backend
- Java 17+
- Spring Boot 3.x
- Spring Data JPA
- PostgreSQL/MySQL
- Spring Security
- Maven

### Frontend
- React 18+
- TypeScript
- Vite/Create React App
- Axios for API calls
- Tailwind CSS or Material-UI

## Getting Started

### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### Frontend Setup
```bash
cd frontend
npm install
npm start
```

## Features (Planned)
- [ ] Tender item CRUD operations
- [ ] Advanced search and filtering
- [ ] Rate comparison across tenders
- [ ] User authentication & authorization
- [ ] Tender categorization
- [ ] Export functionality
- [ ] Audit logs

## License
Proprietary

