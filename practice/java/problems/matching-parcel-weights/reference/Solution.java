import java.util.HashMap;
import java.util.Map;

class Solution {
    public int countMatchingWeights(int[] north, int[] south, int[] east, int[] west, int target) {
        Map<Integer, Integer> pairCounts = new HashMap<>();
        for (int first : north) {
            for (int second : south) {
                int weight = first + second;
                pairCounts.put(weight, pairCounts.getOrDefault(weight, 0) + 1);
            }
        }
        int result = 0;
        for (int first : east) {
            for (int second : west) {
                int needed = target - first - second;
                result += pairCounts.getOrDefault(needed, 0);
            }
        }
        return result;
    }
}
