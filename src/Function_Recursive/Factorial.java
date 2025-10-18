package Function_Recursive;

public class Factorial {
    public int factorial(int n) {
        // pemilihan untuk faktorial
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
}
