# Timelapse

Timelapse is a REST API for managing travel destinations. Each destination
includes a departure city, trip duration, price and availability. The backend
uses Java 21, Spring Boot, Spring Data JPA, Hibernate and PostgreSQL.

## Run locally

1. Install JDK 21 and start PostgreSQL. Check your Java version with `java -version`.
2. Create a database named `timelapse` in pgAdmin or run the following SQL once
   while connected to an existing database.

   ```sql
   CREATE DATABASE timelapse;
   ```

3. From the directory containing `pom.xml`, copy the configuration template.

   | Platform | Command |
   | --- | --- |
   | PowerShell | `Copy-Item .env.example .env` |
   | macOS or Linux | `cp .env.example .env` |

4. Edit the local `.env` file. Replace the placeholders with your PostgreSQL
   credentials and adjust the host or port if needed.

   ```properties
   DB_URL=jdbc:postgresql://localhost:5432/timelapse
   DB_USERNAME=your_postgres_user
   DB_PASSWORD=your_postgres_password
   ```

   Git ignores `.env`. Keep credentials out of `.env.example`. You can leave
   `JWT_SECRET` blank because the API currently has no authentication.

5. Start the application with the included Maven Wrapper.

   | Platform | Command |
   | --- | --- |
   | PowerShell | `.\mvnw.cmd spring-boot:run` |
   | macOS or Linux | `sh ./mvnw spring-boot:run` |

Hibernate uses `ddl-auto=update` to create or update the `destination` table
on startup. The database user needs permission to create and alter tables.

Open [the destination list](http://localhost:8080/destination). An empty
database returns `[]`. Press Ctrl+C in the terminal to stop the server.

## Destination API

The default base URL is `http://localhost:8080`.

| Method | Path | Successful response |
| --- | --- | --- |
| GET | `/` | 200 with `Hello Travellers` |
| GET | `/destination` | 200 with a JSON array |
| GET | `/destination/{id}` | 200 with one destination |
| POST | `/destination` | 201 with `Successfully created` |
| PUT | `/destination/{id}` | 200 with `Updated Successfully` |
| DELETE | `/destination/{id}` | 200 with `Successfully deleted` |

GET, PUT and DELETE on a specific destination return `404 Not Found` if
the ID does not exist.

### Create and update a destination

In Postman, send a POST request to `http://localhost:8080/destination`.
Select **Body > raw > JSON** and use `Content-Type: application/json`.

```json
{
  "name": "Manali",
  "state": "Himachal Pradesh",
  "country": "India",
  "description": "A mountain getaway in the Himalayas",
  "price": 15000.00,
  "days": 5,
  "nights": 4,
  "departureCity": "Delhi",
  "available": true
}
```

POST ignores any supplied ID. Run `GET /destination` to find the ID generated
by PostgreSQL. If the ID is `4`, send the full JSON body with your changes
to `PUT /destination/4`. PUT uses the ID in the URL and replaces the record,
so omitted fields can lose their previous values. Check the result with
`GET /destination/4`.

## Tests

| Scope | PowerShell | macOS or Linux |
| --- | --- | --- |
| Destination write tests | `.\mvnw.cmd -Dtest=DestinationWriteTest test` | `sh ./mvnw -Dtest=DestinationWriteTest test` |
| Full suite | `.\mvnw.cmd test` | `sh ./mvnw test` |

The write tests use a mocked repository to check POST and PUT ID handling
and the missing-destination case. The full suite also loads the Spring
application context and needs a configured PostgreSQL database.

## Roadmap

- **Phase 1 (implemented)** covers creating, listing, retrieving, updating
  and deleting destinations.
- **Phase 2 (planned)** starts with input validation, followed by search,
  filters, pagination, sorting, consistent error responses and DTOs.
