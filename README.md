# HR Management — Spring Boot Backend

Full REST API backend for the Enterprise Contracting React frontend.

---

## Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 3.2 |
| Persistence | Spring Data JPA + Hibernate |
| Mapping | MapStruct 1.5 |
| Security | Spring Security + JWT (jjwt 0.12) |
| CSV | Apache Commons CSV 1.10 |
| DB | MySQL 8 (`hr_management`) |
| Java | 17 |

---

## Architecture

```
HTTP Request
    │
    ▼
┌─────────────────────┐
│     Controller      │  ← @RestController, input validation only
└────────┬────────────┘
         │  calls interface
         ▼
┌─────────────────────┐
│  UseCase (interface)│  ← SOLID: Controller depends on abstraction
│  UseCase (impl)     │  ← Business logic, transactions, CSV logic
└────────┬────────────┘
         │  calls interface
         ▼
┌─────────────────────┐
│    Repository       │  ← Spring Data JPA
└────────┬────────────┘
         │
         ▼
┌─────────────────────┐
│  MySQL hr_management│
└─────────────────────┘

Horizontal cross-cuts:
  MapStruct   — Entity ↔ DTO mapping (compile-time, zero reflection)
  JwtService  — Token generation / validation
  GlobalExceptionHandler — Unified error shape {"message": "..."}
```

---

## SOLID Principles Applied

| Principle | Where |
|---|---|
| **S**ingle Responsibility | Each class has one job (Controller = routing, UseCase = logic, Repository = data) |
| **O**pen/Closed | MapStruct mappers and UseCase interfaces — extend without modifying existing code |
| **L**iskov Substitution | `EmployeeUseCaseImpl` fully substitutable for `EmployeeUseCase` |
| **I**nterface Segregation | Separate UseCase interfaces per domain (Employee, Contract, User…) |
| **D**ependency Inversion | Controllers and UseCases depend on interfaces, never on concrete classes |

---

## Quick Start

### 1. MySQL setup

```bash
mysql -u root -p < src/main/resources/schema.sql
```

Or let Hibernate create the tables automatically (`ddl-auto=update`) — just create the database first:

```sql
CREATE DATABASE hr_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configure credentials

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run

```bash
./mvnw spring-boot:run
# API available at http://localhost:8080
```

### 4. Frontend patch

Replace `src/services/api.js` in the React project with `frontend-patch/api.js`.

Key changes:
- Base URL: `http://localhost:8080/api` (was port 3306 — MySQL, not HTTP)
- JWT `Authorization: Bearer <token>` header auto-injected from localStorage
- CSV import helpers added

---

## Endpoint Reference

### Auth (public)

| Method | Path | Body | Description |
|---|---|---|---|
| POST | `/api/users/register` | `{fullName, documentType, documentNumber, age}` | Register — returns user + JWT |
| POST | `/api/users/login` | `{documentNumber}` | Login — returns user + JWT |

### Dashboard (authenticated)

| Method | Path | Description |
|---|---|---|
| GET | `/api/dashboard/summary` | `{users, employees, contracts, activeContracts, activeEmployees}` |

### Employees (authenticated)

| Method | Path | Description |
|---|---|---|
| GET | `/api/employees` | List all |
| GET | `/api/employees/{id}` | Get one |
| POST | `/api/employees` | Create |
| PUT | `/api/employees/{id}` | Update |
| DELETE | `/api/employees/{id}` | Delete |
| POST | `/api/employees/import` | **CSV bulk import** (multipart `file`) |

### Contracts (authenticated)

| Method | Path | Description |
|---|---|---|
| GET | `/api/contracts` | List all |
| GET | `/api/contracts/{id}` | Get one |
| POST | `/api/contracts` | Create |
| PUT | `/api/contracts/{id}` | Update |
| DELETE | `/api/contracts/{id}` | Delete |

### Applications (authenticated)

| Method | Path | Description |
|---|---|---|
| GET | `/api/applications` | List all |
| POST | `/api/applications` | Create |
| DELETE | `/api/applications/{id}` | Delete |
| POST | `/api/applications/import` | **CSV bulk import** (multipart `file`) |

### Hirings (authenticated)

| Method | Path | Description |
|---|---|---|
| GET | `/api/hirings` | List all |
| POST | `/api/hirings` | Create (links to `application_id`) |
| DELETE | `/api/hirings/{id}` | Delete |

### Analytics — CSV exports (public)

| Method | Path | Description |
|---|---|---|
| GET | `/api/analytics/employees.csv` | Download employees CSV |
| GET | `/api/analytics/contracts.csv` | Download contracts CSV |
| GET | `/api/analytics/users.csv` | Download users CSV |
| POST | `/api/analytics/import/applications` | **CSV import** for application analysis |

---

## CSV Import Format

### Employees (`POST /api/employees/import`)

```
full_name,job_role,department,salary,hire_date
Ana García,Software Engineer,Engineering,4500000,2022-03-15
```

### Applications (`POST /api/applications/import`)

```
application_date,status,application_method,education_level,applicant_id,vacancy_id
2024-01-10,Pending,Online,Bachelor's Degree,1,101
```

Sample files are in `src/main/resources/`.

---

## Security Flow

```
POST /api/users/login  →  { token: "eyJ..." }
                                │
                    Store in localStorage
                                │
GET /api/employees  →  Authorization: Bearer eyJ...
                                │
                   JwtAuthenticationFilter validates
                                │
                   SecurityContext populated → access granted
```

The JWT secret and expiry are in `application.properties`. **Change the secret before deploying to production.**

---

## Database Schema

```
employees        users          contracts
──────────       ──────────     ──────────
employee_id PK   id PK          id PK
full_name        full_name      contract_code
job_role         document_type  start_date
department       document_number end_date
salary           age            contract_type
hire_date        role           employee_name
                               job_title
                               salary
                               status

application                  hiring
───────────                  ──────────
application_id PK            hiring_id PK
application_date             hiring_date
status                       contract_type
application_method           final_salary
education_level              application_id FK → application
applicant_id
vacancy_id
```
# hiringBack
