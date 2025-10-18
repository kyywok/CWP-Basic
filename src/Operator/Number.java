package Operator;

public class Number {
    public String getOperatorResults(int a, int b) {
        String result = "";

        // Operator
        int sum = a + b;
        int product = a * b;
        boolean isEqual = (a == b);
        boolean logicalAnd = (a > 0 && b > 0);
        boolean logicalOr = (a < 0 || b > 0);

        // output
        result += "Sum: " + sum + "\n";
        result += "Product: " + product + "\n";
        result += "Is Equal: " + isEqual + "\n";
        result += "Logical AND: " + logicalAnd + "\n";
        result += "Logical OR: " + logicalOr;
        return result;
    }
}
