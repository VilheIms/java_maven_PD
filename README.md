# Sakila DB JavaFX Application

A desktop database-management application built with Java, JavaFX, Maven, JDBC, and MySQL. It provides a graphical interface for browsing and managing a local Sakila database: select tables or views, filter and sort rows, and perform insert, update, and delete operations.

The project also contains an older or separate **World database** source copy under `src/src/main/java/`. It is not part of the Maven source directory configured by `pom.xml`; the runnable application and build use `src/main/java/`.

## Screenshots

The interface and its main workflows are shown below:

1. **Update dialog:** updating a language record (for example, `language_id = 1`) to a new name and timestamp, followed by a success confirmation.

   <img width="1092" height="647" alt="Capture" src="https://github.com/user-attachments/assets/1df3b065-bc1e-4110-ac85-4037468a2473" />

2. **Actor table:** filtering with `actor_id > 5 AND first_name = "PENELOPE"` and ordering results by `actor_id DESC`. Results include `PENELOPE MONROE`, `PENELOPE CRONYN`, and `PENELOPE PINKETT`.

   <img width="903" height="630" alt="Capture2" src="https://github.com/user-attachments/assets/2109533d-e0a9-4b10-9e38-dc4b00dbff65" />

3. **Film–actor table:** browsing `film_actor` with a LIMIT of `50`, plus the insert and delete workflows.

   <img width="900" height="629" alt="Capture3" src="https://github.com/user-attachments/assets/71d4cf9d-bb84-473e-a211-9de511ff6fd3" />

4. **Insert dialog:** inserting a new language record by entering fields such as `language_id = 8` and `name = Language_five`, followed by a success confirmation.

   <img width="900" height="630" alt="Capture4" src="https://github.com/user-attachments/assets/4319bc81-4163-45b1-bbc8-297c1ed7551e" />

## Features

# ⚠️ LAST_UPDATE FIELD MUST REMAIN EMPTY ⚠️

- JavaFX desktop UI with the AtlantaFX `PrimerLight` theme
- Table and database-view discovery
- Selection of available Sakila tables:
  - `actor`
  - `film_actor`
  - `store`
  - `language`
- Automatic display of database views
- Configurable row `LIMIT`
- Custom `WHERE` expressions
- Custom `ORDER BY` expressions
- Numeric column sorting in JavaFX table columns
- Insert, update, and delete dialogs
- SQL and connection error notifications
- Table-view protection: insert, update, and delete operations are blocked for database views
- Runnable JAR build with Maven Shade
- Application icon loaded from packaged resources

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Application language |
| JavaFX 23.0.1 | Desktop UI controls and application lifecycle |
| Maven | Dependency management and build orchestration |
| MySQL JDBC Connector 9.2.0 | JDBC connection to MySQL |
| AtlantaFX 2.0.1 | JavaFX theme styling |
| Eclipse IDE | Project metadata and Maven integration |

`pom.xml` configures Java source and target levels as 21 and sets `main.Launcher` as the JavaFX launch entry point.

## Project Structure

```text
java_maven_PD/
├── pom.xml                         # Maven build, dependencies, plugins
├── src/main/java/
│   ├── main/
│   │   ├── Launcher.java           # JAR-compatible launcher
│   │   └── MavenSakilaApp.java    # JavaFX UI and application workflow
│   ├── db/
│   │   ├── DatabaseConnection.java # JDBC connection configuration
│   │   └── TestConnection.java     # Basic connection test utility
│   └── operations/
│       ├── ViewManager.java        # Discovers database views
│       ├── SelectOperation.java    # Runs SELECT queries and builds the table
│       ├── InsertOperation.java    # Builds INSERT statements
│       ├── UpdateOperation.java    # Builds UPDATE statements
│       └── DeleteOperation.java    # Builds DELETE statements
└── src/main/resources/
    └── icon.png                    # Application icon
```

There is also a duplicate, nested tree at `src/src/main/java/` containing a `WorldDbApp` implementation. It is not compiled because Maven only uses `src/main/java/` by default.

## Prerequisites

- JDK 21 or later
- Maven 3.x
- MySQL server
- A local Sakila database schema
- JavaFX runtime dependencies resolved through Maven
- The MySQL account and credentials used by `DatabaseConnection`

Verify the tools:

