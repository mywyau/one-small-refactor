class Solution {
    public double myPow(double x, int n) {
        double factor = x;
        long exponent = (long) n;
        if (exponent < 0) {
            factor = 1.0 / factor;
            exponent = -exponent;
        }
        double result = 1.0;
        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result *= factor;
            }
            exponent = exponent / 2;
            factor *= factor;
        }
        return result;
    }
}
