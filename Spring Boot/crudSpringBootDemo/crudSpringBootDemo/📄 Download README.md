# Spring Boot Annotations: Beginner-Friendly Notes

> **Based on Spring Boot Full Course #11 (Student CRUD project).**  
> The **9 core annotations** below come from the Lecture 11 application code discussed in our notes. Other useful annotations appear in a separate section so you don't mix them up.

## First, understand the big picture

A request usually flows like this:

**Postman / Client → Controller → Service → Repository → Database**

- **Controller:** Accepts the request and returns a response.
- **Service:** Handles application/business rules.
- **Repository:** Reads or writes data.
- **Entity:** Describes the data stored in the database. (It is not a step in the request flow.)

## The 9 core annotations at a glance

| Annotation | Simple meaning | Typically placed on |
| --- | --- | --- |
| `@SpringBootApplication` | Start/configure the Spring Boot app | Main class |
| `@RestController` | This class handles REST API requests | Controller class |
| `@RequestMapping` | Set a shared route or map a request | Controller class/method |
| `@PostMapping` | Handle an HTTP POST request | Controller method |
| `@RequestBody` | Read incoming JSON into a Java object | Controller method parameter |
| `@Service` | This class holds business logic | Service class |
| `@Repository` | This class accesses data | Repository class |
| `@Entity` | This Java class represents persisted data | Entity class |
| `@Id` | This field is the entity's primary key | Entity field |

---

## 1. `@SpringBootApplication` — Start the application

**Think:** “This is the main entry point.”

```java
@SpringBootApplication
public class StudentApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }
}
```

- Enables Spring Boot auto-configuration and component scanning.
- Includes the roles of `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`.

## 2. `@RestController` — Accept API requests

**Think:** “This class talks to the client.”

```java
@RestController
public class StudentController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello!";
    }
}
```

A GET request to `/hello` returns `Hello!` in the response body.

> `@RestController` combines `@Controller` and `@ResponseBody`.

## 3. `@RequestMapping` — Set the URL path

**Think:** “All routes here start with this prefix.”

```java
@RestController
@RequestMapping("/api/students")
public class StudentController {
    // endpoints here
}
```

For example, a method mapped to `/create` inside this class has the full path **`/api/students/create`**.

> `@RequestMapping` can also configure request methods, headers, and other mapping conditions.

## 4. `@PostMapping` — Handle a POST request

**Think:** “Run this method when a POST request arrives.”

```java
@PostMapping("/create")
public String createStudent() {
    return "Student received";
}
```

With the class-level prefix above, send **`POST /api/students/create`**.

> POST often creates a resource, but `@PostMapping` itself does **not** store anything in the database.

## 5. `@RequestBody` — Receive JSON as a Java object

**Think:** “Convert the request body into my `Student` object.”

```java
@PostMapping("/create")
public Student createStudent(@RequestBody Student student) {
    return student;
}
```

Example JSON sent from Postman:

```json
{
  "id": 1,
  "name": "Rahul"
}
```

Spring uses an HTTP message converter (often Jackson for JSON) to create a `Student` object from the body. This example **echoes** the student; it does not save it.

## 6. `@Service` — Put business logic here

**Think:** “This class decides what the app should do.”

```java
@Service
public class StudentService {
    public String welcomeStudent() {
        return "Welcome, student!";
    }
}
```

Spring registers this class as a managed **bean** so other Spring components can use it. The annotation by itself does not run a method.

## 7. `@Repository` — Access stored data

**Think:** “This class is responsible for data access.”

```java
@Repository
public class StudentRepository {
    public String saveStudent() {
        return "Demo only: not saved to a database";
    }
}
```

The example is **only a dummy repository**. `@Repository` does not automatically implement database saving. It also identifies a data-access component and can participate in persistence exception translation.

## 8. `@Entity` — Represent database data

**Think:** “This Java class is a JPA entity.”

```java
@Entity
public class Student {
    @Id
    private Long id;
    private String name;
}
```

