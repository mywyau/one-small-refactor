import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int[][] ordered = intervals.clone();
        Arrays.sort(ordered, Comparator.comparingInt(row -> row[1]));
        int end = ordered[0][1];
        int removed = 0;
        for (int index = 1; index < ordered.length; index++) {
            if (ordered[index][0] < end) {
                removed += 1;
            } else {
                end = ordered[index][1];
            }
        }
        return removed;
    }
}
