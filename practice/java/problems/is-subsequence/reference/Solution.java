class Solution {
    public boolean isSubsequence(String s, String t) {
        int matched = 0;
        for (int index = 0; index < t.length(); index++) {
            if (matched < s.length() && s.charAt(matched) == t.charAt(index)) {
                matched += 1;
            }
        }
        return matched == s.length();
    }
}
