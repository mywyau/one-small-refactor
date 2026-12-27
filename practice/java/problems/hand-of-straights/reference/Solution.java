import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (groupSize <= 0 || hand.length % groupSize != 0) {
            return false;
        }
        int[] values = hand.clone();
        Arrays.sort(values);
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int value : values) {
            frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        }
        for (int first : values) {
            if (frequency.getOrDefault(first, 0) > 0) {
                for (int offset = 0; offset < groupSize; offset++) {
                    int value = first + offset;
                    int available = frequency.getOrDefault(value, 0);
                    if (available == 0) {
                        return false;
                    }
                    frequency.put(value, available - 1);
                }
            }
        }
        return true;
    }
}
