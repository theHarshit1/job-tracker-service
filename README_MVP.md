# AI Job Tracker - MVP Backend

A production-ready Spring Boot microservice for managing job applications with comprehensive status tracking capabilities.

## 🎯 Features

- ✅ Create, Read, Update, Delete job applications (CRUD)
- ✅ Track job application status changes
- ✅ Comprehensive status history records
- ✅ RESTful API with standardized response format
- ✅ OpenAPI/Swagger documentation
- ✅ Input validation and error handling
- ✅ JPA Auditing with automatic timestamps
- ✅ Modular monolith architecture

## 🛠️ Technology Stack

- **Java 21** - Latest LTS version
- **Spring Boot 3.5.15** - Latest stable version
- **Spring Data JPA** - Data persistence layer
- **PostgreSQL** - Primary database
- **Lombok** - Reduce boilerplate code
- **Spring Validation** - Input validation
- **Spring Security** - (configured, all requests allowed for MVP)
- **SpringDoc OpenAPI 2.8.16** - API documentation
- **Maven 3.9.16+** - Build management

## 📋 Project Structure

```
src/main/java/com/example/jobtrackerservice/
├── controller/          # REST endpoints
├── service/             # Business logic interfaces
├── service/impl/        # Service implementations
├── repository/          # Data access layer
├── entity/              # JPA entities
├── dto/
│   ├── request/         # Request DTOs
│   └── response/        # Response DTOs
├── mapper/              # DTO <-> Entity mappers
├── exception/           # Custom exceptions & handlers
├── config/              # Spring configurations
├── enums/               # Enumerations
└── JobTrackerServiceApplication.java

src/main/resources/
└── application.yaml     # Application configuration
```

## 🚀 Getting Started

### Prerequisites

- Java 21
- PostgreSQL 12+
- Maven 3.9.16+

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd job-tracker-service
   ```

2. **Create PostgreSQL database**
   ```sql
   CREATE DATABASE jobtracker;
   ```

3. **Build the project**
   ```bash
   mvn clean compile
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## 📚 API Documentation

Access the Swagger UI at: **http://localhost:8080/swagger-ui/index.html**

### API Endpoints

#### Create Job Application
```http
POST /api/jobs
Content-Type: application/json

{
  "company": "Google",
  "role": "Software Engineer",
  "source": "LinkedIn",
  "status": "APPLIED",
  "appliedDate": "2024-06-15"
}
```

#### Get All Jobs
```http
GET /api/jobs
```

#### Get Job by ID
```http
GET /api/jobs/{id}
```

#### Update Job
```http
PUT /api/jobs/{id}
Content-Type: application/json

{
  "company": "Google",
  "role": "Senior Software Engineer",
  "source": "LinkedIn",
  "status": "SCREENING",
  "appliedDate": "2024-06-15"
}
```

#### Update Job Status
```http
PATCH /api/jobs/{id}/status
Content-Type: application/json

{
  "status": "INTERVIEW"
}
```

#### Delete Job
```http
DELETE /api/jobs/{id}
```

## 💾 Database Schema

### Jobs Table
```sql
CREATE TABLE jobs (
    id BIGSERIAL PRIMARY KEY,
    company VARCHAR(255) NOT NULL,
    role VARCHAR(255) NOT NULL,
    source VARCHAR(255),
    status VARCHAR(50) NOT NULL,
    applied_date DATE NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
```

### Job Status History Table
```sql
CREATE TABLE job_status_history (
    id BIGSERIAL PRIMARY KEY,
    job_id BIGINT NOT NULL REFERENCES jobs(id),
    old_status VARCHAR(50) NOT NULL,
    new_status VARCHAR(50) NOT NULL,
    changed_at TIMESTAMP NOT NULL
);
```

## 🔄 Job Status Workflow

Available statuses:
- `APPLIED` - Initial application submitted
- `SCREENING` - Under HR/recruiter review
- `INTERVIEW` - Interview scheduled or in progress
- `OFFER` - Offer received
- `REJECTED` - Application rejected

## 📝 API Response Format

All API responses follow a standardized format:

**Success Response:**
```json
{
  "success": true,
  "message": "Job created successfully",
  "data": {
    "id": 1,
    "company": "Google",
    "role": "Software Engineer",
    "source": "LinkedIn",
    "status": "APPLIED",
    "appliedDate": "2024-06-15",
    "createdAt": "2024-06-15T10:30:00",
    "updatedAt": "2024-06-15T10:30:00"
  }
}
```

**Error Response:**
```json
{
  "success": false,
  "message": "Job not found with id: 999",
  "status": 404,
  "timestamp": "2024-06-15T10:30:00"
}
```

