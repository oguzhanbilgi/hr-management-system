# HR Management System (Full-Stack)

A full-stack Human Resources management application built with **Spring Boot** (REST API) and **React** (SPA). It provides JWT-based authentication, role-based authorization, and full CRUD management of employees, inventory, inventory assignments, and personnel log records.

> Built from scratch as a hands-on full-stack project to practice layered architecture, secure REST API design, and React–Spring integration.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.2-6DB33F?logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-Vite-61DAFB?logo=react&logoColor=black)
![MySQL](https://img.shields.io/badge/MySQL-MariaDB-4479A1?logo=mysql&logoColor=white)
![JWT](https://img.shields.io/badge/Auth-JWT-000000?logo=jsonwebtokens&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue)

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Screenshots](#screenshots)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [Roadmap](#roadmap)
- [Author](#author)

---

## Features

- **JWT Authentication** — register / login flow with stateless token-based auth.
- **Role-Based Authorization** — method-level security with `@PreAuthorize`. Three roles:
  - `ADMIN` — full access
  - `IK` (HR) — manage employees and personnel logs
  - `INVENTORY` — manage inventory items
- **Employee Management (Personel)** — full CRUD with detailed employee records.
- **Inventory Management (Envanter)** — full CRUD for company assets.
- **Inventory Assignment (Personel-Envanter)** — link inventory items to employees.
- **Personnel Logs (Log Info)** — track personnel records over time.
- **Global Exception Handling** — centralized error responses via `@ControllerAdvice`.
- **Layered Architecture** — clean separation: Controller → Service → Repository, with DTOs and mappers.
- **Protected SPA Routes** — React routes guarded by an authentication check; Axios interceptor attaches the JWT to every request.

---

## Tech Stack

| Layer | Technologies |
|-------|--------------|
| **Backend** | Java 17, Spring Boot 3.3.2, Spring Web, Spring Data JPA, Spring Security |
| **Auth** | JWT (jjwt 0.11.5), BCrypt password hashing |
| **Database** | MySQL / MariaDB |
| **Frontend** | React (Vite), React Router, Axios |
| **Build / Tools** | Maven, Lombok |

---

## Architecture

The backend follows a classic layered architecture:

```
Client (React)
      │  HTTP + JWT
      ▼
Controller  ──►  Service (interface)  ──►  Service Impl  ──►  Repository (JPA)  ──►  MySQL
                                              │
                                          DTO ◄─► Mapper ◄─► Entity
```

- **Controllers** expose REST endpoints and handle HTTP concerns only.
- **Services** are defined as interfaces with separate implementations (`service/imp`), keeping business logic decoupled.
- **DTOs** are used at the API boundary so entities are never exposed directly.
- **Mappers** convert between entities and DTOs.
- **Security** is enforced both at the filter chain (JWT) and at the method level (`@PreAuthorize`).

---

## API Endpoints

### Auth (public)
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/auth/register` | Register a new user |
| `POST` | `/api/auth/login` | Authenticate and receive a JWT |

### Employees — `Personel` (roles: `ADMIN`, `IK`)
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/personeller` | Create employee |
| `GET` | `/api/personeller` | List all employees |
| `GET` | `/api/personeller/{id}` | Get employee by id |
| `PUT` | `/api/personeller/{id}` | Update employee |
| `DELETE` | `/api/personeller/{id}` | Delete employee |

### Inventory — `Envanter` (roles: `ADMIN`, `INVENTORY`)
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/envanterler` | Create inventory item |
| `GET` | `/api/envanterler` | List all items |
| `GET` | `/api/envanterler/{id}` | Get item by id |
| `PUT` | `/api/envanterler/{id}` | Update item |
| `DELETE` | `/api/envanterler/{id}` | Delete item |

### Inventory Assignment — `Personel-Envanter`
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/personel-envanterleri` | Assign inventory to employee |
| `GET` | `/api/personel-envanterleri` | List assignments |
| `GET` | `/api/personel-envanterleri/{id}` | Get assignment by id |
| `PUT` | `/api/personel-envanterleri/{id}` | Update assignment |
| `DELETE` | `/api/personel-envanterleri/{id}` | Delete assignment |

### Personnel Logs — `Log Info` (roles: `ADMIN`, `IK`)
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/personel_Log_Infos` | Create log record |
| `GET` | `/api/personel_Log_Infos` | List log records |
| `GET` | `/api/personel_Log_Infos/{id}` | Get log by id |
| `PUT` | `/api/personel_Log_Infos/{id}` | Update log |
| `DELETE` | `/api/personel_Log_Infos/{id}` | Delete log |

---

## Screenshots

> Add screenshots here once you capture them. Suggested shots: login page, employee list, add/edit employee form, inventory list.

```
docs/screenshots/login.png
docs/screenshots/personel-list.png
docs/screenshots/add-personel.png
```

```markdown
![Login](docs/screenshots/login.png)
![Employee List](docs/screenshots/personel-list.png)
```

---

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 18+ and npm
- MySQL or MariaDB running locally

### 1. Clone the repository
```bash
git clone https://github.com/oguzhanbilgi/<repo-name>.git
cd <repo-name>
```

### 2. Create the database
```sql
CREATE DATABASE hr;
```

### 3. Configure environment variables
The backend reads secrets from environment variables (no secrets are committed). Set these before running:

| Variable | Description | Example |
|----------|-------------|---------|
| `DB_URL` | JDBC URL | `jdbc:mysql://localhost:3306/hr` |
| `DB_USERNAME` | DB user | `root` |
| `DB_PASSWORD` | DB password | `your_password` |
| `JWT_SECRET` | Base64-encoded HMAC secret | *(generate one — see below)* |

Generate a fresh JWT secret:
```bash
openssl rand -base64 32
```

### 4. Run the backend
```bash
cd hr-backend
./mvnw spring-boot:run
```
Backend runs on `http://localhost:8080`.

### 5. Run the frontend
```bash
cd hr-frontend
npm install
npm run dev
```
Frontend runs on `http://localhost:5173` (Vite default).

---

## Project Structure

```
.
├── hr-backend/                         # Spring Boot REST API
│   ├── src/main/java/com/jforce/hr/
│   │   ├── config/                     # Spring Security configuration
│   │   ├── controller/                 # REST controllers
│   │   ├── dto/                        # Data Transfer Objects
│   │   ├── entity/                     # JPA entities
│   │   ├── exception/                  # Custom exceptions + global handler
│   │   ├── mapper/                     # Entity <-> DTO mappers
│   │   ├── repository/                 # Spring Data JPA repositories
│   │   ├── security/                   # JWT filter, provider, entry point
│   │   ├── service/ + service/imp/     # Business logic (interfaces + impls)
│   │   └── utils/
│   └── src/main/resources/
│       └── application.properties
│
└── hr-frontend/                        # React (Vite) SPA
    └── src/
        ├── components/                 # UI components (list/form per module)
        ├── services/                   # Axios API clients
        ├── App.jsx                     # Routes
        └── main.jsx
```

---

## Roadmap

Planned improvements that reflect production-readiness and testing maturity:

- [ ] **Automated tests** — unit tests (JUnit/Mockito) for the service layer and integration/API tests (RestAssured) for the controllers.
- [ ] **Input validation** — bean validation (`@Valid`, `@NotNull`, `@Size`) on DTOs with proper `400` responses.
- [ ] **Sensitive data handling** — mask/encrypt national ID (TCKN) fields and avoid returning them in responses.
- [ ] **CI pipeline** — GitHub Actions to build and run tests on every push.
- [ ] **Dockerize** — `docker-compose` for backend + frontend + MySQL.
- [ ] **API documentation** — Swagger / OpenAPI.

---

## Author

**Oğuzhan** — [github.com/oguzhanbilgi](https://github.com/oguzhanbilgi)

---

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.
