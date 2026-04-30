# Quarkus Angular PostgreSQL Demo

Small proof-of-concept repository showing:

- Quarkus backend with REST + JPA
- Angular frontend
- PostgreSQL started through Docker Compose

## Structure

- `backend/` Quarkus API
- `frontend/` Angular app
- `docker-compose.yml` PostgreSQL for local development

## Prerequisites

- Java 21
- Maven 3.9+
- Node.js 22+
- Docker

## Start PostgreSQL

```bash
docker compose up -d
```

This starts PostgreSQL on `localhost:5432` with:

- database: `exampledb`
- user: `postgres`
- password: `postgres`

## Run the backend

```bash
cd backend
./mvnw quarkus:dev
```

The API will be available at `http://localhost:8080/api/tasks`.

## Run the frontend

Open a second terminal:

```bash
cd frontend
npm install
npm start
```

The app will be available at `http://localhost:4200`.

## What the demo does

- loads tasks from the Quarkus API
- stores them in PostgreSQL
- lets you create new tasks from Angular

## Stop PostgreSQL

```bash
docker compose down
```
