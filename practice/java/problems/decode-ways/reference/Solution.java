class Solution {
    public int numDecodings(String s) {
        if (s.length() == 0) {
            return 0;
        }
        int suffix = 1;
        int nextSuffix = 0;
        for (int index = s.length() - 1; index > -1; index--) {
            int ways = 0;
            if (s.charAt(index) != '0') {
                ways = suffix;
                if (index + 1 < s.length()) {
                    char second = s.charAt(index + 1);
                    if (s.charAt(index) == '1' || s.charAt(index) == '2' && second <= '6') {
                        ways += nextSuffix;
                    }
                }
            }
            nextSuffix = suffix;
            suffix = ways;
        }
        return suffix;
    }
}
