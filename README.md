# CST 204 — Week 13: Java + JDBC + SQLite Student Starter

**Goal:** Run a Java program that uses JDBC to read/write a CST Motors practice database. Then test a read-only connection.

## Tools to install once

1. **JDK 21** (Temurin): https://adoptium.net/temurin/releases/?version=21
2. **Visual Studio Code**: https://code.visualstudio.com/
3. **Extension Pack for Java** in VS Code (Extensions → search the exact name → Install).
4. **Apache Maven**: https://maven.apache.org/install.cgi — download the binary archive, extract it, put the extracted `bin` folder on your PATH, then restart VS Code. If Maven is already installed, skip this.
5. **Optional:** DB Browser for SQLite: https://sqlitebrowser.org/dl/

In a new terminal, verify:

```sh
java -version
javac -version
mvn -version
```

**Important:** You will need Internet access for the first Maven run. Maven downloads the SQLite JDBC library automatically using `pom.xml`. You do not need to manually download a JDBC JAR.

## Get started

1. Unzip this project into a convenient folder, e.g. `Documents/CST204_Week13_JDBC_Starter_Renamed`.
2. In VS Code: **File → Open Folder**, then select the unzipped folder containing **pom.xml**.
3. Open **Terminal → New Terminal**. Confirm the terminal is in the folder containing `pom.xml`.
4. Run the Monday app:

```sh
mvn compile exec:java "-Dexec.mainClass=CST204Connect"
```

First run may download dependencies. The Java program creates `CST204_Week13_Lab.db` in this folder, if needed, inserts three practice vehicle rows, then prints Used vehicles below $30,000.

**Expected output (among Maven messages):**

```text
Connected to CST Motors! Used vehicles under $30,000:
V102 | Civic | $22,000
V101 | RAV4 | $28,000
```

## Wednesday CRUD exercise

Run:

```sh
mvn compile exec:java "-Dexec.mainClass=CST204CRUD"
```

The example adds temporary vehicle `V900`, reads it, updates its price, reads it again, deletes it, and verifies that it is gone. In groups: change `V900` to your own unique ID and modify the model/price. Verify with DB Browser for SQLite if installed.

## Friday read-only access exercise

Run:

```sh
mvn compile exec:java "-Dexec.mainClass=CST204ReadOnly"
```

The program reads from the same practice file using a **read-only SQLite connection**. `SELECT` should work; `UPDATE` should fail with an error similar to `attempt to write a readonly database`.

**Important:** This demonstrates connection-level read-only access; SQLite does **not** have per-user SQL `GRANT` and `REVOKE`. PostgreSQL/MySQL are appropriate for practicing database-user privileges. In a production app, authorization must also be enforced in the application/server and DB infrastructure.

## Group activities

- **Monday:** Find where `Connection`, `PreparedStatement`, and `ResultSet` appear. Change the search to show only New vehicles; change the price threshold; explain which SQL is being executed.
- **Wednesday:** Modify the test ID, model, and price; run CREATE/READ/UPDATE/DELETE; add an `Availability` update; explain why `PreparedStatement` uses `?`.
- **Friday:** Predict whether a SELECT or an UPDATE will succeed through the read-only connection, run both, and record your results. Decide which dealership roles should have read-only vs write privileges.

## Troubleshooting

| Issue | What to check |
| --- | --- |
| `java` / `javac` command not found | Install JDK (not only JRE), reopen terminal, ensure Java `bin` is on PATH. |
| `mvn` command not found | Install Maven and add its `bin` directory to PATH; reopen terminal. |
| `No suitable driver found for jdbc:sqlite:` | Run using Maven from the directory with `pom.xml`, not the plain Java run button. |
| Maven cannot download dependencies | Check Internet, proxy, campus network, or firewall. Ask instructor to prefetch dependencies before class. |
| `no such table: VEHICLE` | Run `CST204Connect` first; confirm current working directory is the project root. |
| `database is locked` | Close DB Browser write transactions before rerunning Java; avoid opening the same file for simultaneous writes. |
| `attempt to write a readonly database` on Friday | That is expected for the UPDATE test. |

**Submission:** Include a screenshot of terminal output and a brief explanation: **How did the application send SQL to the database, and what did you learn about access restrictions?**
