import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord.equals(endWord)) {
            return 1;
        }
        Map<String, Integer> unused = new HashMap<>();
        for (String word : wordList) {
            unused.put(word, 1);
        }
        if (unused.getOrDefault(endWord, 0) == 0) {
            return 0;
        }
        unused.put(beginWord, 0);
        String[] queue = new String[wordList.size() + 1];
        queue[0] = beginWord;
        int[] layers = new int[queue.length];
        layers[0] = 1;
        int read = 0;
        int next = 1;
        while (read < next) {
            String word = queue[read];
            int length = layers[read];
            read += 1;
            for (int index = 0; index < word.length(); index++) {
                String before = word.substring(0, index);
                String after = word.substring(index + 1, word.length());
                for (int letter = 0; letter < 26; letter++) {
                    String candidate = before + String.valueOf((char) ((int) 'a' + letter)) + after;
                    if (unused.getOrDefault(candidate, 0) != 0) {
                        if (candidate.equals(endWord)) {
                            return length + 1;
                        }
                        unused.put(candidate, 0);
                        queue[next] = candidate;
                        layers[next] = length + 1;
                        next += 1;
                    }
                }
            }
        }
        return 0;
    }
}
