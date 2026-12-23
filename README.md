# Music Management JDBC

A console-based Java application that manages song records in a MySQL database using JDBC. It demonstrates CRUD operations, SQL integration, input validation, exception handling, and Maven dependency management.

## Features

- **Create:** Add songs with a title, release date, and duration in seconds.
- **Read:** View all songs, ordered by song ID.
- **Update:** Modify the title of an existing song using its ID.
- **Delete:** Remove a song using its ID.
- Initialize the database and table through Java classes.
- Validate user input and handle SQL exceptions.
- Use prepared statements for write operations and try-with-resources for JDBC resources.
- Read database credentials from environment variables.

## Technologies Used

Java 21 · JDBC · MySQL · MySQL Connector/J 9.5.0 · Apache Maven · Eclipse IDE · Git

## Project Structure

```text
music-management-jdbc/
├── src/main/java/com/musicmanagement/
│   ├── CreateDatabase.java
│   ├── CreateTable.java
│   ├── DatabaseConnection.java
│   └── MusicManagementApp.java
├── .gitignore
├── pom.xml
└── README.md
```

The database initialization classes create the database and table, `DatabaseConnection` manages JDBC connections, and `MusicManagementApp` provides the interactive menu and CRUD operations.

## Database Schema

**Database:** `music_app`  
**Table:** `songs`

| Column | Data type | Constraint / description |
| --- | --- | --- |
| `song_id` | INT | Primary key, auto-increment |
| `title` | VARCHAR(255) | NOT NULL |
| `release_date` | DATE | Song release date |
| `duration` | INT | Duration in seconds |

## Getting Started

### Prerequisites

- JDK 21
- MySQL Server running on `localhost:3306`, with an account permitted to create the database and table and perform CRUD operations
- Eclipse IDE with Maven support (or Maven installed for command-line compilation)

### Setup and Execution

1. Clone or download this repository and import it into Eclipse using **File → Import → Maven → Existing Maven Projects**.
2. Configure the following environment variables in **Run → Run Configurations → Environment** for each executable Java class, or set them at the operating-system level before launching Eclipse:

   | Variable | Value |
   | --- | --- |
   | `DB_USERNAME` | Your MySQL username |
   | `DB_PASSWORD` | Your MySQL password |

   Never commit real credentials. The application uses `System.getenv()` and does not automatically load `.env` files.

3. Build the project using **Run As → Maven build...**, with goals `clean compile`. Alternatively, run `mvn clean compile` from the project root if Maven is installed.
4. With MySQL running, execute the following classes in order using **Run As → Java Application**:
   - `CreateDatabase.java` — creates the `music_app` database.
   - `CreateTable.java` — creates the `songs` table.
   - `MusicManagementApp.java` — launches the application.

Maven automatically downloads the JDBC dependency. No separate SQL script or manual JDBC JAR setup is required.

## Application Menu

```text
========== MUSIC MANAGEMENT PORTAL ==========
1. View all songs
2. Add a new song
3. Update a song
4. Delete a song
5. Exit
=============================================
Enter your choice:
```

Enter release dates in `YYYY-MM-DD` format and durations in seconds. Use the song ID displayed in the song list to update or delete a record.