```bash
java -version
mvn -version
```

## Database Setup

The active connection is configured in `src/main/java/db/DatabaseConnection.java`:

```text
Host:       localhost
Port:       3307
Database:   sakila
User:       root
Timezone:   Europe/Riga
SSL:        disabled
```

Before running the application:

1. Install and start MySQL.
2. Load the Sakila sample database.
3. Ensure it is available on port `3307`, or update `DatabaseConnection.URL`.
4. Confirm that the configured MySQL account can connect.
5. Verify that the `actor`, `film_actor`, `store`, and `language` tables exist.

Example connection-string format:

```java
jdbc:mysql://localhost:3307/sakila
```

> **Security notice:** this project currently contains the database password directly in source code. Do not publish real credentials. Replace the fixed values with environment variables or an external configuration file.

A suggested secure pattern is:

```bash
export DB_URL="jdbc:mysql://localhost:3307/sakila"
export DB_USER="root"
export DB_PASSWORD="your-password"
```

Then update `DatabaseConnection.java` to read these variables instead of storing them in the repository.

## Build and Run

Clone the repository and enter the project directory:

```bash
git clone https://github.com/VilheIms/java_maven_PD.git
cd java_maven_PD
```

### Run with Maven

```bash
mvn clean javafx:run
```

### Build a JAR

```bash
mvn clean package
```

The Maven configuration creates an executable shaded JAR in `target/`. Locate the generated JAR with:

```bash
ls target/*.jar
```

Run it if JavaFX and its native modules are available in the build:

```bash
java -jar target/maven_worlddb-0.0.1-SNAPSHOT.jar
```

The JAR filename may differ if Maven properties or the artifact ID change.

### Test the database connection

`db/TestConnection.java` provides a small standalone connection test. Run it through an IDE configured for Maven, or use it as a reference for adapting a JUnit or main-class test.

## Using the Application

### 1. Choose a table or view

Use **Tabula/Skats** to select:

- `actor`
- `film_actor`
- `store`
- `language`
- A database view discovered from MySQL metadata

Selecting a value loads its data automatically.

### 2. Limit rows

Enter a positive integer in the LIMIT field and click **Set LIMIT**.

Example:

```text
15
```

The next query is equivalent to:

```sql
SELECT * FROM language LIMIT 15;
```

### 3. Add a WHERE condition

Enter only the condition body, not the `WHERE` keyword.

Example:

```text
actor_id > 5 AND first_name = "PENELOPE"
```

Generated query:

```sql
SELECT * FROM actor
WHERE actor_id > 5 AND first_name = "PENELOPE";
```

Clearing the field restores unfiltered results.

> The WHERE value is inserted into SQL as provided. Use trusted input only and avoid entering SQL from untrusted users.

### 4. Add sorting

Enter a column and optional direction:

```text
actor_id DESC
```

Generated query:

```sql
SELECT * FROM actor
ORDER BY actor_id DESC;
```

### 5. Insert a record

1. Select a physical table, not a view.
2. Click **Pievienot (INSERT)**.
3. Complete the generated fields.
4. Click **OK**.

For `language`, the dialog may ask for fields such as:

```text
language_id: 8
name: Language_five
last_update:
```

The implementation generally excludes an `id` column in insert dialogs.

### 6. Update a record

1. Select a physical table.
2. Click **Atjaunināt (UPDATE)**.
3. Enter the primary-key value in the first field.
4. Enter new values for the remaining fields.
5. Confirm.

The first displayed column is used as the primary key. The active Sakila implementation updates all columns after that first column.

### 7. Delete a record

1. Select a physical table.
2. Click **Dzēst (DELETE)**.
3. Enter the primary-key value.
4. Confirm.

Delete operations block views and provide success or “record not found” notifications.

## Database Operations

### `ViewManager`

`ViewManager.getDatabaseViews()` reads JDBC database metadata and returns objects whose metadata type is `VIEW`.

### `SelectOperation`

`SelectOperation.populateTable()`:

- Clears existing table columns and rows
- Builds a `SELECT *` query
- Appends optional WHERE, ORDER BY, and LIMIT clauses
- Reads result metadata
- Detects numeric JDBC types
- Adds numeric comparators for JavaFX sorting
- Copies result values into `ObservableList` rows

### `InsertOperation`

