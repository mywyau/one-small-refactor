import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int value : nums) {
            frequencies.merge(value, 1, Integer::sum);
        }

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int count = 0; count <= nums.length; count++) {
            buckets.add(new ArrayList<>());
        }
        frequencies.forEach((value, count) -> buckets.get(count).add(value));

        int[] result = new int[k];
        int index = 0;
        for (int count = nums.length; count > 0 && index < k; count--) {
            for (int value : buckets.get(count)) {
                result[index++] = value;
                if (index == k) {
                    break;
                }
            }
        }
        return result;
    }
}
