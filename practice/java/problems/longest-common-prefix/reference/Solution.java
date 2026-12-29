class Solution {
    public String longestCommonPrefix(String[] strs) {
        int shortest = strs[0].length();
        for (String word : strs) {
            int limit = Math.min(shortest, word.length());
            int shared = 0;
            while (shared < limit && strs[0].charAt(shared) == word.charAt(shared)) {
                shared += 1;
            }
            shortest = shared;
        }
        return strs[0].substring(0, shortest);
    }
}
