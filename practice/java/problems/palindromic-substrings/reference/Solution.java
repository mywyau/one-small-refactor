class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int center = 0; center < s.length(); center++) {
            count += expand(s, center, center);
            count += expand(s, center, center + 1);
        }
        return count;
    }

    private int expand(String s, int first, int last) {
        int left = first;
        int right = last;
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count += 1;
            left -= 1;
            right += 1;
        }
        return count;
    }
}
