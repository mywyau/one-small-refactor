import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] last = new int[26];
        for (int index = 0; index < s.length(); index++) {
            last[(int) s.charAt(index) - (int) 'a'] = index;
        }
        List<Integer> result = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int index = 0; index < s.length(); index++) {
            end = Math.max(end, last[(int) s.charAt(index) - (int) 'a']);
            if (end == index) {
                result.add(end - start + 1);
                start = end + 1;
            }
        }
        return result;
    }
}
