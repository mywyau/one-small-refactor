class Solution {
    public boolean isMatch(String s, String p) {
        boolean[][] matches = new boolean[s.length() + 1][p.length() + 1];
        matches[0][0] = true;
        for (int column = 2; column < p.length() + 1; column++) {
            if (p.charAt(column - 1) == '*') {
                matches[0][column] = matches[0][column - 2];
            }
        }
        for (int row = 1; row < s.length() + 1; row++) {
            char current = s.charAt(row - 1);
            for (int column = 1; column < p.length() + 1; column++) {
                char token = p.charAt(column - 1);
                if (token == '*' && column >= 2) {
                    char previous = p.charAt(column - 2);
                    matches[row][column] = matches[row][column - 2] || (previous == '.' || previous == current) && matches[row - 1][column];
                } else if (token == '.' || token == current) {
                    matches[row][column] = matches[row - 1][column - 1];
                }
            }
        }
        return matches[s.length()][p.length()];
    }
}
