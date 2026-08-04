# Student Management System (SMS) - Full Stack

A full-stack **Java Spring Boot 3** application with **JWT authentication**, **Spring Security**
(role-based, Admin/User), **Spring Data JPA + MySQL**, and a responsive **HTML/CSS/Bootstrap 5/JavaScript**
frontend.

Built on top of the earlier single-entity Student CRUD project, this version adds:
- Registration / Login / Logout with JWT
- BCrypt password hashing
- Role-based authorization (ADMIN vs USER)
- User management (Admin module)
- Dashboard with live stats
- Student CRUD with search, filter, pagination, and sorting
- Profile view/update + change password
- 401 / 403 / 404 error pages

---

## 1. Project Structure

```text
sms-fullstack/
├── src/main/java/com/college/sms/
│   ├── config/          SecurityConfig (JWT, CORS, route rules)
│   ├── controller/       AuthController, UserController, StudentController,
│   │                      ProfileController, DashboardController
│   ├── dto/               Request/response DTOs, ApiResponse<T>, PageResponse<T>
│   ├── entity/            User, Role (enum), Student
│   ├── repository/        UserRepository, StudentRepository
│   ├── security/          JwtUtil, JwtAuthenticationFilter, UserPrincipal,
│   │                      UserDetailsServiceImpl, JwtAuthEntryPoint, JwtAccessDeniedHandler
│   ├── service / impl/    Business logic
│   ├── exception/         Custom exceptions + GlobalExceptionHandler
│   └── SmsApplication.java  (also seeds a default ADMIN user on first run)
├── src/main/resources/
│   └── application.properties
├── frontend/               Static HTML/CSS/JS UI (open directly in a browser)
│   ├── login.html, register.html
│   ├── dashboard.html
│   ├── students.html, student-form.html
│   ├── users.html, user-form.html      (Admin only)
│   ├── profile.html
│   ├── 401.html, 403.html, 404.html
│   ├── css/style.css
│   └── js/api.js, layout.js
├── database/student_management.sql   (reference schema - not required, auto-created)
├── postman/SMS_Full_Stack.postman_collection.json
├── pom.xml
└── README.md
```

---

## 2. Prerequisites

- Java 17+
- Maven (or use IntelliJ's bundled Maven)
- MySQL 8+ running locally
- Any modern browser

---

## 3. Backend Setup

1. Unzip the project and open the `sms-fullstack` folder in IntelliJ IDEA (or your IDE of choice).
   IntelliJ will detect `pom.xml` and download dependencies automatically.

2. Open `src/main/resources/application.properties` and set **your** MySQL credentials:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   ```
   You do **not** need to create the database or tables manually — Hibernate creates the
   `student_management` database and the `users` / `students` tables automatically
   (`spring.jpa.hibernate.ddl-auto=update` + `createDatabaseIfNotExist=true`).

3. Run `SmsApplication.java` (or `mvn spring-boot:run`). On first startup you'll see:
   ```
   ==============================================
    Default admin created:
    Email:    admin@sms.com
    Password: Admin@123
    Please change this password after first login.
   ==============================================
   ```
   This admin account is only created once — change the email/password defaults in
   `application.properties` (`app.admin.*`) before the first run if you want different credentials.

4. Confirm the backend is up: `http://localhost:8080/api/auth/login` should respond (405/400 for a GET
   is expected — it's a POST-only endpoint; that response confirms the server is running).

---

## 4. Frontend Setup

The frontend is plain static HTML/CSS/JS (no build step) so it's easy to inspect and run:

1. Go to the `frontend/` folder.
2. Open `login.html` in your browser (double-click, or right-click → Open With → Chrome).
   - You can also serve it with any static file server (`npx serve frontend`), which avoids
     some browsers' quirks with `file://` URLs and `fetch()`.
3. Log in with the default admin (`admin@sms.com` / `Admin@123`), or register a new account
   from the Register page (self-registration always creates a regular USER; promote someone
   to ADMIN from the Users page while logged in as an existing admin).
4. Keep the backend running on port 8080 — the frontend calls `http://localhost:8080/api`
   (see `frontend/js/api.js`, `API_BASE_URL`, if you need to change the backend host/port).

---

## 5. API Overview

| Module      | Endpoint                              | Method | Access        |
|-------------|----------------------------------------|--------|---------------|
| Auth        | `/api/auth/register`                   | POST   | Public        |
| Auth        | `/api/auth/login`                      | POST   | Public        |
| Auth        | `/api/auth/logout`                     | POST   | Authenticated |
| Users       | `/api/users`                           | GET    | ADMIN         |
| Users       | `/api/users/{id}`                      | GET/PUT/DELETE | ADMIN |
| Users       | `/api/users/{id}/enable` `/disable`    | PATCH  | ADMIN         |
| Profile     | `/api/profile`                         | GET/PUT| Authenticated |
| Profile     | `/api/profile/change-password`         | PUT    | Authenticated |
| Students    | `/api/students`                        | GET/POST | Authenticated |
| Students    | `/api/students/{id}`                   | GET/PUT/DELETE | Authenticated |
| Dashboard   | `/api/dashboard/stats`                 | GET    | Authenticated |

Every JSON response is wrapped as:
```json
{ "success": true, "message": "...", "data": { ... }, "timestamp": "..." }
```

Student search/filter/pagination example:
```
GET /api/students?name=raj&course=btech&page=0&size=10&sortBy=name&direction=asc
```

A ready-to-import Postman collection is at `postman/SMS_Full_Stack.postman_collection.json`
(includes a login request that auto-saves the JWT into a collection variable used by every
other request).

---

## 6. Notes & Design Decisions

- **JWT is stateless**: `/api/auth/logout` exists for a clean client contract, but there is
  nothing to invalidate server-side — the frontend simply discards the token from
  `localStorage` on logout.
- **Self-registration** always creates a `USER`, never an `ADMIN` — this avoids an obvious
  privilege-escalation hole. Promote users to ADMIN from the Users page.
- **BCrypt** is used for password hashing (`PasswordEncoder` bean in `SecurityConfig`).
- **CORS** is open (`*`) for local development — tighten `SecurityConfig.corsConfigurationSource()`
  before deploying anywhere public.
- **Global exception handling** (`GlobalExceptionHandler`) turns not-found/duplicate/validation/
  auth errors into consistent JSON responses instead of stack traces.
