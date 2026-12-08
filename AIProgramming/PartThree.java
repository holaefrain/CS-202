public class PartThree {
    // Use ChatGPT on these functions to explain what they do and to refactor them to make them more readable through
    // the use better variable and function names.  Explain what each one does in a brief comment before the function.

    // Returns the nth prime number (nthPrime(1) = 2) by testing each candidate for divisors up to its square root.
    public static int nthPrime(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n must be at least 1");
        }
        int primesFound = 0;
        int candidate = 2;
        while (primesFound < n) {
            boolean isPrime = true;
            for (int divisor = 2; divisor <= Math.sqrt(candidate); divisor++) {
                if (candidate % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                primesFound++;
            }
            candidate++;
        }
        return candidate - 1;
    }

    // Approximates pi by summing the first numTerms of the Leibniz series 4 * (1 - 1/3 + 1/5 - 1/7 + ...).
    public static double approximatePi(int numTerms) {
        double seriesSum = 0;
        for (int term = 0; term < numTerms; term++) {
            seriesSum += Math.pow(-1, term) / (2 * term + 1);
        }
        return 4 * seriesSum;
    }

    // Returns the area of a triangle from its three side lengths using Heron's formula.
    public static double triangleAreaFromSides(double sideA, double sideB, double sideC) {
        double semiPerimeter = (sideA + sideB + sideC) / 2;
        return Math.sqrt(semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC));
    }


}
