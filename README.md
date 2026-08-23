# 🧩 Sudoku Solver

A Java-based Sudoku application with a modern graphical interface for solving, generating, and validating Sudoku puzzles. The project focuses on backtracking algorithms, recursion, validation logic, and Java Swing GUI development.

---

## 📷 Screenshots & Application States

|            Initial / Generated Board            |             Real-time Conflict Highlight             |                    Solver Result                    |
| :---------------------------------------------: | :--------------------------------------------------: | :-------------------------------------------------: |
| ![Generated Puzzle](src/screenshots/sudoku.png) | ![Conflict Detection](src/screenshots/same-cell.png) |     ![Solved Board](src/screenshots/solved.png)     |
|    _Empty / Generated puzzle ready to solve_    | _Highlights conflicting entries dynamically in red_  | _Distinguishes initial numbers from solver outputs_ |

---

## ✨ Features

- **Sudoku Solving:** Solves puzzles instantly using recursive backtracking.
- **Random Puzzle Generation:** Dynamically generates valid Sudoku boards.
- **3 Difficulty Levels:**
  - **Easy:** 20 empty cells
  - **Medium:** 30 empty cells
  - **Hard:** 40 empty cells
- **Real-time Conflict Detection:** Dynamically highlights conflicting input numbers as you type.
- **Input Validation:** Restricts cell entry strictly to digits (1–9).
- **Timer:** Built-in timer to track solution/play times.
- **Visual Distinction:** Color-codes original numbers versus solver-generated numbers.

---

## ⚙️ How It Works

- **The Solver:** Uses recursive backtracking to find a valid solution by trying possible numbers and backtracking when a constraint conflict occurs.
- **The Generator:** Uses the solver logic in reverse to create a complete valid Sudoku board, then removes random cells according to the selected difficulty level.
- **The Validator:** Checks rows, columns, 3×3 boxes, and overall board structure to enforce standard Sudoku rules.

---

## 🛠️ Technologies

- **Language:** Java (JDK 17+)
- **GUI Framework:** Java Swing
- **Core Concepts:** Recursion, Backtracking Algorithm, Object-Oriented Programming (OOP)

---

## 📁 Project Structure

Java_SudokuSolver/
├── src/
│ ├── screenshots/
│ │ ├── same-cell.png
│ │ ├── solved.png
│ │ └── sudoku.png
│ ├── Main.java
│ ├── SudokuConstants.java
│ ├── SudokuGenerator.java
│ ├── SudokuGUI.java
│ ├── SudokuSolver.java
│ └── SudokuValidator.java
├── .gitignore
└── README.md

| Class                 | Responsibility                                            |
| :-------------------- | :-------------------------------------------------------- |
| **`Main`**            | Starts the application                                    |
| **`SudokuGUI`**       | Graphical interface, event handling, and user interaction |
| **`SudokuSolver`**    | Core Sudoku solving algorithm (Backtracking)              |
| **`SudokuGenerator`** | Board and puzzle generation logic                         |
| **`SudokuValidator`** | Sudoku rule and structure validation                      |
| **`SudokuConstants`** | Shared application constants                              |

---

## 🚀 How to Run

### Requirements

- Java Development Kit (JDK 17 or higher)

### Run via Command Line

```bash
javac src/*.java
java -cp src Main
Note: The project can also be opened and run directly from any Java IDE (VS Code, IntelliJ IDEA, Eclipse).

🔮 Future Improvements
More advanced difficulty generation algorithms

Support for additional Sudoku board sizes (e.g., 4x4, 16x16)

Player solving statistics and historical performance tracking
```
