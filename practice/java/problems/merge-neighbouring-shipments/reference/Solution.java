class Solution {
    public int minimumMergeCost(int[] weights) {
        int count = weights.length;
        if (count < 2) {
            return 0;
        }
        int[] prefixSums = new int[count + 1];
        for (int index = 0; index < count; index++) {
            prefixSums[index + 1] = prefixSums[index] + weights[index];
        }
        int[][] costs = new int[count][count];
        for (int length = 2; length < count + 1; length++) {
            for (int left = 0; left < count - length + 1; left++) {
                int right = left + length - 1;
                int weight = prefixSums[right + 1] - prefixSums[left];
                int best = 2147483647;
                for (int split = left; split < right; split++) {
                    best = Math.min(best, costs[left][split] + costs[split + 1][right] + weight);
                }
                costs[left][right] = best;
            }
        }
        return costs[0][count - 1];
    }
}
