import java.util.Arrays;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int[][] result = new int[intervals.length + 1][0];
        int read = 0;
        int count = 0;
        int start = newInterval[0];
        int end = newInterval[1];
        while (read < intervals.length && intervals[read][1] < start) {
            result[count] = intervals[read];
            read += 1;
            count += 1;
        }
        while (read < intervals.length && intervals[read][0] <= end) {
            start = Math.min(start, intervals[read][0]);
            end = Math.max(end, intervals[read][1]);
            read += 1;
        }
        result[count] = new int[]{start, end};
        count += 1;
        while (read < intervals.length) {
            result[count] = intervals[read];
            count += 1;
            read += 1;
        }
        return Arrays.copyOf(result, count);
    }
}
