# OrbitNet: Debris Tracker
 
OrbitNet is a Java console application for tracking objects in low Earth orbit (LEO), including debris, rocket bodies, payloads, and unidentified objects. Users log in under one of four roles (Scientist, Space Agency Representative, Policymaker, or Administrator), and each role has its own menu of actions. Every query and account change is recorded in a log file.
 
Built for CS3331 (Advanced Object-Oriented Programming).
 
## Table of Contents
 
- [Features](#features)
- [Roles](#roles)
- [Requirements](#requirements)
- [Setup and Running](#setup-and-running)
- [Default Login](#default-login)
- [Data Files](#data-files)
- [Output Files](#output-files)
- [Orbit Status Rules](#orbit-status-rules)
- [Project Structure](#project-structure)
- [Design Notes](#design-notes)
- [Known Limitations](#known-limitations)
- [Authors](#authors)
 
## Features
 
- **Main menu:** A numbered welcome menu to choose a role (Scientist, Space Agency Representative, Policymaker, Administrator) or exit.
- **User login:** Each user must authenticate with a username, password, and account type before reaching any role options.
- **Role-based menus:** Each role has its own set of actions (see [Roles](#roles)).
- **Object tracking:** View rocket bodies, debris, payloads, unknown objects, or all objects in LEO, loaded from a CSV data file.
- **Orbit status and drift assessment:** Classify debris as still in orbit or exited, and rate its orbital drift risk.
- **Reports:** The Space Agency Representative can run long-term impact analysis and generate density reports by longitude range.
- **Account management:** Administrators can create, modify, and delete user accounts.
- **Activity log:** Logins, queries, and account changes are appended with timestamps to `LogFile.txt`.
 
## Roles
 
| Role | Menu options |
|------|--------------|
| **Scientist** | **Track Objects in Space:** Rocket Body, Debris, Payload, or Unknown. <br> **Assess Orbit Status:** Track Objects in LEO, or Assess if Debris is Still in Orbit. |
| **Space Agency Representative** | **Analyze Long-Term Impact:** lists objects more than 200 days old with a conjunction count above 0. <br> **Generate Density Reports:** prompts for a lower and upper longitude and lists every object in that range, with a total count. |
| **Policymaker** | Menu shows "Review Reports on Debris Impact" and "Assess Risk Levels for Future Space Missions." *These are placeholders and are not yet connected to any functionality.* |
| **Administrator** | **Create User:** any of the four account types. <br> **Manage User:** change a username or password (requires the account's current password). <br> **Delete User:** removes an account after a yes/no confirmation. |
 
## Requirements
 
- A Java Development Kit (JDK). OrbitNet uses only the Java standard library, so there are no external dependencies and a modern JDK (8 or newer) should work.
- A terminal or command prompt.
- The CSV data file(s) described in [Data Files](#data-files).
 
## Setup and Running
 
All source files declare `package cs3331System;`, so they must sit inside a folder named `cs3331System`.
 
1. Create the folder structure and place the `.java` files inside it:
 
   ```
   your-project/
   ├── cs3331System/
   │   ├── runSimulation.java
   │   ├── MenuPopup.java
   │   └── ... (all other .java files)
   ├── rso_metrics_columns_jumbled.csv
   └── rso_metrics.csv
   ```
 
2. From `your-project/` (the folder **above** `cs3331System`), compile:
 
   ```bash
   javac cs3331System/*.java
   ```
 
3. Run, again from `your-project/`:
 
   ```bash
   java cs3331System.runSimulation
   ```
 
> **Important:** Run the program from the folder that contains the CSV files. The program reads and writes its data and log files in the current working directory.
 
### Using the program
 
1. At the main menu, type the number of your role and press Enter.
2. Enter your username, password, and account type when prompted. The account type must be typed exactly, in lowercase: `scientist`, `administrator`, `spacerepresentative`, or `policymaker`.
3. Choose actions from your role's menu by number. Choose **Back** to return to the previous menu and **Exit** at the main menu to end the session.
 
Because input is read one word at a time, usernames, passwords, and names cannot contain spaces.
 
## Default Login
 
OrbitNet starts with one hardcoded administrator account, so there is always a way to create the first users:
 
| Field | Value |
|-------|-------|
| Username | `Admin1` |
| Password | `password123` |
| Account type | `administrator` |
 
Log in as the administrator and use **Create User** to add accounts for the other roles. Only administrators can create accounts.
 
## Data Files
 
OrbitNet reads orbital object data from CSV files in the working directory.
 
| File | Used by | Purpose |
|------|---------|---------|
| `rso_metrics_columns_jumbled.csv` | All tracking, long-term impact, and density report features | Main source of object data |
| `rso_metrics.csv` | Assess if Debris is Still in Orbit | Source file that is copied to `rso_metrics_modified.csv` with two added columns |
 
### Expected columns
 
The first row must be a header row. Columns are matched **by header name**, so they may appear in any order:
 
`record_id`, `satellite_name`, `country`, `approximate_orbit_type`, `object_type`, `launch_year`, `longitude`, `avg_longitude`, `geohash`, `days_old`, `conjunction_count`
 
Notes on the format:
 
- `object_type` values must be one of `DEBRIS`, `ROCKET BODY`, `PAYLOAD`, or `UNKNOWN` (uppercase) to appear in the matching tracking view.
- `approximate_orbit_type` must be `LEO` for an object to appear in "Track Objects in LEO."
- The file is split on commas, and the `geohash` value is read as spanning two comma-separated cells. As a result, the `days_old` and `conjunction_count` values are read from the cell *after* their header position.
- For `rso_metrics.csv`, the `object_type` column must be the sixth column (index 5), and its debris rows must be in the same order as the debris in `rso_metrics_columns_jumbled.csv`.
 
## Output Files
 
| File | Created by | Contents |
|------|------------|----------|
| `LogFile.txt` | All roles | Timestamped, append-only record of logins, queries, account creation/deletion/changes, and session end |
| `accounts.csv` | Administrator actions | Current accounts (`Username,Password,Name,AccountType`), rewritten on every account change |
| `InOrbitFile.txt` | Scientist: Assess Orbit Status | Count of debris in orbit, count of debris that has exited, and details for each exited object. Appended on every run. |
| `rso_metrics_modified.csv` | Scientist: Assess Orbit Status | Copy of `rso_metrics.csv` with two new columns, `still_in_orbit` and `risk_level`, added for debris rows. Overwritten on every run. |
 
## Orbit Status Rules
 
When a Scientist runs **Assess if Debris is Still in Orbit**, each debris object is classified as follows.
 
**Still in orbit (`TRUE`)**: orbit type is known, longitude is not 0, `days_old` is under 15,000, and `conjunction_count` is at least 1.
 
**Exited orbit (`FALSE`)**: orbit type is `Unknown Orbit Category`, longitude is 0, `days_old` is over 15,000, and `conjunction_count` is 0.
 
**Drift risk (`risk_level`)** is based on `longitude - avg_longitude`:
 
| Drift | Risk |
|-------|------|
| Greater than 50 | HIGH |
| Greater than 10 and less than 49 | MODERATE |
| Otherwise | LOW |
 
## Project Structure
 
| File | Description |
|------|-------------|
| `runSimulation.java` | Entry point (`main`) |
| `MenuPopup.java` | All console menus, navigation, and session logging |
| `AuthenticateUser.java` | Login check (username, password, account type) |
| `GeneralMember.java` | Base class for all user accounts |
| `Scientist.java` | Scientist role and the `TrackingSystem` interface |
| `SpaceRepresentative.java` | Space Agency Representative role, plus `ImpactAnalysis` and `DebrisDensityAnalysis` interfaces |
| `PolicyMaker.java` | Policymaker role, plus `DebrisImpactReport` and `RiskLevel` interfaces |
| `Administrator.java` | Administrator role: create, manage, and delete users |
| `ActorFactory.java` | Factory that builds the correct account type |
| `SpaceObject.java` | Space object base class and subclasses: `Debris`, `RocketBody`, `Payload`, `Unknown`, `LEO` |
| `CSVFileReader.java` | Reads the main CSV file into a list of rows |
| `MissionControl.java` | Interface combining all mission functionality |
| `UIDisplayException.java` | Custom exception for menu/display failures |
| `leoObjects.java` | Empty interface (placeholder) |
 
## Design Notes
 
- **Factory pattern:** `ActorFactory` creates the right account object (`Scientist`, `Administrator`, `SpaceRepresentative`, or `PolicyMaker`) based on the account type entered.
- **Inheritance:** All roles extend `GeneralMember`, and all object types extend `SpaceObject`.
- **Interfaces:** Each role's capabilities are defined by interfaces (for example, `TrackingSystem` for Scientists).
 
## Known Limitations
 
- **Accounts are not saved between runs.** `accounts.csv` is written but never read back, and it is reset at startup to contain only the default admin. Any users created during a session are lost when the program exits.
- **Passwords are stored in plain text** in memory and in `accounts.csv`.
- **Policymaker actions are not implemented.** The menu options do nothing yet.
- **Choosing a role at the main menu but logging in with a different account type** can cause the program to crash.
- **Inputs cannot contain spaces**, because they are read one word at a time.
- **Orbit status edge cases:** Debris that meets neither the "in orbit" nor the "exited" rule keeps the previous object's `still_in_orbit` value, and a drift between 49 and 50 is rated LOW.
- **CSV parsing is simple.** Fields containing commas are not handled, apart from the specific geohash case described above.
 
## Authors and Acknowledgments

Mia Villela and Anali Bailey

CS 3331, Advanced Object-Oriented Programming
