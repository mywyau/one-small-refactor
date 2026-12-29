import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] wordsFound = s.split(" +");
        if (pattern.length() != wordsFound.length) {
            return false;
        }
        int[] letters = new int[26];
        Map<String, Integer> positions = new HashMap<>();
        for (int index = 0; index < pattern.length(); index++) {
            int letter = (int) pattern.charAt(index) - (int) 'a';
            String word = wordsFound[index];
            if (letters[letter] != positions.getOrDefault(word, 0)) {
                return false;
            }
            letters[letter] = index + 1;
            positions.put(word, index + 1);
        }
        return true;
    }
}
