class Solution {
    public int minDistance(String word1, String word2) {
        int[] costs = new int[word2.length() + 1];
        for (int j = 0; j < costs.length; j++) {
            costs[j] = j;
        }
        for (int i = 1; i < word1.length() + 1; i++) {
            int diagonal = costs[0];
            costs[0] = i;
            for (int j = 1; j < word2.length() + 1; j++) {
                int above = costs[j];
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    costs[j] = diagonal;
                } else {
                    costs[j] = 1 + Math.min(diagonal, Math.min(above, costs[j - 1]));
                }
                diagonal = above;
            }
        }
        return costs[word2.length()];
    }
}
