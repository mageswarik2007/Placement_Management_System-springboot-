# Placement Management System

A full-stack web application built with **Spring Boot**, **JPA**, **SQLite**, **REST API**, and **HTML frontend**.

## 🧱 Tech Stack
- **Backend**: Java 17, Spring Boot 3.2, Spring Data JPA
- **Database**: SQLite (auto-created as `placement_system.db`)
- **REST API**: Spring Web (Jackson JSON)
- **Frontend**: Single-page HTML + Vanilla JS (no framework)
- **Build Tool**: Maven

## 📁 Project Structure
```
src/main/java/com/placement/
  ├── PlacementSystemApplication.java  - Entry point
  ├── model/         - JPA Entity classes (Student, Company, Placement, etc.)
  ├── repository/    - Spring Data JPA Repositories
  ├── service/       - Business logic (PlacementService)
  ├── controller/    - REST Controllers
  └── exception/     - Custom exceptions & GlobalExceptionHandler
src/main/resources/
  ├── application.properties  - SQLite config
  └── static/index.html       - HTML frontend
```

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps
```bash
cd placement-system
mvn spring-boot:run
```

Then open: **http://localhost:8080**

## 🔗 REST API Endpoints

| Module       | Endpoints |
|-------------|-----------|
| Students    | `GET/POST /api/students`, `GET/PUT/DELETE /api/students/{id}` |
| Companies   | `GET/POST /api/companies`, `GET/PUT/DELETE /api/companies/{id}` |
| Placements  | `GET/POST /api/placements`, `GET /api/placements/statistics` |
| Applications| `GET/POST /api/applications`, `PATCH /api/applications/{id}/status` |
| Interviews  | `GET/POST /api/interviews`, `PATCH /api/interviews/{id}/result` |
| Offers      | `GET/POST /api/offers`, `POST /api/offers/{id}/decision` |
| Trainings   | `GET/POST /api/trainings`, `POST /api/trainings/{id}/enroll/{studentId}` |
| Officers    | `GET/POST /api/officers`, `PUT /api/officers/{id}` |
| Departments | `GET/POST /api/departments`, `PUT /api/departments/{id}` |
| Reports     | `GET /api/placements/statistics`, `/report/company-wise`, `/report/student-performance` |

## ✅ Features (All original logic preserved)
- Student CRUD + skills management + eligibility check
- Company management + eligibility verification
- Placement registration + statistics + branch-wise reports
- Application lifecycle (Submitted → Reviewed → Shortlisted → Rejected)
- Interview scheduling + result update + feedback with ratings
- Offer creation + accept/reject (auto-registers placement)
- Training enrollment with capacity check
- Placement officer & department management
- 3 report types: stats, company-wise, student performance
- Global exception handling with error codes
