class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0 || x != 0 && x % 10 == 0) {
            return false;
        }
        int remaining = x;
        int reversedHalf = 0;
        while (remaining > reversedHalf) {
            reversedHalf = reversedHalf * 10 + remaining % 10;
            remaining = remaining / 10;
        }
        return remaining == reversedHalf || remaining == reversedHalf / 10;
    }
}
