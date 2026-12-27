class Solution {
    public int getSum(int a, int b) {
        int sumValue = a;
        int carry = b;
        while (carry != 0) {
            int carryBits = (sumValue & carry) << 1;
            sumValue ^= carry;
            carry = carryBits;
        }
        return sumValue;
    }
}
