class Solution {
    public int minimumAssignmentCost(int[][] costs) {
        int size = costs.length;
        int count = 1 << size;
        int[] minimum = new int[count];
        for (int mask = 1; mask < count; mask++) {
            minimum[mask] = 2147483647;
        }
        for (int mask = 0; mask < count - 1; mask++) {
            int worker = 0;
            int bits = mask;
            while (bits > 0) {
                bits &= bits - 1;
                worker += 1;
            }
            for (int shift = 0; shift < size; shift++) {
                int bit = 1 << shift;
                if ((mask & bit) == 0) {
                    int next = mask | bit;
                    minimum[next] = Math.min(minimum[next], minimum[mask] + costs[worker][shift]);
                }
            }
        }
        return minimum[count - 1];
    }
}
