public class PartTwo {

    // Calculate the area of a circle
    // Simplified to the closed-form formula A = pi * r^2.
    public static double calculateCircleArea(double r) {
        return Math.PI * r * r;
    }

    // Calculate the sum of a geometric series with given first term, ratio, and number of terms
    // Bug fix: the closed form is a * (1 - r^n) / (1 - r); the division by (1 - ratio) was missing.
    public static double geometricSeriesSum(double firstTerm, double ratio, int numTerms) {
        if (ratio == 1) {
            return firstTerm * numTerms;
        }
        return firstTerm * (1 - Math.pow(ratio, numTerms)) / (1 - ratio);
    }

    // Calculate the value of the nth harmonic number
    // Optimized to a single O(n) loop that adds 1/i directly instead of rebuilding each term.
    public static double harmonicNumber(int n) {
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i;
        }
        return sum;
    }


}
