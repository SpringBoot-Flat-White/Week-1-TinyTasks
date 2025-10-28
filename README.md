# TinyTasks - Spring Boot Todo Application

A minimal Spring Boot web application demonstrating **clean layered architecture** with a fully functional **REST API** and **interactive frontend**. Tasks are stored **in-memory** for simplicity.

---

## 🎯 Features

- ✅ **CRUD-like operations** for tasks (Create, Read, Update, Delete)
- ✅ **Clean layered architecture** (Controller → Service → Repository)
- ✅ **RESTful API** with proper HTTP status codes and error handling
- ✅ **In-memory persistence** using Java Collections
- ✅ **CORS enabled** for frontend communication
- ✅ **Comprehensive JUnit 5 tests** for Service and Repository layers
- ✅ **Interactive Tailwind CSS frontend** with vanilla JavaScript
- ✅ **Input validation** with meaningful error messages

---

## 📋 Tech Stack

- **Backend**: Java 21, Spring Boot 3.x, Spring Web
- **Frontend**: HTML5, Vanilla JavaScript, Tailwind CSS
- **Testing**: JUnit 5
- **Build**: Maven

---

## 🚀 Getting Started

### Prerequisites

- Java 21 installed
- Maven installed
- VS Code with Live Server extension (for frontend) or any HTTP server

### Backend Setup & Run

1. **Navigate to the project directory:**
   ```cmd
   cd c:\Users\Esteban\Documents\Riwi\SpringBoot\Week 1\TinyTasks
   ```

2. **Build the project:**
   ```cmd
   mvn clean install
   ```

3. **Start the Spring Boot application:**
   ```cmd
   mvn spring-boot:run
   ```

   The backend will run on **http://localhost:8080**

### Frontend Setup & Run

1. **Navigate to the static folder:**
   ```cmd
   cd src\main\resources\static
   ```

2. **Serve the frontend** using one of these methods:
   - **VS Code Live Server**: Right-click `index.html` → "Open with Live Server" (port 5500)
   - **Python HTTP Server**: `python -m http.server 5500`
   - **Node.js http-server**: `npx http-server -p 5500`

3. **Open your browser:**
   - Navigate to **http://localhost:5500** (if using Live Server)
   - The frontend will automatically connect to the backend at `http://localhost:8080`

---

## 🔌 API Endpoints

### Get All Tasks
```http
GET /api/todos
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "title": "Learn Spring Boot",
    "done": false
  },
  {
    "id": 2,
    "title": "Build REST API",
    "done": true
  }
]
```

### Create a New Task
```http
POST /api/todos
Content-Type: application/json

{
  "title": "New task title"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "title": "New task title",
  "done": false
}
```

**Error (400 Bad Request):**
```json
{
  "error": "Title must be at least 3 characters long"
}
```

### Toggle Task Completion
```http
PUT /api/todos/{id}/toggle
```

**Response (200 OK):**
```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "done": true
}
```

**Error (404 Not Found):**
```json
{
  "error": "Task not found"
}
```

### Delete a Task
```http
DELETE /api/todos/{id}
```

**Response (200 OK):**
```json
{
  "message": "Task deleted successfully"
}
```

**Error (404 Not Found):**
```json
{
  "error": "Not found"
}
```

---

## 🧪 Running Tests

Execute all tests:
```cmd
mvn test
```

Run specific test class:
```cmd
mvn test -Dtest=TaskServiceTests
```

Test coverage report:
```cmd
mvn test jacoco:report
```

### Test Coverage

| Module | Test Cases |
|--------|-----------|
| **Repository** | ID generation, Find by ID, Find all, Delete, Update |
| **Service** | Create (valid/invalid), Toggle, Delete, Get by ID |
| **Controller** | Create, Get all, Toggle, Delete (with status codes) |

---

## 📁 Project Structure

```
TinyTasks/
├── src/
│   ├── main/
│   │   ├── java/com/example/TinyTasks/
│   │   │   ├── controller/
│   │   │   │   └── TaskController.java
│   │   │   ├── service/
│   │   │   │   └── TaskService.java
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   ├── model/
│   │   │   │   ├── Task.java
│   │   │   │   └── ErrorResponse.java
│   │   │   └── TinyTasksApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           ├── index.html
│   │           ├── app.js
│   │           └── style.css
│   └── test/
│       └── java/com/example/TinyTasks/
│           ├── TaskRepositoryTests.java
│           ├── TaskServiceTests.java
│           └── TaskControllerTests.java
├── pom.xml
└── README.md
```

---

## 🏗️ Architecture Overview

### Layered Design

```
┌─────────────────────────────────┐
│      Frontend (HTML/JS/CSS)     │
└────────────┬────────────────────┘
             │ HTTP Requests
┌────────────▼────────────────────┐
│  Controller (REST Endpoints)    │
│  - Request validation           │
│  - HTTP status codes            │
│  - CORS enabled                 │
└────────────┬────────────────────┘
             │ Business Logic
┌────────────▼────────────────────┐
│  Service Layer                  │
│  - Input validation             │
│  - Business rules               │
│  - Exception handling           │
└────────────┬────────────────────┘
             │ Persistence
┌────────────▼────────────────────┐
│  Repository Layer               │
│  - In-memory data storage       │
│  - CRUD operations              │
│  - ID generation                │
└─────────────────────────────────┘
```

### Key Design Principles

1. **Single Responsibility**: Each class has one clear purpose
2. **Dependency Injection**: Spring manages all dependencies
3. **Separation of Concerns**: Clean separation between layers
4. **Validation at Service Level**: All business rules validated in service
5. **In-Memory Storage**: Uses `ArrayList` and `AtomicLong` for concurrent access

---

## 📝 Example Workflow

### 1. Create a Task
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d "{\"title\": \"Learn Spring Boot\"}"
```

### 2. List All Tasks
```bash
curl http://localhost:8080/api/todos
```

### 3. Toggle Task Completion
```bash
curl -X PUT http://localhost:8080/api/todos/1/toggle
```

### 4. Delete a Task
```bash
curl -X DELETE http://localhost:8080/api/todos/1
```

---

## ✅ Validation Rules

| Field | Rule |
|-------|------|
| Title | Required, minimum 3 characters, trimmed |
| Done | Boolean, defaults to `false` |
| ID | Auto-generated, unique, sequential |

---

## 🐛 Troubleshooting

### Frontend cannot connect to backend
- Ensure backend is running on `http://localhost:8080`
- Check browser console for CORS errors
- Verify CORS configuration allows `http://localhost:5500`

### Tests fail to compile
- Ensure JUnit 5 is in the classpath (included in `pom.xml`)
- Try running `mvn clean compile test`

### Port already in use
- Change Spring Boot port in `application.properties`:
  ```properties
  server.port=8081
  ```
- Update frontend API URL in `app.js`

---

## 📦 Dependencies

All dependencies are managed by Maven in `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <scope>test</scope>
</dependency>
```

---

## 🎓 Learning Objectives Met

- ✅ Clean layered architecture with clear separation of concerns
- ✅ Spring Boot dependency injection and component management
- ✅ RESTful API design with proper HTTP semantics
- ✅ Exception handling and validation
- ✅ JUnit 5 unit testing best practices
- ✅ Frontend-backend integration with CORS
- ✅ In-memory data persistence
- ✅ CRUD-like operations implementation

---

## 📄 License

This is an educational project for the Riwi program.

---

## 👨‍💻 Author

Developed as part of the Spring Boot training week at Riwi.

---

Happy coding! 🚀
