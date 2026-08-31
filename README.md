<<<<<<< HEAD
# DOMAINVERSE – Multi-Domain Specialised Industry Management Platform

Enterprise-grade full-stack platform providing specialised software solutions for 11 industry domains.

## Phase 1 Status: COMPLETE

### What is included

**Backend (Spring Boot 3.2 + Java 17)**
- Project structure with layered architecture (Entity, DTO, Repository, Service, Controller, Security, Config, Exception)
- MySQL configuration (`domainverse_db`)
- JWT Authentication (access + refresh tokens)
- User Registration & Login
- Role-Based Access Control (9 system roles)
- Permission management (21 permissions)
- Domain registry (11 industry domains)
- User management CRUD with search, pagination, filtering
- Audit logging foundation
- Global exception handling
- Data initializer (admin user, roles, permissions, domains)
- REST APIs under `/api/auth`, `/api/users`, `/api/roles`, `/api/domains`, `/api/dashboard`

**Frontend (React + Vite)**
- Modern enterprise UI
- Login / Register pages
- JWT-protected routes
- Sidebar navigation (all 11 domains listed; modules marked "Soon")
- Top navbar with user menu
- Dashboard with live stats and domain cards
- Users management page (search, table, pagination)
- Auth context, API interceptors with token refresh
- Responsive layout (mobile / tablet / desktop)

### Default credentials

| Username | Password   | Role        |
|----------|------------|-------------|
| admin    | Admin@123  | SUPER_ADMIN |

### Technology Stack

| Layer    | Technology                          |
|----------|-------------------------------------|
| Frontend | React 19, Vite, React Router, Axios, React Icons, Recharts |
| Backend  | Java 17, Spring Boot 3.2, Spring Security, JWT, Spring Data JPA |
| Database | MySQL (`domainverse_db`)            |

### How to run

**Backend**
```bash
cd backend
# Ensure MySQL is running and create DB or rely on createDatabaseIfNotExist
# Update application.properties if needed (username/password)
mvn spring-boot:run
```

**Frontend**
```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173

### Next phases

- Phase 2: FinTech Domain
- Phase 3: Healthcare Domain
- Phase 4: Cybersecurity + Networking
- Phases 5–11: Remaining domains
- Phase 12: Advanced Reports, Analytics, Notifications, Audit Logs, Settings

---
DomainVerse © 2024–2026
=======
# EnterprisePro ERP

EnterprisePro ERP is a full-stack enterprise resource planning application for operations, sales, finance, procurement, inventory, HR, and system administration.

## Overview

This repository contains:

- Backend: Spring Boot 3 + Java 17 + JPA + JWT + MySQL/H2
- Frontend: React + Vite + Tailwind CSS
- Database support: MySQL and embedded H2 for local development
- API docs: Swagger/OpenAPI via SpringDoc

## Prerequisites

- Java 17 or newer
- Maven 3.9+
- Node.js 18 or newer
- npm 9 or newer
- MySQL 8.x (optional for production profile)

## Installation

### 1) Clone the repository

```bash
git clone <repository-url>
cd enterprisepro-erp
```

### 2) Install frontend dependencies

```bash
npm install --prefix frontend
```

### 3) Configure environment

The backend reads configuration from `backend/src/main/resources/application.properties` and optional profile-specific files such as `application-mysql.properties`.

For local development, make sure the database connection settings are valid. By default, the app uses an H2 in-memory database unless a MySQL profile is selected.

## Build

### Backend

```bash
mvn -f backend/pom.xml clean package
```

### Frontend

```bash
npm --prefix frontend run build
```

## Run

### Backend

```bash
mvn -f backend/pom.xml spring-boot:run
```

This starts the REST API on the default Spring Boot port.

### Frontend

```bash
npm --prefix frontend run dev
```

The frontend is served by Vite and is typically available at `http://localhost:5173`.

### Full stack using Docker

```bash
docker build -t enterprisepro-erp .
docker run -p 8080:8080 enterprisepro-erp
```

## Project structure

```text
backend/     Spring Boot backend
frontend/    React frontend
README.md    Project overview and run instructions
```

## Features

- Employee and department management
- Attendance, leave, and payroll tracking
- Inventory, warehouse, and logistics workflows
- Procurement and vendor management
- Finance, accounting, and reporting
- Sales and CRM pipelines
- Projects, assets, and manufacturing BOMs
- Audit and system configuration tools

## Default admin access

The application includes a seeded default admin user for initial setup as defined in the backend initializer.

## License

This project is proprietary software. All rights reserved.
>>>>>>> 14080663157351ab005a04f65e97a7b6a262b4f6
