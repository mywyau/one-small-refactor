import java.util.HashMap;
import java.util.Map;

class DetectSquares {
    private final Map<Integer, Map<Integer, Integer>> columns = new HashMap<>();

    public void add(int[] point) {
        columns.computeIfAbsent(point[0], ignored -> new HashMap<>()).merge(point[1], 1, Integer::sum);
    }

    public int count(int[] point) {
        int x = point[0];
        int y = point[1];
        int result = 0;
        for (var candidate : columns.getOrDefault(x, Map.of()).entrySet()) {
            int otherY = candidate.getKey();
            int side = otherY - y;
            if (side != 0) {
                result += candidate.getValue() * (oppositeCorners(x + side, y, otherY) + oppositeCorners(x - side, y, otherY));
            }
        }
        return result;
    }

    private int oppositeCorners(int x, int y, int otherY) {
        Map<Integer, Integer> column = columns.getOrDefault(x, Map.of());
        return column.getOrDefault(y, 0) * column.getOrDefault(otherY, 0);
    }
}
