import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int peakOccupancy(int[][] visits) {
        int[][] events = new int[visits.length * 2][2];
        int count = 0;
        for (int[] visit : visits) {
            if (visit[0] < visit[1]) {
                events[count][0] = visit[0];
                events[count][1] = 1;
                events[count + 1][0] = visit[1];
                events[count + 1][1] = -1;
                count += 2;
            }
        }
        int[][] ordered = Arrays.copyOf(events, count);
        Arrays.sort(ordered, Comparator.comparingInt(row -> row[0]));
        int current = 0;
        int peak = 0;
        int i = 0;
        while (i < count) {
            int time = ordered[i][0];
            while (i < count && ordered[i][0] == time) {
                current += ordered[i][1];
                i += 1;
            }
            peak = Math.max(peak, current);
        }
        return peak;
    }
}
