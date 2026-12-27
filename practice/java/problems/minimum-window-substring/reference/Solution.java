class Solution {
    public String minWindow(String s, String t) {
        if (t.length() == 0 || s.length() < t.length()) {
            return "";
        }
        int[] required = new int[128];
        for (int index = 0; index < t.length(); index++) {
            required[(int) t.charAt(index)] += 1;
        }
        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = s.length() + 1;
        for (int right = 0; right < s.length(); right++) {
            int incoming = (int) s.charAt(right);
            if (required[incoming] > 0) {
                missing -= 1;
            }
            required[incoming] -= 1;
            while (missing == 0) {
                if (right - left + 1 < bestLength) {
                    bestStart = left;
                    bestLength = right - left + 1;
                }
                int outgoing = (int) s.charAt(left);
                left += 1;
                required[outgoing] += 1;
                if (required[outgoing] > 0) {
                    missing += 1;
                }
            }
        }
        if (bestLength > s.length()) {
            return "";
        }
        return s.substring(bestStart, bestStart + bestLength);
    }
}