`InsertOperation.insertRecord()` builds a parameterized `INSERT` statement and binds text values as JDBC parameters. Database-generated or schema-defined defaults should be used instead of guessing primary-key values.

### `UpdateOperation`

`UpdateOperation.updateRecord()` builds an `UPDATE` statement with:

- All non-primary-key columns in the `SET` clause
- The first result column as the key in the `WHERE` clause
- Parameter binding for values

### `DeleteOperation`

`DeleteOperation.deleteRecord()` performs a parameterized delete using the supplied primary-key column and value.

## Architecture and Data Flow

```text
JavaFX UI
  └── MavenSakilaApp
       ├── DatabaseConnection -> java.sql.Connection
       ├── ViewManager        -> database view names
       ├── SelectOperation    -> SELECT, columns, rows
       ├── InsertOperation    -> INSERT
       ├── UpdateOperation    -> UPDATE
       └── DeleteOperation    -> DELETE
```

The application opens the JDBC connection during `start()`, detects available views, initializes the table selector, and loads the initially selected table.

## Configuration

### Change database connection settings

Edit `src/main/java/db/DatabaseConnection.java`:

```java
"jdbc:mysql://localhost:3307/sakila"
"root"
"Parole1"
```

A production-ready implementation should use environment variables or a properties file and should not hard-code passwords.

### Change Java or JavaFX versions

Edit the properties and dependencies in `pom.xml`:

```xml
<maven.compiler.source>21</maven.compiler.source>
<maven.compiler.target>21</maven.compiler.target>
<javafx.version>23.0.1</javafx.version>
<atlantafx.version>2.0.1</atlantafx.version>
```

### Change the launch class

The configured launch class is:

```xml
<mainClass>main.Launcher</mainClass>
```

## Troubleshooting

### `Communications link failure` or connection refused

- Confirm MySQL is running
- Confirm the server listens on port `3307`
- Confirm the `sakila` database exists
- Check username and password
- Verify firewall and local-network settings

### `Access denied for user`

- Verify MySQL credentials
- Verify that the account can access the `sakila` database
- Ensure public-key retrieval is permitted if required by the server configuration

### No tables appear

- Confirm the Sakila schema was installed
- Check JDBC connection permissions
- Confirm the configured database name is `sakila`

### Database view operations are blocked

This is intentional. Views may not support inserts, updates, or deletes without an automatically updatable view definition.

### SQL syntax error from WHERE or ORDER BY

- Enter column names exactly as they appear in the table
- Use valid MySQL syntax
- For strings, use the syntax supported by MySQL
- Do not include a second `WHERE` or `ORDER BY` keyword

### JAR icon does not appear

The active application loads the icon with:

```java
getClass().getResourceAsStream("/resources/icon.png")
```

Confirm `src/main/resources/icon.png` is included in Maven resources and that the JAR contains `resources/icon.png`.

### Maven compiles a different application

The Maven build compiles `src/main/java/`, not `src/src/main/java/`. The nested `WorldDbApp` files are a separate source copy and require Maven configuration changes or relocation to the standard source directory.

## Known Limitations

- WHERE and table names are assembled into SQL strings and should be restricted for production use
- `InsertOperation` and `UpdateOperation` use broad text-value binding
- The main application assumes the first column is the primary key
- Composite-key support differs between the active Sakila code and the nested World database copy
- Database credentials are hard-coded
- Deletion temporarily disables MySQL foreign-key checks
- The nested `src/src/main/java/` source tree can cause confusion because Maven ignores it
- There is no automated test suite in the visible project structure
- The checked-in `target/` directory contains generated build artifacts

## Development Guidelines

- Keep database configuration out of tracked source files
- Validate WHERE and ORDER BY input before constructing SQL
- Prefer `PreparedStatement` binding for every user value
- Discover primary keys through JDBC metadata instead of assuming the first column
- Add explicit types and conversion for numeric, boolean, date, and timestamp fields
- Keep application code in `src/main/java/`
- Remove duplicate nested source trees or configure Maven to compile only one application
- Add unit and integration tests
- Handle closing the JDBC connection when the stage closes
- Avoid disabling foreign-key checks; delete dependent rows intentionally or let constraints handle consistency

## License

No license file is currently included. Add a license before redistributing or publishing the project publicly.
