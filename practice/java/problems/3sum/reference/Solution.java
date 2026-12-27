import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int[] sortedValues = nums.clone();
        Arrays.sort(sortedValues);
        List<List<Integer>> triplets = new ArrayList<>();
        for (int index = 0; index < sortedValues.length - 2; index++) {
            int first = sortedValues[index];
            if (first <= 0 && (index == 0 || sortedValues[index - 1] != first)) {
                int left = index + 1;
                int right = sortedValues.length - 1;
                while (left < right) {
                    long total = (long) first + (long) sortedValues[left] + (long) sortedValues[right];
                    if (total < 0) {
                        left += 1;
                    } else if (total > 0) {
                        right -= 1;
                    } else {
                        List<Integer> triplet = new ArrayList<>();
                        triplet.add(first);
                        triplet.add(sortedValues[left]);
                        triplet.add(sortedValues[right]);
                        triplets.add(triplet);
                        left += 1;
                        right -= 1;
                        while (left < right && sortedValues[left] == sortedValues[left - 1]) {
                            left += 1;
                        }
                        while (left < right && sortedValues[right] == sortedValues[right + 1]) {
                            right -= 1;
                        }
                    }
                }
            }
        }
        return triplets;
    }
}
