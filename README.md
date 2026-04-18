# jdbc-database-service

A small Java application that connects to an H2 database through JDBC, creates the
schema, loads sample data, and runs a handful of SELECT queries that return their
results as Java objects.

## Project structure

```
.
├── build.gradle
├── settings.gradle
├── sql/
│   ├── init_db.sql
│   ├── populate_db.sql
│   ├── find_max_projects_client.sql
│   ├── find_longest_project.sql
│   ├── find_max_salary_worker.sql
│   ├── find_youngest_eldest_workers.sql
│   └── print_project_prices.sql
└── src/main/java/com/goit/jdbc/
    ├── Database.java                  — singleton that owns the JDBC Connection
    ├── DatabaseInitService.java       — runs sql/init_db.sql
    ├── DatabasePopulateService.java   — runs sql/populate_db.sql
    ├── DatabaseQueryService.java      — exposes one Java method per SELECT
    ├── Main.java                      — demo that prints every query result
    ├── MaxProjectCountClient.java
    ├── LongestProject.java
    ├── MaxSalaryWorker.java
    ├── YoungestEldestWorkers.java
    └── ProjectPrices.java
```

## Requirements

- JDK 11+
- Gradle 7+ (or use an IDE that understands Gradle projects, e.g. IntelliJ IDEA)

## How to run

Execute the classes in this order from the project root:

1. `DatabaseInitService` — creates the tables
2. `DatabasePopulateService` — inserts sample rows
3. `Main` — prints every SELECT result

Example with Gradle:

```bash
gradle compileJava
gradle -q run -PmainClass=com.goit.jdbc.DatabaseInitService
gradle -q run -PmainClass=com.goit.jdbc.DatabasePopulateService
gradle -q run -PmainClass=com.goit.jdbc.Main
```

Or directly from an IDE: right-click each class and choose *Run*.

## Notes

- `Database` is a singleton. Get the shared `Connection` with
  `Database.getInstance().getConnection()`.
- All JDBC calls use `PreparedStatement` (required by the task, and a good habit
  anyway — it keeps us safe once the queries start taking parameters).
- The H2 database is stored as a file (`./testdb.mv.db`) which is ignored by git.
