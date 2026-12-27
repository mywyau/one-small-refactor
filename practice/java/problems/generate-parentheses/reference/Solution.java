import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> generateParenthesis(int n) {
        return build("", n, n, new ArrayList<>());
    }

    private List<String> build(String prefixValue, int opens, int closes, List<String> resultInput) {
        List<String> result = resultInput;
        if (opens == 0 && closes == 0) {
            result.add(prefixValue);
            return result;
        }
        if (opens > 0) {
            result = build(prefixValue + "(", opens - 1, closes, result);
        }
        if (closes > opens) {
            result = build(prefixValue + ")", opens, closes - 1, result);
        }
        return result;
    }
}
