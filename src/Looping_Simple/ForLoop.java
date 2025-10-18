package Looping_Simple;

public class ForLoop {
    public int getNumbersAndSum(int angka) {
        // mendeklarasikan variabel sum
        int sum = 0;

        // menggunakan for loop untuk menjumlahkan angka dari 1 hingga (angka)
        for (int i = 0; i <= angka; i++) {
            sum += i;
        }
        return sum;
    }
}
