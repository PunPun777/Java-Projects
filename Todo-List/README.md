# 📝 To-Do List Application

A simple, menu-driven console application developed using Java to manage daily tasks. Users can add tasks with deadlines, view their existing tasks, and delete tasks when they are completed or no longer required.

This project was developed to practice Java fundamentals, collection handling, date manipulation, and modular programming.

## ✨ Features

- **Add Task:** Add a task by entering its name and deadline.
- **Delete Task:** Delete an existing task using its task number.
- **Display Tasks:** View all saved tasks along with their respective deadlines.
- **Date Validation:** Validate user-entered dates to ensure they follow the `DD-MM-YYYY` format.
- **Date Formatting:** Display deadlines in a consistent date format.
- **Interactive Menu:** Continuously interact with the application until the user chooses to exit.

## 🛠️ Technologies & Concepts

| Technology / Concept | Usage |
|---|---|
| Java | Core programming language |
| Scanner | Accepting user input |
| ArrayList | Dynamically storing task names and deadlines |
| Date | Representing task deadlines |
| SimpleDateFormat | Parsing and formatting dates |
| Methods | Modularizing application functionality |
| Exception Handling | Handling invalid date inputs |
| Loops & Conditional Statements | Menu navigation and operation handling |

## 📂 Project Structure

```text
Todo-List/
│
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── example/
│                   └── Main.java
│
└── README.md
```

## ▶️ How to Run

### Prerequisites

- Java JDK installed.
- IntelliJ IDEA or any Java-compatible IDE.

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/PunPun777/Java-Projects.git
   ```

2. Open the `Todo-List` folder in IntelliJ IDEA.
3. Navigate to `src/main/java/org/example/Main.java`.
4. Run the `Main` class.

## 💻 Sample Execution

```text
Welcome to the TO-DO application!
Choose one operation:
1. Add Task
2. Delete Task
3. Display Tasks
4. Exit

Enter your choice:
1

Enter the task name:
Complete Java practice

Enter task deadline:
30-12-2026

Task added successfully!

Your Tasks:
1. Complete Java practice - Deadline: 30-12-2026
```

## 📚 Key Learning Outcomes

- Understanding Java Collections using `ArrayList`.
- Managing related data using multiple collections.
- Creating reusable methods and modular program structures.
- Parsing, validating, and formatting dates.
- Handling invalid date inputs.
- Implementing menu-driven console applications.

## 🔮 Future Enhancements

- Edit existing tasks.
- Mark tasks as completed or pending.
- Add priority levels to tasks.
- Sort tasks based on deadlines.
- Identify overdue tasks.
- Implement file handling or database integration for permanent task storage.

---

**Project Type:** Java Console Application  
**Status:** Completed ✅