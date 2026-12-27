class Solution {
    public int reverse(int x) {
        int remaining = x;
        int result = 0;
        while (remaining != 0) {
            int digit = remaining % 10;
            remaining = remaining / 10;
            if (result > 214748364 || result == 214748364 && digit > 7) {
                return 0;
            }
            if (result < -214748364 || result == -214748364 && digit < -8) {
                return 0;
            }
            result = result * 10 + digit;
        }
        return result;
    }
}
