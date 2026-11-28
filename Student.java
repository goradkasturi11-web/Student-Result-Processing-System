
public class Student {

    String name;
    int rollNo;

    int java, ds, coa, maths, python;

    Student(String name, int rollNo,
            int java, int ds, int coa,
            int maths, int python) {

        this.name = name;
        this.rollNo = rollNo;
        this.java = java;
        this.ds = ds;
        this.coa = coa;
        this.maths = maths;
        this.python = python;
    }

    int calculateTotal() {
        return java + ds + coa + maths + python;
    }

    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    String calculateGrade() {

        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A+";
        else if (percentage >= 80)
            return "A";
        else if (percentage >= 70)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 35)
            return "D";
        else
            return "F";
    }
}
