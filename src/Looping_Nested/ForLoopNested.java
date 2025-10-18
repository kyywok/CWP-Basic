package Looping_Nested;

public class ForLoopNested {
    public String getGrid(int angka) {
        // mendeklarasikan variabel
        String result = "";

        // perulangan for nested
        for (int i = 1; i <= angka; i++) {
            for (int j = 1; j <= angka; j++) {
                result += "Row " + i + " Col " + j;
                if (!(i == angka && j == angka)) {
                    result += "\n"; // tambahkan baris baru
                }
            }
        }
        return result;
    }
}
