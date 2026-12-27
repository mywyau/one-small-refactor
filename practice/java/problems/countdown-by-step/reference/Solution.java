class Solution {
    public int[] countdown(int start, int step) {
        int[] values = new int[start / step + 1];
        int index = 0;
        int current = start;
        while (current >= 0) {
            values[index++] = current;
            current -= step;
        }
        return values;
    }
}
