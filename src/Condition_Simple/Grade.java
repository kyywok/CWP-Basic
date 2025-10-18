package Condition_Simple;

public class Grade {
    public String getGrade(int a) {
        // mendeklarasikan variabel
        String grade;

        // pemilihan nilai
        if (a >= 90) {
            grade = "A";
        } else if (a >= 75) {
            grade = "B";
        } else if (a >= 60) {
            grade = "C";
        } else {
            grade = "F";
        }
        return "Grade: " + grade;
    }
}
