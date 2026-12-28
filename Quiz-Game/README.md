# 🎯 Java Quiz Game

A console-based Java quiz application that tests the user's knowledge of Java programming through multiple-choice questions.

The application displays randomized questions, provides a countdown timer before each answer, evaluates responses, and calculates the final score.

This project was developed to practice Java Collections, arrays, methods, user input handling, and basic application logic.

## ✨ Features

- **Multiple-Choice Questions:** Answer Java-related questions with four options (A, B, C, D).
- **Randomized Questions:** Questions are shuffled before every quiz session to provide a different question order.
- **Countdown Timer:** Displays a 10-second countdown before the user enters an answer.
- **Answer Validation:** Checks the user's response against the correct answer.
- **Instant Feedback:** Displays whether the submitted answer is correct or incorrect.
- **Score Tracking:** Updates the score based on correct answers.
- **Final Results:** Displays the final score after all questions have been attempted.

## 🛠️ Technologies & Concepts

| Technology / Concept | Usage |
|---|---|
| Java | Core programming language |
| ArrayList | Dynamically storing quiz questions |
| String Arrays | Storing question text, options, and correct answers |
| Collections.shuffle() | Randomizing question order |
| Scanner | Reading user input |
| Methods | Separating quiz functionality into reusable methods |
| Conditional Statements | Answer validation and score calculation |
| Loops | Iterating through quiz questions and countdown |
| Thread.sleep() | Implementing the countdown delay |
| Exception Handling | Handling interrupted timer execution and input exceptions |

## 📂 Project Structure

```text
Quiz-Game/
│
├── pom.xml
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
- IntelliJ IDEA or another Java-compatible IDE.
- Maven support (for the Maven project configuration).

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/PunPun777/Java-Projects.git
   ```

2. Open the `Quiz-Game` folder in IntelliJ IDEA.
3. Allow IntelliJ IDEA to load the Maven project.
4. Navigate to `src/main/java/org/example/Main.java`.
5. Run the `Main` class.

## 💻 Sample Execution

```text
Welcome to Java Quiz!

====================
Question 1: Which keyword is used to create a subclass in Java?
A) implements
B) extends
C) inherits
D) override

You have 10 seconds to think...
Time left: 10 seconds
...
Time left: 1 seconds

Now enter your answer (A, B, C, D): B

Answer is correct!

====================
Question 2: Which of these is a valid way to create an object in Java?
A) MyClass obj = new MyClass();
B) obj = new MyClass();
C) class obj = MyClass();
D) new MyClass obj();

Your answer is wrong! The correct answer is A.

Your final score is: 1 / 5
Thanks for playing!
```

*Note: The questions and their order may vary because the application shuffles the question list.*

## 📚 Key Learning Outcomes

- Working with Java `ArrayList` and arrays.
- Using `Collections.shuffle()` to randomize elements.
- Breaking application logic into reusable methods.
- Implementing conditional logic for answer validation.
- Managing scores using method-based logic.
- Using `Thread.sleep()` to introduce timed delays.
- Handling user input and exceptions.

## 🔮 Future Enhancements

- Add more questions and difficulty levels.
- Implement an actual answer time limit.
- Add a replay option.
- Allow users to choose quiz categories.
- Display the correct answer after every question.
- Track high scores.
- Store questions externally using files or a database.

---

**Project Type:** Java Console Application  
**Status:** Completed ✅