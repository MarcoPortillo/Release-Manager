Release Manager – System Version Tracking

Overview

This project implements a simple Release Manager that tracks deployments of multiple microservices and produces a single, global SystemVersion representing the exact combination of service versions running at a given point in time.

Each time a service is deployed with a new version, the system checks whether the version changed. If it did, a new SystemVersion is created and a snapshot of all service versions is stored. This allows the system state to be reconstructed later for debugging, auditing, or analysis purposes.

The application exposes a REST API and persists data using PostgreSQL.


Technology Stack
	•	Java
	•	Spring Boot
	•	Spring Data JPA
	•	PostgreSQL


Architecture

The project follows a standard layered architecture:
	•	Controller layer: Exposes REST endpoints
	•	Service layer: Contains the business logic
	•	Repository layer: Handles persistence using Spring Data JPA
	•	Entity layer: Maps Java classes to database tables
	•	DTOs: Define API request and response models

This separation improves readability, maintainability, and testability.


Database Design

The system uses three tables:
	1.	services
Stores the current/latest version of each service.
	2.	system_versions
Stores each global SystemVersion, created whenever any service version changes.
	3.	system_version_services
Stores snapshots linking a SystemVersion to the exact versions of all services at that moment.

This design allows the complete system state to be reconstructed for any SystemVersion.


API Endpoints

POST /deployPayload

Registers a deployment event.

Request body
{
  "serviceName": "ServiceA",
  "serviceVersionNumber": 1
}

Behavior
	•	If the service version did not change, returns the current SystemVersion.
	•	If the version changed, creates a new SystemVersion and stores a snapshot.

Response
1

GET /services?systemVersion={id}

Returns the service versions associated with a specific SystemVersion.

Response
[
  { "name": "ServiceA", "version": 1 },
  { "name": "ServiceB", "version": 1 }
]

Configuration and Running

The application uses environment variables for database configuration:
	•	DB_URL
	•	DB_USER
	•	DB_PASSWORD

These can be set via the operating system, IDE run configuration, or directly in application.properties if needed.

The SQL scripts to create the required tables are included in the repository.

Notes
	•	Database operations are executed transactionally to ensure consistency.
	•	DTOs and Java records are used to keep API models separate from persistence entities.
	•	The design favors clarity and correctness over premature optimization.


