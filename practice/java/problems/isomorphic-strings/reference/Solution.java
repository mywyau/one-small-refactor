class Solution {
    public boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] left = new int[128];
        int[] right = new int[128];
        for (int index = 0; index < s.length(); index++) {
            int first = (int) s.charAt(index);
            int second = (int) t.charAt(index);
            if (left[first] != right[second]) {
                return false;
            }
            left[first] = index + 1;
            right[second] = index + 1;
        }
        return true;
    }
}
