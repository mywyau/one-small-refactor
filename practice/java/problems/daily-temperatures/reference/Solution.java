class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int days = temperatures.length;
        int[] waits = new int[days];
        int[] stack = new int[days];
        int size = 0;
        for (int day = 0; day < days; day++) {
            while (size > 0 && temperatures[stack[size - 1]] < temperatures[day]) {
                size -= 1;
                int earlier = stack[size];
                waits[earlier] = day - earlier;
            }
            stack[size] = day;
            size += 1;
        }
        return waits;
    }
}
