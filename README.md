# Task Management API

A simple RESTful API built with **Spring Boot (2.7.x)** and **Java 8** to manage tasks.  
Includes CRUD operations, Swagger UI for documentation, and clean layered architecture.

---

## 🛠️ Tech Stack
- Java 8 (Temurin)
- Spring Boot 2.7.x
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Springdoc OpenAPI (Swagger UI)

---

## 🚀 Features
✅ Create, Read, Update,  tasks  
✅ Auto-generated API documentation via Swagger  
✅ Exception handling and validation  
✅ Simple in-memory database (H2) for easy testing  

---

## 🧩 API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| GET | `/api/tasks/getList` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks/create` | Create new task |
| PUT | `/api/tasks/{id}/status` | Update existing task |


---

## 🧪 Example JSON for POST
```json
{
  "taskId": "03",
  "title": "cooking",
  "assignedTo": "E1236",
  "priority": "low",
  "status": "in progress"
}
