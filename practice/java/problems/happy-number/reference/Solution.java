class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = digitSquareSum(n);
        while (slow != fast) {
            slow = digitSquareSum(slow);
            fast = digitSquareSum(digitSquareSum(fast));
        }
        return slow == 1;
    }

    private int digitSquareSum(int n) {
        int remaining = n;
        int total = 0;
        while (remaining > 0) {
            int digit = remaining % 10;
            total += digit * digit;
            remaining = remaining / 10;
        }
        return total;
    }
}
