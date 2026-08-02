# Simple Java Calculator (Console)

A clean, menu-driven console calculator built in **Java (JDK 17+)** as part of an internship assignment. The project demonstrates core Java fundamentals — `Scanner` input, `switch-case` control flow, method decomposition, and robust exception handling — using a well-organized, object-oriented project structure.

---

## ✨ Features

- Interactive console menu (Addition, Subtraction, Multiplication, Division, Exit)
- Dedicated methods for each arithmetic operation (`add()`, `subtract()`, `multiply()`, `divide()`)
- Custom checked exception (`DivisionByZeroException`) for graceful division-by-zero handling
- Robust input validation — invalid text or menu choices never crash the program
- Loops continuously until the user selects **Exit**
- Fully commented, beginner-friendly code following standard Java naming conventions
- Zero external dependencies — pure Java, runs anywhere JDK 17+ is installed

---

## 📁 Project Structure

```
SimpleCalculator/
├── src/
│   └── com/
│       └── internship/
│           └── calculator/
│               ├── Main.java                     # Entry point / menu-driven console UI
│               ├── Calculator.java                # Core arithmetic operations
│               ├── InputHelper.java                # Safe, reusable Scanner input handling
│               └── DivisionByZeroException.java    # Custom checked exception
├── out/                # (generated) compiled .class files
└── README.md
```

---

## 🧩 Class Overview

| Class | Responsibility |
|---|---|
| **`Main`** | Application entry point. Displays the menu, reads the user's choice, and delegates each operation to `Calculator`. Contains the main program loop and top-level error handling. |
| **`Calculator`** | Holds the core arithmetic logic: `add()`, `subtract()`, `multiply()`, and `divide()`. `divide()` throws `DivisionByZeroException` when the divisor is zero. |
| **`InputHelper`** | Wraps a `Scanner` instance to safely read numeric and menu input, re-prompting the user automatically on invalid entries (`NumberFormatException` handling). |
| **`DivisionByZeroException`** | A custom checked exception used to make division-by-zero errors explicit and self-documenting rather than relying on a generic `ArithmeticException`. |

This separation follows the **Single Responsibility Principle**: input handling, arithmetic logic, and program flow each live in their own class.

---

## ⚙️ Requirements

- **JDK 17 or above**
- Any code editor / IDE (project is configured for **VS Code**)

Check your Java version:
```bash
java -version
```

---

## ▶️ How to Compile and Run in VS Code

1. **Open the project folder** (`SimpleCalculator/`) in VS Code.
2. Ensure the **[Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)** is installed (provides Java language support and a built-in runner).
3. **Option A — Using the built-in Run button:**
   - Open `src/com/internship/calculator/Main.java`.
   - Click the **Run** ▶ button above the `main` method (or right-click the file → *Run Java*).
4. **Option B — Using the integrated terminal:**
   ```bash
   # From the project root (SimpleCalculator/)
   mkdir -p out
   javac -d out src/com/internship/calculator/*.java
   java -cp out com.internship.calculator.Main
   ```

---

## 💻 Sample Run

```
=================================================
      WELCOME TO THE SIMPLE JAVA CALCULATOR      
=================================================
-------------------------------------------------
Select an operation:
  1. Addition (+)
  2. Subtraction (-)
  3. Multiplication (*)
  4. Division (/)
  5. Exit
-------------------------------------------------
Enter your choice (1-5): 1
Enter the first number: 15
Enter the second number: 5

Result: 15.00 + 5.00 = 20.00

-------------------------------------------------
Select an operation:
  1. Addition (+)
  2. Subtraction (-)
  3. Multiplication (*)
  4. Division (/)
  5. Exit
-------------------------------------------------
Enter your choice (1-5): 4
Enter the first number: 9
Enter the second number: 0

Error: Division by zero is not allowed. Please provide a non-zero second number.

-------------------------------------------------
Select an operation:
  1. Addition (+)
  2. Subtraction (-)
  3. Multiplication (*)
  4. Division (/)
  5. Exit
-------------------------------------------------
Enter your choice (1-5): 7

Invalid choice! Please select a number between 1 and 5.

-------------------------------------------------
Select an operation:
  1. Addition (+)
  2. Subtraction (-)
  3. Multiplication (*)
  4. Division (/)
  5. Exit
-------------------------------------------------
Enter your choice (1-5): 5

Thank you for using the Simple Calculator. Goodbye!
```

---

## 🛡️ Error Handling Covered

| Scenario | Handling |
|---|---|
| Non-numeric operand entered (e.g., `"abc"`) | `InputHelper` catches `NumberFormatException` and re-prompts |
| Non-numeric menu choice | `InputHelper` catches `NumberFormatException` and re-prompts |
| Menu choice outside 1–5 | Detected via `isValidOperationChoice()`, user is re-prompted |
| Division by zero | Custom `DivisionByZeroException` is thrown and caught, showing a clear message instead of crashing |
| Any unforeseen runtime error | Caught by a top-level `try-catch` in `main()` as a final safety net |

---

## 📌 Design Notes

- Uses `double` for operands/results to support decimal input (not restricted to integers).
- `try-with-resources` ensures the `Scanner` is closed properly on program exit.
- Constants (`OPTION_ADD`, `OPTION_SUBTRACT`, etc.) replace magic numbers in the `switch-case` for readability.
- Package name `com.internship.calculator` follows standard Java reverse-domain naming convention.

---

## 👤 Author

Submitted as part of a Java Developer Internship assignment.
