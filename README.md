# Student Result Processing System

## 📌 Project Overview

The **Student Result Processing System** is a Java-based mini project developed using Java Swing. It is designed to manage student information and process academic results efficiently.

The application allows users to add student details, calculate total marks, percentages and grades, display student rankings, and store result records using file handling.

## ✨ Features

- Add student details.
- Validate student names, roll numbers and marks.
- Calculate total marks out of 500.
- Calculate percentage.
- Automatically assign grades.
- Sort students according to total marks.
- Display student results in a JTable.
- Save student records in a CSV file.
- Load previously saved student records when the application starts.
- Generate and view a formatted result report.
- User-friendly graphical interface using Java Swing.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **GUI:** Java Swing
- **IDE:** Visual Studio Code
- **Data Structure:** ArrayList
- **File Handling:** FileReader, FileWriter, BufferedReader, BufferedWriter
- **Table Display:** JTable and DefaultTableModel

## 📂 Project Structure

```text
StudentResultProcessingSystem/
│
├── Student.java
├── StudentResultGUI.java
├── StudentData.csv
├── StudentResults.txt
└── README.md
```

## ▶️ How to Run the Project

**Step 1:** Install Java JDK and Visual Studio Code.

**Step 2:** Open the project folder in VS Code.

**Step 3:** Open the terminal and compile the Java files.

```bash
javac Student.java StudentResultGUI.java
```

**Step 4:** Run the application.

```bash
java StudentResultGUI
```

## 📊 Working of the Project

1. Enter the student's name and roll number.
2. Enter marks for Java, Data Structures, COA, Maths and Python.
