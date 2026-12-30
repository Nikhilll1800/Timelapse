# Timelapse

Timelapse is a travel backend built with Java 21 and Spring Boot. Its first
endpoint returns a greeting you can use to check that the server is running.

## Run locally

Install JDK 21 and check that `java -version` reports Java 21. Run the commands
below from the directory containing `pom.xml`. The included Maven Wrapper
downloads Maven and project dependencies on the first run.

**Windows PowerShell**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS or Linux**

```sh
sh ./mvnw spring-boot:run
```

Open [http://localhost:8080/](http://localhost:8080/) in your browser.
A successful `GET /` request returns HTTP 200 with this plain-text response

```text
Hello Travellers
```

Press Ctrl+C in the server terminal to stop the application.

## Run tests

The current test checks that the Spring application context loads.

| Platform | Command |
| --- | --- |
| Windows PowerShell | `.\mvnw.cmd test` |
| macOS or Linux | `sh ./mvnw test` |

## Local configuration

The greeting endpoint runs without a database or an `.env` file. The project
includes the PostgreSQL driver, but database access and JWT authentication
are not implemented yet.

The `.env.example` file lists the planned settings. To prepare local values,
copy it to `.env` beside `pom.xml` and fill in only the private copy.
Git ignores `.env`. Keep `.env.example` free of credentials.

The `.env` import and datasource settings in
`src/main/resources/application.properties` are currently commented out.
Spring Boot will only read the local file once you enable the import.