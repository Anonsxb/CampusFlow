
# CampusFlow

A Java-based academic and productivity task management
application.

## About

CampusFlow is a console-based task management application
designed to help students manage academic assignments,
coding tasks, deadlines and personal work.

The project is being developed incrementally to explore
Java programming and software engineering concepts.

## Features

- Create tasks
- View all tasks
- View completed tasks
- Update task titles
- Update task priorities
- Mark tasks as completed
- Delete tasks
- Validate user input
- Generate unique task IDs

## Technology Stack

- Java
- Maven
- JUnit 4
- Git
- GitHub

## Project Structure

```text
com.campusflow/
├── model/
│   ├── Task.java
│   ├── Priority.java
│   └── TaskStatus.java
│
├── service/
│   └── TaskService.java
│
├── ui/
│   └── ConsoleApp.java
│
└── App.java
```

## Getting Started

### Requirements

- Java JDK
- Maven

### Clone the repository

```bash
git clone YOUR_REPOSITORY_URL
```

### Navigate to the project

```bash
cd CampusFlow
```

### Run tests

```bash
mvn clean test
```

### Build the project

```bash
mvn package
```

### Run the application

```bash
java -cp target/classes com.campusflow.App
```

## Current Limitations

- Tasks are stored in memory.
- Data is lost when the application exits.
- The application currently uses a console interface.
- There is no multi-user functionality.

## Future Improvements

- File-based persistence
- Database integration
- PostgreSQL
- Spring Boot REST API
- Automated integration tests
- Web-based interface

## Learning Objectives

This project explores:

- Object-oriented programming
- Encapsulation
- Collections and Generics
- CRUD operations
- Exception handling
- Software architecture
- Automated testing
- Version control
