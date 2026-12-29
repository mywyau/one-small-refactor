class Solution {
    public int trailingZeroes(int n) {
        int remaining = n;
        int zeros = 0;
        while (remaining >= 5) {
            remaining = remaining / 5;
            zeros += remaining;
        }
        return zeros;
    }
}
