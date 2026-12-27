import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.length() == 0) {
            return result;
        }
        String[] letters = new String[]{"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        return expand(digits, letters, 0, "", result);
    }

    private List<String> expand(String digits, String[] letters, int index, String prefixValue, List<String> resultInput) {
        List<String> result = resultInput;
        if (index == digits.length()) {
            result.add(prefixValue);
            return result;
        }
        String choices = letters[(int) digits.charAt(index) - (int) '2'];
        for (int choice = 0; choice < choices.length(); choice++) {
            result = expand(digits, letters, index + 1, prefixValue + choices.substring(choice, choice + 1), result);
        }
        return result;
    }
}
