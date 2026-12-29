import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int first = 0;
        while (first < words.length) {
            int end = first + 1;
            int letters = words[first].length();
            while (end < words.length && letters + words[end].length() + end - first <= maxWidth) {
                letters += words[end].length();
                end += 1;
            }
            int gaps = end - first - 1;
            List<String> line = new ArrayList<>();
            line.add(words[first]);
            if (end == words.length || gaps == 0) {
                for (int index = first + 1; index < end; index++) {
                    line.add(" ");
                    line.add(words[index]);
                }
                line.add(" ".repeat(maxWidth - letters - gaps));
            } else {
                int spacesNeeded = maxWidth - letters;
                for (int index = 0; index < gaps; index++) {
                    int width = spacesNeeded / gaps;
                    if (index < spacesNeeded % gaps) {
                        width += 1;
                    }
                    line.add(" ".repeat(width));
                    line.add(words[first + index + 1]);
                }
            }
            result.add(String.join("", line));
            first = end;
        }
        return result;
    }
}
