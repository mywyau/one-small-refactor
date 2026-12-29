import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> positions = new HashMap<>();
        for (int index = 0; index < nums.length; index++) {
            int previous = positions.getOrDefault(nums[index], 0);
            if (previous > 0 && index + 1 - previous <= k) {
                return true;
            }
            positions.put(nums[index], index + 1);
        }
        return false;
    }
}
