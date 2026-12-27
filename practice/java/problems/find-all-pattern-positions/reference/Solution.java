import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] patternPositions(String text, String pattern) {
        if (pattern.length() == 0) {
            return new int[]{};
        }
        int[] fallback = new int[pattern.length()];
        int matched = 0;
        for (int index = 1; index < pattern.length(); index++) {
            while (matched > 0 && pattern.charAt(matched) != pattern.charAt(index)) {
                matched = fallback[matched - 1];
            }
            if (pattern.charAt(matched) == pattern.charAt(index)) {
                matched += 1;
            }
            fallback[index] = matched;
        }
        matched = 0;
        List<Integer> positions = new ArrayList<>();
        for (int index = 0; index < text.length(); index++) {
            while (matched > 0 && pattern.charAt(matched) != text.charAt(index)) {
                matched = fallback[matched - 1];
            }
            if (pattern.charAt(matched) == text.charAt(index)) {
                matched += 1;
            }
            if (matched == pattern.length()) {
                positions.add(index - pattern.length() + 1);
                matched = fallback[matched - 1];
            }
        }
        return positions.stream().mapToInt(Integer::intValue).toArray();
    }
}
