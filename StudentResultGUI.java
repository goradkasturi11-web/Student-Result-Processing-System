
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.io.*;

public class StudentResultGUI {

    JFrame frame;

    JTextField nameField, rollField;
    JTextField javaField, dsField, coaField;
    JTextField mathsField, pythonField;

    JTable table;
    DefaultTableModel model;

    ArrayList<Student> students = new ArrayList<>();

    // Color theme
    Color primaryColor = new Color(35, 75, 130);
    Color backgroundColor = new Color(240, 245, 250);
    Color buttonColor = new Color(45, 105, 180);
    Color textColor = Color.WHITE;

    // Constructor
    StudentResultGUI() {

        // Main window
        frame = new JFrame("Student Result Processing System");

        frame.setSize(1000, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        frame.getContentPane().setBackground(backgroundColor);

        // Heading
        JLabel heading = new JLabel(
            "STUDENT RESULT PROCESSING SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(textColor);
        heading.setBackground(primaryColor);
        heading.setOpaque(true);

        heading.setBorder(
            BorderFactory.createEmptyBorder(18, 10, 18, 10)
        );

        // Input panel
        JPanel inputPanel = new JPanel(
            new GridLayout(7, 2, 12, 12)
        );

        inputPanel.setBackground(backgroundColor);

        inputPanel.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(primaryColor, 2),
                "Student Details"
            )
        );

        // Text fields
        nameField = new JTextField();
        rollField = new JTextField();
        javaField = new JTextField();
        dsField = new JTextField();
        coaField = new JTextField();
        mathsField = new JTextField();
        pythonField = new JTextField();

        // Labels
        addLabel(inputPanel, "Student Name:");
        inputPanel.add(nameField);

        addLabel(inputPanel, "Roll Number:");
        inputPanel.add(rollField);

        addLabel(inputPanel, "Java Marks:");
        inputPanel.add(javaField);

        addLabel(inputPanel, "DS Marks:");
        inputPanel.add(dsField);

        addLabel(inputPanel, "COA Marks:");
        inputPanel.add(coaField);

        addLabel(inputPanel, "Maths Marks:");
        inputPanel.add(mathsField);

        addLabel(inputPanel, "Python Marks:");
        inputPanel.add(pythonField);

        // Style text fields
        JTextField[] fields = {
            nameField, rollField, javaField,
            dsField, coaField, mathsField, pythonField
        };

        for (JTextField field : fields) {

            field.setFont(new Font("Arial", Font.PLAIN, 14));

            field.setPreferredSize(
                new Dimension(180, 32)
            );

            field.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY),
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)
                )
            );
        }

        // Buttons
        JButton addButton = new JButton("Add Student");
        JButton displayButton = new JButton("Display Results");
        JButton saveButton = new JButton("Save Results");
        JButton readButton = new JButton("View Saved Results");

        // Style buttons
        JButton[] buttons = {
            addButton, displayButton, saveButton, readButton
        };

        for (JButton button : buttons) {

            button.setBackground(buttonColor);
            button.setForeground(textColor);

            button.setFont(
                new Font("Arial", Font.BOLD, 13)
            );

            button.setFocusPainted(false);

            button.setPreferredSize(
                new Dimension(170, 38)
            );
        }

        // Button panel
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 12)
        );

        buttonPanel.setBackground(backgroundColor);

        buttonPanel.add(addButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(readButton);

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        topPanel.setBackground(backgroundColor);

        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        frame.add(topPanel, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Rank", "Name", "Roll No",
            "Java", "DS", "COA", "Maths",
            "Python", "Total", "Percentage", "Grade"
        };

        // Make table non-editable
        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        // Table styling
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(30);

        table.setSelectionBackground(
            new Color(190, 215, 245)
        );

        table.setGridColor(Color.LIGHT_GRAY);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(primaryColor);
        table.getTableHeader().setForeground(textColor);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(primaryColor, 2),
                "Student Results"
            )
        );

        frame.add(scrollPane, BorderLayout.CENTER);

        // Button actions
        addButton.addActionListener(e -> addStudent());

        displayButton.addActionListener(e -> displayResults());

        saveButton.addActionListener(e -> saveResults());

        readButton.addActionListener(e -> readResults());

        // Display window
        // Load previously saved records
loadStudentData();

// Display window
frame.setLocationRelativeTo(null);
frame.setVisible(true);
    }

    // Method to add styled labels
    void addLabel(JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        label.setForeground(primaryColor);

        panel.add(label);
    }

    // Validate marks
    int getMarks(String value, String subject) {

        int marks = Integer.parseInt(value);

        if (marks < 0 || marks > 100) {

            throw new IllegalArgumentException(
                subject + " marks must be between 0 and 100."
            );
        }

        return marks;
    }

