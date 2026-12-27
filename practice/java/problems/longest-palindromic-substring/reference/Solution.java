class Solution {
    public String longestPalindrome(String s) {
        int bestStart = 0;
        int bestLength = 0;
        for (int center = 0; center < s.length(); center++) {
            int odd = palindromeLength(s, center, center);
            int even = palindromeLength(s, center, center + 1);
            int length = Math.max(odd, even);
            if (length > bestLength) {
                bestStart = center - (length - 1) / 2;
                bestLength = length;
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }

    private int palindromeLength(String s, int first, int last) {
        int left = first;
        int right = last;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left -= 1;
            right += 1;
        }
        return right - left - 1;
    }
}
