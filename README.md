## Logging Integration

The project includes the custom logging middleware provided as part of the Affordmed evaluation.

### Logger Location

```text
src/main/java/com/projects/affordmed/logging/Logger.java
```

### Logging Usage

The logger has been integrated at key points in the application:

#### Controller Layer

```text
src/main/java/com/projects/affordmed/controller/ScheduleController.java
```

* Logs incoming schedule generation requests.
* Logs successful response generation.

#### Service Layer

```text
src/main/java/com/projects/affordmed/service/ScheduleService.java
```

* Logs schedule generation start.
* Logs successful retrieval of depot and vehicle data.
* Logs knapsack optimization execution and completion.

#### External API Client

```text
src/main/java/com/projects/affordmed/util/ExternalAPIClient.java
```

* Logs external API requests.
* Logs successful API responses.

#### Global Exception Handler

```text
src/main/java/com/projects/affordmed/exception/GlobalExceptionHandler.java
```

* Logs application exceptions.
* Logs external API failures.
* Logs unexpected runtime errors.

### Note

The logging middleware was integrated according to the evaluation requirements. During testing, the logging endpoint (`20.244.56.144`) was unreachable from the development environment, resulting in connection timeouts. The application handles logging failures gracefully without affecting the core scheduling functionality.
