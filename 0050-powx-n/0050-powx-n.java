
class Solution {
    public double myPow(double x, int n) {

        long exp = n;
        boolean negative = exp < 0;

        exp = Math.abs(exp);

        double result = 1.0;

        while (exp > 0) {

            if (exp % 2 == 1) {
                result *= x;
            }

            x *= x;
            exp /= 2;
        }

        if (negative) {
            return 1.0 / result;
        }

        return result;
    }
}
