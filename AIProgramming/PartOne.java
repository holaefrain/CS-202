import java.math.BigInteger;

public class PartOne {

    // Recursive Fibonacci: fib(0) = 0, fib(1) = 1, fib(n) = fib(n - 1) + fib(n - 2).
    public static long fibonacciOne(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n <= 1) {
            return n;
        }
        return fibonacciOne(n - 1) + fibonacciOne(n - 2);
    }

    // Iterative Fibonacci that runs in O(n) time instead of the exponential recursive version.
    public static long fibonacciTwo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        long previous = 0;
        long current = 1;
        for (int i = 0; i < n; i++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return previous;
    }

    // Recursive factorial: 0! = 1 and n! = n * (n - 1)!, overflows a long past 20!.
    public static long factorialOne(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n <= 1) {
            return 1;
        }
        return n * factorialOne(n - 1);
    }

    // Iterative factorial using BigInteger so large inputs neither overflow nor blow the stack.
    public static BigInteger factorialTwo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    // BigInteger factorial with a limitation: it only accepts odd numbers.
    public static BigInteger factorialThree(int n) {
        if (n < 0 || n % 2 == 0) {
            throw new IllegalArgumentException("factorialThree only accepts non-negative odd numbers");
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("fibonacciOne(10) = " + fibonacciOne(10));
        System.out.println("fibonacciTwo(90) = " + fibonacciTwo(90));
        System.out.println("factorialOne(20) = " + factorialOne(20));
        System.out.println("factorialTwo(50) = " + factorialTwo(50));
        System.out.println("factorialThree(7) = " + factorialThree(7));
    }
}
