package posttestbasic;

public class ScoreAnalyzer {

    public String classifyResult(int[] scores) {
        int totalValid = 0;
        int validCount = 0;

        for (int score : scores) {
            if (score >= 0 && score <= 100) {
                totalValid += score;
                validCount++;
            }
        }

        if (validCount == 0) {
            return "Poor"; // Default jika tidak ada skor valid
        }

        double avg = (double) totalValid / validCount;

        if (avg >= 90) {
            return "Excellent";
        } else if (avg >= 70) {
            return "Good";
        } else if (avg >= 50) {
            return "Fair";
        } else {
            return "Poor";
        }
    }
}
