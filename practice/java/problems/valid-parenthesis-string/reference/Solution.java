class Solution {
    public boolean checkValidString(String s) {
        int minimum = 0;
        int maximum = 0;
        for (int i = 0; i < s.length(); i++) {
            char token = s.charAt(i);
            if (token == '(') {
                minimum += 1;
                maximum += 1;
            } else if (token == ')') {
                minimum -= 1;
                maximum -= 1;
            } else {
                minimum -= 1;
                maximum += 1;
            }
            if (maximum < 0) {
                return false;
            }
            minimum = Math.max(0, minimum);
        }
        return minimum == 0;
    }
}
