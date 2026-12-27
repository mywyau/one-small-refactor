class Solution {
    public int[] applyUpdates(int size, int[][] updates) {
        int[] difference = new int[size];
        for (int[] update : updates) {
            int first = update[0];
            int last = update[1];
            int change = update[2];
            difference[first] += change;
            if (last + 1 < size) {
                difference[last + 1] -= change;
            }
        }
        for (int index = 1; index < size; index++) {
            difference[index] += difference[index - 1];
        }
        return difference;
    }
}
