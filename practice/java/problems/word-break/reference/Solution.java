import java.util.ArrayList;
import java.util.List;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int start = 0; start < s.length(); start++) {
            if (reachable[start]) {
                for (String word : wordDict) {
                    int end = start + word.length();
                    if (end <= s.length() && s.substring(start, end).equals(word)) {
                        reachable[end] = true;
                    }
                }
            }
        }
        return reachable[s.length()];
    }
}
