import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> result = new ArrayList<>();
        if (heights.length == 0 || heights[0].length == 0) {
            return result;
        }
        boolean[][] pacific = reachable(heights, false);
        boolean[][] atlantic = reachable(heights, true);
        for (int row = 0; row < heights.length; row++) {
            for (int column = 0; column < heights[0].length; column++) {
                if (pacific[row][column] && atlantic[row][column]) {
                    List<Integer> point = new ArrayList<>();
                    point.add(row);
                    point.add(column);
                    result.add(point);
                }
            }
        }
        return result;
    }

    private boolean[][] reachable(int[][] heights, boolean fromBottomRight) {
        int rowCount = heights.length;
        int columnCount = heights[0].length;
        boolean[][] reached = new boolean[rowCount][columnCount];
        int[] queue = new int[rowCount * columnCount];
        int read = 0;
        int next = 0;
        for (int row = 0; row < rowCount; row++) {
            int border = 0;
            if (fromBottomRight) {
                border = columnCount - 1;
            }
            queue[next] = row * columnCount + border;
            reached[row][border] = true;
            next += 1;
        }
        for (int column = 0; column < columnCount; column++) {
            int border = 0;
            if (fromBottomRight) {
                border = rowCount - 1;
            }
            if (!reached[border][column]) {
                reached[border][column] = true;
                queue[next] = border * columnCount + column;
                next += 1;
            }
        }
        int[] directions = new int[]{1, 0, -1, 0, 1};
        while (read < next) {
            int row = queue[read] / columnCount;
            int column = queue[read] % columnCount;
            read += 1;
            for (int direction = 0; direction < 4; direction++) {
                int r = row + directions[direction];
                int c = column + directions[direction + 1];
                if (r >= 0 && r < rowCount && c >= 0 && c < columnCount) {
                    if (!reached[r][c] && heights[r][c] >= heights[row][column]) {
                        reached[r][c] = true;
                        queue[next] = r * columnCount + c;
                        next += 1;
                    }
                }
            }
        }
        return reached;
    }
}
