package Looping_Simple;

public class DoWhileLoop {
    public int getOddNumbersAndSum(int angka) {
        // mendefinisikan variabel
        int i = 1;
        int sum = 0;

        // mengembalikan 0 jika tidak memiliki angka ganjil
        if (angka < 1) {
            return 0;
        }

        // lakukan perulangan selama i <= angka
        do {
            if (i % 2 != 0) {
                sum += i;
            }
            // naikkan nilai i
            i++;
        } while (i <= angka);

        return sum;
    }
}
