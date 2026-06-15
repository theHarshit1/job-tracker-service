# AI Job Tracker - MVP Backend Setup & Quick Reference

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Maven 3.9.16+
- PostgreSQL 12+ (for dev/prod)

### Build & Run

```bash
# Build the project
mvn clean compile

# Run directly with Maven (uses default application.yaml - PostgreSQL required)
mvn spring-boot:run

# Build JAR package
mvn clean package -DskipTests

# Run the packaged JAR
java -jar target/job-tracker-service-0.0.1-SNAPSHOT.jar

# Run with specific profile
java -jar target/job-tracker-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod

# Or with Maven
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```

## 📖 API Quick Reference

### Base URL
```
http://localhost:8080/api/jobs
```

### Create Job
```bash
curl -X POST http://localhost:8080/api/jobs \
  -H "Content-Type: application/json" \
  -d '{
    "company": "Google",
    "role": "Software Engineer",
    "source": "LinkedIn",
    "status": "APPLIED",
    "appliedDate": "2024-06-15"
  }'
```

### Get All Jobs
```bash
curl http://localhost:8080/api/jobs
```

### Get Job by ID
```bash
curl http://localhost:8080/api/jobs/1
```

### Update Job (Full Update)
```bash
curl -X PUT http://localhost:8080/api/jobs/1 \
  -H "Content-Type: application/json" \
  -d '{
    "company": "Google",
    "role": "Senior Software Engineer",
    "source": "LinkedIn",
    "status": "SCREENING",
    "appliedDate": "2024-06-15"
  }'
```

### Update Job Status (Partial Update)
```bash
curl -X PATCH http://localhost:8080/api/jobs/1/status \
  -H "Content-Type: application/json" \
  -d '{"status": "INTERVIEW"}'
```

### Delete Job
```bash
curl -X DELETE http://localhost:8080/api/jobs/1
```

## 🗂️ Project Structure

```
src/main/java/com/example/jobtrackerservice/
├── JobTrackerServiceApplication.java     # Entry point
├── controller/                            # REST endpoints
│   └── JobController.java
├── service/                               # Interfaces
│   ├── JobService.java
│   └── impl/                              # Implementations
│       └── JobServiceImpl.java
├── repository/                            # Data access
│   ├── JobRepository.java
│   └── JobStatusHistoryRepository.java
├── entity/                                # JPA entities
│   ├── Job.java
│   └── JobStatusHistory.java
├── dto/
│   ├── request/                           # Request DTOs
│   │   ├── CreateJobRequest.java
│   │   ├── UpdateJobRequest.java
│   │   └── UpdateJobStatusRequest.java
│   └── response/                          # Response DTOs
│       ├── JobResponse.java
│       └── ApiResponse.java
├── mapper/                                # Entity/DTO conversion
│   └── JobMapper.java
├── exception/                             # Exception handling
│   ├── ResourceNotFoundException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
├── config/                                # Configuration
│   ├── JpaAuditingConfig.java
│   ├── SecurityConfig.java
│   └── OpenApiConfig.java
└── enums/                                 # Enumerations
    └── JobStatus.java
```

## 🗃️ Database Profiles

### Default (application.yaml)
- **Database**: PostgreSQL localhost:5432/jobtracker
- **User**: admin / admin123
- **DDL Mode**: update (auto-creates/updates schema)

### Development (application-dev.yaml)
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
```
- Same as default but with debug logging

### Production (application-prod.yaml)
```bash
java -jar target/job-tracker-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```
- **DDL Mode**: validate (requires pre-existing schema)
- **Logging**: WARN level only
- **Connection Pool**: 20 max connections
- **Actuator**: Limited endpoint exposure

### Test (application-test.yaml)
- **Database**: H2 in-memory (testdb)
- **DDL Mode**: create-drop (fresh schema for each test)
- **Purpose**: Used by junit tests

## 📊 Available Job Statuses

```
APPLIED     → Initial application submitted
SCREENING   → Under HR/recruiter review
INTERVIEW   → Interview scheduled or in progress
OFFER       → Offer received
REJECTED    → Application rejected
```

## 🔍 Key Features

### 1. Full CRUD Operations
- Create, Read, Update, Delete job applications
- Type-safe DTOs for API contracts

### 2. Status Tracking
- Track status changes over time
- Automatic history record creation
- Full audit trail of transitions

### 3. Request Validation
- Required field validation (@NotBlank, @NotNull)
- Automatic error response formatting
- Validation error details in response

### 4. API Documentation
- OpenAPI 3.0 specification
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Automatic operation documentation

### 5. Consistent Response Format
All responses follow the structure:
```json
{
  "success": true/false,
  "message": "Descriptive message",
  "data": { /* Entity or list data */ },
  "status": 200,           // HTTP status (errors only)
  "timestamp": "ISO-8601"  // Timestamp (errors only)
}
```

### 6. JPA Auditing
- Automatic `createdAt` timestamp
- Automatic `updatedAt` on modifications
- No manual date handling needed
- Timezone-aware timestamps

### 7. Security Configuration
- Currently allows all requests (CSRF disabled)
- Ready for JWT/authentication implementation
- Spring Security configured and ready

## 🛠️ Extending the Application

### Adding a New Entity

1. **Create Entity** in `entity/`
```java
@Entity
@Table(name = "table_name")
@Data
public class MyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    @NotBlank
    private String field;
    
    @CreatedDate
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
```

2. **Create Repository** in `repository/`
```java
@Repository
public interface MyEntityRepository extends JpaRepository<MyEntity, Long> {
    List<MyEntity> findByStatus(String status);
}
```

3. **Create Service Interface** in `service/`
```java
public interface MyEntityService {
    MyEntityResponse create(CreateMyEntityRequest request);
    List<MyEntityResponse> getAll();
    // ... other methods
}
```

4. **Implement Service** in `service/impl/`
```java
@Service
@RequiredArgsConstructor
@Transactional
public class MyEntityServiceImpl implements MyEntityService {
    private final MyEntityRepository repository;
    private final MyEntityMapper mapper;
    // ... implement methods
}
```

5. **Create Controller** in `controller/`
```java
@RestController
@RequestMapping("/api/myentity")
@RequiredArgsConstructor
@Tag(name = "MyEntity", description = "Operations")
public class MyEntityController {
    private final MyEntityService service;
    
