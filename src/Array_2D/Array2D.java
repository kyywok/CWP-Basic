package Array_2D;

public class Array2D {
    public String getMatrixInfo(int[][] arr) {
        // mendeklarasikan variabel
        StringBuilder result = new StringBuilder();
        int sum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            result.append("Row ").append(i + 1).append(": ");
            for (int j = 0; j < arr[i].length; j++) {
                int value = arr[i][j];
                sum += value;
                count++;
                if (value % 2 == 0) {
                    result.append(value).append("E ");
                } else {
                    result.append(value).append("O ");
                }
            }
            result.append("\n");
        }

        double average = (double) sum / count;
        result.append("Total: ").append(sum).append("\n");
        result.append("Average: ").append(average);

        return result.toString();
    }
}
