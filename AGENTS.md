# AGENTS.md - AI Coding Agent Guide for Job Tracker Service

## Project Overview

**Job Tracker Service** is a Spring Boot microservice for tracking job applications. It's a modern, production-ready RESTful API using Spring Boot 3.5.15 with Java 21, designed to provide scalable job tracking capabilities with secure access and efficient data persistence.

## Architecture & Key Components

### Technology Stack
- **Framework**: Spring Boot 3.5.15 (parent POM)
- **Java Version**: 21 (configured in `pom.xml` property)
- **Build Tool**: Apache Maven 3.9.16+
- **Database**: PostgreSQL (JDBC URL: `jdbc:postgresql://localhost:5432/jobtracker`)
- **Caching/Messaging**: Redis (`spring-boot-starter-data-redis`)
- **ORM**: Spring Data JPA with Hibernate (`ddl-auto: update` mode)

### Core Dependencies
- **spring-boot-starter-web**: REST API foundation
- **spring-boot-starter-security**: Authentication/authorization layer
- **spring-boot-starter-data-jpa**: Database abstraction with JPA/Hibernate
- **spring-boot-starter-validation**: Bean validation (@Valid, custom validators)
- **spring-boot-starter-actuator**: Monitoring endpoints (/actuator)
- **springdoc-openapi-starter-webmvc-ui** (v2.8.16): Swagger/OpenAPI documentation at `/swagger-ui.html`
- **lombok**: Code generation for boilerplate (getters, setters, constructors, equals/hashCode)
- **PostgreSQL driver**: Runtime JDBC connectivity

### Project Structure

```
src/main/java/com/example/jobtrackerservice/
├── JobTrackerServiceApplication.java  (entry point, @SpringBootApplication)
└── (future: controllers/, services/, repositories/, models/)

src/main/resources/
├── application.yaml  (primary config: DB, JPA, server port)
└── (future: application-dev.yaml, application-prod.yaml for env-specific configs)

src/test/java/com/example/jobtrackerservice/
└── JobTrackerServiceApplicationTests.java  (placeholder for integration tests)
```

## Build & Test Workflows

### Build Commands

```bash
# Clean compile (includes Lombok annotation processing)
mvn clean compile

# Package JAR with Maven plugin (excludes Lombok from final JAR)
mvn clean package

# Build OCI/Docker image (Spring Boot Maven plugin capability)
mvn spring-boot:build-image

# Run directly with Maven
mvn spring-boot:run
```

