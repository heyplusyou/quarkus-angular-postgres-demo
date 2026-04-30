# Quarkus Angular PostgreSQL Demo

Small proof-of-concept repository showing:

- Quarkus backend with REST + JPA
- Angular frontend
- PostgreSQL started through Docker Compose
- Gradle-based backend build
- full-stack container workflow
- Angular dev proxy for `/api`

## Structure

- `backend/` Quarkus API
- `frontend/` Angular app
- `docker-compose.yml` PostgreSQL for local development

## Prerequisites

- Java 21
- Gradle 8.6+ (or use the included wrapper)
- Node.js 22+
- Docker

## Start PostgreSQL only

```bash
docker compose up -d postgres
```

This starts PostgreSQL on `localhost:5432` with:

- database: `exampledb`
- user: `postgres`
- password: `postgres`

## Run the backend

```bash
cd backend
./gradlew quarkusDev
```

The API will be available at `http://localhost:8080/api/tasks`.

## Run the frontend

Open a second terminal:

```bash
cd frontend
npm start
```

The app will be available at `http://localhost:4200`.

The Angular dev server proxies `/api/*` to `http://localhost:8080`, so the
frontend code uses relative API paths and does not need browser CORS setup.

## Run the full stack with Docker

```bash
docker compose up --build
```

This will expose:

- frontend: `http://localhost:4200`
- backend: `http://localhost:8080`
- postgres: `localhost:5432`

## What the demo does

- loads tasks from the Quarkus API
- stores them in PostgreSQL
- lets you create new tasks from Angular

## Stop PostgreSQL

```bash
docker compose down
```
