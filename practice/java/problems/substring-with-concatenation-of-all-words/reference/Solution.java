import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (words.length == 0) {
            return result;
        }
        int width = words[0].length();
        Map<String, Integer> required = new HashMap<>();
        for (String word : words) {
            required.put(word, required.getOrDefault(word, 0) + 1);
        }
        for (int offset = 0; offset < width; offset++) {
            int left = offset;
            int right = offset;
            int count = 0;
            Map<String, Integer> seen = new HashMap<>();
            while (right + width <= s.length()) {
                String incoming = s.substring(right, right + width);
                right += width;
                if (required.getOrDefault(incoming, 0) == 0) {
                    left = right;
                    count = 0;
                    seen = new HashMap<>();
                } else {
                    seen.put(incoming, seen.getOrDefault(incoming, 0) + 1);
                    count += 1;
                    while (seen.getOrDefault(incoming, 0) > required.getOrDefault(incoming, 0)) {
                        String outgoing = s.substring(left, left + width);
                        seen.put(outgoing, seen.getOrDefault(outgoing, 0) - 1);
                        left += width;
                        count -= 1;
                    }
                    if (count == words.length) {
                        result.add(left);
                    }
                }
            }
        }
        return result;
    }
}
