package Looping_Nested;

public class DoWhileLoopNested {
    public String getNumberTriangle(int angka) {
        // mendeklarasikan variabel
        String result = "";
        int i = 1;

        // perulangan do while nested
        do {
            int j = 1;
            do {
                result += j;
                j++;
            } while (j <= i);
            if (i != angka) {
                result += "\n";
            }
            i++;
        } while (i <= angka);

        return result;
    }
}