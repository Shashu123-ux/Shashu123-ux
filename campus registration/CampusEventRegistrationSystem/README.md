# Campus Event Registration System

A desktop application built with Core Java 17, Swing, JDBC, and MySQL. No Maven, Gradle, Spring Boot, or JavaFX is used.

## Requirements
- JDK 17 (JDK 11 also works)
- MySQL Server 8+
- MySQL Connector/J JAR (for example `mysql-connector-j-8.x.x.jar`)

## Setup
1. Import/open the `CampusEventRegistrationSystem` folder as a Java project in IntelliJ IDEA, Eclipse, or VS Code.
2. Download MySQL Connector/J and copy its JAR into `lib/`.
3. Run `sql/campus_event_db.sql` in MySQL Workbench or the MySQL command line.
4. Edit `src/database/DBConnection.java` and set `USER` and `PASSWORD` to your MySQL credentials.
5. Mark `src` as the source folder and add the Connector/J JAR in `lib` to the project classpath.
6. Run `main.Application`.

## Demo accounts
- Admin: `admin@campus.edu` / `Admin@123`
- Student: `student@campus.edu` / `Student@123`

The sample passwords in the SQL script are SHA-256 hashes. New and changed passwords are hashed automatically.

## Project layout
`database` contains JDBC configuration; `model` holds data classes; `dao` contains SQL access; `service` handles authentication; `ui` contains Swing screens; and `util` contains common helpers.

## Notes
- Events can only be registered for once per student and only while active and below capacity.
- Put optional application screenshots in `screenshots/`.
