import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int findMinArrowShots(int[][] points) {
        if (points.length == 0) {
            return 0;
        }
        int[][] intervals = points.clone();
        Arrays.sort(intervals, Comparator.comparingInt(row -> row[1]));
        int arrows = 1;
        int position = intervals[0][1];
        for (int index = 1; index < intervals.length; index++) {
            if (intervals[index][0] > position) {
                position = intervals[index][1];
                arrows += 1;
            }
        }
        return arrows;
    }
}
