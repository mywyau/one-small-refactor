import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix.length == 0) {
            return result;
        }
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        while (left <= right && top <= bottom) {
            for (int column = left; column < right + 1; column++) {
                result.add(matrix[top][column]);
            }
            top += 1;
            for (int row = top; row < bottom + 1; row++) {
                result.add(matrix[row][right]);
            }
            right -= 1;
            if (top <= bottom) {
                for (int column = right; column > left - 1; column--) {
                    result.add(matrix[bottom][column]);
                }
                bottom -= 1;
            }
            if (left <= right) {
                for (int row = bottom; row > top - 1; row--) {
                    result.add(matrix[row][left]);
                }
                left += 1;
            }
        }
        return result;
    }
}
