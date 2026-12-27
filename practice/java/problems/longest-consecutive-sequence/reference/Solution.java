import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int value : nums) {
            values.add(value);
        }

        int longest = 0;
        for (int start : values) {
            if (start != Integer.MIN_VALUE && values.contains(start - 1)) {
                continue;
            }
            int end = start;
            while (end != Integer.MAX_VALUE && values.contains(end + 1)) {
                end++;
            }
            longest = Math.max(longest, end - start + 1);
        }
        return longest;
    }
}
