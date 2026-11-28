# ADMIT HUB — College Admission Management Platform

Task **JV-ED-005** | Student code **DAS-JV-ED-005** | Company **Data Alcott Systems**

ADMIT HUB is a full-stack Spring Boot college admissions platform for applicants and administrators.

- Official task: https://www.freeinternships.in/java-full-stack-internship/free-internship-java-full-stack-college-admission-management-jv-ed-005.php
- GitHub: https://github.com/plnabishek2007-beep/College-Admission-Management

## Technology

Java 17, Spring Boot 3.4, Spring MVC, Spring Security, Spring Data JPA, Hibernate, Thymeleaf, Maven, MySQL 8, H2 development fallback, Bootstrap-inspired custom responsive CSS, JUnit 5 and MockMvc.

## Core features

- BCrypt registration/login and role-based ADMIN/APPLICANT authorization
- Applicant draft/final applications and application-number generation
- Course and seat management
- Secure PDF/JPG/PNG uploads with MIME, extension and size validation
- Document verification workflow
- Configurable deterministic merit ranking
- Seat allocation and admission letters
- Clearly marked simulated application-fee payments
- Scholarships, notifications and REST course/application endpoints
- Responsive navy/blue admissions interface

## Merit algorithm

The default configuration is explicitly demo policy, not an official university policy:

`Academic score = percentage × 0.60` (maximum 60 points)

`Entrance score = normalized entrance score × 0.30` (maximum 30 points)

`Additional score = qualifying bonus × 0.10` (maximum 10 points)

`Total = academic score + entrance score + additional score`

Scores are rounded to two decimal places. Ranking sorts by total score descending, then percentage descending, then application number ascending. Rejected or ineligible applications and applications whose course minimum percentage is not met are excluded.

## Demo accounts

Development seed data is enabled by the default H2 profile.

| Role | Email | Password |
|---|---|---|
| Administrator | admin@admit-hub.local | Admin@123 |
| Applicant | applicant@admit-hub.local | Applicant@123 |

Do not use these credentials outside development/demo environments.

## Local setup

### Requirements

- Java 17 or newer
- Maven (the included Maven wrapper can download it)
- Optional MySQL 8 for persistent mode

### Windows quick start

```bat
start.bat
```

The default mode uses H2 in memory and runs on:

- http://localhost:8080
- If 8080 is occupied, use `mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=18080"`

Stop an application started in the foreground with `Ctrl+C`, or use `stop.bat`.

### MySQL setup

1. Start MySQL 8.
2. Run `database-setup.sql`.
3. Copy `.env.example` values into your shell or IDE environment.
4. Start with the MySQL profile:

```bat
mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Environment variables:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
MAX_FILE_SIZE
MAX_REQUEST_SIZE
UPLOAD_DIR
```

Hibernate creates/updates tables with `spring.jpa.hibernate.ddl-auto=update` in MySQL mode.

## Tests

```bat
mvnw.cmd test
```

The test suite currently contains merit calculation and public/protected route integration coverage.

## Database export

`database-setup.sql` creates `admission_db`. Hibernate `ddl-auto=update` creates the relational tables and indexes in MySQL profile. `admission_db.sql` should be generated from a running MySQL instance before deployment if a complete data/schema dump is required.

## Security and demo limits

Document paths remain outside public static resources. The payment workflow is simulation-only and asks for no real financial credentials. The included demo data is fictional. Email notifications are not enabled; in-app notifications are persistent through JPA.
