package Condition_Simple;

public class GradeNested {
    public String getGradeInfo(String subject, int grade) {
        String hasil;
        // pemilihan nilia
        if (subject.equalsIgnoreCase("Math") && grade >= 90) {
            subject = "Math";
            hasil = "A";
        } else if (subject.equalsIgnoreCase("Math") && grade >= 80) {
            subject = "Math";
            hasil = "B";
        } else if (subject.equalsIgnoreCase("Math") && grade >= 70) {
            subject = "Math";
            hasil = "C";
        } else if (subject.equalsIgnoreCase("English") && grade >= 85) {
            subject = "English";
            hasil = "A";
        } else if (subject.equalsIgnoreCase("English") && grade >= 75) {
            subject = "English";
            hasil = "B";
        } else if (subject.equalsIgnoreCase("English") && grade >= 65) {
            subject = "English";
            hasil = "C";
        } else {
            subject = "Unknown";
            hasil = "N/A";
        }
        return "Subject: " + subject + ", Grade: " + hasil;

    }
}
