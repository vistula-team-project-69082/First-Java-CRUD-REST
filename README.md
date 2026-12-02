# First-Java-CRUD-REST

A simple **Java Spring Boot** application that manages **customers** and exposes CRUD operations through a **REST API** (JSON).

- **Student ID:** 69082
- **GitHub:** [vistula-team-project-69082](https://github.com/vistula-team-project-69082)
- **Course:** Team Project – IT (First Java CRUD – REST API Extension)

## Technologies

- Java 17, Spring Boot 3 (Spring Web, Spring Data JPA)
- H2 in-memory database (4 sample customers are added at startup)
- Maven

## How to run the application

**Requirements:** JDK 17 or newer. IntelliJ IDEA is recommended.

**Option A – IntelliJ IDEA**
1. `File → Open` and select this folder.
2. Wait until Maven downloads the dependencies.
3. Open `src/main/java/com/vistula/crud/Application.java` and click **Run**.

**Option B – command line** (Maven installed)
```bash
mvn spring-boot:run
```

The application starts on **http://localhost:8080**.
Note: the database is in memory, so data is reset when the application restarts.

## API endpoints

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 |
| GET | `/api/customers/{id}` | Return a customer by ID | 200, 404 |
| GET | `/api/customers?name=John` | Filter customers by first or last name | 200 |
| POST | `/api/customers` | Create a customer | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204, 404 |
| GET | `/api/info` | Application information (studentId, applicationName, version) | 200 |
| GET | `/api/customers/statistics` | Total number of customers and contributor ID (added by Pull Request) | 200 |

**Validation (400 Bad Request):** `firstName` and `lastName` are required, and `email` must contain `@`.

### Customer JSON

```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Smith",
  "email": "john.smith@example.com"
}
```

## Example API requests (curl)

```bash
# Get all customers
curl -i http://localhost:8080/api/customers

# Get customer by ID
curl -i http://localhost:8080/api/customers/1

# Filter by name
curl -i "http://localhost:8080/api/customers?name=John"

# Create a customer
curl -i -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"firstName":"Zehra","lastName":"Ozer","email":"zehra@example.com"}'

# Update a customer
curl -i -X PUT http://localhost:8080/api/customers/2 -H "Content-Type: application/json" -d '{"firstName":"Anna","lastName":"Nowicka","email":"anna.nowicka@example.com"}'

# Delete a customer
curl -i -X DELETE http://localhost:8080/api/customers/4

# Error example: customer not found (404)
curl -i http://localhost:8080/api/customers/999

# Application info
curl -i http://localhost:8080/api/info

# Statistics
curl -i http://localhost:8080/api/customers/statistics
```

All requests are also available in the [`requests.http`](requests.http) file.

## Screenshots

All screenshots are in the [`doc`](doc) folder:

| File | Shows |
|---|---|
| `01-startup-logs.png` | Application startup logs |
| `02-running-locally.png` | Application running locally |
| `03-get.png` | GET request (200) |
| `04-post.png` | POST request (201) |
| `05-put.png` | PUT request (200) |
| `06-delete.png` | DELETE request (204) |
| `07-filter.png` | Filtering customers by name |
| `08-error-404.png` | Error response – 404 Not Found |
| `09-error-400.png` | Error response – 400 Bad Request |
| `10-statistics.png` | Statistics endpoint |

## Team collaboration (Pull Requests)

- **Pull Request I received (merged into my repository):** https://github.com/vistula-team-project-69082/First-Java-CRUD-REST/pull/1
- **Pull Request I created (merged into the partner repository):** https://github.com/zehra4602/First-Java-CRUD-REST/pull/1

> **Note:** The collaboration was simulated by me. I used my second GitHub account (`zehra4602`) to create and merge the Pull Requests, as allowed by the instructor for students without a partner.
