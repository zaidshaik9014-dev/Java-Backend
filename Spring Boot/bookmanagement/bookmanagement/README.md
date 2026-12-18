# Book Management

A RESTful backend application for managing a book inventory, built with Spring Boot, Spring Data JPA and MySQL. It supports full CRUD operations on books through a JSON API.

## Tech Stack

| Layer       | Technology                 |
|-------------|----------------------------|
| Language    | Java 17                    |
| Framework   | Spring Boot 4.2.0          |
| Persistence | Spring Data JPA, Hibernate |
| Database    | MySQL                      |
| Build tool  | Maven (wrapper included)   |
| Server      | Embedded Apache Tomcat     |
| API testing | Postman                    |

## Features

- Create, read, update and delete books
- Layered architecture: controller, service, repository, entity
- Proper HTTP status codes (`201 Created`, `200 OK`, `404 Not Found`)
- Database tables generated automatically by Hibernate

## Prerequisites

- JDK 17 or later
- MySQL 8.x running locally on port 3306
- Git

Maven does not need to be installed separately; the project includes the Maven Wrapper (`mvnw` / `mvnw.cmd`).

## Getting Started

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd bookmanagement
```

### 2. Create the database

```sql
CREATE DATABASE book_db;
```

### 3. Configure the application

Edit `src/main/resources/application.properties` and set your MySQL credentials:

```properties
spring.application.name=bookmanagement

spring.datasource.url=jdbc:mysql://localhost:3306/book_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> **Note:** Never commit your real password. Consider reading it from an environment variable: `spring.datasource.password=${DB_PASSWORD}`

### 4. Run the application

**Windows**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

The API is available at `http://localhost:8080`. To change the port, set `server.port=8081` in `application.properties`.

## API Reference

Base URL: `http://localhost:8080/api/books`

| Method | Endpoint       | Description       | Success response            | Error response  |
|--------|----------------|-------------------|-----------------------------|-----------------|
| POST   | `/create`      | Add a new book    | `201 Created` + book        | n/a             |
| GET    | `/get/{id}`    | Get a book by ID  | `200 OK` + book             | `404 Not Found` |
| GET    | `/getAll`      | List all books    | `200 OK` + list of books    | n/a             |
| PUT    | `/update/{id}` | Update a book     | `200 OK` + updated book     | `404 Not Found` |
| DELETE | `/delete/{id}` | Delete a book     | `200 OK` + `Record Deleted!`| `404 Not Found` |

### Book model

| Field      | Type    | Notes                     |
|------------|---------|---------------------------|
| `id`       | Long    | Auto-generated primary key|
| `title`    | String  |                           |
| `author`   | String  |                           |
| `isbn`     | String  |                           |
| `price`    | double  |                           |
| `quantity` | int     | Copies in stock           |

### Example requests

**Create a book**

```bash
curl -X POST http://localhost:8080/api/books/create \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "9780132350884",
    "price": 450.0,
    "quantity": 10
  }'
```

Response (`201 Created`):

```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "price": 450.0,
  "quantity": 10
}
```

**Get all books**

```bash
curl http://localhost:8080/api/books/getAll
```

**Update a book**

```bash
curl -X PUT http://localhost:8080/api/books/update/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "9780132350884",
    "price": 399.0,
    "quantity": 8
  }'
```

**Delete a book**

```bash
curl -X DELETE http://localhost:8080/api/books/delete/1
```

## Testing with Postman

All endpoints were tested with [Postman](https://www.postman.com/). To try them yourself:

1. Start the application and make sure it is running on `http://localhost:8080`.
2. Create a new request in Postman and choose the HTTP method from the API Reference table.
3. For `POST` and `PUT` requests, open the **Body** tab, select **raw**, set the type to **JSON**, and paste a book payload like the one in the examples above.
4. Click **Send** and check the status code and response body.

A suggested order for a quick end-to-end check: `create` a book, `getAll`, `get/{id}`, `update/{id}`, then `delete/{id}`, and finally request the deleted ID again to confirm that it returns `404 Not Found`.

## Project Structure

```
bookmanagement
├── src
│   ├── main
│   │   ├── java/com/zaid/bookmanagement
│   │   │   ├── BookmanagementApplication.java
│   │   │   ├── controller
│   │   │   │   └── BookController.java
│   │   │   ├── entity
│   │   │   │   └── Book.java
│   │   │   ├── repository
│   │   │   └── service
│   │   │       └── BookService.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java/com/zaid/bookmanagement
│           └── BookmanagementApplicationTests.java
├── .mvn/wrapper
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Running Tests

```bash
./mvnw test
```

## Troubleshooting

| Error                          | Cause                                      | Fix                                                      |
|--------------------------------|--------------------------------------------|----------------------------------------------------------|
| `Unknown database 'book_db'`   | The database has not been created          | Run `CREATE DATABASE book_db;`                           |
| `Port 8080 was already in use` | Another process, often a previous run      | Stop that process, or set `server.port` to another value|
| `Access denied for user`       | Wrong MySQL username or password           | Check the credentials in `application.properties`        |

## Roadmap

- [ ] Input validation (`@Valid`, non-blank title, positive price)
- [ ] Global exception handling
- [ ] Pagination and search by title or author
- [ ] Unit and integration tests
- [ ] API documentation with Swagger / OpenAPI

## Author

**Zaid**