## 🏗️ Architecture Patterns

### Layered Architecture
- **Controller Layer**: HTTP request handling and response formatting
- **Service Layer**: Business logic and validation
- **Repository Layer**: Data persistence operations
- **Entity Layer**: Domain models with JPA annotations

### Key Design Decisions
1. **DTOs separates domain from API contract** - Changes to entities don't affect API
2. **Mapper pattern** - Type-safe conversion between entities and DTOs
3. **Custom exceptions** - Clear error handling throughout the application
4. **JPA Auditing** - Automatic timestamp management
5. **Transaction management** - Service layer handles all data consistency

## 📦 Build Commands

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package as JAR
mvn clean package

# Run directly
mvn spring-boot:run

# Build Docker image
mvn spring-boot:build-image

# Create Docker image with tag
mvn spring-boot:build-image -Dspring-boot.build-image.imageName=job-tracker-service:1.0.0
```

## 🧪 Testing

Run all tests:
```bash
mvn test
```

Run specific test class:
```bash
mvn test -Dtest=JobControllerTest
```

## 📊 Monitoring

Actuator endpoints available at:
- Health: `http://localhost:8080/actuator/health`
- Info: `http://localhost:8080/actuator/info`
- Metrics: `http://localhost:8080/actuator/metrics`

## 🔐 Security Configuration

Currently configured to allow all requests (CSRF disabled) for MVP purposes.

For production, implement:
1. JWT-based authentication
2. Role-based access control (RBAC)
3. Request signing
4. Rate limiting

## 🚦 Configuration Files

### application.yaml
Main configuration file with database, JPA, and logging settings.

### Environment-Specific Configs (Future)
- `application-dev.yaml` - Development environment
- `application-prod.yaml` - Production environment
- `application-test.yaml` - Test environment

Activate with: `--spring.profiles.active=prod`

## 📚 Key Dependencies

| Dependency | Version | Purpose |
|-----------|---------|---------|
| spring-boot-starter-web | 3.5.15 | REST API |
| spring-boot-starter-data-jpa | 3.5.15 | ORM |
| postgresql | Latest | Database driver |
| lombok | Latest | Code generation |
| springdoc-openapi | 2.8.16 | API documentation |
| spring-boot-starter-validation | 3.5.15 | Input validation |

## 🐛 Troubleshooting

### PostgreSQL Connection Error
- Verify PostgreSQL is running: `sudo service postgresql status`
- Check credentials in `application.yaml`
- Ensure database `jobtracker` exists

### Lombok Not Working
- IDE: Enable annotation processing in settings
- CLI: Run `mvn clean compile`

### Swagger UI Not Loading
- Check `http://localhost:8080/swagger-ui/index.html`
- Verify port 8080 is not in use
- Check browser console for errors

### Build Warnings from Lombok
- Expected on Java 21+ - non-blocking
- Address in future Lombok releases

## 📖 Resources

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/3.5.15/reference/)
- [Spring Data JPA Guide](https://docs.spring.io/spring-boot/3.5.15/reference/data/sql.html#data.sql.jpa-and-spring-data)
- [Spring Security Reference](https://docs.spring.io/spring-boot/3.5.15/reference/web/spring-security.html)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [Lombok Project](https://projectlombok.org/)

## 🎓 Development Workflow

### Adding a New Feature

1. **Create Entity** (if needed)
   ```java
   @Entity
   @Table(name = "table_name")
   @Data
   public class NewEntity { }
   ```

2. **Create DTOs**
   ```java
   CreateNewEntityRequest, UpdateNewEntityRequest
   ```

3. **Create Repository**
   ```java
   public interface NewEntityRepository extends JpaRepository<NewEntity, Long> { }
   ```

4. **Create Service**
   - Interface: `NewEntityService`
   - Implementation: `NewEntityServiceImpl`

5. **Create Controller**
   - REST endpoints with `@RestController`
   - Use `@Operation` for Swagger documentation

6. **Write Tests**
   - Use `@SpringBootTest` for integration tests
   - Use `@ExtendWith(MockitoExtension.class)` for unit tests

7. **Update Documentation**
   - Add API endpoint description
   - Update AGENTS.md if new patterns introduced

## 📄 License

This project is licensed under the Apache License 2.0 - see LICENSE file for details.

## 👥 Contributing

1. Create a feature branch: `git checkout -b feature/your-feature`
2. Commit changes: `git commit -am 'Add new feature'`
3. Push to branch: `git push origin feature/your-feature`
4. Submit a Pull Request

## 📞 Support

For issues and questions, please create an issue in the repository.

---

**Last Updated**: June 15, 2024

