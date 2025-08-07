# Spring Boot CRUD Application

A RESTful CRUD (Create, Read, Update, Delete) application built with Spring Boot that manages User entities.

## Features

- **Create** new users
- **Read** user information (all users, by ID, by email, search functionality)
- **Update** existing user information
- **Delete** users
- Input validation
- Error handling
- H2 in-memory database for development
- RESTful API endpoints

## Technologies Used

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Web
- H2 Database
- Maven
- Bean Validation

## Project Structure

```
src/
├── main/
│   ├── java/com/example/crudapp/
│   │   ├── controller/
│   │   │   └── UserController.java      # REST endpoints
│   │   ├── entity/
│   │   │   └── User.java                # JPA entity
│   │   ├── repository/
│   │   │   └── UserRepository.java      # Data access layer
│   │   ├── service/
│   │   │   └── UserService.java         # Business logic
│   │   └── CrudAppApplication.java      # Main application class
│   └── resources/
│       └── application.properties       # Configuration
```

## API Endpoints

### User Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Create a new user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| GET | `/api/users/email/{email}` | Get user by email |
| PUT | `/api/users/{id}` | Update user by ID |
| DELETE | `/api/users/{id}` | Delete user by ID |
| GET | `/api/users/{id}/exists` | Check if user exists |
| GET | `/api/users/count` | Get total user count |

### Search Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users/search/name?name={name}` | Search users by name |
| GET | `/api/users/search?keyword={keyword}` | Search users by name or email |

## User Entity

```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "address": "123 Main St, City",
  "phone": "123-456-7890"
}
```

### Validation Rules

- **Name**: Required, 2-50 characters
- **Email**: Required, valid email format, unique
- **Address**: Optional, max 100 characters
- **Phone**: Optional, max 15 characters

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Database Console

Access the H2 database console at: `http://localhost:8080/h2-console`

- **JDBC URL**: `jdbc:h2:mem:crudapp`
- **Username**: `sa`
- **Password**: (leave empty)

## Example API Usage

### Create a User

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "address": "123 Main St",
    "phone": "123-456-7890"
  }'
```

### Get All Users

```bash
curl http://localhost:8080/api/users
```

### Get User by ID

```bash
curl http://localhost:8080/api/users/1
```

### Update User

```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Smith",
    "email": "john.smith@example.com",
    "address": "456 Oak Ave",
    "phone": "987-654-3210"
  }'
```

### Delete User

```bash
curl -X DELETE http://localhost:8080/api/users/1
```

### Search Users

```bash
# Search by name
curl "http://localhost:8080/api/users/search/name?name=John"

# Search by keyword (name or email)
curl "http://localhost:8080/api/users/search?keyword=john"
```

## Development Features

- **Auto-reload**: The application supports hot reloading during development
- **SQL Logging**: Database queries are logged to the console
- **Error Handling**: Comprehensive error responses with appropriate HTTP status codes
- **CORS**: Cross-origin requests are enabled for frontend integration

## Next Steps

To extend this application, you could:

1. Add authentication and authorization
2. Implement pagination for large datasets
3. Add more entity relationships
4. Switch to a production database (PostgreSQL, MySQL)
5. Add API documentation with Swagger/OpenAPI
6. Implement caching
7. Add unit and integration tests