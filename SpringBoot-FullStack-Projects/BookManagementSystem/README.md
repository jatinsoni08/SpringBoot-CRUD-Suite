# 📚 BookManagementSystem

A full-stack Spring Boot application for managing books — built with REST APIs, Spring Security (OAuth2 + Form Login), Role-Based Access Control, Thymeleaf frontend, and Global Exception Handling.

---

## 🚀 Features

| Feature               | Description                                          |
| --------------------- | ---------------------------------------------------- |
| ✅ CRUD Operations    | Create, Read, Update, Delete books                   |
| 🔐 OAuth2 Login       | Google login via Spring Security OAuth2              |
| 👤 Form Login         | Username/password login (ADMIN & USER roles)         |
| 🛡️ Role Based Access  | ADMIN → full access, USER → read only                |
| ⚠️ Exception Handling | Global exception handler with proper error responses |
| 🖥️ Thymeleaf Frontend | Clean sidebar dashboard UI                           |
| 🗄️ MySQL Database     | Persistent storage with Spring Data JPA              |

---

## 🛠️ Tech Stack

- **Backend** — Java 17, Spring Boot, Spring Security, Spring Data JPA
- **Frontend** — Thymeleaf, HTML, CSS, Font Awesome
- **Database** — MySQL
- **Security** — OAuth2 (Google), Form Login, InMemoryUserDetailsManager
- **Build Tool** — Maven

---

## 📁 Project Structure

```
BookManagementSystem/
├── config/
│   └── SecurityConfig.java
├── controller/
│   ├── BookController.java       ← REST API
│   └── WebController.java        ← Thymeleaf views
├── entity/
│   └── Book.java
├── exception/
│   ├── BookNotFoundException.java
│   └── GlobalExceptionHandler.java
├── repository/
│   └── BookRepository.java
├── service/
│   ├── BookService.java
│   └── BookServiceImpl.java
└── resources/
    ├── templates/
    │   ├── login.html
    │   ├── books.html
    │   ├── add-book.html
    │   └── edit-book.html
    └── application.properties
```

---

## 🔐 Security Configuration

### Login Options

| Method     | Credentials        | Role   |
| ---------- | ------------------ | ------ |
| Form Login | `jatin / 12345`    | ADMIN  |
| Form Login | `guest / guest123` | USER   |
| OAuth2     | Google Account     | GOOGLE |

### Role Permissions

| Endpoint       | ADMIN | USER | GOOGLE |
| -------------- | ----- | ---- | ------ |
| View all books | ✅    | ✅   | ✅     |
| Add book       | ✅    | ❌   | ❌     |
| Edit book      | ✅    | ❌   | ❌     |
| Delete book    | ✅    | ❌   | ❌     |

---

## 🌐 API Endpoints (REST)

| Method   | Endpoint                 | Description    |
| -------- | ------------------------ | -------------- |
| `GET`    | `/books/get-allbook`     | Get all books  |
| `GET`    | `/books/getoneBook/{id}` | Get book by ID |
| `POST`   | `/books/save`            | Save new book  |
| `PUT`    | `/books/update/{id}`     | Update book    |
| `DELETE` | `/books/delete/{id}`     | Delete book    |

---

## 🖥️ Web Endpoints (Thymeleaf)

| Method | Endpoint                 | Description           |
| ------ | ------------------------ | --------------------- |
| `GET`  | `/web/books`             | Dashboard — all books |
| `GET`  | `/web/books/add`         | Add book form         |
| `POST` | `/web/books/save`        | Save book             |
| `GET`  | `/web/books/edit/{id}`   | Edit book form        |
| `POST` | `/web/books/update/{id}` | Update book           |
| `GET`  | `/web/books/delete/{id}` | Delete book           |

---

## ⚙️ Configuration

### `application.properties`

```properties
spring.application.name=BookManagementSystem_04

# MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/bookmanagement_springdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server
server.port=8080

# OAuth2 Google
spring.security.oauth2.client.registration.google.client-id=YOUR_CLIENT_ID_HERE
spring.security.oauth2.client.registration.google.client-secret=YOUR_CLIENT_SECRET_HERE
spring.security.oauth2.client.registration.google.scope=email,profile
```

---

## 🗄️ Database

- **Database Name** — `bookmanagement_springdb`
- **Table Name** — `book`
- **Entity Fields** — `id`, `title`, `author`, `price`

---

## ⚠️ Exception Handling

| Scenario       | Response                                 |
| -------------- | ---------------------------------------- |
| Book not found | `{"error": "Book not found with id: X"}` |

---

## 🚀 How to Run

1. Clone the repository
2. Create MySQL database:

```sql
CREATE DATABASE bookmanagement_springdb;
```

3. Add your credentials in `application.properties`
4. Add Google OAuth2 Client ID & Secret
5. Run the application:

```bash
mvn spring-boot:run
```

6. Open browser: `http://localhost:8080`

---

## 📌 Notes

- Replace all `YOUR_*` placeholders in `application.properties` before pushing to GitHub
- OAuth2 redirect URI must be registered in Google Cloud Console:
  `http://localhost:8080/login/oauth2/code/google`
- Default port is `8080`
