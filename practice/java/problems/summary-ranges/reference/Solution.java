import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int start = 0;
        while (start < nums.length) {
            int end = start;
            while (end + 1 < nums.length && (long) nums[end + 1] == (long) nums[end] + 1) {
                end += 1;
            }
            String value = Integer.toString(nums[start]);
            if (end > start) {
                value = value + "->" + Integer.toString(nums[end]);
            }
            result.add(value);
            start = end + 1;
        }
        return result;
    }
}
