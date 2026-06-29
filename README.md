# Todo App

> A minimal, elegant Todo App built with Spring Boot, Thymeleaf, Spring Data JPA, Lombok, and MySQL — featuring UUID-based primary keys, atomic task toggling, and a fully custom warm CSS design.

## Demo

[▶ Watch Demo on LinkedIn](https://www.linkedin.com/posts/anasqadri-dev_java-springboot-lombok-activity-7477285154068156416-e-50?utm_source=share&utm_medium=member_desktop&rcm=ACoAAE8RRcQBtsTyiGac-frD3FMvzvM_sHqzdk8)

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend Framework | Spring Boot |
| Web Layer | Spring MVC |
| ORM | Spring Data JPA (Hibernate) |
| View | Thymeleaf |
| Database | MySQL 8 |
| Code Generation | Lombok |
| Build Tool | Maven |
| Frontend | Custom CSS (no Bootstrap) |

---

## Features

- Add a new task with a title
- Mark a task as completed / uncompleted (toggle)
- Delete a task
- Completed tasks move to the bottom with line-through styling
- UUID-based primary keys — globally unique, unpredictable, production-ready
- @Transactional toggle — atomic read-update-save with automatic rollback on failure
- Empty state when the task list is empty
- Fully custom warm parchment CSS with backdrop blur, radial gradients, and smooth transitions

---

## Architecture

```
TaskController
      │
      ▼
TaskService (interface)
      │
      ▼
TaskServiceImpl (@Transactional)
      │
      ▼
TaskRepository (JpaRepository<TaskModel, UUID>)
      │
      ▼
MySQL Database
```

---

## Project Structure

```
todo-app/
├── src/main/
│   ├── java/com/anasqadri_dev/todo_app/
│   │   ├── TodoAppApplication.java           # Entry point
│   │   ├── controllers/
│   │   │   └── TaskController.java           # HTTP routes
│   │   ├── models/
│   │   │   └── TaskModel.java                # JPA entity with Lombok
│   │   ├── repositories/
│   │   │   └── TaskRepository.java           # JpaRepository<TaskModel, UUID>
│   │   └── services/
│   │       ├── TaskService.java              # Service interface
│   │       └── impls/
│   │           └── TaskServiceImpl.java      # Business logic
│   └── resources/
│       ├── static/
│       │   ├── css/style.css                 # Custom parchment design system
│       │   └── js/script.js
│       ├── templates/
│       │   └── tasks.html                    # Single Thymeleaf view
│       └── application.properties
└── pom.xml
```

---

## Prerequisites

- JDK 17 or higher
- MySQL 8+
- Maven 3.6+

---

## Setup

### 1. Clone the Repository

```bash
git clone https://github.com/anasqadri-dev/todo-app.git
cd todo-app
```

### 2. Create the Database

```sql
CREATE DATABASE todo_app;
```

The `task` table is created automatically by Hibernate on first run.

### 3. Configure Credentials

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todo_app
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 4. Run

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Open your browser at:

```
http://localhost:8080/
```

---

## Routes

| Method | URL | Description |
|---|---|---|
| GET | `/` | List all tasks |
| POST | `/` | Create a new task |
| GET | `/toggle/{id}` | Toggle task completion |
| GET | `/delete/{id}` | Delete a task |

---

## Lombok Annotations Used

| Annotation | What it replaces |
|---|---|
| `@Data` | All getters, setters, equals, hashCode, and toString |
| `@AllArgsConstructor` | Constructor with all fields |
| `@NoArgsConstructor` | No-args constructor (required by JPA) |
| `@RequiredArgsConstructor` | Constructor with only `final` fields — used for Spring constructor injection |

---

## What I Learned

- How Lombok eliminates boilerplate — `@Data` alone replaces 30+ lines per entity class
- Why UUID is better than Long for primary keys — unpredictable, globally unique, and safer for public-facing IDs
- Why `orElseThrow()` is always better than `get()` on an Optional — meaningful errors and controlled failure instead of a vague crash
- How `@Transactional` makes the toggle operation atomic — if the save fails, the read is rolled back too, preventing corrupt state
- How `@RequiredArgsConstructor` combined with Spring's constructor injection removes the need to write any constructor code manually

---

## License

MIT