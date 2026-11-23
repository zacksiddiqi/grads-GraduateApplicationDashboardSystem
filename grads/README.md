# GRADS: Graduate Application Dashboard System

**Track, organize, and sort your graduate school applications.**

GRADS is a web application for keeping every graduate program application in one place. Each program has its own deadline, requirements, recommenders, and documents. GRADS puts all of them on one dashboard so you can see what is due next and what is still missing.

GRADS follows **CRUD** principles: every record (applications, universities, requirements, recommenders, and documents) can be created, read, updated, and deleted from the web interface.

CPSC 498 Senior Capstone · Christopher Newport University · Fall 2026
Author: Zackary Siddiqi

---

## Features

- **Dashboard:** a card for every application with its status, route, deadline, and progress
- **Deadlines:** upcoming deadlines sorted by urgency
- **Universities:** programs, locations, tuition, and course website link
- **Requirements:** a checklist for each application, with progress tracking (default checklist is provided)
- **Recommenders:** who is writing each letter and whether it has been received
- **Documents:** transcripts, CVs, and other files for each application, with filtering by application
- **Application details:** one page that brings an application's requirements, recommenders, and documents together
- **User accounts:** registration, sign in, and sign out; each user sees only their own applications

## Tech Stack

| Layer       | Technology                                            |
| ----------- | ----------------------------------------------------- |
| Language    | Java 25                                               |
| Framework   | Spring Boot 4.1.1 (Spring MVC)                        |
| Data access | Spring Data JPA (Hibernate)                           |
| Security    | Spring Security (form login, BCrypt password hashing) |
| Views       | Thymeleaf with the Thymeleaf Layout Dialect           |
| Database    | MariaDB                                               |
| Utilities   | Lombok (removes boilerplate code)                     |
| Build       | Maven                                                 |

## Architecture

GRADS uses the **Model-View-Controller (MVC)** pattern:
![[Pasted image 20261122225810.png]]

```
Browser  ──►  Spring Security  ──►  Controllers  ──►  JPA Repositories  ──►  MariaDB
   ▲                                     │
   └──────────  Thymeleaf views  ◄───────┘
```

- **Model:** JPA entities (`AppUser`, `University`, `Application`, `Requirement`, `Recommender`, `Document`) and their Spring Data repositories (Java objects that are used to save, find, update, and delete to the selected entity in it's table. Handles the SQL queries to MariaDB)
- **View:** Thymeleaf templates that share one layout (`main_layout.html`) with a sidebar
- **Controller:** Spring MVC controllers that handle each page and form
## Project Structure

```
grads/
├── src/main/java/com/capstoneProject/grads/
│   ├── controller/      # Spring MVC controllers (pages and form handling)
│   ├── entity/          # JPA entities
│   ├── repository/      # Spring Data JPA repositories
│   └── security/        # Spring Security configuration and user details service
├── src/main/resources/
│   ├── templates/       # Thymeleaf pages and the shared layout
│   ├── static/css/      # Stylesheets
│   ├── static/js/       # Client-side scripts
│   └── application.properties
└── pom.xml
```

## Getting Started

### Prerequisites

- Java 25 (JDK)
- MariaDB 10.6 or newer
- Git
- Maven is optional: the project includes the Maven wrapper (`mvnw`)

## Acknowledgments

- **Dr. Abhishek Phadke**, CPSC 498, Christopher Newport University

