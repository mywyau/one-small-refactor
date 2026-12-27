import java.util.Arrays;

class Solution {
    public int kthFastest(int[] times, int k) {
        int[] values = times.clone();
        Arrays.sort(values);
        return values[k - 1];
    }
}
