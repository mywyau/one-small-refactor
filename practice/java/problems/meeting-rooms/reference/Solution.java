import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        int[][] ordered = intervals.clone();
        Arrays.sort(ordered, Comparator.comparingInt(row -> row[0]));
        for (int index = 1; index < ordered.length; index++) {
            if (ordered[index][0] < ordered[index - 1][1]) {
                return false;
            }
        }
        return true;
    }
}