JPA uses entity metadata to map Java objects to persistent records. Table creation depends on database and JPA configuration; `@Entity` alone does not create a table.

## 9. `@Id` — Identify the primary key

**Think:** “This field uniquely identifies a record.”

```java
@Id
private Long id;
```

`@Id` tells JPA which field is the primary key. It does **not** automatically generate IDs.

To request generated IDs, you can use `@GeneratedValue` (covered below).

---

## How they work together: quick walkthrough

1. `@SpringBootApplication` starts and configures the app.
2. `@RestController` exposes API endpoints.
3. `@RequestMapping` defines a common path such as `/api/students`.
4. `@PostMapping("/create")` accepts the POST request.
5. `@RequestBody` turns request JSON into a `Student` object.
6. The controller calls a `@Service` bean to handle business logic.
7. The service may call a `@Repository` component to access data.
8. JPA understands the `@Entity` class and its `@Id` primary key.

**Key caution:** The lecture's first API uses a dummy flow. Receiving and returning a student is **not the same as saving it in MySQL**.

## Extra annotations to learn next (not the 9 core ones)

### HTTP/API annotations

| Annotation | Simple meaning |
| --- | --- |
| `@GetMapping` | Handle GET requests (read data) |
| `@PutMapping` | Handle PUT requests (replace/update data) |
| `@PatchMapping` | Handle PATCH requests (partial updates) |
| `@DeleteMapping` | Handle DELETE requests |
| `@PathVariable` | Read a value from the URL path, e.g. `/students/5` |
| `@RequestParam` | Read a query parameter, e.g. `?page=2` |
| `@ResponseBody` | Send a method's return value in the HTTP response body |
| `@ResponseStatus` | Set a response's HTTP status |

### Spring bean/configuration annotations

| Annotation | Simple meaning |
| --- | --- |
| `@Component` | Register a general Spring-managed component |
| `@Autowired` | Ask Spring to inject a dependency (not needed on a class's single constructor) |
| `@Configuration` | Declare a configuration class |
| `@Bean` | Register an object returned by a configuration method |

### JPA/database annotations

| Annotation | Simple meaning |
| --- | --- |
| `@Table` | Customize the table name/mapping |
| `@Column` | Customize a column's mapping |
| `@GeneratedValue` | Configure primary-key generation |

Example of a generated primary key:

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```

> `GenerationType.IDENTITY` is an enum value, **not an annotation**. Its support depends on the database.

## Easy comparisons (common beginner confusion)

- **`@RestController` vs `@Service`:** HTTP requests vs business logic.
- **`@Service` vs `@Repository`:** Business rules vs data access.
- **`@RequestMapping` vs `@PostMapping`:** General request mapping vs POST-specific mapping.
- **`@RequestBody` vs `@ResponseBody`:** Read incoming data vs write outgoing data.
- **`@Entity` vs `@Repository`:** Describes persistent data vs performs data access.
- **`@Id` vs `@GeneratedValue`:** Marks the key vs configures how it is generated.

## One-minute revision

**Start** → `@SpringBootApplication`  
**API class** → `@RestController`  
**Base URL** → `@RequestMapping`  
**POST endpoint** → `@PostMapping`  
**Read JSON** → `@RequestBody`  
**Business logic** → `@Service`  
**Data access** → `@Repository`  
**Data model** → `@Entity`  
**Primary key** → `@Id`

---

## References

- [Spring Boot Full Course #11 video](https://www.youtube.com/watch?v=6kCCIdLLGRs)
- [Course GitHub repository](https://github.com/adityatandon15/Spring-Framework-Full-Course)
- [Spring Framework reference documentation](https://docs.spring.io/spring-framework/reference/)
- [Spring Data JPA reference documentation](https://docs.spring.io/spring-data/jpa/reference/)

*These are simplified study notes based on the annotations listed in our earlier lecture discussion. They are not a verbatim transcript.*
