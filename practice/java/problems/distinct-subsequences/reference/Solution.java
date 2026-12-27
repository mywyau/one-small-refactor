class Solution {
    public int numDistinct(String s, String t) {
        int[] ways = new int[t.length() + 1];
        ways[0] = 1;
        for (int source = 0; source < s.length(); source++) {
            for (int chosen = t.length(); chosen > 0; chosen--) {
                if (s.charAt(source) == t.charAt(chosen - 1)) {
                    ways[chosen] += ways[chosen - 1];
                }
            }
        }
        return ways[t.length()];
    }
}