// Save one student record permanently
boolean saveStudentData(Student s) {

    try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("StudentData.csv", true))) {

        writer.write(
            s.name + "," +
            s.rollNo + "," +
            s.java + "," +
            s.ds + "," +
            s.coa + "," +
            s.maths + "," +
            s.python
        );

        writer.newLine();

        return true;

    }
    catch (IOException e) {

        JOptionPane.showMessageDialog(
            frame,
            "Error saving student data: " + e.getMessage()
        );

        return false;
    }
}

// Load previously saved student records
void loadStudentData() {

    File file = new File("StudentData.csv");

    if (!file.exists()) {
        return;
    }

    try (BufferedReader reader = new BufferedReader(
            new FileReader(file))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length == 7) {

                String name = data[0];
                int rollNo = Integer.parseInt(data[1]);

                int java = Integer.parseInt(data[2]);
                int ds = Integer.parseInt(data[3]);
                int coa = Integer.parseInt(data[4]);
                int maths = Integer.parseInt(data[5]);
                int python = Integer.parseInt(data[6]);

                Student s = new Student(
                    name, rollNo, java, ds,
                    coa, maths, python
                );

                students.add(s);
            }
        }

    }
    catch (IOException | NumberFormatException e) {

        JOptionPane.showMessageDialog(
            frame,
            "Error loading student records: " + e.getMessage()
        );
    }
}

    // Add student
    void addStudent() {

        try {

            String name = nameField.getText().trim();

            if (!name.matches("[a-zA-Z]+( [a-zA-Z]+)*")) {

                throw new IllegalArgumentException(
                    "Enter a valid student name."
                );
            }

            int rollNo = Integer.parseInt(
                rollField.getText().trim()
            );

            if (rollNo <= 0) {

                throw new IllegalArgumentException(
                    "Roll number must be positive."
                );
            }

            // Check duplicate roll number
            for (Student s : students) {

                if (s.rollNo == rollNo) {

                    throw new IllegalArgumentException(
                        "Roll number already exists."
                    );
                }
            }

            int java = getMarks(javaField.getText().trim(), "Java");
            int ds = getMarks(dsField.getText().trim(), "DS");
            int coa = getMarks(coaField.getText().trim(), "COA");
            int maths = getMarks(mathsField.getText().trim(), "Maths");
            int python = getMarks(pythonField.getText().trim(), "Python");

            Student s = new Student(
                name, rollNo, java, ds, coa, maths, python
            );

            if (saveStudentData(s)) {

    students.add(s);

    JOptionPane.showMessageDialog(
        frame,
        "Student added and saved successfully!"
    );

    clearFields();
}

            JOptionPane.showMessageDialog(
                frame,
                "Student added successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();

        }
        catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                frame,
                "Please enter valid numbers in all numeric fields.",
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );
        }
        catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                frame,
                e.getMessage(),
                "Validation Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Sort students
    void sortStudents() {

        students.sort((a, b) ->
            Integer.compare(
                b.calculateTotal(),
                a.calculateTotal()
            )
        );
    }

    // Display results
    void displayResults() {

        if (students.isEmpty()) {

            JOptionPane.showMessageDialog(
                frame,
                "No student records available."
            );

            return;
        }

        sortStudents();

        model.setRowCount(0);

        int rank = 1;

        for (Student s : students) {

            Object[] row = {
                rank,
                s.name,
                s.rollNo,
                s.java,
                s.ds,
                s.coa,
                s.maths,
                s.python,
                s.calculateTotal(),
                s.calculatePercentage() + "%",
                s.calculateGrade()
            };

            model.addRow(row);

            rank++;
        }
    }

    // Save results
    void saveResults() {

        if (students.isEmpty()) {

            JOptionPane.showMessageDialog(
                frame,
                "No student records available to save."
            );

            return;
        }

        sortStudents();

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

            displayResults();

            JOptionPane.showMessageDialog(
                frame,
                "Results saved successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

        }
        catch (IOException e) {

            JOptionPane.showMessageDialog(
                frame,
                "Error saving results: " + e.getMessage()
            );
        }
    }

    // Read saved results
    void readResults() {

        try (BufferedReader reader = new BufferedReader(
            new FileReader("StudentResults.txt"))) {

            StringBuilder content = new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {

                content.append(line).append("\n");
            }

            JTextArea textArea = new JTextArea(
                content.toString()
            );

            textArea.setEditable(false);

            textArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
            );

            textArea.setBackground(
                new Color(248, 250, 255)
            );

            JScrollPane scrollPane = new JScrollPane(textArea);

            scrollPane.setPreferredSize(
                new Dimension(600, 450)
            );

            JOptionPane.showMessageDialog(
                frame,
                scrollPane,
                "Saved Student Results",
                JOptionPane.INFORMATION_MESSAGE
            );

        }
        catch (IOException e) {

            JOptionPane.showMessageDialog(
                frame,
                "No saved results found!",
                "File Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Clear input fields
    void clearFields() {

        nameField.setText("");
        rollField.setText("");
        javaField.setText("");
        dsField.setText("");
        coaField.setText("");
        mathsField.setText("");
        pythonField.setText("");

        nameField.requestFocus();
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentResultGUI();
        });
    }
}
