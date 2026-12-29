import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int rows = triangle.size();
        int[] costs = new int[rows];
        for (int col = 0; col < rows; col++) {
            costs[col] = triangle.get(rows - 1).get(col);
        }
        for (int row = rows - 2; row > -1; row--) {
            for (int col = 0; col < row + 1; col++) {
                costs[col] = triangle.get(row).get(col) + Math.min(costs[col], costs[col + 1]);
            }
        }
        return costs[0];
    }
}
