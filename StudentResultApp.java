
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;

public class StudentResultApp {

    // Validate marks
    static int getValidMarks(Scanner sc, String subject) {

        int marks;

        while (true) {

            System.out.print("Enter " + subject + " Marks: ");

            try {
                marks = sc.nextInt();

                if (marks >= 0 && marks <= 100) {
                    return marks;
                } else {
                    System.out.println(
                        "Invalid marks! Enter between 0 and 100."
                    );
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                    "Invalid input! Please enter numbers only."
                );

                sc.nextLine();
            }
        }
    }

    // Validate student name
    static String getValidName(Scanner sc) {

        String name;

        while (true) {

            System.out.print("Enter Name: ");
            name = sc.nextLine().trim();

            if (name.matches("[a-zA-Z]+( [a-zA-Z]+)*")) {
                return name;
            } else {
                System.out.println(
                    "Invalid name! Please enter letters only."
                );
            }
        }
    }

    // Validate student count
    static int getValidStudentCount(Scanner sc) {

        int n;

        while (true) {

            System.out.print("Enter number of students: ");

            try {
                n = sc.nextInt();

                if (n > 0) {
                    return n;
                } else {
                    System.out.println(
                        "Number of students must be greater than 0."
                    );
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                    "Invalid input! Please enter a whole number."
                );

                sc.nextLine();
            }
        }
    }

    // Add student
    static void addStudent(
        Scanner sc, ArrayList<Student> students
    ) {

        System.out.println("\n===== ENTER STUDENT DETAILS =====");

        String name = getValidName(sc);

        int rollNo;

        while (true) {

            System.out.print("Enter Roll Number: ");

            try {
                rollNo = sc.nextInt();

                if (rollNo > 0) {
                    break;
                } else {
                    System.out.println(
                        "Roll number must be positive."
                    );
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println("Enter numbers only.");
                sc.nextLine();
            }
        }

        int java = getValidMarks(sc, "Java");
        int ds = getValidMarks(sc, "DS");
        int coa = getValidMarks(sc, "COA");
        int maths = getValidMarks(sc, "Maths");
        int python = getValidMarks(sc, "Python");

        sc.nextLine();

        Student s = new Student(
            name, rollNo, java, ds, coa, maths, python
        );

        students.add(s);

        System.out.println("\nStudent added successfully!");
    }

    // Sort students according to total marks
    static void sortStudents(ArrayList<Student> students) {

        students.sort((a, b) ->
            Integer.compare(
                b.calculateTotal(),
                a.calculateTotal()
            )
        );
    }

    // Display results
    static void displayResults(ArrayList<Student> students) {

        if (students.isEmpty()) {

            System.out.println("\nNo student records available.");
            return;
        }

        sortStudents(students);

        System.out.println("\n===== STUDENT RESULTS =====");

        int rank = 1;

        for (Student s : students) {

            System.out.println("\n-----------------------------");

            System.out.println("Rank: " + rank);
            System.out.println("Name: " + s.name);
            System.out.println("Roll Number: " + s.rollNo);
            System.out.println("Java: " + s.java);
            System.out.println("DS: " + s.ds);
            System.out.println("COA: " + s.coa);
            System.out.println("Maths: " + s.maths);
            System.out.println("Python: " + s.python);

            System.out.println(
                "Total Marks: " + s.calculateTotal() + "/500"
            );

            System.out.println(
                "Percentage: " + s.calculatePercentage() + "%"
            );

            System.out.println("Grade: " + s.calculateGrade());

            rank++;
        }
    }

    // Save results to file
    static void saveResults(ArrayList<Student> students) {

        if (students.isEmpty()) {
            System.out.println("\nNo results available to save.");
            return;
        }

        sortStudents(students);

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("StudentResults.txt"))) {

            writer.write(
                "===== STUDENT RESULT PROCESSING SYSTEM ====="
            );
            writer.newLine();

            int rank = 1;

            for (Student s : students) {

                writer.newLine();
                writer.write("-----------------------------");
                writer.newLine();

                writer.write("Rank: " + rank);
                writer.newLine();

                writer.write("Name: " + s.name);
                writer.newLine();

                writer.write("Roll Number: " + s.rollNo);
                writer.newLine();

                writer.write("Java Marks: " + s.java);
                writer.newLine();

                writer.write("DS Marks: " + s.ds);
                writer.newLine();

                writer.write("COA Marks: " + s.coa);
                writer.newLine();

                writer.write("Maths Marks: " + s.maths);
                writer.newLine();

                writer.write("Python Marks: " + s.python);
                writer.newLine();

                writer.write(
                    "Total Marks: " + s.calculateTotal() + "/500"
                );
                writer.newLine();

                writer.write(
                    "Percentage: " + s.calculatePercentage() + "%"
                );
                writer.newLine();

                writer.write("Grade: " + s.calculateGrade());
                writer.newLine();

                rank++;
            }

            System.out.println("\nResults saved successfully!");

        } catch (IOException e) {

            System.out.println(
                "Error while saving results: " + e.getMessage()
            );
        }
    }

    // Read saved results from file
    static void readResults() {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("StudentResults.txt"))) {

            String line;

            System.out.println(
                "\n===== SAVED STUDENT RESULTS ====="
            );

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println(
                "Error while reading file: " + e.getMessage()
            );
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println(
                "\n===== STUDENT RESULT PROCESSING SYSTEM ====="
            );

            System.out.println("1. Add Student");
            System.out.println("2. Display Results");
            System.out.println("3. Save Results");
            System.out.println("4. Read Saved Results");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = sc.nextInt();

            } catch (java.util.InputMismatchException e) {

                System.out.println(
                    "Invalid input! Enter a number."
                );

                sc.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    sc.nextLine();
                    addStudent(sc, students);
                    break;

                case 2:
                    displayResults(students);
                    break;

                case 3:
                    saveResults(students);
                    break;

                case 4:
                    readResults();
                    break;

                case 5:
                    System.out.println(
                        "\nThank you for using Student Result Processing System!"
                    );
                    break;

                default:
                    System.out.println(
                        "\nInvalid choice! Please select 1 to 5."
                    );
            }

        } while (choice != 5);

        sc.close();
    }
}
