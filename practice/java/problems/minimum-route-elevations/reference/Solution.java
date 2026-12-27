class Solution {
    public int[] rangeMinimums(int[] elevations, int[][] ranges) {
        int size = elevations.length;
        if (size == 0) {
            return new int[]{};
        }
        int[] logs = new int[size + 1];
        for (int length = 2; length < logs.length; length++) {
            logs[length] = 1 + logs[length / 2];
        }
        int[][] table = new int[logs[size] + 1][size];
        table[0] = elevations.clone();
        for (int level = 1; level < table.length; level++) {
            int half = 1 << level - 1;
            for (int index = 0; index < size - 2 * half + 1; index++) {
                table[level][index] = Math.min(table[level - 1][index], table[level - 1][index + half]);
            }
        }
        int[] result = new int[ranges.length];
        for (int index = 0; index < ranges.length; index++) {
            int left = ranges[index][0];
            int right = ranges[index][1];
            int level = logs[right - left + 1];
            result[index] = Math.min(table[level][left], table[level][right - (1 << level) + 1]);
        }
        return result;
    }
}
