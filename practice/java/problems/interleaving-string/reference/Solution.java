class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        boolean[] possible = new boolean[s2.length() + 1];
        possible[0] = true;
        for (int i = 1; i < s2.length() + 1; i++) {
            possible[i] = possible[i - 1] && s2.charAt(i - 1) == s3.charAt(i - 1);
        }
        for (int first = 1; first < s1.length() + 1; first++) {
            possible[0] = possible[0] && s1.charAt(first - 1) == s3.charAt(first - 1);
            for (int second = 1; second < s2.length() + 1; second++) {
                char desired = s3.charAt(first + second - 1);
                possible[second] = possible[second] && s1.charAt(first - 1) == desired || possible[second - 1] && s2.charAt(second - 1) == desired;
            }
        }
        return possible[s2.length()];
    }
}
