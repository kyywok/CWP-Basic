package Looping_Simple;

public class WhileLoop {
    public int getEvenNumbersAndSum(int angka) {
        // mendeklarasikan variabel
        int sum = 0;
        int i = 0;

        while (i <= angka) {
            sum += i;
            i++;
        }
        return sum;
    }
}
