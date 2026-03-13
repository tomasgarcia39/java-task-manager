# Java Task Manager

A **Java Task Manager** application that demonstrates **CRUD operations with MySQL database integration using JDBC**.

This project showcases backend fundamentals such as:

* Object-Oriented Programming (OOP)
* Database integration with MySQL
* JDBC usage
* DAO design pattern
* Environment variables for secure database credentials
* Interactive console-based user interface

This project is part of a Java backend portfolio and demonstrates how to build a simple task management system connected to a relational database.

---

## Features

* Add tasks to the database
* View all tasks
* Mark tasks as completed
* Delete tasks
* Input validation when a task ID does not exist

---

## Technologies Used

* Java
* JDBC
* MySQL
* Eclipse IDE

---

## Project Structure

```
java-task-manager/
│
├── src/
│   └── taskmanager/
│       ├── dao/
│       │   └── TaskDAO.java
│       │
│       ├── database/
│       │   └── DatabaseConnection.java
│       │
│       ├── main/
│       │   └── Main.java
│       │
│       └── model/
│           └── Task.java
│
├── screenshots/
│   ├── menu.png
│   ├── add-task.png
│   ├── view-task.png
│   ├── complete-task.png
│   └── delete-task.png
│
├── .gitignore
└── README.md
```

---

## Setup & Installation

### 1 Clone the repository

```bash
git clone https://github.com/tomasgarcia39/java-task-manager.git
```

### 2 Open the project

Open the project in **Eclipse IDE** or any Java IDE.

### 3 Add MySQL Connector/J

Download the MySQL JDBC driver and add it to your project's build path.

### 4 Create the database

Run the following SQL in MySQL:

```sql
CREATE DATABASE task_manager_db;

USE task_manager_db;

CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    completed BOOLEAN DEFAULT FALSE
);
```

### 5 Configure database credentials

The project uses an environment variable for the database password.

Example:

```
DB_PASSWORD=your_mysql_password
```

This is used in `DatabaseConnection.java`:

```java
System.getenv("DB_PASSWORD")
```

### 6 Run the application

Run:

```
Main.java
```

---

## Usage

When running the program, you will see the console menu:

```
=== Task Manager ===
1. Add Task
2. View Tasks
3. Complete Task
4. Delete Task
5. Exit
```

Example output:

```
Tasks List:

1 | Drink 2 liters of water | Pending
2 | Go to the gym | Completed
```

---

## Screenshots

### Menu

![Menu](screenshots/Menu.png)

### Add Task

![Add Task](screenshots/AddTask.png)

### View Tasks

![View Tasks](screenshots/ViewTask.png)

### Complete Task

![Complete Task](screenshots/CompleteTask.png)

### Delete Task

![Delete Task](screenshots/DeleteTask.png)

---

## Future Improvements

* GUI version using JavaFX or Swing
* Task deadlines and priorities
* Search tasks by title
* REST API version of the application

---

## Author

Tomas Garcia

Java Developer & Game Development Enthusiast

GitHub
https://github.com/tomasgarcia39
