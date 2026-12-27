import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> partition(String s) {
        return search(s, 0, new ArrayList<>(), new ArrayList<>());
    }

    private List<List<String>> search(String s, int start, List<String> pathInput, List<List<String>> resultInput) {
        List<String> path = pathInput;
        List<List<String>> result = resultInput;
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return result;
        }
        for (int end = start; end < s.length(); end++) {
            if (palindrome(s, start, end)) {
                path.add(s.substring(start, end + 1));
                result = search(s, end + 1, path, result);
                path.remove(path.size() - 1);
            }
        }
        return result;
    }

    private boolean palindrome(String s, int start, int end) {
        int left = start;
        int right = end;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left += 1;
            right -= 1;
        }
        return true;
    }
}
