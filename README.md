# Grade Calculator Project

This repository contains a Spring Boot backend and a frontend application for managing student grade calculations.

## Project Structure

- `grade-calculator-backend/` - Spring Boot backend
- `grade-calculator-frontend/` - frontend app

## Description

The backend exposes GraphQL APIs to store and query student marks. The frontend interacts with these APIs to display student grade summaries and report cards.

## Prerequisites

- Java JDK 17 or later (latest LTS recommended)
- Maven 3.6+ for the backend
- Node.js 18+ and npm for the frontend
- PostgreSQL database for backend data storage

## Backend Setup

1. Copy the placeholder config:

```bash
cp grade-calculator-backend/src/main/resources/application.properties.example grade-calculator-backend/src/main/resources/application.properties
```

2. Update the database settings in `grade-calculator-backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/<DB_NAME>
spring.datasource.username=<DB_USERNAME>
spring.datasource.password=<DB_PASSWORD>
```

3. Build and run the backend:

```bash
cd grade-calculator-backend
mvn clean package
mvn spring-boot:run
```

The backend starts on `http://localhost:8080` by default.

## Frontend Setup

1. Install dependencies:

```bash
cd grade-calculator-frontend
npm install
```

2. Start the frontend:

```bash
npm run dev
```

Open the URL shown by the dev server, usually `http://localhost:5173`.

## Notes

- The repository includes `.gitignore` to exclude build artifacts, IDE files, and private config files.
- Do not commit `grade-calculator-backend/src/main/resources/application.properties` with real credentials.
