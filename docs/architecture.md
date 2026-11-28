# Architecture

ADMIT HUB uses Spring Boot layered architecture:

- Controllers handle HTTP routes and view models
- Services and transaction boundaries implement admission workflows
- JPA repositories provide persistence
- Entities model the relational domain
- Thymeleaf renders server-side HTML
- Spring Security protects routes and enforces roles

The application uses H2 for the self-contained development profile and MySQL 8 for the persistent profile.