### Key Build Configuration Details
- **Lombok Annotation Processing**: Configured in compiler plugin executions for both `compile` and `testCompile` phases
- **Spring Boot Plugin**: Excludes Lombok from built JAR (it's compile-time only)
- **Target**: Builds to `target/job-tracker-service-0.0.1-SNAPSHOT.jar`

### Testing Strategy
- **Framework**: JUnit 5 (via spring-boot-starter-test)
- **Security Testing**: spring-security-test for @WithMockUser, security context testing
- **Current State**: Test template is commented out; enable with project expansion
- **Convention**: Tests located in `src/test/java` mirroring production structure

## Configuration & Environment

### Application Configuration (application.yaml)
- **Database**: PostgreSQL via Spring Boot auto-configuration
- **JPA Settings**: 
  - `ddl-auto: update` - Auto-creates/updates schema; safe for development
  - `show-sql: true` - SQL logging enabled for debugging (disable in production)
- **Server Port**: 8080 (default Spring Web Port)
- **Application Name**: Appears in Actuator `/actuator/info` endpoint

### Environment Profiles
While not yet implemented, follow convention:
- Create `application-dev.yaml`, `application-prod.yaml`, `application-test.yaml` for environment-specific configs
- Activate via `spring.profiles.active` property or `--spring.profiles.active=dev` CLI flag

## Common Patterns & Conventions

### REST API Structure (Future Implementation)
When adding endpoints:
1. **Controllers** in `com.example.jobtrackerservice.controller` package
2. **Services** (business logic) in `com.example.jobtrackerservice.service` package
3. **Repositories** (data access) in `com.example.jobtrackerservice.repository` package
4. **Models/Entities** in `com.example.jobtrackerservice.model` or `entity` package

Example path pattern: `@RequestMapping("/api/v1/jobs")` for job endpoints

### Lombok Usage
Use Lombok annotations throughout to reduce boilerplate:

```java
@Data  // Generates @Getter, @Setter, @ToString, @EqualsAndHashCode, @RequiredArgsConstructor
@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Job title is required")
    private String title;
}
```

### Validation Pattern
Leverage Spring Validation framework:
```java
@PostMapping
public ResponseEntity<Job> createJob(@Valid @RequestBody JobRequest request) {
    // Spring automatically validates @NotNull, @NotBlank, custom validators, etc.
    return ResponseEntity.ok(jobService.save(request));
}
```

### JPA Conventions
- Entity classes use `@Entity` and `@Table` annotations
- Primary keys: `@Id @GeneratedValue(strategy = GenerationType.IDENTITY)`
- Relationships: `@OneToMany`, `@ManyToOne`, `@ManyToMany` with proper cascade/fetch strategies
- Custom queries: Extend `JpaRepository<Entity, ID>` with method signatures like `findByStatusAndUser(String status, User user)`

### Security Pattern
When implementing authentication:
1. Use Spring Security's filter chain configured via `SecurityConfig` class
2. Protect endpoints with `@PreAuthorize("hasRole('ADMIN')")` or `@Secured` annotations
3. Extract principal from `SecurityContextHolder.getContext().getAuthentication()`

## Integration Points & External Services

### Database Integration
- **PostgreSQL**: Default datasource configured in `application.yaml`
- **Connection Pool**: HikariCP (auto-configured by Spring Boot)
- **Migration Tool** (future): Consider Flyway or Liquibase for schema versioning

### Redis Integration
- **Starter**: `spring-boot-starter-data-redis` already included
- **Use Cases**: Session caching, distributed caching for job lists, rate limiting queues
- **Configuration Location**: Will be added to `application.yaml` (host, port, timeout)

### API Documentation
- **Swagger UI**: Accessible at `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: Available at `http://localhost:8080/v3/openapi.json`
- **Configuration**: Customize with `@OpenAPIDefinition`, `@Operation`, `@Tag` annotations (optional)

### Actuator Endpoints
- **Available at Runtime**: `/actuator/health`, `/actuator/info`, `/actuator/metrics`
- **Use For**: Monitoring, health checks in load balancers, performance metrics
- **Configuration**: Can be extended/secured in `SecurityConfig`

## Development Workflow

### Adding a New Feature
1. Create entity class in `model/entity` package with Lombok + JPA annotations
2. Create `JpaRepository` interface in `repository` package
3. Create `Service` class with business logic in `service` package
4. Create `Controller` class with REST endpoints in `controller` package
5. Add integration tests in `src/test/java` mirroring the structure
6. Document API endpoints with `@Operation` annotations (for Swagger)
7. Run `mvn clean install` to ensure compilation and tests pass

### Dependency Management
- **Managed Versions**: Parent POM (`spring-boot-starter-parent:3.5.15`) manages all major dependency versions
- **Adding Dependencies**: Add to `<dependencies>` section in `pom.xml` without version tag (inherits from parent)
- **Checking Vulnerabilities**: Run `mvn dependency-check:check` (requires plugin, future setup)

### Lombok Compilation Notes
- Ensure IDE is configured to enable annotation processing (IntelliJ: Settings > Build > Compiler > Annotation Processors)
- Build may show warnings about `sun.misc.Unsafe` (Lombok compatibility with Java 21+) - these are non-blocking
- Alternately, run `mvn clean compile` to bypass IDE issues

## Common Troubleshooting

| Issue | Solution |
|-------|----------|
| Lombok not generating getters/setters in IDE | Enable annotation processing in IDE settings; may need to rebuild project |
| PostgreSQL connection refused | Verify PostgreSQL is running on localhost:5432; check credentials in `application.yaml` |
| `mvn clean compile` has Unsafe warnings | This is Lombok's compatibility mode with newer Java versions; non-critical but monitor future Lombok releases |
| Swagger UI not loading | Verify `springdoc-openapi-starter-webmvc-ui` is in classpath; restart application; check port 8080 is accessible |
| JPA schema not updating | Verify `spring.jpa.hibernate.ddl-auto: update` in `application.yaml` (never use `create-drop` in production) |

## Resources for Agents

- **Spring Boot Docs**: https://docs.spring.io/spring-boot/3.5.15/reference/
- **Spring Data JPA Guide**: https://docs.spring.io/spring-boot/3.5.15/reference/data/sql.html#data.sql.jpa-and-spring-data
- **Spring Security Reference**: https://docs.spring.io/spring-boot/3.5.15/reference/web/spring-security.html
- **SpringDoc OpenAPI**: https://springdoc.org/
- **Lombok Features**: https://projectlombok.org/features/all
- **Maven Central**: Check `pom.xml` parent POM for version management

## Immediate Tasks for New Development

When starting to expand this service, prioritize in this order:
1. **Create domain model** (Job, User, Application entities) with JPA mappings
2. **Implement repositories** (JpaRepository interfaces) for CRUD ops
3. **Build service layer** (business logic, validation)
4. **Add REST controllers** (API endpoints with request/response DTOs)
5. **Configure Spring Security** (authentication, authorization)
6. **Write integration tests** (using @SpringBootTest)
7. **Document with Swagger** (@Operation, @Tag annotations)
8. **Setup environment configs** (dev, test, prod profiles)

