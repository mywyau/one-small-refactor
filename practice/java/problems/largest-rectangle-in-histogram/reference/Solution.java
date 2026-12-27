class Solution {
    public int largestRectangleArea(int[] heights) {
        int[] stack = new int[heights.length];
        int size = 0;
        int best = 0;
        for (int right = 0; right < heights.length + 1; right++) {
            int current = 0;
            if (right < heights.length) {
                current = heights[right];
            }
            while (size > 0 && heights[stack[size - 1]] > current) {
                size -= 1;
                int height = heights[stack[size]];
                int left = -1;
                if (size > 0) {
                    left = stack[size - 1];
                }
                best = Math.max(best, height * (right - left - 1));
            }
            if (right < heights.length) {
                stack[size] = right;
                size += 1;
            }
        }
        return best;
    }
}
