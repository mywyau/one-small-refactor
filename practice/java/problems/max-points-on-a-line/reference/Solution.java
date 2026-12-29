import java.util.HashMap;
import java.util.Map;

class Solution {
    public int maxPoints(int[][] points) {
        int best = 0;
        for (int anchor = 0; anchor < points.length; anchor++) {
            Map<String, Integer> slopes = new HashMap<>();
            best = Math.max(best, 1);
            for (int index = anchor + 1; index < points.length; index++) {
                int dx = points[index][0] - points[anchor][0];
                int dy = points[index][1] - points[anchor][1];
                int divisor = gcd(Math.abs(dx), Math.abs(dy));
                dx = dx / divisor;
                dy = dy / divisor;
                if (dx < 0 || dx == 0 && dy < 0) {
                    dx = -dx;
                    dy = -dy;
                }
                String key = Integer.toString(dx) + ":" + Integer.toString(dy);
                int count = slopes.getOrDefault(key, 0) + 1;
                slopes.put(key, count);
                best = Math.max(best, count + 1);
            }
        }
        return best;
    }

    private int gcd(int a, int b) {
        int first = a;
        int second = b;
        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }
        return first;
    }
}
