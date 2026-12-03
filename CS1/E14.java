public class E14 {

    public static long factorial(int n) {
        if (n < 0)
            throw new IllegalArgumentException("Undefined.");
        if (n <= 1)
            return 1;
        return n * factorial(n - 1);
    }

    public static long factorialIterative(int n) {
        if (n < 0)
            throw new IllegalArgumentException("Undefined.");
        long result = 1;
        for (int i = 2; i <= n; i++)
            result *= i;
        return result;
    }

    public static void main(String[] args) {
        for (int n = 0; n <= 5; n++) {
            System.out.println(n + "! = " + factorial(n)
                    + " (recursive), " + factorialIterative(n) + " (iterative)");
        }
    }
}

