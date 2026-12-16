
# Activity Register – Java Application

**Author:** Zhenya Ivanova Zhelyazkova

## Project Overview

A console-based activity management application developed as part of the IDATA1003 Programming 1 course at the Norwegian University of Science and Technology (NTNU).

The application demonstrates object-oriented programming, collection management, input validation, access control, and automated unit testing.

Users can register, remove, search, sort, and share activities with individuals or groups.

## Technologies

- Java 25
- Apache Maven
- JUnit
- Checkstyle
- PlantUML
- Git and GitHub
- IntelliJ IDEA

## Key Features

### Activity Management

- Register and remove activities.
- Search activities by date.
- Sort activities chronologically.
- Protect internal collections through defensive copying.
- Validate invalid and null arguments.

### User and Group Management

- Register and search for people.
- Assign unique numeric user identifiers.
- Support users with identical names.
- Perform case-insensitive name searches.
- Create groups and manage group membership.

### Activity Sharing and Access Control

- Keep activities private by default.
- Share activities with selected individuals.
- Share activities with groups.
- Verify user access permissions.
- Retrieve activities accessible to a specific person.
- Display activity ownership and sharing status.

### Console User Interface

- Interactive menu-driven navigation.
- Validated user input.
- Date and time validation.
- Error handling without terminating the application.

## Data Structures

| Collection | Purpose |
|---|---|
| ArrayList | Activity storage, searching and sorting |
| HashMap | Person registration using unique identifiers |
| HashSet | Group membership and activity sharing without duplicates |

## Project Architecture

The application separates domain entities, business logic, and user interface components.

### Domain Entities

- `Activity`
- `Person`
- `Group`

### Business Logic

- `ActivityRegister`
- `PersonRegister`

### User Interface

- `ConsoleInputReader`
- `UserInterface`

### Application Entry Point

- `Main`

## UML Class Diagram

![UML Class Diagram](src/doc/activity-register-class-diagram.png)

## Unit Testing

The project contains 82 unit tests covering positive and negative test cases.

### Test Classes

- ActivityTest
- ActivitySharingTest
- ActivityRegisterTest
- ActivityAccessRegisterTest
- PersonTest
- PersonRegisterTest
- GroupTest

Run all tests:

```bash
mvn test
```

Expected result:

```text
Tests run: 82, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

### Test Coverage

Coverage measured in IntelliJ IDEA:

| Class | Method Coverage | Line Coverage |
|---|---:|---:|
| ActivityRegister | 100% | 100% |
| PersonRegister | 100% | 100% |
| Group | 100% | 100% |
| Activity | 95% | 96% |
| Person | 100% | 91% |

The overall coverage is lower because Main and the console-oriented UserInterface are not unit tested.

## Code Quality

Run Checkstyle:

```bash
mvn checkstyle:check
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK 25)
- Apache Maven
- IntelliJ IDEA or another Java IDE

### Clone the Repository

```bash
git clone https://github.com/zhenyazhel80/activity-register-java.git
```

### Run the Application

1. Open the Maven project in IntelliJ IDEA.
2. Open `Main.java`.
3. Run the `main` method.
4. Use the interactive console menu.

The application starts with sample people, a group, and activities.

Date format: `YYYY-MM-DD`

Time format: `HH:MM`

## Skills Demonstrated

- Object-oriented programming (OOP)
- Encapsulation
- Java Collections Framework
- Separation of concerns
- Input validation
- Exception handling
- Application-level access control
- Unit testing
- UML modeling
- Maven build management
- Git version control

## Academic Background

Developed as part of the Application Development engineering programme at NTNU, Norway.

## Author

Zhenya Ivanova Zhelyazkova

[GitHub Profile](https://github.com/zhenyazhel80)
