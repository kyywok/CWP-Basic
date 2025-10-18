package Array_1D;

public class Array1D {
    public String getArrayInfo(int[] arr) {
        // mendeklarasi variabel
        StringBuilder result = new StringBuilder();
        int sum = 0;

        // menambahkan array dan menghitung jumlahnya
        for (int num : arr) {
            result.append(num).append(" ");
            sum += num;
        }

        // pemilihan menghapus spasi
        if (result.length() > 0) {
            result.setLength(result.length() - 1);
        }

        result.append("\nSum: ").append(sum);
        return result.toString();
    }
}
