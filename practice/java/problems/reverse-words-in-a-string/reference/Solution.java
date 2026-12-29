import java.util.ArrayList;
import java.util.List;

class Solution {
    public String reverseWords(String s) {
        String[] wordsFound = s.trim().split(" +");
        List<String> reversedWords = new ArrayList<>();
        for (int index = wordsFound.length - 1; index > -1; index--) {
            reversedWords.add(wordsFound[index]);
        }
        return String.join(" ", reversedWords);
    }
}