    @PostMapping
    @Operation(summary = "Create...")
    public ResponseEntity<ApiResponse<MyEntityResponse>> create(
            @Valid @RequestBody CreateMyEntityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<MyEntityResponse>builder()
                        .success(true)
                        .message("Created successfully")
                        .data(service.create(request))
                        .build());
    }
}
```

6. **Create Mapper** in `mapper/`
```java
@Component
public class MyEntityMapper {
    public MyEntity toEntity(CreateMyEntityRequest request) {
        // Conversion logic
    }
    
    public MyEntityResponse toResponse(MyEntity entity) {
        // Conversion logic
    }
}
```

## 🔐 Security Considerations

### Current State (MVP)
- All requests allowed
- CSRF disabled for testing
- No authentication required

### Production Requirements
1. **Implement JWT Authentication**
   - Add spring-security-jwt dependency
   - Create JwtTokenProvider
   - Update SecurityConfig with JWT filter

2. **Add Rate Limiting**
   - Consider using spring-cloud-circuitbreaker
   - Or implement basic @RateLimiter

3. **Enable CSRF Protection**
   - Update SecurityConfig
   - Add CSRF tokens to requests

4. **Validate Input**
   - Already implemented with @Valid and validation annotations
   - Consider adding custom validators

5. **Enable HTTPS**
   - Update application.yaml
   - Configure SSL certificates

## 📈 Monitoring & Health Checks

### Actuator Endpoints
```
/actuator/health        → Service health status
/actuator/metrics       → Application metrics
/actuator/info          → Application info
```

### Example Health Check
```bash
curl http://localhost:8080/actuator/health
```

Result:
```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP"
    },
    "diskSpace": {
      "status": "UP"
    }
  }
}
```

## 🐛 Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| PostgreSQL connection refused | Start PostgreSQL; verify host/port/credentials in application.yaml |
| Port 8080 already in use | Change `server.port` in application.yaml or kill process on 8080 |
| Swagger UI returns 404 | Verify springdoc-openapi-starter-webmvc-ui is in dependencies; restart app |
| Build fails - Lombok warnings | Expected on Java 21; non-blocking; update Lombok when new version released |
| Validation not working | Ensure @Valid is used in controller method parameters |
| Status history not created | Check that status change logic is in updateJobStatus method |
| Timestamps show UTC | Use `spring.jackson.serialization.write-dates-as-timestamps: false` (already set) |

## 📚 Important Files

| File | Purpose |
|------|---------|
| `pom.xml` | Maven dependencies and build configuration |
| `application.yaml` | Default PostgreSQL configuration |
| `application-dev.yaml` | Development profile |
| `application-prod.yaml` | Production profile |
| `application-test.yaml` | Test profile with H2 |
| `JobTrackerServiceApplication.java` | Entry point with @SpringBootApplication |
| `GlobalExceptionHandler.java` | Centralized error handling |
| `OpenApiConfig.java` | Swagger/OpenAPI configuration |
| `SecurityConfig.java` | Spring Security configuration |

## 🚀 Deployment

### Docker Image Build
```bash
mvn spring-boot:build-image -Dspring-boot.build-image.imageName=job-tracker-service:1.0.0
```

### Docker Run
```bash
docker run \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/jobtracker \
  -e SPRING_DATASOURCE_USERNAME=admin \
  -e SPRING_DATASOURCE_PASSWORD=admin123 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -p 8080:8080 \
  job-tracker-service:1.0.0
```

## 📊 Response Examples

### Success - Create Job (201 Created)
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

### Success - Get All Jobs (200 OK)
```json
{
  "success": true,
  "message": "Jobs retrieved successfully",
  "data": [
    {
      "id": 1,
      "company": "Google",
      "role": "Software Engineer",
      "source": "LinkedIn",
      "status": "APPLIED",
      "appliedDate": "2024-06-15",
      "createdAt": "2024-06-15T10:30:00",
      "updatedAt": "2024-06-15T10:30:00"
    }
  ]
}
```

### Error - Not Found (404)
```json
{
  "success": false,
  "message": "Job not found with id: 999",
  "status": 404,
  "timestamp": "2024-06-15T10:35:00"
}
```

### Error - Validation Failed (400 Bad Request)
```json
{
  "success": false,
  "message": "Validation failed: company: Company name is required, role: Role is required",
  "status": 400,
  "timestamp": "2024-06-15T10:36:00"
}
```

---

**For detailed architectural information, see `AGENTS.md`**

