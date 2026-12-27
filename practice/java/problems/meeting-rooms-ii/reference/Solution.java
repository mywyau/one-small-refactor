import java.util.Arrays;

class Solution {
    public int minMeetingRooms(int[][] intervals) {
        int[] starts = new int[intervals.length];
        int[] ends = new int[intervals.length];
        int count = 0;
        for (int[] interval : intervals) {
            if (interval[0] < interval[1]) {
                starts[count] = interval[0];
                ends[count] = interval[1];
                count += 1;
            }
        }
        int[] sortedStarts = Arrays.copyOf(starts, count);
        int[] sortedEnds = Arrays.copyOf(ends, count);
        Arrays.sort(sortedStarts);
        Arrays.sort(sortedEnds);
        int peak = 0;
        int active = 0;
        int ending = 0;
        for (int start : sortedStarts) {
            while (ending < count && sortedEnds[ending] <= start) {
                active -= 1;
                ending += 1;
            }
            active += 1;
            peak = Math.max(peak, active);
        }
        return peak;
    }
}
