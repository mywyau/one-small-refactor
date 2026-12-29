class Solution {
    public int strStr(String haystack, String needle) {
        if (needle.length() == 0) {
            return 0;
        }
        int[] fallback = new int[needle.length()];
        int matched = 0;
        for (int index = 1; index < needle.length(); index++) {
            while (matched > 0 && needle.charAt(index) != needle.charAt(matched)) {
                matched = fallback[matched - 1];
            }
            if (needle.charAt(index) == needle.charAt(matched)) {
                matched += 1;
            }
            fallback[index] = matched;
        }
        matched = 0;
        for (int index = 0; index < haystack.length(); index++) {
            while (matched > 0 && haystack.charAt(index) != needle.charAt(matched)) {
                matched = fallback[matched - 1];
            }
            if (haystack.charAt(index) == needle.charAt(matched)) {
                matched += 1;
                if (matched == needle.length()) {
                    return index - matched + 1;
                }
            }
        }
        return -1;
    }
}
