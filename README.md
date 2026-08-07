# HR Management System

A full-stack Human Resources management application built with **Java, Spring Boot, React and MySQL/MariaDB**. The project covers employee and inventory management, JWT authentication, role-based authorization and REST API integration.

> This is an **AI-assisted learning and portfolio project**. I used AI tools to speed up planning and implementation, while I handled requirements, integration, testing, debugging, validation and project delivery. I can explain the main application flows and continue improving my core Java/Spring knowledge through this project.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.2-6DB33F?logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-Vite-61DAFB?logo=react&logoColor=black)
![MySQL](https://img.shields.io/badge/MySQL-MariaDB-4479A1?logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/Auth-JWT-000000?logo=jsonwebtokens&logoColor=white)

## What it demonstrates

- Building and consuming REST APIs with Spring Boot and React
- JWT-based authentication and protected routes
- Role-based authorization with `ADMIN`, `IK` and `INVENTORY` roles
- Relational data modelling with JPA and MySQL/MariaDB
- Layered backend structure: Controller → Service → Repository
- DTO and mapper usage at API boundaries
- Frontend/backend integration with Axios
- Debugging, testing flows and Git-based project management

## Features

- **Authentication** — register/login and JWT-based session flow
- **Employee Management** — create, read, update and delete employee records
- **Inventory Management** — manage company assets and inventory items
- **Inventory Assignment** — assign inventory items to employees
- **Personnel Logs** — keep personnel-related records
- **Role-Based Access** — separate permissions for HR, inventory and admin users
- **Global Error Handling** — centralized backend error responses
- **Protected Frontend Routes** — authentication-aware React navigation

## Tech stack

| Area | Technologies |
|---|---|
| Backend | Java 17, Spring Boot, Spring Web, Spring Data JPA, Spring Security |
| Authentication | JWT, BCrypt |
| Database | MySQL / MariaDB |
| Frontend | React, Vite, React Router, Axios |
| Build / Tools | Maven, Git, GitHub, Postman |

## Architecture

```text
React Client
    │ HTTP + JWT
    ▼
Controller
    ▼
Service
    ▼
Repository / JPA
    ▼
MySQL / MariaDB
```

DTOs and mappers are used between the API and persistence layers so the application does not need to expose database entities directly.

## Main API areas

### Authentication
- `POST /api/auth/register`
- `POST /api/auth/login`

### Employees
- `POST /api/personeller`
- `GET /api/personeller`
- `GET /api/personeller/{id}`
- `PUT /api/personeller/{id}`
- `DELETE /api/personeller/{id}`

### Inventory
- `POST /api/envanterler`
- `GET /api/envanterler`
- `GET /api/envanterler/{id}`
- `PUT /api/envanterler/{id}`
- `DELETE /api/envanterler/{id}`

### Inventory assignments
- `POST /api/personel-envanterleri`
- `GET /api/personel-envanterleri`
- `GET /api/personel-envanterleri/{id}`
- `PUT /api/personel-envanterleri/{id}`
- `DELETE /api/personel-envanterleri/{id}`

## Local setup

### Requirements
- Java 17+
- Maven
- Node.js 18+
- MySQL or MariaDB

```bash
git clone https://github.com/oguzhanbilgi/hr-management-system.git
cd hr-management-system
```

Create a database:

```sql
CREATE DATABASE hr;
```

Set the backend environment values for your local database and JWT secret. Do not commit real credentials.

Run the backend:

```bash
cd hr-backend
./mvnw spring-boot:run
```

Run the frontend in another terminal:

```bash
cd hr-frontend
npm install
npm run dev
```

## Current status and next improvements

This project is a portfolio/learning application rather than a production HR system. Planned improvements include:

- Automated unit and API tests
- Bean validation and stronger input validation
- Swagger / OpenAPI documentation
- Docker Compose setup
- CI with GitHub Actions
- Better handling of sensitive personal data

## Related links

- [Portfolio](https://oguzhanbilgi.github.io/oguzhan-portfolio/)
- [GitHub profile](https://github.com/oguzhanbilgi)
- [LinkedIn](https://www.linkedin.com/in/oguzhanbilgi3/)

## Author

**Oğuzhan Bilgi** — Junior Software Developer / Technical Engineer based in Istanbul, Türkiye.
