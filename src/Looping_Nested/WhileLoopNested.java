package Looping_Nested;

public class WhileLoopNested {
    public String getTriangle(int angka) {
        // mendeklarasikan variabel
        String result = "";
        int i = 1;

        // perulangan while nested
        while (i <= angka) {
            int j = 1;
            while (j <= i) {
                result += "*";
                j++;
            }
            if (i != angka) {
                result += "\n";
            }
            i++;
        }

        return result;
    }
}
